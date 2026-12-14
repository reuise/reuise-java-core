package dev.reuise.core.media;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.option.ComponentOption;
import java.util.List;
import java.util.Map;
public abstract class AbstractCoreVideoPlayerOptions<S extends AbstractCoreVideoPlayerOptions<S>> implements CoreVideoPlayerOptions , CoreComponentOptions {
    protected AbstractCoreVideoPlayerOptions() {
    }

    public <O extends CoreComponentOptions> void initialize(O options) {
    }

    public boolean onPreInitialize() {
        setDefaultClickToPlay(false);
        setDefaultPreload("metadata");
        setDefaultPlaysInline(true);
        setDefaultObjectFit("contain");
        setDefaultPlayLabel("Play video");
        setDefaultMobilePosterBreakpoint(768);
        setDefaultStartTime(0.0);
        setDefaultBackground(false);
        setDefaultPauseWhenOffscreen(false);
        setDefaultExclusivePlayback(false);
        setDefaultShowDuration(false);
        return true;
    }

    public void onInitialize() {
    }

    @Override
    public String getPoster() {
        return ((String) (getOptionValue("poster")));
    }

    @Override
    public ComponentOption<String> getPosterOption() {
        return ((ComponentOption<String>) (getOption("poster")));
    }

    @Override
    public S setPoster(String poster) {
        setOption("poster", poster);
        return self();
    }

    private void setDefaultPoster(String poster) {
        setDefaultOption("poster", poster);
    }

    @Override
    public boolean isClickToPlay() {
        return Boolean.TRUE.equals(getOptionValue("clickToPlay"));
    }

    @Override
    public ComponentOption<Boolean> getClickToPlayOption() {
        return ((ComponentOption<Boolean>) (getOption("clickToPlay")));
    }

    @Override
    public S setClickToPlay(Boolean clickToPlay) {
        setOption("clickToPlay", clickToPlay, true);
        return self();
    }

    private void setDefaultClickToPlay(Boolean clickToPlay) {
        setDefaultOption("clickToPlay", clickToPlay, true);
    }

    @Override
    public String getPreload() {
        return ((String) (getOptionValue("preload")));
    }

    @Override
    public ComponentOption<String> getPreloadOption() {
        return ((ComponentOption<String>) (getOption("preload")));
    }

    @Override
    public S setPreload(String preload) {
        setOption("preload", preload, true);
        return self();
    }

    private void setDefaultPreload(String preload) {
        setDefaultOption("preload", preload, true);
    }

    @Override
    public boolean isPlaysInline() {
        return Boolean.TRUE.equals(getOptionValue("playsInline"));
    }

    @Override
    public ComponentOption<Boolean> getPlaysInlineOption() {
        return ((ComponentOption<Boolean>) (getOption("playsInline")));
    }

    @Override
    public S setPlaysInline(Boolean playsInline) {
        setOption("playsInline", playsInline, true);
        return self();
    }

    private void setDefaultPlaysInline(Boolean playsInline) {
        setDefaultOption("playsInline", playsInline, true);
    }

    @Override
    public String getAspectRatio() {
        return ((String) (getOptionValue("aspectRatio")));
    }

    @Override
    public ComponentOption<String> getAspectRatioOption() {
        return ((ComponentOption<String>) (getOption("aspectRatio")));
    }

    @Override
    public S setAspectRatio(String aspectRatio) {
        setOption("aspectRatio", aspectRatio, true);
        return self();
    }

    private void setDefaultAspectRatio(String aspectRatio) {
        setDefaultOption("aspectRatio", aspectRatio, true);
    }

    @Override
    public String getObjectFit() {
        return ((String) (getOptionValue("objectFit")));
    }

    @Override
    public ComponentOption<String> getObjectFitOption() {
        return ((ComponentOption<String>) (getOption("objectFit")));
    }

    @Override
    public S setObjectFit(String objectFit) {
        setOption("objectFit", objectFit, true);
        return self();
    }

    private void setDefaultObjectFit(String objectFit) {
        setDefaultOption("objectFit", objectFit, true);
    }

    @Override
    public String getPlayLabel() {
        return ((String) (getOptionValue("playLabel")));
    }

    @Override
    public ComponentOption<String> getPlayLabelOption() {
        return ((ComponentOption<String>) (getOption("playLabel")));
    }

    @Override
    public S setPlayLabel(String playLabel) {
        setOption("playLabel", playLabel, true);
        return self();
    }

    private void setDefaultPlayLabel(String playLabel) {
        setDefaultOption("playLabel", playLabel, true);
    }

    @Override
    public String getMobilePoster() {
        return ((String) (getOptionValue("mobilePoster")));
    }

    @Override
    public ComponentOption<String> getMobilePosterOption() {
        return ((ComponentOption<String>) (getOption("mobilePoster")));
    }

    @Override
    public S setMobilePoster(String mobilePoster) {
        setOption("mobilePoster", mobilePoster, true);
        return self();
    }

    private void setDefaultMobilePoster(String mobilePoster) {
        setDefaultOption("mobilePoster", mobilePoster, true);
    }

    @Override
    public Integer getMobilePosterBreakpoint() {
        return ((Integer) (getOptionValue("mobilePosterBreakpoint")));
    }

    @Override
    public ComponentOption<Integer> getMobilePosterBreakpointOption() {
        return ((ComponentOption<Integer>) (getOption("mobilePosterBreakpoint")));
    }

