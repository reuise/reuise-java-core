package dev.reuise.core.checkbox;
import dev.reuise.core.skeleton.CoreSkeletonOptions;
public interface CoreCheckboxFeatures {
    String getLabel();

    CoreCheckboxFeatures setLabel(String label);

    boolean isChecked();

    CoreCheckboxFeatures setChecked(Boolean checked);

    boolean isLoading();

    CoreCheckboxFeatures setLoading(Boolean loading);

    CoreSkeletonOptions getSkeletonOptions();

    CoreCheckboxFeatures setSkeletonOptions(CoreSkeletonOptions skeletonOptions);
}
