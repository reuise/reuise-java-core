package dev.reuise.core.media;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.ComponentType;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.LocaleContext;
import dev.reuise.core.RootComponent;
import dev.reuise.core.ScreenSizeValues;
import dev.reuise.core.State;
import dev.reuise.core.basecomponent.CoreBaseComponentPart;
import dev.reuise.core.option.OptionApplicator;
import dev.reuise.core.parentcomponent.CoreParentComponent;
import dev.reuise.core.parentcomponent.CoreParentComponentPart;
import dev.reuise.core.theme.Theme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
// Option: Autoplay - CORE
// Option: Controls - CORE
// Option: Loop - CORE
// Option: Muted - CORE
// Option: Url - CORE
// Option: TextTracks - CORE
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
// base comp: mediaPlayer
// base comp: parentComponent
// base comp: baseComponent
// add composition for baseComponent: hasWrapper
// add composition for baseComponent: isInitialized
// add composition for baseComponent: log
// add composition for baseComponent: removeFromParent
public abstract class DefaultCoreVideoPlayerPart<S extends DefaultCoreVideoPlayerPart<S, O>, O extends CoreVideoPlayerPartOptions> implements ComponentPart , CoreVideoPlayer {
    private CoreMediaPlayerPart mediaPlayerPart;

    private CoreParentComponentPart parentComponentPart;

    private CoreBaseComponentPart baseComponentPart;

    protected Boolean clickToPlay;

    protected String preload;

    protected Boolean playsInline;

    protected String aspectRatio;

    protected String objectFit;

    protected String playLabel;

    protected String mobilePoster;

    protected Integer mobilePosterBreakpoint;

    protected Double startTime;

    protected Double endTime;

    protected Boolean background;

    protected Boolean pauseWhenOffscreen;

    protected Boolean exclusivePlayback;

    protected Boolean showDuration;

    protected String durationLabel;

    protected String maxFrameWidth;

    protected List<Map<String, String>> sources;

    protected DefaultCoreVideoPlayerPart(O options) {
    }

    protected void setupReferences() {
        // Parts
        mediaPlayerPart = getMediaPlayerPart();
        parentComponentPart = getParentComponentPart();
        baseComponentPart = getBaseComponentPart();
        // Layout children (indirect)
    }

    @Override
    public boolean isAutoplay() {
        return mediaPlayerPart.isAutoplay();
    }

    @Override
    public S setAutoplay(Boolean autoplay) {
        this.mediaPlayerPart.setAutoplay(autoplay);
        return self();
    }

    @Override
    public boolean isControls() {
        return mediaPlayerPart.isControls();
    }

    @Override
    public S setControls(Boolean controls) {
        this.mediaPlayerPart.setControls(controls);
        return self();
    }

    @Override
    public boolean isLoop() {
        return mediaPlayerPart.isLoop();
    }

    @Override
    public S setLoop(Boolean loop) {
        this.mediaPlayerPart.setLoop(loop);
        return self();
    }

    @Override
    public boolean isMuted() {
        return mediaPlayerPart.isMuted();
    }

    @Override
    public S setMuted(Boolean muted) {
        this.mediaPlayerPart.setMuted(muted);
        return self();
    }

    @Override
    public String getUrl() {
        return mediaPlayerPart.getUrl();
    }

    @Override
    public S setUrl(String url) {
        this.mediaPlayerPart.setUrl(url);
        return self();
    }

    @Override
    public List<CoreTextTrack> getTextTracks() {
        return mediaPlayerPart.getTextTracks();
    }

    @Override
    public S setTextTracks(List<CoreTextTrack> textTracks) {
        this.mediaPlayerPart.setTextTracks(textTracks);
        return self();
    }

    @Override
    public <T> S setTextTracks(List<T> data, Function<T, CoreTextTrack> mapper) {
        if (data == null)
            return self();

        this.mediaPlayerPart.setTextTracks(data, mapper);
        return self();
    }