    @Override
    public S setMobilePosterBreakpoint(Integer mobilePosterBreakpoint) {
        setOption("mobilePosterBreakpoint", mobilePosterBreakpoint, true);
        return self();
    }

    private void setDefaultMobilePosterBreakpoint(Integer mobilePosterBreakpoint) {
        setDefaultOption("mobilePosterBreakpoint", mobilePosterBreakpoint, true);
    }

    @Override
    public Double getStartTime() {
        return ((Double) (getOptionValue("startTime")));
    }

    @Override
    public ComponentOption<Double> getStartTimeOption() {
        return ((ComponentOption<Double>) (getOption("startTime")));
    }

    @Override
    public S setStartTime(Double startTime) {
        setOption("startTime", startTime, true);
        return self();
    }

    private void setDefaultStartTime(Double startTime) {
        setDefaultOption("startTime", startTime, true);
    }

    @Override
    public Double getEndTime() {
        return ((Double) (getOptionValue("endTime")));
    }

    @Override
    public ComponentOption<Double> getEndTimeOption() {
        return ((ComponentOption<Double>) (getOption("endTime")));
    }

    @Override
    public S setEndTime(Double endTime) {
        setOption("endTime", endTime, true);
        return self();
    }

    private void setDefaultEndTime(Double endTime) {
        setDefaultOption("endTime", endTime, true);
    }

    @Override
    public boolean isBackground() {
        return Boolean.TRUE.equals(getOptionValue("background"));
    }

    @Override
    public ComponentOption<Boolean> getBackgroundOption() {
        return ((ComponentOption<Boolean>) (getOption("background")));
    }

    @Override
    public S setBackground(Boolean background) {
        setOption("background", background, true);
        return self();
    }

    private void setDefaultBackground(Boolean background) {
        setDefaultOption("background", background, true);
    }

    @Override
    public boolean isPauseWhenOffscreen() {
        return Boolean.TRUE.equals(getOptionValue("pauseWhenOffscreen"));
    }

    @Override
    public ComponentOption<Boolean> getPauseWhenOffscreenOption() {
        return ((ComponentOption<Boolean>) (getOption("pauseWhenOffscreen")));
    }

    @Override
    public S setPauseWhenOffscreen(Boolean pauseWhenOffscreen) {
        setOption("pauseWhenOffscreen", pauseWhenOffscreen, true);
        return self();
    }

    private void setDefaultPauseWhenOffscreen(Boolean pauseWhenOffscreen) {
        setDefaultOption("pauseWhenOffscreen", pauseWhenOffscreen, true);
    }

    @Override
    public boolean isExclusivePlayback() {
        return Boolean.TRUE.equals(getOptionValue("exclusivePlayback"));
    }

    @Override
    public ComponentOption<Boolean> getExclusivePlaybackOption() {
        return ((ComponentOption<Boolean>) (getOption("exclusivePlayback")));
    }

    @Override
    public S setExclusivePlayback(Boolean exclusivePlayback) {
        setOption("exclusivePlayback", exclusivePlayback, true);
        return self();
    }

    private void setDefaultExclusivePlayback(Boolean exclusivePlayback) {
        setDefaultOption("exclusivePlayback", exclusivePlayback, true);
    }

    @Override
    public boolean isShowDuration() {
        return Boolean.TRUE.equals(getOptionValue("showDuration"));
    }

    @Override
    public ComponentOption<Boolean> getShowDurationOption() {
        return ((ComponentOption<Boolean>) (getOption("showDuration")));
    }

    @Override
    public S setShowDuration(Boolean showDuration) {
        setOption("showDuration", showDuration, true);
        return self();
    }

    private void setDefaultShowDuration(Boolean showDuration) {
        setDefaultOption("showDuration", showDuration, true);
    }

    @Override
    public String getDurationLabel() {
        return ((String) (getOptionValue("durationLabel")));
    }

    @Override
    public ComponentOption<String> getDurationLabelOption() {
        return ((ComponentOption<String>) (getOption("durationLabel")));
    }

    @Override
    public S setDurationLabel(String durationLabel) {
        setOption("durationLabel", durationLabel, true);
        return self();
    }

    private void setDefaultDurationLabel(String durationLabel) {
        setDefaultOption("durationLabel", durationLabel, true);
    }

    @Override
    public String getMaxFrameWidth() {
        return ((String) (getOptionValue("maxFrameWidth")));
    }

    @Override
    public ComponentOption<String> getMaxFrameWidthOption() {
        return ((ComponentOption<String>) (getOption("maxFrameWidth")));
    }

    @Override
    public S setMaxFrameWidth(String maxFrameWidth) {
        setOption("maxFrameWidth", maxFrameWidth, true);
        return self();
    }

    private void setDefaultMaxFrameWidth(String maxFrameWidth) {
        setDefaultOption("maxFrameWidth", maxFrameWidth, true);
    }

    @Override
    public List<Map<String, String>> getSources() {
        return ((List<Map<String, String>>) (getOptionValue("sources")));
    }

    @Override
    public ComponentOption<List<Map<String, String>>> getSourcesOption() {
        return ((ComponentOption<List<Map<String, String>>>) (getOption("sources")));
    }

    @Override
    public S setSources(List<Map<String, String>> sources) {
        setOption("sources", sources);
        return self();
    }

    private void setDefaultSources(List<Map<String, String>> sources) {
        setDefaultOption("sources", sources);
    }

    protected abstract S self();
}
