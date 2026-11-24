package dev.reuise.core.consent;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable effective permissions. Readiness is distinct from an undecided choice. */
public final class ConsentSnapshot {
    public enum Readiness { NOT_READY, READY, FAILED, CLOSED }
    public enum Reason { INITIAL, MISSING, STORED, SAVED, EXPIRED, POLICY_CHANGED, PENDING_SAVE, ERROR, CLOSED }

    private final Readiness readiness;
    private final Reason reason;
    private final Map<String, ConsentDecision> decisions;
    private final ConsentRecord record;

    ConsentSnapshot(ConsentPreferences preferences, ConsentRecord record, Readiness readiness, Reason reason) {
        this.readiness = readiness;
        this.reason = reason;
        this.record = record;
        Map<String, ConsentDecision> values = new LinkedHashMap<>();
        for (ConsentCategory category : preferences.getCategories())
            values.put(category.getId(), ConsentDecision.of(preferences.getChoice(category.getId())));
        decisions = Collections.unmodifiableMap(values);
    }

    /** The same fail-closed permission check is available before SSR emits resource markup. */
    public static ConsentSnapshot restore(List<ConsentCategory> categories, ConsentRecord record,
            String policyVersion, long now) {
        Objects.requireNonNull(policyVersion, "policyVersion");
        ConsentPreferences preferences = new ConsentPreferences(categories);
        Reason reason = Reason.MISSING;
        if (record != null) {
            if (!policyVersion.equals(record.getPolicyVersion())) reason = Reason.POLICY_CHANGED;
            else if (record.getSavedAt() > now)
                throw new IllegalArgumentException("Consent record is dated in the future");
            else if (record.getExpiresAt() <= now) reason = Reason.EXPIRED;
            else {
                preferences.restoreChoices(record.getChoices());
                reason = Reason.STORED;
            }
        }
        return new ConsentSnapshot(preferences, record, Readiness.READY, reason);
    }

    public Readiness getReadiness() { return readiness; }
    public Reason getReason() { return reason; }
    public Map<String, ConsentDecision> getDecisions() { return decisions; }
    public ConsentRecord getRecord() { return record; }

    public Map<String, Boolean> getChoices() {
        Map<String, Boolean> values = new LinkedHashMap<>();
        for (Map.Entry<String, ConsentDecision> entry : decisions.entrySet()) {
            ConsentDecision decision = entry.getValue();
            values.put(entry.getKey(), decision == ConsentDecision.UNKNOWN ? null
                    : decision == ConsentDecision.GRANTED);
        }
        return Collections.unmodifiableMap(values);
    }

    public ConsentDecision getDecision(String purpose) {
        ConsentDecision decision = decisions.get(purpose);
        if (decision == null) throw new IllegalArgumentException("Unknown consent purpose: " + purpose);
        return decision;
    }

    public boolean isGranted(String purpose) {
        ConsentDecision decision = getDecision(purpose);
        return readiness == Readiness.READY && decision == ConsentDecision.GRANTED;
    }

    public boolean allGranted(Iterable<String> purposes) {
        boolean granted = readiness == Readiness.READY;
        for (String purpose : purposes) granted &= isGranted(purpose);
        return granted;
    }

    /** Gate construction AND emission of optional SSR scripts, preloads, embeds or other fetches. */
    public boolean ifGranted(Iterable<String> purposes, boolean enabled, boolean configured, Runnable emit) {
        Objects.requireNonNull(emit, "emit");
        if (!enabled || !configured || !allGranted(purposes)) return false;
        emit.run();
        return true;
    }
}
