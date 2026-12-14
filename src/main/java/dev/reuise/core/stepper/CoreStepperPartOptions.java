package dev.reuise.core.stepper;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.State;
import dev.reuise.core.option.ComponentOption;
import java.util.List;
import java.util.function.Function;
public interface CoreStepperPartOptions {
    String getOrientation();

    ComponentOption<String> getOrientationOption();

    CoreStepperPartOptions setOrientation(String orientation);

    List<CoreStepperStep> getSteps();

    ComponentOption<List<CoreStepperStep>> getStepsOption();

    CoreStepperPartOptions setSteps(List<CoreStepperStep> steps);

    <T> CoreStepperPartOptions setSteps(List<T> data, Function<T, CoreStepperStep> mapper);

    CoreStepperPartOptions addStep(CoreStepperStep step);

    CoreStepperPartOptions removeStep(CoreStepperStep step);

    CoreStepperPartOptions clearSteps();

    List<Object> getStepData();

    Function<Object, CoreStepperStep> getStepDataMapper();

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    CoreComponentFactory getComponentFactory();

    CoreStepper getComponent();
}
