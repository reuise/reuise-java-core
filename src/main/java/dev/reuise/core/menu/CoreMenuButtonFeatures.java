package dev.reuise.core.menu;
import dev.reuise.core.Alignment;
public interface CoreMenuButtonFeatures {
    String getLabel();

    CoreMenuButtonFeatures setLabel(String label);

    boolean isExpanded();

    CoreMenuButtonFeatures setExpanded(Boolean expanded);

    boolean isActionMenu();

    CoreMenuButtonFeatures setActionMenu(Boolean actionMenu);

    boolean isShowChevron();

    CoreMenuButtonFeatures setShowChevron(Boolean showChevron);

    PopupLayer getPopupLayer();

    CoreMenuButtonFeatures setPopupLayer(PopupLayer popupLayer);

    Alignment getPopupAlignment();

    CoreMenuButtonFeatures setPopupAlignment(Alignment popupAlignment);
}
