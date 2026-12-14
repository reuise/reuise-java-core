package dev.reuise.core.emoji;
import dev.reuise.core.ComponentPart;
import dev.reuise.core.text.CoreInlineTextPart;
public interface CoreEmojiPart extends ComponentPart , CoreInlineTextPart , CoreEmojiFeatures {
    CoreInlineTextPart getInlineTextPart();
}
