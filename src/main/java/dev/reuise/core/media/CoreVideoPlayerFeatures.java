package dev.reuise.core.media;
import java.util.List;
import java.util.Map;
public interface CoreVideoPlayerFeatures {
    String getPoster();

    CoreVideoPlayerFeatures setPoster(String poster);

    boolean isClickToPlay();

    CoreVideoPlayerFeatures setClickToPlay(Boolean clickToPlay);

    String getPreload();

    CoreVideoPlayerFeatures setPreload(String preload);

    boolean isPlaysInline();

    CoreVideoPlayerFeatures setPlaysInline(Boolean playsInline);

    String getAspectRatio();

    CoreVideoPlayerFeatures setAspectRatio(String aspectRatio);

    String getObjectFit();

    CoreVideoPlayerFeatures setObjectFit(String objectFit);

    String getPlayLabel();

    CoreVideoPlayerFeatures setPlayLabel(String playLabel);

    String getMobilePoster();

    CoreVideoPlayerFeatures setMobilePoster(String mobilePoster);

    Integer getMobilePosterBreakpoint();

    CoreVideoPlayerFeatures setMobilePosterBreakpoint(Integer mobilePosterBreakpoint);

    Double getStartTime();

    CoreVideoPlayerFeatures setStartTime(Double startTime);

    Double getEndTime();

    CoreVideoPlayerFeatures setEndTime(Double endTime);

    boolean isBackground();

    CoreVideoPlayerFeatures setBackground(Boolean background);

    boolean isPauseWhenOffscreen();

    CoreVideoPlayerFeatures setPauseWhenOffscreen(Boolean pauseWhenOffscreen);

    boolean isExclusivePlayback();

    CoreVideoPlayerFeatures setExclusivePlayback(Boolean exclusivePlayback);

    boolean isShowDuration();

    CoreVideoPlayerFeatures setShowDuration(Boolean showDuration);

    String getDurationLabel();

    CoreVideoPlayerFeatures setDurationLabel(String durationLabel);

    String getMaxFrameWidth();

    CoreVideoPlayerFeatures setMaxFrameWidth(String maxFrameWidth);

    List<Map<String, String>> getSources();

    CoreVideoPlayerFeatures setSources(List<Map<String, String>> sources);
}
