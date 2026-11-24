package dev.reuise.core.pageheader;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.badge.CoreBadge;
import dev.reuise.core.button.CoreButton;
import dev.reuise.core.button.CoreIconButtonOptions;
import dev.reuise.core.layout.CoreContainerOptions;
import dev.reuise.core.option.ComponentOption;
import dev.reuise.core.text.CoreHeadingOptions;
import dev.reuise.core.text.CoreTextBlockOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
public abstract class AbstractCorePageHeaderOptions<S extends AbstractCorePageHeaderOptions<S>> implements CorePageHeaderOptions , CoreComponentOptions {
    private List<Object> badgeData;

    private Function<Object, CoreBadge> badgeDataMapper;

    private List<Object> actionData;

    private Function<Object, CoreButton> actionDataMapper;

    protected dev.reuise.core.layout.CoreContainerOptions containerOptions;

    protected dev.reuise.core.button.CoreIconButtonOptions navigationButtonOptions;

    protected dev.reuise.core.layout.CoreContainerOptions headingContainerOptions;

    protected dev.reuise.core.layout.CoreContainerOptions headingRowOptions;

    protected dev.reuise.core.text.CoreHeadingOptions headingComponentOptions;

    protected dev.reuise.core.layout.CoreContainerOptions badgesContainerOptions;

    protected dev.reuise.core.text.CoreTextBlockOptions subHeadingComponentOptions;

    protected dev.reuise.core.layout.CoreContainerOptions actionsContainerOptions;

    protected AbstractCorePageHeaderOptions() {
        containerOptions = createDefaultContainerOptions();
        headingContainerOptions = createDefaultHeadingContainerOptions();
        headingRowOptions = createDefaultHeadingRowOptions();
        badgesContainerOptions = createDefaultBadgesContainerOptions();
        actionsContainerOptions = createDefaultActionsContainerOptions();
    }

    public <O extends CoreComponentOptions> void initialize(O options) {
    }

    public boolean onPreInitialize() {
        setDefaultHasNavigationButton(false);
        setBadges(new ArrayList<>());
        setActions(new ArrayList<>());
        return true;
    }

    public void onInitialize() {
    }

    @Override
    public String getHeading() {
        return ((String) (getOptionValue("heading")));
    }

    @Override
    public ComponentOption<String> getHeadingOption() {
        return ((ComponentOption<String>) (getOption("heading")));
    }

    @Override
    public S setHeading(String heading) {
        setOption("heading", heading);
        setLayoutChildrenHeading(heading);
        return self();
    }

    protected void setLayoutChildrenHeading(String heading) {
        if (headingComponentOptions == null)
            headingComponentOptions = createDefaultHeadingComponentOptions();

        if (getOption("heading", null) instanceof dev.reuise.core.option.DefaultComponentOption) { if (headingComponentOptions.getOption("text", null) == null || headingComponentOptions.getOption("text", null) instanceof dev.reuise.core.option.DefaultComponentOption) headingComponentOptions.setDefaultOption("text", heading, null, getOption("heading", null).isForce()); } else { headingComponentOptions.setText(heading); };
    }

    private void setDefaultHeading(String heading) {
        setDefaultOption("heading", heading);
        setLayoutChildrenHeading(heading);
    }

    @Override
    public String getSubHeading() {
        return ((String) (getOptionValue("subHeading")));
    }

    @Override
    public ComponentOption<String> getSubHeadingOption() {
        return ((ComponentOption<String>) (getOption("subHeading")));
    }

    @Override
    public S setSubHeading(String subHeading) {
        setOption("subHeading", subHeading);
        setLayoutChildrenSubHeading(subHeading);
        return self();
    }

