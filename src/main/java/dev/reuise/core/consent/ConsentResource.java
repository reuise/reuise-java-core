package dev.reuise.core.consent;

import java.util.List;

/**
 * Application provider adapter. Construction must be inert; only start may load resources.
 * A handle owns all side effects, including an in-flight load. A provider without a proven
 * hard stop must return RELOAD_REQUIRED, not pretend that deleting a script stops execution.
 */
public interface ConsentResource {
    enum StopResult { STOPPED, RELOAD_REQUIRED, FAILED }

    String getId();
    List<String> getRequiredPurposes();
    /** Application-owned enablement, including its environment policy. */
    boolean isEnabled();
    /** Whether the application has validated the provider's required configuration. */
    boolean isConfigured();
    /**
     * Return a handle owning pending and completed work. If this throws, the adapter
     * must roll back its own partial startup; the session blocks retries and reports FAILED.
     */
    Handle start(ConsentSnapshot snapshot);

    interface Handle {
        /** Notify an active provider of independent permission changes, e.g. marketing denial. */
        void update(ConsentSnapshot snapshot);
        StopResult stop();
        /** Exact declared cleanup on permission or availability loss; not UI disposal. */
        void cleanup();
    }
}
