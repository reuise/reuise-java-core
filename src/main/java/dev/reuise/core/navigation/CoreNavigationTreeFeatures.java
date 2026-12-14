package dev.reuise.core.navigation;
public interface CoreNavigationTreeFeatures {
    boolean isRowHighlight();

    CoreNavigationTreeFeatures setRowHighlight(Boolean rowHighlight);

    Integer getSelectedFontWeight();

    CoreNavigationTreeFeatures setSelectedFontWeight(Integer selectedFontWeight);

    boolean isAutoSelect();

    CoreNavigationTreeFeatures setAutoSelect(Boolean autoSelect);

    boolean isExpandSelected();

    CoreNavigationTreeFeatures setExpandSelected(Boolean expandSelected);
}
