package dev.reuise.core.emoji;
public interface CoreEmojiFeatures {
    String getEmoji();

    CoreEmojiFeatures setEmoji(String emoji);

    String getAccessibleLabel();

    CoreEmojiFeatures setAccessibleLabel(String accessibleLabel);

    boolean isDecorative();

    CoreEmojiFeatures setDecorative(Boolean decorative);
}
