package dev.reuise.core.emoji;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.Html;
import dev.reuise.core.LocaleContext;
import dev.reuise.core.RootComponent;
import dev.reuise.core.ScreenSizeValues;
import dev.reuise.core.State;
import dev.reuise.core.basecomponent.CoreBaseComponentPart;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.parentcomponent.CoreParentComponent;
import dev.reuise.core.parentcomponent.CoreParentComponentPart;
import dev.reuise.core.skeleton.CoreSkeletonOptions;
import dev.reuise.core.text.CoreInlineTextPart;
import dev.reuise.core.text.CoreTextPart;
import dev.reuise.core.theme.Theme;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;
// Option: Loading - CORE
// Option: SkeletonOptions - CORE
// Option: Text - CORE
// Option: HtmlContent - CORE
// Option: FontSize - CORE
// Option: LineHeight - CORE
// Option: FontWeight - CORE
// Option: FontStyle - CORE
// Option: HighlightText - CORE
// Option: Children - CORE
// Option: Mounted - CORE
// Option: Margin - CORE
// Option: MarginTop - CORE
// Option: MarginRight - CORE
// Option: MarginBottom - CORE
// Option: MarginLeft - CORE
// Option: Width - CORE
// Option: MinWidth - CORE
// Option: MaxWidth - CORE
// Option: Height - CORE
// Option: MinHeight - CORE
// Option: MaxHeight - CORE
// Option: RequiredLayoutComponent - CORE
// Option: Parent - CORE
// Option: LocaleContext - CORE
// Option: LinkUrlResolver - CORE
// Option: Wrapper - CORE
// Option: Theme - CORE
// Option: Visible - CORE
// Option: Enabled - CORE
// Option: Focused - CORE
// Option: Debug - CORE
// Option: DebugId - CORE
// base comp: inlineText
// base comp: text
// add composition for text: containsText
// base comp: parentComponent
// base comp: baseComponent
// add composition for baseComponent: hasWrapper
// add composition for baseComponent: isInitialized
// add composition for baseComponent: log
// add composition for baseComponent: removeFromParent
public abstract class DefaultCoreEmojiPart<S extends DefaultCoreEmojiPart<S, O>, O extends CoreEmojiPartOptions> implements ComponentPart , CoreEmoji {
    private CoreInlineTextPart inlineTextPart;

    private CoreTextPart textPart;

    private CoreParentComponentPart parentComponentPart;

    private CoreBaseComponentPart baseComponentPart;

    protected String emoji;

    protected String accessibleLabel;

    protected Boolean decorative;

    protected DefaultCoreEmojiPart(O options) {
    }

    protected void setupReferences() {
        // Parts
        inlineTextPart = getInlineTextPart();
        textPart = getTextPart();
        parentComponentPart = getParentComponentPart();
        baseComponentPart = getBaseComponentPart();
        // Layout children (indirect)
    }

    @Override
    public RootComponent getRootComponent() {
        return inlineTextPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        this.inlineTextPart.setRootComponent(rootComponent);
    }

    @Override
    public S add(CoreComponent child) {
        inlineTextPart.add(child);
        child.setRootComponent(getRootComponent());
        child.setParent(self());
        return self();
    }

    @Override
    public S addAll(List<? extends CoreComponent> children) {
        inlineTextPart.addAll(children);
        return self();
    }

    @Override
    public void insertBefore(CoreComponent child, CoreComponent beforeChild) {
        inlineTextPart.insertBefore(child, beforeChild);
    }

    @Override
    public S addText(String text) {
        inlineTextPart.addText(text);
        return self();
    }

    @Override
    public S addLineBreak() {
        inlineTextPart.addLineBreak();
        return self();
    }

    @Override
    public void remove(CoreComponent child) {
        inlineTextPart.remove(child);
    }

    @Override
    public void removeAll() {
        inlineTextPart.removeAll();
    }

    @Override
    public boolean isLoading() {
        return textPart.isLoading();
    }

    @Override
    public S setLoading(Boolean loading) {
        this.textPart.setLoading(loading);
        return self();
    }

