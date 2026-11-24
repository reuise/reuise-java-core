package dev.reuise.core.consent;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Public choice data only. Callbacks, resources and provider state are never persisted. */
public final class ConsentRecord {
    private final String policyVersion;
    private final long savedAt;
    private final long expiresAt;
    private final Map<String, Boolean> choices;

    public ConsentRecord(String policyVersion, long savedAt, long expiresAt, Map<String, Boolean> choices) {
        this.policyVersion = Objects.requireNonNull(policyVersion, "policyVersion");
        if (policyVersion.trim().isEmpty() || savedAt < 0 || expiresAt <= savedAt)
            throw new IllegalArgumentException("Invalid consent version or lifetime");
        this.savedAt = savedAt;
        this.expiresAt = expiresAt;
        this.choices = Collections.unmodifiableMap(new LinkedHashMap<>(Objects.requireNonNull(choices, "choices")));
    }

    public String getPolicyVersion() { return policyVersion; }
    public long getSavedAt() { return savedAt; }
    public long getExpiresAt() { return expiresAt; }
    public Map<String, Boolean> getChoices() { return choices; }
}
