package dev.reuise.core.pageheader;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.button.CoreIconButton;
import dev.reuise.core.layout.CoreContainer;
import dev.reuise.core.parentcomponent.CoreParentComponentPart;
import dev.reuise.core.text.CoreHeading;
import dev.reuise.core.text.CoreTextBlock;
public interface CorePageHeaderPart extends ComponentPart , CoreParentComponentPart , CorePageHeaderFeatures {
    void refreshBadges();

    void refreshActions();

    CoreContainer getContainer();

    CoreIconButton getNavigationButton();

    CoreContainer getHeadingContainer();

    CoreContainer getHeadingRow();

    CoreHeading getHeadingComponent();

    CoreContainer getBadgesContainer();

    CoreTextBlock getSubHeadingComponent();

    CoreContainer getActionsContainer();

    CoreParentComponentPart getParentComponentPart();
}
