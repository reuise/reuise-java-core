package dev.reuise.core.emoji;
import dev.reuise.core.CoreComponentOptions;
import dev.reuise.core.option.ComponentOption;
public abstract class AbstractCoreEmojiOptions<S extends AbstractCoreEmojiOptions<S>> implements CoreEmojiOptions , CoreComponentOptions {
    protected AbstractCoreEmojiOptions() {
    }

    public <O extends CoreComponentOptions> void initialize(O options) {
    }

    public boolean onPreInitialize() {
        setDefaultDecorative(false);
        return true;
    }

    public void onInitialize() {
    }

    @Override
    public String getEmoji() {
        return ((String) (getOptionValue("emoji")));
    }

    @Override
    public ComponentOption<String> getEmojiOption() {
        return ((ComponentOption<String>) (getOption("emoji")));
    }

    @Override
    public S setEmoji(String emoji) {
        setOption("emoji", emoji);
        return self();
    }

    private void setDefaultEmoji(String emoji) {
        setDefaultOption("emoji", emoji);
    }

    @Override
    public String getAccessibleLabel() {
        return ((String) (getOptionValue("accessibleLabel")));
    }

    @Override
    public ComponentOption<String> getAccessibleLabelOption() {
        return ((ComponentOption<String>) (getOption("accessibleLabel")));
    }

    @Override
    public S setAccessibleLabel(String accessibleLabel) {
        setOption("accessibleLabel", accessibleLabel);
        return self();
    }

    private void setDefaultAccessibleLabel(String accessibleLabel) {
        setDefaultOption("accessibleLabel", accessibleLabel);
    }

    @Override
    public boolean isDecorative() {
        return Boolean.TRUE.equals(getOptionValue("decorative"));
    }

    @Override
    public ComponentOption<Boolean> getDecorativeOption() {
        return ((ComponentOption<Boolean>) (getOption("decorative")));
    }

    @Override
    public S setDecorative(Boolean decorative) {
        setOption("decorative", decorative);
        return self();
    }

    private void setDefaultDecorative(Boolean decorative) {
        setDefaultOption("decorative", decorative);
    }

    protected abstract S self();
}
