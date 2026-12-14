package dev.reuise.core.emoji;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.basecomponent.CoreBaseComponentPartOptions;
import dev.reuise.core.parentcomponent.CoreParentComponentPartOptions;
import dev.reuise.core.text.CoreInlineTextOptions;
import dev.reuise.core.text.CoreInlineTextPartOptions;
import dev.reuise.core.text.CoreTextPartOptions;
// Todo: Clean up unneeded interfaces
public interface CoreEmojiOptions extends CoreInlineTextOptions , CoreBaseComponentPartOptions , CoreTextPartOptions , CoreParentComponentPartOptions , CoreComponentOptions , CoreInlineTextPartOptions , CoreEmojiPartOptions {
    CoreInlineTextPartOptions getInlineTextPart();

    CoreTextPartOptions getTextPart();

    CoreParentComponentPartOptions getParentComponentPart();

    CoreBaseComponentPartOptions getBaseComponentPart();
}
