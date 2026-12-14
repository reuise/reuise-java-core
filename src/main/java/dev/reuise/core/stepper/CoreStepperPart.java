package dev.reuise.core.stepper;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.layout.CoreContainerPart;
public interface CoreStepperPart extends ComponentPart , CoreContainerPart , CoreStepperFeatures {
    void refreshSteps();

    CoreContainerPart getContainerPart();
}
