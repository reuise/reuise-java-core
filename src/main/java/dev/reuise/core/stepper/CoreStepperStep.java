package dev.reuise.core.stepper;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.layout.CoreContainer;
public interface CoreStepperStep extends CoreComponent , CoreStepperStepPart , CoreContainer {
    CoreStepperStep getComponent();
}
