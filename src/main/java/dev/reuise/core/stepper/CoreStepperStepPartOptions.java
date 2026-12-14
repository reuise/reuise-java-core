package dev.reuise.core.stepper;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.State;
import dev.reuise.core.layout.CoreContainer;
import dev.reuise.core.layout.CoreContainerOptions;
import dev.reuise.core.option.ComponentCreator;
import dev.reuise.core.option.ComponentOption;
import dev.reuise.core.text.CoreInlineText;
import dev.reuise.core.text.CoreInlineTextOptions;
public interface CoreStepperStepPartOptions {
    String getLabel();

    ComponentOption<String> getLabelOption();

    CoreStepperStepPartOptions setLabel(String label);

    boolean isClickable();

    ComponentOption<Boolean> getClickableOption();

    CoreStepperStepPartOptions setClickable(Boolean clickable);

    boolean isDisabled();

    ComponentOption<Boolean> getDisabledOption();

    CoreStepperStepPartOptions setDisabled(Boolean disabled);

    boolean isCompleted();

    ComponentOption<Boolean> getCompletedOption();

    CoreStepperStepPartOptions setCompleted(Boolean completed);

    boolean isCurrent();

    ComponentOption<Boolean> getCurrentOption();

    CoreStepperStepPartOptions setCurrent(Boolean current);

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    CoreContainerOptions getControlOptions();

    CoreStepperStepPartOptions setControlOptions(CoreContainerOptions controlOptions);

    boolean hasControlOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getControlCreator();

    CoreContainerOptions getMarkerOptions();

    CoreStepperStepPartOptions setMarkerOptions(CoreContainerOptions markerOptions);

    boolean hasMarkerOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getMarkerCreator();

    CoreInlineTextOptions getTextOptions();

    CoreStepperStepPartOptions setTextOptions(CoreInlineTextOptions textOptions);

    boolean hasTextOptions();

    ComponentCreator<? extends CoreInlineText, ? extends CoreInlineTextOptions> getTextCreator();

    CoreContainerOptions getConnectorOptions();

    CoreStepperStepPartOptions setConnectorOptions(CoreContainerOptions connectorOptions);

    boolean hasConnectorOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getConnectorCreator();

    CoreComponentFactory getComponentFactory();

    CoreStepperStep getComponent();
}
