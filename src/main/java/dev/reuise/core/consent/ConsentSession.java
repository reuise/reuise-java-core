package dev.reuise.core.consent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.LongSupplier;

/**
 * One consent authority per application document. Persistence is synchronous; grants
 * become effective only after save and authoritative read-back. Revocations take
 * effect before saving, and a storage error fails closed rather than restoring grants.
 *
 * Store invalidations re-read the latest value (last stored value wins); they do not
 * implement distributed transactions. Result callbacks must not mutate this session
 * reentrantly. All failures and reload requirements reach the mandatory result handler.
 */
public final class ConsentSession {
    private final ConsentPreferences preferences;
    private final ConsentStore store;
    private final String policyVersion;
    private final long lifetimeMillis;
    private final LongSupplier clock;
    private final Consumer<ConsentResult> onResult;
    private final Map<String, Entry> resources = new LinkedHashMap<>();
    private final List<Consumer<ConsentResult>> listeners = new ArrayList<>();
    private final Map<String, Boolean> pendingRevocations = new LinkedHashMap<>();
    private ConsentSnapshot snapshot;
    private ConsentStore.Subscription storeSubscription;
    private RuntimeException storeFailure;
    private boolean initialized;
    private boolean busy;
    private boolean invalidated;
    private boolean closed;

    public ConsentSession(ConsentPreferences preferences, ConsentStore store, String policyVersion,
            long lifetimeMillis, LongSupplier clock, Consumer<ConsentResult> onResult) {
        this.preferences = Objects.requireNonNull(preferences, "preferences");
        this.store = Objects.requireNonNull(store, "store");
        this.policyVersion = Objects.requireNonNull(policyVersion, "policyVersion");
        if (policyVersion.trim().isEmpty() || lifetimeMillis <= 0)
            throw new IllegalArgumentException("A policy version and positive consent lifetime are required");
        this.lifetimeMillis = lifetimeMillis;
        this.clock = Objects.requireNonNull(clock, "clock");
        this.onResult = Objects.requireNonNull(onResult, "onResult");
        snapshot = unknown(ConsentSnapshot.Readiness.NOT_READY, ConsentSnapshot.Reason.INITIAL);
    }

    public ConsentSnapshot snapshot() {
        if (!busy && !closed && snapshot.getReadiness() == ConsentSnapshot.Readiness.READY
                && snapshot.getRecord() != null
                && hasOptionalGrant()
                && snapshot.getRecord().getExpiresAt() <= clock.getAsLong()) refresh();
        return snapshot;
    }

    private boolean hasOptionalGrant() {
        for (ConsentCategory category : preferences.getCategories())
            if (!category.isRequired() && snapshot.isGranted(category.getId())) return true;
        return false;
    }

    /** Existing editable UI model; mutating it alone never grants a registered resource permission. */
    public ConsentPreferences getPreferences() { return preferences; }

    public long remainingLifetimeMillis() {
        return snapshot.getRecord() == null ? 0
                : Math.max(0, snapshot.getRecord().getExpiresAt() - clock.getAsLong());
    }

    public ConsentStore.Subscription subscribe(Consumer<ConsentResult> listener) {
        Objects.requireNonNull(listener, "listener");
        requireOpen();
        Consumer<ConsentResult> subscription = listener::accept;
        listeners.add(subscription);
        try {
            subscription.accept(result(ConsentResult.Cause.INITIAL, false, new LinkedHashMap<>(), new LinkedHashMap<>()));
        } catch (RuntimeException error) {
            listeners.remove(subscription);
            throw error;
        }
        return () -> listeners.remove(subscription);
    }

    public ConsentResult initialize() {
        if (initialized) return refresh();
        begin();
        Map<String, RuntimeException> failures = new LinkedHashMap<>();
        try {
            try {
                storeSubscription = Objects.requireNonNull(store.subscribe(() -> {
                    if (closed) return;
                    if (busy) invalidated = true;
                    else refresh();
                }), "store subscription");
                initialized = true;
                load();
            } catch (RuntimeException error) {
                storeFailure = error;
                failures.put("store", error);
                snapshot = unknown(ConsentSnapshot.Readiness.FAILED, ConsentSnapshot.Reason.ERROR);
            }
            return publish(ConsentResult.Cause.INITIALIZED, false, new LinkedHashMap<>(), failures);
        } finally { end(); }
    }

