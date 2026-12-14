package dev.reuise.core.emoji;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.text.CoreInlineText;
public interface CoreEmoji extends CoreComponent , CoreEmojiPart , CoreInlineText {
    CoreEmoji getComponent();
}
