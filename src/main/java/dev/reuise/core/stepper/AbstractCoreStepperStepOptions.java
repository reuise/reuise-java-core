package dev.reuise.core.stepper;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.layout.CoreContainerOptions;
import dev.reuise.core.option.ComponentOption;
import dev.reuise.core.text.CoreInlineTextOptions;
public abstract class AbstractCoreStepperStepOptions<S extends AbstractCoreStepperStepOptions<S>> implements CoreStepperStepOptions , CoreComponentOptions {
    protected dev.reuise.core.layout.CoreContainerOptions controlOptions;

    protected dev.reuise.core.layout.CoreContainerOptions markerOptions;

    protected dev.reuise.core.text.CoreInlineTextOptions textOptions;

    protected dev.reuise.core.layout.CoreContainerOptions connectorOptions;

    protected AbstractCoreStepperStepOptions() {
        controlOptions = createDefaultControlOptions();
        markerOptions = createDefaultMarkerOptions();
        textOptions = createDefaultTextOptions();
        connectorOptions = createDefaultConnectorOptions();
    }

    public <O extends CoreComponentOptions> void initialize(O options) {
    }

    public boolean onPreInitialize() {
        setDefaultClickable(false);
        setDefaultDisabled(false);
        setDefaultCompleted(false);
        setDefaultCurrent(false);
        return true;
    }

    public void onInitialize() {
    }

    @Override
    public String getLabel() {
        return ((String) (getOptionValue("label")));
    }

    @Override
    public ComponentOption<String> getLabelOption() {
        return ((ComponentOption<String>) (getOption("label")));
    }

    @Override
    public S setLabel(String label) {
        setOption("label", label);
        setLayoutChildrenLabel(label);
        return self();
    }

    protected void setLayoutChildrenLabel(String label) {
        if (textOptions == null)
            textOptions = createDefaultTextOptions();

        if (getOption("label", null) instanceof dev.reuise.core.option.DefaultComponentOption) { if (textOptions.getOption("text", null) == null || textOptions.getOption("text", null) instanceof dev.reuise.core.option.DefaultComponentOption) textOptions.setDefaultOption("text", label, null, getOption("label", null).isForce()); } else { textOptions.setText(label); };
    }

    private void setDefaultLabel(String label) {
        setDefaultOption("label", label);
        setLayoutChildrenLabel(label);
    }

    @Override
    public boolean isClickable() {
        return Boolean.TRUE.equals(getOptionValue("clickable"));
    }

    @Override
    public ComponentOption<Boolean> getClickableOption() {
        return ((ComponentOption<Boolean>) (getOption("clickable")));
    }

    @Override
    public S setClickable(Boolean clickable) {
        setOption("clickable", clickable);
        setLayoutChildrenClickable(clickable);
        return self();
    }

    protected void setLayoutChildrenClickable(Boolean clickable) {
    }

    private void setDefaultClickable(Boolean clickable) {
        setDefaultOption("clickable", clickable);
        setLayoutChildrenClickable(clickable);
    }

    @Override
    public boolean isDisabled() {
        return Boolean.TRUE.equals(getOptionValue("disabled"));
    }

    @Override
    public ComponentOption<Boolean> getDisabledOption() {
        return ((ComponentOption<Boolean>) (getOption("disabled")));
    }

    @Override
    public S setDisabled(Boolean disabled) {
        setOption("disabled", disabled);
        setLayoutChildrenDisabled(disabled);
        return self();
    }

    protected void setLayoutChildrenDisabled(Boolean disabled) {
    }

    private void setDefaultDisabled(Boolean disabled) {
        setDefaultOption("disabled", disabled);
        setLayoutChildrenDisabled(disabled);
    }

    @Override
    public boolean isCompleted() {
        return Boolean.TRUE.equals(getOptionValue("completed"));
    }

    @Override
    public ComponentOption<Boolean> getCompletedOption() {
        return ((ComponentOption<Boolean>) (getOption("completed")));
    }

    @Override
    public S setCompleted(Boolean completed) {
        setOption("completed", completed);
        setLayoutChildrenCompleted(completed);
        return self();
    }

    protected void setLayoutChildrenCompleted(Boolean completed) {
    }

    private void setDefaultCompleted(Boolean completed) {
        setDefaultOption("completed", completed);
        setLayoutChildrenCompleted(completed);
    }

    @Override
    public boolean isCurrent() {
        return Boolean.TRUE.equals(getOptionValue("current"));
    }

    @Override
    public ComponentOption<Boolean> getCurrentOption() {
        return ((ComponentOption<Boolean>) (getOption("current")));
    }

    @Override
    public S setCurrent(Boolean current) {
        setOption("current", current);
        setLayoutChildrenCurrent(current);
        return self();
    }

    protected void setLayoutChildrenCurrent(Boolean current) {
    }

    private void setDefaultCurrent(Boolean current) {
        setDefaultOption("current", current);
        setLayoutChildrenCurrent(current);
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getControlOptions() {
        return controlOptions;
    }

    @Override
    public boolean hasControlOptions() {
        return controlOptions != null;
    }

    @Override
    public S setControlOptions(dev.reuise.core.layout.CoreContainerOptions controlOptions) {
        if (!hasControlOptions())
            this.controlOptions = createDefaultControlOptions();

        // Merge with default options
        this.controlOptions.merge(controlOptions);
        return self();
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getMarkerOptions() {
        return markerOptions;
    }

    @Override
    public boolean hasMarkerOptions() {
        return markerOptions != null;
    }

    @Override
    public S setMarkerOptions(dev.reuise.core.layout.CoreContainerOptions markerOptions) {
        if (!hasMarkerOptions())
            this.markerOptions = createDefaultMarkerOptions();

        // Merge with default options
        this.markerOptions.merge(markerOptions);
        return self();
    }

    @Override
    public dev.reuise.core.text.CoreInlineTextOptions getTextOptions() {
        return textOptions;
    }

    @Override
    public boolean hasTextOptions() {
        return textOptions != null;
    }

    @Override
    public S setTextOptions(dev.reuise.core.text.CoreInlineTextOptions textOptions) {
        if (!hasTextOptions())
            this.textOptions = createDefaultTextOptions();

        // Merge with default options
        this.textOptions.merge(textOptions);
        return self();
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getConnectorOptions() {
        return connectorOptions;
    }

    @Override
    public boolean hasConnectorOptions() {
        return connectorOptions != null;
    }

    @Override
    public S setConnectorOptions(dev.reuise.core.layout.CoreContainerOptions connectorOptions) {
        if (!hasConnectorOptions())
            this.connectorOptions = createDefaultConnectorOptions();

        // Merge with default options
        this.connectorOptions.merge(connectorOptions);
        return self();
    }

    protected CoreContainerOptions createDefaultControlOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected CoreContainerOptions createDefaultMarkerOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected CoreInlineTextOptions createDefaultTextOptions() {
        CoreInlineTextOptions options = getComponentFactory().createInlineTextOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected CoreContainerOptions createDefaultConnectorOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected abstract S self();
}