    protected void setLayoutChildrenSubHeading(String subHeading) {
        if (subHeadingComponentOptions == null)
            subHeadingComponentOptions = createDefaultSubHeadingComponentOptions();

        if (getOption("subHeading", null) instanceof dev.reuise.core.option.DefaultComponentOption) { if (subHeadingComponentOptions.getOption("text", null) == null || subHeadingComponentOptions.getOption("text", null) instanceof dev.reuise.core.option.DefaultComponentOption) subHeadingComponentOptions.setDefaultOption("text", subHeading, null, getOption("subHeading", null).isForce()); } else { subHeadingComponentOptions.setText(subHeading); };
    }

    private void setDefaultSubHeading(String subHeading) {
        setDefaultOption("subHeading", subHeading);
        setLayoutChildrenSubHeading(subHeading);
    }

    @Override
    public boolean isHasNavigationButton() {
        return Boolean.TRUE.equals(getOptionValue("hasNavigationButton"));
    }

    @Override
    public ComponentOption<Boolean> getHasNavigationButtonOption() {
        return ((ComponentOption<Boolean>) (getOption("hasNavigationButton")));
    }

    @Override
    public S setHasNavigationButton(Boolean hasNavigationButton) {
        setOption("hasNavigationButton", hasNavigationButton);
        setLayoutChildrenHasNavigationButton(hasNavigationButton);
        return self();
    }

    protected void setLayoutChildrenHasNavigationButton(Boolean hasNavigationButton) {
        if (navigationButtonOptions == null)
            navigationButtonOptions = createDefaultNavigationButtonOptions();

        if (getOption("hasNavigationButton", null) instanceof dev.reuise.core.option.DefaultComponentOption) { if (navigationButtonOptions.getOption("visible", null) == null || navigationButtonOptions.getOption("visible", null) instanceof dev.reuise.core.option.DefaultComponentOption) navigationButtonOptions.setDefaultOption("visible", hasNavigationButton, null, getOption("hasNavigationButton", null).isForce()); } else { navigationButtonOptions.setVisible(hasNavigationButton); };
    }

    private void setDefaultHasNavigationButton(Boolean hasNavigationButton) {
        setDefaultOption("hasNavigationButton", hasNavigationButton);
        setLayoutChildrenHasNavigationButton(hasNavigationButton);
    }

    @Override
    public List<CoreBadge> getBadges() {
        return ((List<CoreBadge>) (getOptionValue("badges")));
    }

    @Override
    public ComponentOption<List<CoreBadge>> getBadgesOption() {
        return ((ComponentOption<List<CoreBadge>>) (getOption("badges")));
    }

    @Override
    public S setBadges(List<CoreBadge> badges) {
        setOption("badges", badges, true);
        return self();
    }

    @Override
    public S addBadge(CoreBadge badge) {
        List<CoreBadge> list = getBadges();
        if (list == null) // CREATEIFNOTEXISTS!!
        {
            list = new ArrayList();
            setBadges(list);
        }
        list.add(badge);
        return self();
    }

    @Override
    public S removeBadge(CoreBadge badge) {
        List<CoreBadge> list = getBadges();
        if (list == null)
            return self();

        list.remove(badge);
        return self();
    }

    @Override
    public S clearBadges() {
        List<CoreBadge> list = getBadges();
        if (list == null)
            return self();

        list.clear();
        return self();
    }

    public List<Object> getBadgeData() {
        return badgeData;
    }

    public Function<Object, CoreBadge> getBadgeDataMapper() {
        return badgeDataMapper;
    }

    @Override
    public <T> S setBadges(List<T> data, Function<T, CoreBadge> mapper) {
        this.badgeData = ((List<Object>) (data));
        this.badgeDataMapper = ((Function<Object, CoreBadge>) (mapper));
        return self();
    }

    private void setDefaultBadges(List<CoreBadge> badges) {
        setDefaultOption("badges", badges, true);
    }

    @Override
    public List<CoreButton> getActions() {
        return ((List<CoreButton>) (getOptionValue("actions")));
    }

    @Override
    public ComponentOption<List<CoreButton>> getActionsOption() {
        return ((ComponentOption<List<CoreButton>>) (getOption("actions")));
    }

