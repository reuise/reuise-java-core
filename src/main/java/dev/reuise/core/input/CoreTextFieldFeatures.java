package dev.reuise.core.input;
import dev.reuise.core.skeleton.CoreSkeletonOptions;
public interface CoreTextFieldFeatures {
    boolean isLoading();

    CoreTextFieldFeatures setLoading(Boolean loading);

    CoreSkeletonOptions getSkeletonOptions();

    CoreTextFieldFeatures setSkeletonOptions(CoreSkeletonOptions skeletonOptions);

    TextFieldSize getSize();

    CoreTextFieldFeatures setSize(TextFieldSize size);

    boolean isError();

    CoreTextFieldFeatures setError(Boolean error);

    String getSupportingText();

    CoreTextFieldFeatures setSupportingText(String supportingText);

    String getLabel();

    CoreTextFieldFeatures setLabel(String label);

    TextFieldLabelPlacement getLabelPlacement();

    CoreTextFieldFeatures setLabelPlacement(TextFieldLabelPlacement labelPlacement);

    CoreTextFieldFeatures setError(String message);
}
