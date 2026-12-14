package dev.reuise.core.navigation;
public interface CoreNavigationTreeLinkFeatures {
    String getLabel();

    CoreNavigationTreeLinkFeatures setLabel(String label);

    boolean isSelected();

    CoreNavigationTreeLinkFeatures setSelected(Boolean selected);
}
