package dev.reuise.core.option;

import java.util.Set;
import dev.reuise.core.State;

/** Records which component options have an explicitly present state value. */
public interface OptionStateTracker {
    void recordOptionState(String option, State state, Object value);
    boolean hasRecordedOptionState(String option, State state);
    Object getRecordedOptionStateValue(String option, State state);
    Set<State> getRecordedOptionStates();
}
