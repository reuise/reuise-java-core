package dev.reuise.core.selectmenu;
import dev.reuise.core.menu.CoreMenuItem;
import dev.reuise.core.skeleton.CoreSkeletonOptions;
import java.util.List;
public interface CoreSelectMenuFeatures {
    boolean isLoading();

    CoreSelectMenuFeatures setLoading(Boolean loading);

    CoreSkeletonOptions getSkeletonOptions();

    CoreSelectMenuFeatures setSkeletonOptions(CoreSkeletonOptions skeletonOptions);

    List<CoreMenuItem> getItems();

    CoreSelectMenuFeatures setItems(List<CoreMenuItem> items);

    CoreSelectMenuFeatures addItem(CoreMenuItem item);

    CoreSelectMenuFeatures setItem(CoreMenuItem item);

    CoreSelectMenuFeatures removeItem(CoreMenuItem item);

    CoreSelectMenuFeatures clearItems();
}