    @Override
    public CoreSkeletonOptions getSkeletonOptions() {
        return textPart.getSkeletonOptions();
    }

    @Override
    public S setSkeletonOptions(CoreSkeletonOptions skeletonOptions) {
        this.textPart.setSkeletonOptions(skeletonOptions);
        return self();
    }

    @Override
    public String getText() {
        return textPart.getText();
    }

    @Override
    public S setText(String text) {
        this.textPart.setText(text);
        return self();
    }

    @Override
    public Html getHtmlContent() {
        return textPart.getHtmlContent();
    }

    @Override
    public S setHtmlContent(Html htmlContent) {
        this.textPart.setHtmlContent(htmlContent);
        return self();
    }

    @Override
    public Object getFontSize() {
        return textPart.getFontSize();
    }

    @Override
    public S setFontSize(Object fontSize) {
        this.textPart.setFontSize(fontSize);
        return self();
    }

    @Override
    public S setFontSize(Object fontSize, State state) {
        this.textPart.setFontSize(fontSize, state);
        return self();
    }

    @Override
    public S setFontSizeAllStates(Object fontSize) {
        setFontSize(ScreenSizeValues.of(fontSize, fontSize));
        setFontSize(fontSize);
        return self();
    }

    @Override
    public S setFontSize(ScreenSizeValues<Object> fontSize) {
        this.textPart.setFontSize(fontSize);
        return self();
    }

    @Override
    public Object getFontSize(State state) {
        return textPart.getFontSize(state);
    }

    @Override
    public Object getLineHeight() {
        return textPart.getLineHeight();
    }

    @Override
    public S setLineHeight(Object lineHeight) {
        this.textPart.setLineHeight(lineHeight);
        return self();
    }

    @Override
    public S setLineHeight(Object lineHeight, State state) {
        this.textPart.setLineHeight(lineHeight, state);
        return self();
    }

    @Override
    public S setLineHeightAllStates(Object lineHeight) {
        setLineHeight(ScreenSizeValues.of(lineHeight, lineHeight));
        setLineHeight(lineHeight);
        return self();
    }

    @Override
    public S setLineHeight(ScreenSizeValues<Object> lineHeight) {
        this.textPart.setLineHeight(lineHeight);
        return self();
    }

    @Override
    public Object getLineHeight(State state) {
        return textPart.getLineHeight(state);
    }

    @Override
    public Object getFontWeight() {
        return textPart.getFontWeight();
    }

    @Override
    public S setFontWeight(Object fontWeight) {
        this.textPart.setFontWeight(fontWeight);
        return self();
    }

    @Override
    public S setFontWeight(Object fontWeight, State state) {
        this.textPart.setFontWeight(fontWeight, state);
        return self();
    }

    @Override
    public S setFontWeightAllStates(Object fontWeight) {
        setFontWeight(ScreenSizeValues.of(fontWeight, fontWeight));
        setFontWeight(fontWeight);
        return self();
    }

    @Override
    public S setFontWeight(ScreenSizeValues<Object> fontWeight) {
        this.textPart.setFontWeight(fontWeight);
        return self();
    }

    @Override
    public Object getFontWeight(State state) {
        return textPart.getFontWeight(state);
    }

    @Override
    public Object getFontStyle() {
        return textPart.getFontStyle();
    }

    @Override
    public S setFontStyle(Object fontStyle) {
        this.textPart.setFontStyle(fontStyle);
        return self();
    }

    @Override
    public S setFontStyle(Object fontStyle, State state) {
        this.textPart.setFontStyle(fontStyle, state);
        return self();
    }

    @Override
    public S setFontStyleAllStates(Object fontStyle) {
        setFontStyle(ScreenSizeValues.of(fontStyle, fontStyle));
        setFontStyle(fontStyle);
        return self();
    }

    @Override
    public S setFontStyle(ScreenSizeValues<Object> fontStyle) {
        this.textPart.setFontStyle(fontStyle);
        return self();
    }

    @Override
    public Object getFontStyle(State state) {
        return textPart.getFontStyle(state);
    }

