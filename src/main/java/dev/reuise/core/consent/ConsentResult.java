package dev.reuise.core.consent;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Every operation reports persistence, effective permissions, stop outcomes and failures separately. */
public final class ConsentResult {
    public enum Cause { INITIAL, INITIALIZED, EXTERNAL, SAVING, SAVED, EXPIRED, CONFLICT, FAILED, REGISTERED, CLOSED }

    private final Cause cause;
    private final ConsentSnapshot snapshot;
    private final boolean persisted;
    private final Map<String, ConsentResource.StopResult> stops;
    private final Map<String, RuntimeException> failures;

    ConsentResult(Cause cause, ConsentSnapshot snapshot, boolean persisted,
            Map<String, ConsentResource.StopResult> stops, Map<String, RuntimeException> failures) {
        this.cause = cause;
        this.snapshot = snapshot;
        this.persisted = persisted;
        this.stops = Collections.unmodifiableMap(new LinkedHashMap<>(stops));
        this.failures = Collections.unmodifiableMap(new LinkedHashMap<>(failures));
    }

    public Cause getCause() { return cause; }
    public ConsentSnapshot getSnapshot() { return snapshot; }
    public boolean isPersisted() { return persisted; }
    public Map<String, ConsentResource.StopResult> getStops() { return stops; }
    public Map<String, RuntimeException> getFailures() { return failures; }
    public boolean isReloadRequired() { return stops.containsValue(ConsentResource.StopResult.RELOAD_REQUIRED); }

    public void throwIfFailed() {
        if (!failures.isEmpty())
            throw new IllegalStateException("Consent operation failed: " + failures.keySet(),
                    failures.values().iterator().next());
        if (stops.containsValue(ConsentResource.StopResult.FAILED))
            throw new IllegalStateException("A consent resource remains failed: " + stops);
    }
}
