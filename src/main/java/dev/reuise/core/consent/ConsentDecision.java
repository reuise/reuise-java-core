package dev.reuise.core.consent;

/** UNKNOWN is never permission to start an optional resource. */
public enum ConsentDecision {
    UNKNOWN, GRANTED, DENIED;

    public static ConsentDecision of(Boolean choice) {
        return choice == null ? UNKNOWN : choice ? GRANTED : DENIED;
    }
}