    @Override
    public String getHighlightText() {
        return textPart.getHighlightText();
    }

    @Override
    public S setHighlightText(String highlightText) {
        this.textPart.setHighlightText(highlightText);
        return self();
    }

    @Override
    public S setText(Html html) {
        this.textPart.setText(html);
        return self();
    }

    public boolean containsText(String text) {
        return inlineTextPart.containsText(text);
    }

    @Override
    public List<CoreComponent> getChildren() {
        return parentComponentPart.getChildren();
    }

    @Override
    public S setChildren(List<CoreComponent> children) {
        this.parentComponentPart.setChildren(children);
        return self();
    }

    @Override
    public S setChild(CoreComponent child) {
        parentComponentPart.setChild(child);
        return self();
    }

    @Override
    public S removeChild(CoreComponent child) {
        parentComponentPart.removeChild(child);
        return self();
    }

    @Override
    public S clearChildren() {
        parentComponentPart.clearChildren();
        return self();
    }

    @Override
    public boolean isMounted() {
        return baseComponentPart.isMounted();
    }

    @Override
    public S setMounted(Boolean mounted) {
        this.baseComponentPart.setMounted(mounted);
        return self();
    }

    @Override
    public Object getMargin() {
        return baseComponentPart.getMargin();
    }

    @Override
    public S setMargin(Object margin) {
        this.baseComponentPart.setMargin(margin);
        return self();
    }

    @Override
    public S setMargin(Object margin, State state) {
        this.baseComponentPart.setMargin(margin, state);
        return self();
    }

    @Override
    public S setMarginAllStates(Object margin) {
        setMargin(ScreenSizeValues.of(margin, margin));
        setMargin(margin);
        return self();
    }

    @Override
    public S setMargin(ScreenSizeValues<Object> margin) {
        this.baseComponentPart.setMargin(margin);
        return self();
    }

    @Override
    public Object getMargin(State state) {
        return baseComponentPart.getMargin(state);
    }

    @Override
    public Object getMarginTop() {
        return baseComponentPart.getMarginTop();
    }

    @Override
    public S setMarginTop(Object marginTop) {
        this.baseComponentPart.setMarginTop(marginTop);
        return self();
    }

    @Override
    public S setMarginTop(Object marginTop, State state) {
        this.baseComponentPart.setMarginTop(marginTop, state);
        return self();
    }

    @Override
    public S setMarginTopAllStates(Object marginTop) {
        setMarginTop(ScreenSizeValues.of(marginTop, marginTop));
        setMarginTop(marginTop);
        return self();
    }

    @Override
    public S setMarginTop(ScreenSizeValues<Object> marginTop) {
        this.baseComponentPart.setMarginTop(marginTop);
        return self();
    }

    @Override
    public Object getMarginTop(State state) {
        return baseComponentPart.getMarginTop(state);
    }

    @Override
    public Object getMarginRight() {
        return baseComponentPart.getMarginRight();
    }

    @Override
    public S setMarginRight(Object marginRight) {
        this.baseComponentPart.setMarginRight(marginRight);
        return self();
    }

    @Override
    public S setMarginRight(Object marginRight, State state) {
        this.baseComponentPart.setMarginRight(marginRight, state);
        return self();
    }

    @Override
    public S setMarginRightAllStates(Object marginRight) {
        setMarginRight(ScreenSizeValues.of(marginRight, marginRight));
        setMarginRight(marginRight);
        return self();
    }

    @Override
    public S setMarginRight(ScreenSizeValues<Object> marginRight) {
        this.baseComponentPart.setMarginRight(marginRight);
        return self();
    }

    @Override
    public Object getMarginRight(State state) {
        return baseComponentPart.getMarginRight(state);
    }

    @Override
    public Object getMarginBottom() {
        return baseComponentPart.getMarginBottom();
    }

    @Override
    public S setMarginBottom(Object marginBottom) {
        this.baseComponentPart.setMarginBottom(marginBottom);
        return self();
    }

    @Override
    public S setMarginBottom(Object marginBottom, State state) {
        this.baseComponentPart.setMarginBottom(marginBottom, state);
        return self();
    }