    /** Re-read on external changes and at expiry; no stale event payload is trusted. */
    public ConsentResult refresh() {
        begin();
        Map<String, RuntimeException> failures = new LinkedHashMap<>();
        try {
            if (!initialized) throw new IllegalStateException("Initialize consent before refreshing");
            try { load(); }
            catch (RuntimeException error) {
                storeFailure = error;
                failures.put("store", error);
                snapshot = unknown(ConsentSnapshot.Readiness.FAILED, ConsentSnapshot.Reason.ERROR);
            }
            if (!pendingRevocations.isEmpty())
                failures.put("store.pending", new IllegalStateException("A revocation has not been persisted"));
            return publish(snapshot.getReason() == ConsentSnapshot.Reason.EXPIRED
                    ? ConsentResult.Cause.EXPIRED : ConsentResult.Cause.EXTERNAL,
                    false, new LinkedHashMap<>(), failures);
        } finally { end(); }
    }

    /**
     * Replaces optional choices, matching ConsentPreferences.restoreChoices().
     * Omitted/null choices are UNKNOWN, never grants. Repeated grants do not restart resources.
     */
    public ConsentResult save(Map<String, Boolean> choices) {
        return save(choices, false);
    }

    private ConsentResult save(Map<String, Boolean> choices, boolean preserveLifetime) {
        ConsentPreferences draft = new ConsentPreferences(preferences.getCategories()).restoreChoices(choices);
        begin();
        Map<String, ConsentResource.StopResult> stops = new LinkedHashMap<>();
        Map<String, RuntimeException> failures = new LinkedHashMap<>();
        boolean persisted = false;
        try {
            if (!initialized) throw new IllegalStateException("Initialize consent before saving");
            ConsentRecord previousRecord = snapshot.getRecord();
            ConsentPreferences restricted = new ConsentPreferences(preferences.getCategories());
            for (ConsentCategory category : preferences.getCategories()) {
                if (!category.isRequired()) {
                    String id = category.getId();
                    Boolean requested = draft.getChoice(id);
                    if (!Boolean.TRUE.equals(requested)) pendingRevocations.put(id, requested);
                    restricted.setChoice(id, Boolean.TRUE.equals(requested)
                            && snapshot.isGranted(id) ? Boolean.TRUE
                            : Boolean.FALSE.equals(requested) ? Boolean.FALSE : null);
                }
            }
            snapshot = new ConsentSnapshot(restricted, null, snapshot.getReadiness(),
                    ConsentSnapshot.Reason.SAVED);
            publish(ConsentResult.Cause.SAVING, false, stops, failures);
            try {
                long now = clock.getAsLong();
                if (now < 0 || now > Long.MAX_VALUE - lifetimeMillis)
                    throw new IllegalArgumentException("Invalid consent clock");
                ConsentRecord requested = new ConsentRecord(policyVersion,
                        preserveLifetime && previousRecord != null && previousRecord.getExpiresAt() > now
                                ? previousRecord.getSavedAt() : now,
                        preserveLifetime && previousRecord != null && previousRecord.getExpiresAt() > now
                                ? previousRecord.getExpiresAt() : now + lifetimeMillis,
                        draft.getChoices());
                store.save(requested);
                ConsentRecord confirmed = store.load();
                ConsentSnapshot restored = ConsentSnapshot.restore(preferences.getCategories(),
                        confirmed, policyVersion, clock.getAsLong());
                storeFailure = null;
                if (!sameRecord(requested, confirmed)) {
                    snapshot = restrict(restored);
                    failures.put("store.conflict", new IllegalStateException("Consent save read-back differs"));
                } else {
                    persisted = true;
                    pendingRevocations.clear();
                    snapshot = restored;
                }
            } catch (RuntimeException error) {
                storeFailure = error;
                failures.put("store", error);
                snapshot = unknown(ConsentSnapshot.Readiness.FAILED, ConsentSnapshot.Reason.ERROR);
            }
            return publish(failures.containsKey("store") ? ConsentResult.Cause.FAILED
                    : failures.containsKey("store.conflict") ? ConsentResult.Cause.CONFLICT
                    : ConsentResult.Cause.SAVED, persisted, stops, failures);
        } finally { end(); }
    }

    /** Pass session::saveOrThrow directly to the existing ConsentBannerController onSave. */
    public void saveOrThrow(Map<String, Boolean> choices) {
        save(choices).throwIfFailed();
    }

