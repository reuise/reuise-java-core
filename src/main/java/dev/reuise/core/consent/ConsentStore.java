package dev.reuise.core.consent;

/**
 * Synchronous saved-choice adapter, suitable for localStorage or an already-loaded
 * application cache. Missing data returns null; invalid/inaccessible data must throw.
 * Network-backed applications must finish loading their cache before initialize().
 * Callbacks invalidate the store: consumers re-read current data, never replay stale events.
 * Implementations must not claim cross-client atomic compare-and-set unless they provide it.
 */
public interface ConsentStore {
    ConsentRecord load();
    void save(ConsentRecord record);
    Subscription subscribe(Runnable invalidated);

    interface Subscription {
        void close();
    }
}
