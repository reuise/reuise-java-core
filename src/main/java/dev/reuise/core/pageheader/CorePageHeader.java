package dev.reuise.core.pageheader;
import dev.reuise.core.CoreComponent;
import dev.reuise.core.parentcomponent.CoreParentComponent;
public interface CorePageHeader extends CoreComponent , CoreParentComponent , CorePageHeaderPart {
    CorePageHeader getComponent();
}