    public ConsentResult revoke(String purpose) {
        snapshot();
        Map<String, Boolean> choices = new LinkedHashMap<>();
        for (Map.Entry<String, ConsentDecision> entry : snapshot.getDecisions().entrySet()) {
            ConsentDecision decision = entry.getValue();
            choices.put(entry.getKey(), decision == ConsentDecision.UNKNOWN ? null
                    : decision == ConsentDecision.GRANTED);
        }
        new ConsentPreferences(preferences.getCategories()).setChoice(purpose, false);
        choices.put(purpose, false);
        return save(choices, true);
    }

    /**
     * Stable IDs deduplicate registration in this session, including rerender/adoption.
     * A duplicate must declare the same purposes; its callbacks are not installed.
     * Reuse the same session through hydration; a new session is a new resource authority.
     */
    public ConsentResult register(ConsentResource resource) {
        Objects.requireNonNull(resource, "resource");
        String id = Objects.requireNonNull(resource.getId(), "resource ID");
        if (id.trim().isEmpty()) throw new IllegalArgumentException("Empty resource ID");
        List<String> purposes = new ArrayList<>(Objects.requireNonNull(resource.getRequiredPurposes(), "purposes"));
        if (purposes.isEmpty() || new LinkedHashSet<>(purposes).size() != purposes.size())
            throw new IllegalArgumentException("Resource requires distinct declared purposes");
        for (String purpose : purposes) snapshot.getDecision(purpose);
        snapshot();
        begin();
        try {
            Entry existing = resources.get(id);
            if (existing != null && !new LinkedHashSet<>(existing.purposes).equals(new LinkedHashSet<>(purposes)))
                throw new IllegalArgumentException("Resource ID has different purposes: " + id);
            if (existing == null) resources.put(id, new Entry(resource, purposes));
            return publish(ConsentResult.Cause.REGISTERED, false, new LinkedHashMap<>(), new LinkedHashMap<>());
        } finally { end(); }
    }

    /** Document disposal is not consent withdrawal: choices persist, owned resources stop. */
    public ConsentResult close() {
        if (closed) return result(ConsentResult.Cause.CLOSED, false, new LinkedHashMap<>(), new LinkedHashMap<>());
        begin();
        Map<String, RuntimeException> failures = new LinkedHashMap<>();
        try {
            closed = true;
            snapshot = unknown(ConsentSnapshot.Readiness.CLOSED, ConsentSnapshot.Reason.CLOSED);
            if (storeSubscription != null) {
                try { storeSubscription.close(); }
                catch (RuntimeException error) { failures.put("store.close", error); }
            }
            ConsentResult result = publish(ConsentResult.Cause.CLOSED, false, new LinkedHashMap<>(), failures);
            listeners.clear();
            return result;
        } finally { end(); }
    }

    private void load() {
        snapshot = restrict(ConsentSnapshot.restore(preferences.getCategories(),
                store.load(), policyVersion, clock.getAsLong()));
        storeFailure = null;
    }

    private ConsentSnapshot restrict(ConsentSnapshot restored) {
        if (pendingRevocations.isEmpty()) return restored;
        ConsentPreferences effective = new ConsentPreferences(preferences.getCategories());
        Map<String, Boolean> choices = new LinkedHashMap<>(restored.getChoices());
        choices.putAll(pendingRevocations);
        effective.restoreChoices(choices);
        return new ConsentSnapshot(effective, restored.getRecord(), restored.getReadiness(),
                ConsentSnapshot.Reason.PENDING_SAVE);
    }

    private static boolean sameRecord(ConsentRecord expected, ConsentRecord actual) {
        return actual != null && expected.getPolicyVersion().equals(actual.getPolicyVersion())
                && expected.getSavedAt() == actual.getSavedAt() && expected.getExpiresAt() == actual.getExpiresAt()
                && expected.getChoices().equals(actual.getChoices());
    }

    private ConsentSnapshot unknown(ConsentSnapshot.Readiness readiness, ConsentSnapshot.Reason reason) {
        return new ConsentSnapshot(new ConsentPreferences(preferences.getCategories()), null, readiness, reason);
    }