    @Override
    public S setMarginBottomAllStates(Object marginBottom) {
        setMarginBottom(ScreenSizeValues.of(marginBottom, marginBottom));
        setMarginBottom(marginBottom);
        return self();
    }

    @Override
    public S setMarginBottom(ScreenSizeValues<Object> marginBottom) {
        this.baseComponentPart.setMarginBottom(marginBottom);
        return self();
    }

    @Override
    public Object getMarginBottom(State state) {
        return baseComponentPart.getMarginBottom(state);
    }

    @Override
    public Object getMarginLeft() {
        return baseComponentPart.getMarginLeft();
    }

    @Override
    public S setMarginLeft(Object marginLeft) {
        this.baseComponentPart.setMarginLeft(marginLeft);
        return self();
    }

    @Override
    public S setMarginLeft(Object marginLeft, State state) {
        this.baseComponentPart.setMarginLeft(marginLeft, state);
        return self();
    }

    @Override
    public S setMarginLeftAllStates(Object marginLeft) {
        setMarginLeft(ScreenSizeValues.of(marginLeft, marginLeft));
        setMarginLeft(marginLeft);
        return self();
    }

    @Override
    public S setMarginLeft(ScreenSizeValues<Object> marginLeft) {
        this.baseComponentPart.setMarginLeft(marginLeft);
        return self();
    }

    @Override
    public Object getMarginLeft(State state) {
        return baseComponentPart.getMarginLeft(state);
    }

    @Override
    public Object getWidth() {
        return baseComponentPart.getWidth();
    }

    @Override
    public S setWidth(Object width) {
        this.baseComponentPart.setWidth(width);
        return self();
    }

    @Override
    public S setWidth(Object width, State state) {
        this.baseComponentPart.setWidth(width, state);
        return self();
    }

    @Override
    public S setWidthAllStates(Object width) {
        setWidth(ScreenSizeValues.of(width, width));
        setWidth(width);
        return self();
    }

    @Override
    public S setWidth(ScreenSizeValues<Object> width) {
        this.baseComponentPart.setWidth(width);
        return self();
    }

    @Override
    public Object getWidth(State state) {
        return baseComponentPart.getWidth(state);
    }

    @Override
    public Object getMinWidth() {
        return baseComponentPart.getMinWidth();
    }

    @Override
    public S setMinWidth(Object minWidth) {
        this.baseComponentPart.setMinWidth(minWidth);
        return self();
    }

    @Override
    public S setMinWidth(Object minWidth, State state) {
        this.baseComponentPart.setMinWidth(minWidth, state);
        return self();
    }

    @Override
    public S setMinWidthAllStates(Object minWidth) {
        setMinWidth(ScreenSizeValues.of(minWidth, minWidth));
        setMinWidth(minWidth);
        return self();
    }

    @Override
    public S setMinWidth(ScreenSizeValues<Object> minWidth) {
        this.baseComponentPart.setMinWidth(minWidth);
        return self();
    }

    @Override
    public Object getMinWidth(State state) {
        return baseComponentPart.getMinWidth(state);
    }

    @Override
    public Object getMaxWidth() {
        return baseComponentPart.getMaxWidth();
    }

    @Override
    public S setMaxWidth(Object maxWidth) {
        this.baseComponentPart.setMaxWidth(maxWidth);
        return self();
    }

    @Override
    public S setMaxWidth(Object maxWidth, State state) {
        this.baseComponentPart.setMaxWidth(maxWidth, state);
        return self();
    }

    @Override
    public S setMaxWidthAllStates(Object maxWidth) {
        setMaxWidth(ScreenSizeValues.of(maxWidth, maxWidth));
        setMaxWidth(maxWidth);
        return self();
    }

    @Override
    public S setMaxWidth(ScreenSizeValues<Object> maxWidth) {
        this.baseComponentPart.setMaxWidth(maxWidth);
        return self();
    }

    @Override
    public Object getMaxWidth(State state) {
        return baseComponentPart.getMaxWidth(state);
    }

    @Override
    public Object getHeight() {
        return baseComponentPart.getHeight();
    }

