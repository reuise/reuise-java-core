package dev.reuise.core.navigation;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.option.ComponentOption;
public abstract class AbstractCoreNavigationTreeOptions<S extends AbstractCoreNavigationTreeOptions<S>> implements CoreNavigationTreeOptions , CoreComponentOptions {
    protected AbstractCoreNavigationTreeOptions() {
    }

    public <O extends CoreComponentOptions> void initialize(O options) {
    }

    public boolean onPreInitialize() {
        setDefaultRowHighlight(false);
        setDefaultSelectedFontWeight(600);
        setDefaultAutoSelect(false);
        setDefaultExpandSelected(false);
        return true;
    }

    public void onInitialize() {
    }

    @Override
    public boolean isRowHighlight() {
        return Boolean.TRUE.equals(getOptionValue("rowHighlight"));
    }

    @Override
    public ComponentOption<Boolean> getRowHighlightOption() {
        return ((ComponentOption<Boolean>) (getOption("rowHighlight")));
    }

    @Override
    public S setRowHighlight(Boolean rowHighlight) {
        setOption("rowHighlight", rowHighlight, true);
        return self();
    }

    private void setDefaultRowHighlight(Boolean rowHighlight) {
        setDefaultOption("rowHighlight", rowHighlight, true);
    }

    @Override
    public Integer getSelectedFontWeight() {
        return ((Integer) (getOptionValue("selectedFontWeight")));
    }

    @Override
    public ComponentOption<Integer> getSelectedFontWeightOption() {
        return ((ComponentOption<Integer>) (getOption("selectedFontWeight")));
    }

    @Override
    public S setSelectedFontWeight(Integer selectedFontWeight) {
        setOption("selectedFontWeight", selectedFontWeight, true);
        return self();
    }

    private void setDefaultSelectedFontWeight(Integer selectedFontWeight) {
        setDefaultOption("selectedFontWeight", selectedFontWeight, true);
    }

    @Override
    public boolean isAutoSelect() {
        return Boolean.TRUE.equals(getOptionValue("autoSelect"));
    }

    @Override
    public ComponentOption<Boolean> getAutoSelectOption() {
        return ((ComponentOption<Boolean>) (getOption("autoSelect")));
    }

    @Override
    public S setAutoSelect(Boolean autoSelect) {
        setOption("autoSelect", autoSelect, true);
        return self();
    }

    private void setDefaultAutoSelect(Boolean autoSelect) {
        setDefaultOption("autoSelect", autoSelect, true);
    }

    @Override
    public boolean isExpandSelected() {
        return Boolean.TRUE.equals(getOptionValue("expandSelected"));
    }

    @Override
    public ComponentOption<Boolean> getExpandSelectedOption() {
        return ((ComponentOption<Boolean>) (getOption("expandSelected")));
    }

    @Override
    public S setExpandSelected(Boolean expandSelected) {
        setOption("expandSelected", expandSelected, true);
        return self();
    }

    private void setDefaultExpandSelected(Boolean expandSelected) {
        setDefaultOption("expandSelected", expandSelected, true);
    }

    protected abstract S self();
}
