package dev.reuise.core.pageheader;
import dev.reuise.core.badge.CoreBadge;
import dev.reuise.core.button.CoreButton;
import java.util.List;
import java.util.function.Function;
public interface CorePageHeaderFeatures {
    String getHeading();

    CorePageHeaderFeatures setHeading(String heading);

    String getSubHeading();

    CorePageHeaderFeatures setSubHeading(String subHeading);

    boolean isHasNavigationButton();

    CorePageHeaderFeatures setHasNavigationButton(Boolean hasNavigationButton);

    List<CoreBadge> getBadges();

    CorePageHeaderFeatures setBadges(List<CoreBadge> badges);

    <T> CorePageHeaderFeatures setBadges(List<T> data, Function<T, CoreBadge> mapper);

    CorePageHeaderFeatures addBadge(CoreBadge badge);

    CorePageHeaderFeatures removeBadge(CoreBadge badge);

    CorePageHeaderFeatures clearBadges();

    List<Object> getBadgeData();

    Function<Object, CoreBadge> getBadgeDataMapper();

    List<CoreButton> getActions();

    CorePageHeaderFeatures setActions(List<CoreButton> actions);

    <T> CorePageHeaderFeatures setActions(List<T> data, Function<T, CoreButton> mapper);

    CorePageHeaderFeatures addAction(CoreButton action);

    CorePageHeaderFeatures removeAction(CoreButton action);

    CorePageHeaderFeatures clearActions();

    List<Object> getActionData();

    Function<Object, CoreButton> getActionDataMapper();
}
