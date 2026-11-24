package dev.reuise.core.pageheader;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.State;
import dev.reuise.core.badge.CoreBadge;
import dev.reuise.core.button.CoreButton;
import dev.reuise.core.button.CoreIconButton;
import dev.reuise.core.button.CoreIconButtonOptions;
import dev.reuise.core.layout.CoreContainer;
import dev.reuise.core.layout.CoreContainerOptions;
import dev.reuise.core.option.ComponentCreator;
import dev.reuise.core.option.ComponentOption;
import dev.reuise.core.text.CoreHeading;
import dev.reuise.core.text.CoreHeadingOptions;
import dev.reuise.core.text.CoreTextBlock;
import dev.reuise.core.text.CoreTextBlockOptions;
import java.util.List;
import java.util.function.Function;
public interface CorePageHeaderPartOptions {
    String getHeading();

    ComponentOption<String> getHeadingOption();

    CorePageHeaderPartOptions setHeading(String heading);

    String getSubHeading();

    ComponentOption<String> getSubHeadingOption();

    CorePageHeaderPartOptions setSubHeading(String subHeading);

    boolean isHasNavigationButton();

    ComponentOption<Boolean> getHasNavigationButtonOption();

    CorePageHeaderPartOptions setHasNavigationButton(Boolean hasNavigationButton);

    List<CoreBadge> getBadges();

    ComponentOption<List<CoreBadge>> getBadgesOption();

    CorePageHeaderPartOptions setBadges(List<CoreBadge> badges);

    <T> CorePageHeaderPartOptions setBadges(List<T> data, Function<T, CoreBadge> mapper);

    CorePageHeaderPartOptions addBadge(CoreBadge badge);

    CorePageHeaderPartOptions removeBadge(CoreBadge badge);

    CorePageHeaderPartOptions clearBadges();

    List<Object> getBadgeData();

    Function<Object, CoreBadge> getBadgeDataMapper();

    List<CoreButton> getActions();

    ComponentOption<List<CoreButton>> getActionsOption();

    CorePageHeaderPartOptions setActions(List<CoreButton> actions);

    <T> CorePageHeaderPartOptions setActions(List<T> data, Function<T, CoreButton> mapper);

    CorePageHeaderPartOptions addAction(CoreButton action);

    CorePageHeaderPartOptions removeAction(CoreButton action);

    CorePageHeaderPartOptions clearActions();

    List<Object> getActionData();

    Function<Object, CoreButton> getActionDataMapper();

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    CoreContainerOptions getContainerOptions();

    CorePageHeaderPartOptions setContainerOptions(CoreContainerOptions containerOptions);

    boolean hasContainerOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getContainerCreator();

    CoreIconButtonOptions getNavigationButtonOptions();

    CoreIconButtonOptions getOrCreateNavigationButtonOptions();

    CorePageHeaderPartOptions setNavigationButtonOptions(CoreIconButtonOptions navigationButtonOptions);

    boolean hasNavigationButtonOptions();

    ComponentCreator<? extends CoreIconButton, ? extends CoreIconButtonOptions> getNavigationButtonCreator();

    CoreContainerOptions getHeadingContainerOptions();

    CorePageHeaderPartOptions setHeadingContainerOptions(CoreContainerOptions headingContainerOptions);

    boolean hasHeadingContainerOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getHeadingContainerCreator();

    CoreContainerOptions getHeadingRowOptions();

    CorePageHeaderPartOptions setHeadingRowOptions(CoreContainerOptions headingRowOptions);

    boolean hasHeadingRowOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getHeadingRowCreator();

    CoreHeadingOptions getHeadingComponentOptions();

    CoreHeadingOptions getOrCreateHeadingComponentOptions();

    CorePageHeaderPartOptions setHeadingComponentOptions(CoreHeadingOptions headingComponentOptions);

    boolean hasHeadingComponentOptions();

    ComponentCreator<? extends CoreHeading, ? extends CoreHeadingOptions> getHeadingComponentCreator();

    CoreContainerOptions getBadgesContainerOptions();

    CorePageHeaderPartOptions setBadgesContainerOptions(CoreContainerOptions badgesContainerOptions);

    boolean hasBadgesContainerOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getBadgesContainerCreator();

    CoreTextBlockOptions getSubHeadingComponentOptions();

    CoreTextBlockOptions getOrCreateSubHeadingComponentOptions();

    CorePageHeaderPartOptions setSubHeadingComponentOptions(CoreTextBlockOptions subHeadingComponentOptions);

    boolean hasSubHeadingComponentOptions();

    ComponentCreator<? extends CoreTextBlock, ? extends CoreTextBlockOptions> getSubHeadingComponentCreator();

    CoreContainerOptions getActionsContainerOptions();

    CorePageHeaderPartOptions setActionsContainerOptions(CoreContainerOptions actionsContainerOptions);

    boolean hasActionsContainerOptions();

    ComponentCreator<? extends CoreContainer, ? extends CoreContainerOptions> getActionsContainerCreator();

    CoreComponentFactory getComponentFactory();

    CorePageHeader getComponent();
}