    @Override
    public S setHeight(Object height) {
        this.baseComponentPart.setHeight(height);
        return self();
    }

    @Override
    public S setHeight(Object height, State state) {
        this.baseComponentPart.setHeight(height, state);
        return self();
    }

    @Override
    public S setHeightAllStates(Object height) {
        setHeight(ScreenSizeValues.of(height, height));
        setHeight(height);
        return self();
    }

    @Override
    public S setHeight(ScreenSizeValues<Object> height) {
        this.baseComponentPart.setHeight(height);
        return self();
    }

    @Override
    public Object getHeight(State state) {
        return baseComponentPart.getHeight(state);
    }

    @Override
    public Object getMinHeight() {
        return baseComponentPart.getMinHeight();
    }

    @Override
    public S setMinHeight(Object minHeight) {
        this.baseComponentPart.setMinHeight(minHeight);
        return self();
    }

    @Override
    public S setMinHeight(Object minHeight, State state) {
        this.baseComponentPart.setMinHeight(minHeight, state);
        return self();
    }

    @Override
    public S setMinHeightAllStates(Object minHeight) {
        setMinHeight(ScreenSizeValues.of(minHeight, minHeight));
        setMinHeight(minHeight);
        return self();
    }

    @Override
    public S setMinHeight(ScreenSizeValues<Object> minHeight) {
        this.baseComponentPart.setMinHeight(minHeight);
        return self();
    }

    @Override
    public Object getMinHeight(State state) {
        return baseComponentPart.getMinHeight(state);
    }

    @Override
    public Object getMaxHeight() {
        return baseComponentPart.getMaxHeight();
    }

    @Override
    public S setMaxHeight(Object maxHeight) {
        this.baseComponentPart.setMaxHeight(maxHeight);
        return self();
    }

    @Override
    public S setMaxHeight(Object maxHeight, State state) {
        this.baseComponentPart.setMaxHeight(maxHeight, state);
        return self();
    }

    @Override
    public S setMaxHeightAllStates(Object maxHeight) {
        setMaxHeight(ScreenSizeValues.of(maxHeight, maxHeight));
        setMaxHeight(maxHeight);
        return self();
    }

    @Override
    public S setMaxHeight(ScreenSizeValues<Object> maxHeight) {
        this.baseComponentPart.setMaxHeight(maxHeight);
        return self();
    }

    @Override
    public Object getMaxHeight(State state) {
        return baseComponentPart.getMaxHeight(state);
    }

    @Override
    public boolean isRequiredLayoutComponent() {
        return baseComponentPart.isRequiredLayoutComponent();
    }

    @Override
    public S setRequiredLayoutComponent(Boolean requiredLayoutComponent) {
        this.baseComponentPart.setRequiredLayoutComponent(requiredLayoutComponent);
        return self();
    }

    @Override
    public CoreComponent getParent() {
        return baseComponentPart.getParent();
    }

    @Override
    public S setParent(CoreComponent parent) {
        this.baseComponentPart.setParent(parent);
        return self();
    }

    @Override
    public LocaleContext getLocaleContext() {
        return baseComponentPart.getLocaleContext();
    }

    @Override
    public S setLocaleContext(LocaleContext localeContext) {
        this.baseComponentPart.setLocaleContext(localeContext);
        return self();
    }

    @Override
    public Function<String, String> getLinkUrlResolver() {
        return baseComponentPart.getLinkUrlResolver();
    }

    @Override
    public S setLinkUrlResolver(Function<String, String> linkUrlResolver) {
        this.baseComponentPart.setLinkUrlResolver(linkUrlResolver);
        return self();
    }

    @Override
    public CoreParentComponent getWrapper() {
        return baseComponentPart.getWrapper();
    }

    @Override
    public S setWrapper(CoreParentComponent wrapper) {
        this.baseComponentPart.setWrapper(wrapper);
        return self();
    }

    @Override
    public Theme getTheme() {
        return baseComponentPart.getTheme();
    }

    @Override
    public S setTheme(Theme theme) {
        this.baseComponentPart.setTheme(theme);
        return self();
    }

