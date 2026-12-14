package dev.reuise.core.stepper;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.layout.CoreContainer;
public interface CoreStepper extends CoreComponent , CoreContainer , CoreStepperPart {
    CoreStepper getComponent();
}