    @Override
    public List<Object> getTextTrackData() {
        return this.mediaPlayerPart.getTextTrackData();
    }

    @Override
    public Function<Object, CoreTextTrack> getTextTrackDataMapper() {
        return this.mediaPlayerPart.getTextTrackDataMapper();
    }

    @Override
    public S addTextTrack(CoreTextTrack textTrack) {
        this.mediaPlayerPart.addTextTrack(textTrack);
        return self();
    }

    @Override
    public S removeTextTrack(CoreTextTrack textTrack) {
        mediaPlayerPart.removeTextTrack(textTrack);
        return self();
    }

    @Override
    public S clearTextTracks() {
        mediaPlayerPart.clearTextTracks();
        return self();
    }

    @Override
    public void refreshTextTracks() {
        this.mediaPlayerPart.refreshTextTracks();
    }

    @Override
    public RootComponent getRootComponent() {
        return mediaPlayerPart.getRootComponent();
    }

    @Override
    public void setRootComponent(RootComponent rootComponent) {
        this.mediaPlayerPart.setRootComponent(rootComponent);
    }

    @Override
    public S add(CoreComponent child) {
        mediaPlayerPart.add(child);
        child.setRootComponent(getRootComponent());
        child.setParent(self());
        return self();
    }

    @Override
    public S addAll(List<? extends CoreComponent> children) {
        mediaPlayerPart.addAll(children);
        return self();
    }

    @Override
    public void insertBefore(CoreComponent child, CoreComponent beforeChild) {
        mediaPlayerPart.insertBefore(child, beforeChild);
    }

    @Override
    public S addText(String text) {
        mediaPlayerPart.addText(text);
        return self();
    }

    @Override
    public S addLineBreak() {
        mediaPlayerPart.addLineBreak();
        return self();
    }

    @Override
    public void remove(CoreComponent child) {
        mediaPlayerPart.remove(child);
    }

    @Override
    public void removeAll() {
        mediaPlayerPart.removeAll();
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
        return mediaPlayerPart.hasWrapper();
    }

    public boolean isInitialized() {
        return mediaPlayerPart.isInitialized();
    }

    public void log(Object obj) {
        mediaPlayerPart.log(obj);
    }