    @Override
    public boolean isVisible() {
        return baseComponentPart.isVisible();
    }

    @Override
    public S setVisible(Boolean visible) {
        this.baseComponentPart.setVisible(visible);
        return self();
    }

    @Override
    public S setVisible(Boolean visible, State state) {
        this.baseComponentPart.setVisible(visible, state);
        return self();
    }

    @Override
    public S setVisibleAllStates(Boolean visible) {
        setVisible(ScreenSizeValues.of(visible, visible));
        setVisible(visible);
        return self();
    }

    @Override
    public S setVisible(ScreenSizeValues<Boolean> visible) {
        this.baseComponentPart.setVisible(visible);
        return self();
    }

    @Override
    public boolean isVisible(State state) {
        return baseComponentPart.isVisible(state);
    }

    @Override
    public boolean isEnabled() {
        return baseComponentPart.isEnabled();
    }

    @Override
    public S setEnabled(Boolean enabled) {
        this.baseComponentPart.setEnabled(enabled);
        return self();
    }

    @Override
    public boolean isFocused() {
        return baseComponentPart.isFocused();
    }

    @Override
    public S setFocused(Boolean focused) {
        this.baseComponentPart.setFocused(focused);
        return self();
    }

    @Override
    public boolean isDebug() {
        return baseComponentPart.isDebug();
    }

    @Override
    public S setDebug(Boolean debug) {
        this.baseComponentPart.setDebug(debug);
        return self();
    }

    @Override
    public String getDebugId() {
        return baseComponentPart.getDebugId();
    }

    @Override
    public S setDebugId(String debugId) {
        this.baseComponentPart.setDebugId(debugId);
        return self();
    }

    public boolean hasWrapper() {
        return inlineTextPart.hasWrapper();
    }

    public boolean isInitialized() {
        return inlineTextPart.isInitialized();
    }

    public void log(Object obj) {
        inlineTextPart.log(obj);
    }

    public void removeFromParent() {
        inlineTextPart.removeFromParent();
    }

    @Override
    public CoreComponentFactory getComponentFactory() {
        return ((CoreComponentFactory) (baseComponentPart.getComponentFactory()));
    }

    @Override
    public void addPart(ComponentPart.Type type, ComponentPart part) {
        baseComponentPart.addPart(type, part);
    }

    @Override
    public <C extends ComponentType<?, T>, T extends CoreComponentOptions> void initialize(C component, T options) {
        baseComponentPart.initialize(component, options);
    }

    @Override
    public CoreEmoji getComponent() {
        return ((CoreEmoji) (baseComponentPart.getComponent()));
    }

    public boolean onPreInitialize(O options) {
        setupReferences();
        return true;
    }

    public void onInitialize(O options) {
    }

    public void onCreate(O options) {
    }

    public void applyOptions(O options, OptionApplicator applicator, Collection<State> states) {
        CoreEmojiPart component = ((CoreEmojiPart) (options.getComponent()));
        if (component == null)
            System.out.println("component is null");

        // Apply options for default state
        applicator.add(options.getEmojiOption(), component::setEmoji);
        applicator.add(options.getAccessibleLabelOption(), component::setAccessibleLabel);
        applicator.add(options.getDecorativeOption(), component::setDecorative);
    }

    public void onInitializeComponentType(RootComponent rootComponent) {
        inlineTextPart.onInitializeComponentType(rootComponent);
    }

    protected abstract S self();

    @Override
    public String getEmoji() {
        return emoji;
    }

    @Override
    public S setEmoji(String emoji) {
        this.emoji = emoji;
        return self();
    }

    @Override
    public String getAccessibleLabel() {
        return accessibleLabel;
    }

    @Override
    public S setAccessibleLabel(String accessibleLabel) {
        this.accessibleLabel = accessibleLabel;
        return self();
    }

    @Override
    public boolean isDecorative() {
        return Boolean.TRUE.equals(decorative);
    }

    @Override
    public S setDecorative(Boolean decorative) {
        this.decorative = decorative;
        return self();
    }
}