    @Override
    public S setActions(List<CoreButton> actions) {
        setOption("actions", actions, true);
        return self();
    }

    @Override
    public S addAction(CoreButton action) {
        List<CoreButton> list = getActions();
        if (list == null) // CREATEIFNOTEXISTS!!
        {
            list = new ArrayList();
            setActions(list);
        }
        list.add(action);
        return self();
    }

    @Override
    public S removeAction(CoreButton action) {
        List<CoreButton> list = getActions();
        if (list == null)
            return self();

        list.remove(action);
        return self();
    }

    @Override
    public S clearActions() {
        List<CoreButton> list = getActions();
        if (list == null)
            return self();

        list.clear();
        return self();
    }

    public List<Object> getActionData() {
        return actionData;
    }

    public Function<Object, CoreButton> getActionDataMapper() {
        return actionDataMapper;
    }

    @Override
    public <T> S setActions(List<T> data, Function<T, CoreButton> mapper) {
        this.actionData = ((List<Object>) (data));
        this.actionDataMapper = ((Function<Object, CoreButton>) (mapper));
        return self();
    }

    private void setDefaultActions(List<CoreButton> actions) {
        setDefaultOption("actions", actions, true);
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getContainerOptions() {
        return containerOptions;
    }

    @Override
    public boolean hasContainerOptions() {
        return containerOptions != null;
    }

    @Override
    public S setContainerOptions(dev.reuise.core.layout.CoreContainerOptions containerOptions) {
        if (!hasContainerOptions())
            this.containerOptions = createDefaultContainerOptions();

        // Merge with default options
        this.containerOptions.merge(containerOptions);
        return self();
    }

    @Override
    public dev.reuise.core.button.CoreIconButtonOptions getNavigationButtonOptions() {
        return navigationButtonOptions;
    }

    @Override
    public boolean hasNavigationButtonOptions() {
        return navigationButtonOptions != null;
    }

    @Override
    public dev.reuise.core.button.CoreIconButtonOptions getOrCreateNavigationButtonOptions() {
        if (!hasNavigationButtonOptions())
            navigationButtonOptions = createDefaultNavigationButtonOptions();

        return navigationButtonOptions;
    }

    @Override
    public S setNavigationButtonOptions(dev.reuise.core.button.CoreIconButtonOptions navigationButtonOptions) {
        if (!hasNavigationButtonOptions())
            this.navigationButtonOptions = createDefaultNavigationButtonOptions();

        // Merge with default options
        this.navigationButtonOptions.merge(navigationButtonOptions);
        return self();
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getHeadingContainerOptions() {
        return headingContainerOptions;
    }

    @Override
    public boolean hasHeadingContainerOptions() {
        return headingContainerOptions != null;
    }

    @Override
    public S setHeadingContainerOptions(dev.reuise.core.layout.CoreContainerOptions headingContainerOptions) {
        if (!hasHeadingContainerOptions())
            this.headingContainerOptions = createDefaultHeadingContainerOptions();

        // Merge with default options
        this.headingContainerOptions.merge(headingContainerOptions);
        return self();
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getHeadingRowOptions() {
        return headingRowOptions;
    }

    @Override
    public boolean hasHeadingRowOptions() {
        return headingRowOptions != null;
    }

    @Override
    public S setHeadingRowOptions(dev.reuise.core.layout.CoreContainerOptions headingRowOptions) {
        if (!hasHeadingRowOptions())
            this.headingRowOptions = createDefaultHeadingRowOptions();

        // Merge with default options
        this.headingRowOptions.merge(headingRowOptions);
        return self();
    }

    @Override
    public dev.reuise.core.text.CoreHeadingOptions getHeadingComponentOptions() {
        return headingComponentOptions;
    }

    @Override
    public boolean hasHeadingComponentOptions() {
        return headingComponentOptions != null;
    }

    @Override
    public dev.reuise.core.text.CoreHeadingOptions getOrCreateHeadingComponentOptions() {
        if (!hasHeadingComponentOptions())
            headingComponentOptions = createDefaultHeadingComponentOptions();

        return headingComponentOptions;
    }

    @Override
    public S setHeadingComponentOptions(dev.reuise.core.text.CoreHeadingOptions headingComponentOptions) {
        if (!hasHeadingComponentOptions())
            this.headingComponentOptions = createDefaultHeadingComponentOptions();

        // Merge with default options
        this.headingComponentOptions.merge(headingComponentOptions);
        return self();
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getBadgesContainerOptions() {
        return badgesContainerOptions;
    }

    @Override
    public boolean hasBadgesContainerOptions() {
        return badgesContainerOptions != null;
    }

    @Override
    public S setBadgesContainerOptions(dev.reuise.core.layout.CoreContainerOptions badgesContainerOptions) {
        if (!hasBadgesContainerOptions())
            this.badgesContainerOptions = createDefaultBadgesContainerOptions();

        // Merge with default options
        this.badgesContainerOptions.merge(badgesContainerOptions);
        return self();
    }

    @Override
    public dev.reuise.core.text.CoreTextBlockOptions getSubHeadingComponentOptions() {
        return subHeadingComponentOptions;
    }

    @Override
    public boolean hasSubHeadingComponentOptions() {
        return subHeadingComponentOptions != null;
    }

    @Override
    public dev.reuise.core.text.CoreTextBlockOptions getOrCreateSubHeadingComponentOptions() {
        if (!hasSubHeadingComponentOptions())
            subHeadingComponentOptions = createDefaultSubHeadingComponentOptions();

        return subHeadingComponentOptions;
    }

    @Override
    public S setSubHeadingComponentOptions(dev.reuise.core.text.CoreTextBlockOptions subHeadingComponentOptions) {
        if (!hasSubHeadingComponentOptions())
            this.subHeadingComponentOptions = createDefaultSubHeadingComponentOptions();

        // Merge with default options
        this.subHeadingComponentOptions.merge(subHeadingComponentOptions);
        return self();
    }

    @Override
    public dev.reuise.core.layout.CoreContainerOptions getActionsContainerOptions() {
        return actionsContainerOptions;
    }

    @Override
    public boolean hasActionsContainerOptions() {
        return actionsContainerOptions != null;
    }

    @Override
    public S setActionsContainerOptions(dev.reuise.core.layout.CoreContainerOptions actionsContainerOptions) {
        if (!hasActionsContainerOptions())
            this.actionsContainerOptions = createDefaultActionsContainerOptions();

        // Merge with default options
        this.actionsContainerOptions.merge(actionsContainerOptions);
        return self();
    }

    protected CoreContainerOptions createDefaultContainerOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected CoreIconButtonOptions createDefaultNavigationButtonOptions() {
        CoreIconButtonOptions options = getComponentFactory().createIconButtonOptions();
        options.setRequiredLayoutComponent(false);
        return options;
    }

    protected CoreContainerOptions createDefaultHeadingContainerOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected CoreContainerOptions createDefaultHeadingRowOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected CoreHeadingOptions createDefaultHeadingComponentOptions() {
        CoreHeadingOptions options = getComponentFactory().createHeadingOptions();
        options.setRequiredLayoutComponent(false);
        return options;
    }

    protected CoreContainerOptions createDefaultBadgesContainerOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected CoreTextBlockOptions createDefaultSubHeadingComponentOptions() {
        CoreTextBlockOptions options = getComponentFactory().createTextBlockOptions();
        options.setRequiredLayoutComponent(false);
        return options;
    }

    protected CoreContainerOptions createDefaultActionsContainerOptions() {
        CoreContainerOptions options = getComponentFactory().createContainerOptions();
        options.setRequiredLayoutComponent(true);
        return options;
    }

    protected abstract S self();
}
