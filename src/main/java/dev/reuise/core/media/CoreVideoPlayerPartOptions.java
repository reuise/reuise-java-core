package dev.reuise.core.media;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.State;
import dev.reuise.core.option.ComponentOption;
import java.util.List;
import java.util.Map;
public interface CoreVideoPlayerPartOptions {
    String getPoster();

    ComponentOption<String> getPosterOption();

    CoreVideoPlayerPartOptions setPoster(String poster);

    boolean isClickToPlay();

    ComponentOption<Boolean> getClickToPlayOption();

    CoreVideoPlayerPartOptions setClickToPlay(Boolean clickToPlay);

    String getPreload();

    ComponentOption<String> getPreloadOption();

    CoreVideoPlayerPartOptions setPreload(String preload);

    boolean isPlaysInline();

    ComponentOption<Boolean> getPlaysInlineOption();

    CoreVideoPlayerPartOptions setPlaysInline(Boolean playsInline);

    String getAspectRatio();

    ComponentOption<String> getAspectRatioOption();

    CoreVideoPlayerPartOptions setAspectRatio(String aspectRatio);

    String getObjectFit();

    ComponentOption<String> getObjectFitOption();

    CoreVideoPlayerPartOptions setObjectFit(String objectFit);

    String getPlayLabel();

    ComponentOption<String> getPlayLabelOption();

    CoreVideoPlayerPartOptions setPlayLabel(String playLabel);

    String getMobilePoster();

    ComponentOption<String> getMobilePosterOption();

    CoreVideoPlayerPartOptions setMobilePoster(String mobilePoster);

    Integer getMobilePosterBreakpoint();

    ComponentOption<Integer> getMobilePosterBreakpointOption();

    CoreVideoPlayerPartOptions setMobilePosterBreakpoint(Integer mobilePosterBreakpoint);

    Double getStartTime();

    ComponentOption<Double> getStartTimeOption();

    CoreVideoPlayerPartOptions setStartTime(Double startTime);

    Double getEndTime();

    ComponentOption<Double> getEndTimeOption();

    CoreVideoPlayerPartOptions setEndTime(Double endTime);

    boolean isBackground();

    ComponentOption<Boolean> getBackgroundOption();

    CoreVideoPlayerPartOptions setBackground(Boolean background);

    boolean isPauseWhenOffscreen();

    ComponentOption<Boolean> getPauseWhenOffscreenOption();

    CoreVideoPlayerPartOptions setPauseWhenOffscreen(Boolean pauseWhenOffscreen);

    boolean isExclusivePlayback();

    ComponentOption<Boolean> getExclusivePlaybackOption();

    CoreVideoPlayerPartOptions setExclusivePlayback(Boolean exclusivePlayback);

    boolean isShowDuration();

    ComponentOption<Boolean> getShowDurationOption();

    CoreVideoPlayerPartOptions setShowDuration(Boolean showDuration);

    String getDurationLabel();

    ComponentOption<String> getDurationLabelOption();

    CoreVideoPlayerPartOptions setDurationLabel(String durationLabel);

    String getMaxFrameWidth();

    ComponentOption<String> getMaxFrameWidthOption();

    CoreVideoPlayerPartOptions setMaxFrameWidth(String maxFrameWidth);

    List<Map<String, String>> getSources();

    ComponentOption<List<Map<String, String>>> getSourcesOption();

    CoreVideoPlayerPartOptions setSources(List<Map<String, String>> sources);

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    CoreComponentFactory getComponentFactory();

    CoreVideoPlayer getComponent();
}
