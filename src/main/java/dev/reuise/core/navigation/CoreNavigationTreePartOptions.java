package dev.reuise.core.navigation;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.State;
import dev.reuise.core.option.ComponentOption;
public interface CoreNavigationTreePartOptions {
    boolean isRowHighlight();

    ComponentOption<Boolean> getRowHighlightOption();

    CoreNavigationTreePartOptions setRowHighlight(Boolean rowHighlight);

    Integer getSelectedFontWeight();

    ComponentOption<Integer> getSelectedFontWeightOption();

    CoreNavigationTreePartOptions setSelectedFontWeight(Integer selectedFontWeight);

    boolean isAutoSelect();

    ComponentOption<Boolean> getAutoSelectOption();

    CoreNavigationTreePartOptions setAutoSelect(Boolean autoSelect);

    boolean isExpandSelected();

    ComponentOption<Boolean> getExpandSelectedOption();

    CoreNavigationTreePartOptions setExpandSelected(Boolean expandSelected);

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    CoreComponentFactory getComponentFactory();

    CoreNavigationTree getComponent();
}
