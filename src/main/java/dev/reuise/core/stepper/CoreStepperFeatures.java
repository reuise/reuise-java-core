package dev.reuise.core.stepper;
import java.util.List;
import java.util.function.Function;
public interface CoreStepperFeatures {
    String getOrientation();

    CoreStepperFeatures setOrientation(String orientation);

    List<CoreStepperStep> getSteps();

    CoreStepperFeatures setSteps(List<CoreStepperStep> steps);

    <T> CoreStepperFeatures setSteps(List<T> data, Function<T, CoreStepperStep> mapper);

    CoreStepperFeatures addStep(CoreStepperStep step);

    CoreStepperFeatures removeStep(CoreStepperStep step);

    CoreStepperFeatures clearSteps();

    List<Object> getStepData();

    Function<Object, CoreStepperStep> getStepDataMapper();
}