    public void removeFromParent() {
        mediaPlayerPart.removeFromParent();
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
    public CoreVideoPlayer getComponent() {
        return ((CoreVideoPlayer) (baseComponentPart.getComponent()));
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
        CoreVideoPlayerPart component = ((CoreVideoPlayerPart) (options.getComponent()));
        if (component == null)
            System.out.println("component is null");

        // Apply options for default state
        applicator.add(options.getPosterOption(), component::setPoster);
        applicator.add(options.getClickToPlayOption(), component::setClickToPlay);
        applicator.add(options.getPreloadOption(), component::setPreload);
        applicator.add(options.getPlaysInlineOption(), component::setPlaysInline);
        applicator.add(options.getAspectRatioOption(), component::setAspectRatio);
        applicator.add(options.getObjectFitOption(), component::setObjectFit);
        applicator.add(options.getPlayLabelOption(), component::setPlayLabel);
        applicator.add(options.getMobilePosterOption(), component::setMobilePoster);
        applicator.add(options.getMobilePosterBreakpointOption(), component::setMobilePosterBreakpoint);
        applicator.add(options.getStartTimeOption(), component::setStartTime);
        applicator.add(options.getEndTimeOption(), component::setEndTime);
        applicator.add(options.getBackgroundOption(), component::setBackground);
        applicator.add(options.getPauseWhenOffscreenOption(), component::setPauseWhenOffscreen);
        applicator.add(options.getExclusivePlaybackOption(), component::setExclusivePlayback);
        applicator.add(options.getShowDurationOption(), component::setShowDuration);
        applicator.add(options.getDurationLabelOption(), component::setDurationLabel);
        applicator.add(options.getMaxFrameWidthOption(), component::setMaxFrameWidth);
        applicator.add(options.getSourcesOption(), component::setSources);
    }

    public void onInitializeComponentType(RootComponent rootComponent) {
        mediaPlayerPart.onInitializeComponentType(rootComponent);
    }

    protected abstract S self();

    @Override
    public boolean isClickToPlay() {
        return Boolean.TRUE.equals(clickToPlay);
    }

    @Override
    public S setClickToPlay(Boolean clickToPlay) {
        this.clickToPlay = clickToPlay;
        return self();
    }

    @Override
    public String getPreload() {
        return preload;
    }

    @Override
    public S setPreload(String preload) {
        this.preload = preload;
        return self();
    }

    @Override
    public boolean isPlaysInline() {
        return Boolean.TRUE.equals(playsInline);
    }

    @Override
    public S setPlaysInline(Boolean playsInline) {
        this.playsInline = playsInline;
        return self();
    }

    @Override
    public String getAspectRatio() {
        return aspectRatio;
    }

    @Override
    public S setAspectRatio(String aspectRatio) {
        this.aspectRatio = aspectRatio;
        return self();
    }

    @Override
    public String getObjectFit() {
        return objectFit;
    }

    @Override
    public S setObjectFit(String objectFit) {
        this.objectFit = objectFit;
        return self();
    }

    @Override
    public String getPlayLabel() {
        return playLabel;
    }

    @Override
    public S setPlayLabel(String playLabel) {
        this.playLabel = playLabel;
        return self();
    }

    @Override
    public String getMobilePoster() {
        return mobilePoster;
    }

    @Override
    public S setMobilePoster(String mobilePoster) {
        this.mobilePoster = mobilePoster;
        return self();
    }

    @Override
    public Integer getMobilePosterBreakpoint() {
        return mobilePosterBreakpoint;
    }

    @Override
    public S setMobilePosterBreakpoint(Integer mobilePosterBreakpoint) {
        this.mobilePosterBreakpoint = mobilePosterBreakpoint;
        return self();
    }

    @Override
    public Double getStartTime() {
        return startTime;
    }

    @Override
    public S setStartTime(Double startTime) {
        this.startTime = startTime;
        return self();
    }

    @Override
    public Double getEndTime() {
        return endTime;
    }

    @Override
    public S setEndTime(Double endTime) {
        this.endTime = endTime;
        return self();
    }

    @Override
    public boolean isBackground() {
        return Boolean.TRUE.equals(background);
    }

    @Override
    public S setBackground(Boolean background) {
        this.background = background;
        return self();
    }

    @Override
    public boolean isPauseWhenOffscreen() {
        return Boolean.TRUE.equals(pauseWhenOffscreen);
    }

    @Override
    public S setPauseWhenOffscreen(Boolean pauseWhenOffscreen) {
        this.pauseWhenOffscreen = pauseWhenOffscreen;
        return self();
    }

    @Override
    public boolean isExclusivePlayback() {
        return Boolean.TRUE.equals(exclusivePlayback);
    }

    @Override
    public S setExclusivePlayback(Boolean exclusivePlayback) {
        this.exclusivePlayback = exclusivePlayback;
        return self();
    }

    @Override
    public boolean isShowDuration() {
        return Boolean.TRUE.equals(showDuration);
    }

    @Override
    public S setShowDuration(Boolean showDuration) {
        this.showDuration = showDuration;
        return self();
    }

    @Override
    public String getDurationLabel() {
        return durationLabel;
    }

    @Override
    public S setDurationLabel(String durationLabel) {
        this.durationLabel = durationLabel;
        return self();
    }

    @Override
    public String getMaxFrameWidth() {
        return maxFrameWidth;
    }

    @Override
    public S setMaxFrameWidth(String maxFrameWidth) {
        this.maxFrameWidth = maxFrameWidth;
        return self();
    }

    @Override
    public List<Map<String, String>> getSources() {
        return sources;
    }

    @Override
    public S setSources(List<Map<String, String>> sources) {
        // Create copy of
        this.sources = new ArrayList<Map<String, String>>(sources);
        return self();
    }
}