    private ConsentResult publish(ConsentResult.Cause cause, boolean persisted,
            Map<String, ConsentResource.StopResult> stops, Map<String, RuntimeException> failures) {
        if (snapshot.getReadiness() == ConsentSnapshot.Readiness.FAILED && storeFailure != null)
            failures.putIfAbsent("store", storeFailure);
        for (Map.Entry<String, Entry> resource : resources.entrySet()) {
            String id = resource.getKey();
            Entry entry = resource.getValue();
            boolean allowed = false;
            try {
                allowed = entry.resource.isEnabled() && entry.resource.isConfigured()
                        && snapshot.allGranted(entry.purposes);
            } catch (RuntimeException error) {
                failures.put(id + ".availability", error);
            }
            if (!allowed && entry.handle != null)
                stop(id, entry, stops, failures, cause != ConsentResult.Cause.CLOSED);
            else if (allowed && entry.blocked == null) {
                try {
                    if (entry.handle == null)
                        entry.handle = Objects.requireNonNull(entry.resource.start(snapshot), "resource handle");
                    else if (!snapshot.getDecisions().equals(entry.lastDecisions))
                        entry.handle.update(snapshot);
                    entry.lastDecisions = snapshot.getDecisions();
                } catch (RuntimeException error) {
                    failures.put(id + ".startOrUpdate", error);
                    if (entry.handle != null) stop(id, entry, stops, failures, true);
                    if (entry.blocked != ConsentResource.StopResult.RELOAD_REQUIRED)
                        entry.blocked = ConsentResource.StopResult.FAILED;
                }
            }
            if (entry.blocked != null) stops.put(id, entry.blocked);
        }
        Map<String, Boolean> effective = new LinkedHashMap<>();
        for (Map.Entry<String, ConsentDecision> entry : snapshot.getDecisions().entrySet()) {
            ConsentDecision decision = entry.getValue();
            effective.put(entry.getKey(), decision == ConsentDecision.UNKNOWN ? null
                    : decision == ConsentDecision.GRANTED);
        }
        preferences.restoreChoices(effective);
        ConsentResult result = result(cause, persisted, stops, failures);
        for (Consumer<ConsentResult> listener : new ArrayList<>(listeners)) {
            try { listener.accept(result); }
            catch (RuntimeException error) { failures.put("listener", error); }
        }
        result = result(cause, persisted, stops, failures);
        try { onResult.accept(result); }
        catch (RuntimeException error) { failures.put("resultHandler", error); }
        return result(cause, persisted, stops, failures);
    }

    private void stop(String id, Entry entry, Map<String, ConsentResource.StopResult> stops,
            Map<String, RuntimeException> failures, boolean cleanup) {
        ConsentResource.StopResult stopped;
        try {
            stopped = Objects.requireNonNull(entry.handle.stop(), "stop result");
            if (stopped == ConsentResource.StopResult.FAILED)
                failures.put(id + ".stop", new IllegalStateException("Provider reported stop failure"));
        } catch (RuntimeException error) {
            stopped = ConsentResource.StopResult.FAILED;
            failures.put(id + ".stop", error);
        }
        try { if (cleanup) entry.handle.cleanup(); }
        catch (RuntimeException error) {
            failures.put(id + ".cleanup", error);
            if (stopped == ConsentResource.StopResult.STOPPED) stopped = ConsentResource.StopResult.FAILED;
        }
        entry.handle = null;
        entry.blocked = stopped == ConsentResource.StopResult.STOPPED ? null : stopped;
        stops.put(id, stopped);
    }

    private ConsentResult result(ConsentResult.Cause cause, boolean persisted,
            Map<String, ConsentResource.StopResult> stops, Map<String, RuntimeException> failures) {
        for (Map.Entry<String, Entry> entry : resources.entrySet())
            if (entry.getValue().blocked != null) stops.put(entry.getKey(), entry.getValue().blocked);
        return new ConsentResult(cause, snapshot, persisted, stops, failures);
    }

    private void requireOpen() {
        if (closed) throw new IllegalStateException("Consent session is closed");
    }

    private void begin() {
        requireOpen();
        if (busy) throw new IllegalStateException("Reentrant consent mutation");
        busy = true;
    }

    private void end() {
        busy = false;
        if (invalidated && !closed && initialized) {
            invalidated = false;
            refresh();
        }
    }

    private static final class Entry {
        private final ConsentResource resource;
        private final List<String> purposes;
        private ConsentResource.Handle handle;
        private ConsentResource.StopResult blocked;
        private Map<String, ConsentDecision> lastDecisions = Collections.emptyMap();

        private Entry(ConsentResource resource, List<String> purposes) {
            this.resource = resource;
            this.purposes = purposes;
        }
    }
}
