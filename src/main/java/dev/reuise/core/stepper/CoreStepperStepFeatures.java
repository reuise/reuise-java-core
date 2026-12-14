package dev.reuise.core.stepper;
public interface CoreStepperStepFeatures {
    String getLabel();

    CoreStepperStepFeatures setLabel(String label);

    boolean isClickable();

    CoreStepperStepFeatures setClickable(Boolean clickable);

    boolean isDisabled();

    CoreStepperStepFeatures setDisabled(Boolean disabled);

    boolean isCompleted();

    CoreStepperStepFeatures setCompleted(Boolean completed);

    boolean isCurrent();

    CoreStepperStepFeatures setCurrent(Boolean current);
}
