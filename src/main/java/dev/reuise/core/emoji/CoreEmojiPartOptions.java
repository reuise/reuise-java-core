package dev.reuise.core.emoji;
import dev.reuise.core.CoreComponentFactory;
import dev.reuise.core.State;
import dev.reuise.core.option.ComponentOption;
public interface CoreEmojiPartOptions {
    String getEmoji();

    ComponentOption<String> getEmojiOption();

    CoreEmojiPartOptions setEmoji(String emoji);

    String getAccessibleLabel();

    ComponentOption<String> getAccessibleLabelOption();

    CoreEmojiPartOptions setAccessibleLabel(String accessibleLabel);

    boolean isDecorative();

    ComponentOption<Boolean> getDecorativeOption();

    CoreEmojiPartOptions setDecorative(Boolean decorative);

    <T> void setDefaultOption(String option, T value);

    <T> void setDefaultOption(String option, T value, boolean force);

    <T> void setDefaultOption(String option, T value, State state);

    <T> void setDefaultOption(String option, T value, State state, boolean force);

    CoreComponentFactory getComponentFactory();

    CoreEmoji getComponent();
}
