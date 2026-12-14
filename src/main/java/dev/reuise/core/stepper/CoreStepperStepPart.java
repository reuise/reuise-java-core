package dev.reuise.core.stepper;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.layout.CoreContainer;
import dev.reuise.core.layout.CoreContainerPart;
import dev.reuise.core.text.CoreInlineText;
public interface CoreStepperStepPart extends ComponentPart , CoreContainerPart , CoreStepperStepFeatures {
    CoreContainer getControl();

    CoreContainer getMarker();

    CoreInlineText getText();

    CoreContainer getConnector();

    CoreContainerPart getContainerPart();
}
