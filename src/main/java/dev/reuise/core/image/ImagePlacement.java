package dev.reuise.core.image;

import dev.reuise.core.Alignment;
import dev.reuise.core.Length;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Immutable, typed placement of an image inside its box: fit, position, box offsets, box size and opacity.
 * The same placement renders as {@code object-fit}/{@code object-position} for an {@code <img>} and as
 * {@code background-size}/{@code -position}/{@code -repeat} for a background image, so both give the same
 * result. Server rendering writes it as an inline style, so the first paint already matches the hydrated
 * layout.
 *
 * <pre>{@code
 * image.setPlacement(ImagePlacement.cover()
 *     .position(Alignment.END, Alignment.CENTER)
 *     .offset(Length.auto(), Length.auto(), Length.px(-260), Length.px(-190))
 *     .size(Length.percent(100), Length.auto())
 *     .opacity(0.3));
 * }</pre>
 */
public final class ImagePlacement {
    public enum Fit { COVER, CONTAIN, FILL, NONE, SCALE_DOWN }

    private final Fit fit;
    private final String x;
    private final String y;
    private final Length[] offset;
    private final Length width;
    private final Length height;
    private final Double opacity;

    private ImagePlacement(Fit fit, String x, String y, Length[] offset, Length width, Length height, Double opacity) {
        this.fit = fit;
        this.x = x;
        this.y = y;
        this.offset = offset;
        this.width = width;
        this.height = height;
        this.opacity = opacity;
    }

    public static ImagePlacement of(Fit fit) {
        return new ImagePlacement(Objects.requireNonNull(fit, "fit"), "center", "center", null, null, null, null);
    }

    public static ImagePlacement cover() {
        return of(Fit.COVER);
    }

    public static ImagePlacement contain() {
        return of(Fit.CONTAIN);
    }

    public static ImagePlacement fill() {
        return of(Fit.FILL);
    }

    public static ImagePlacement none() {
        return of(Fit.NONE);
    }

    /**
     * Like {@code contain}, but never enlarges an {@code <img>}. CSS backgrounds have no
     * equivalent, so a background renders as {@code contain}.
     */
    public static ImagePlacement scaleDown() {
        return of(Fit.SCALE_DOWN);
    }

    /** Aligns the image inside its box; START is left/top, END is right/bottom. Defaults to center. */
    public ImagePlacement position(Alignment x, Alignment y) {
        return new ImagePlacement(fit, keyword(x, "left", "right"), keyword(y, "top", "bottom"), offset, width, height,
                opacity);
    }

    /** Positions the image inside its box with explicit lengths (as {@code object-position}). */
    public ImagePlacement position(Length x, Length y) {
        return new ImagePlacement(fit, length(x, "x"), length(y, "y"), offset, width, height, opacity);
    }

    /**
     * Places the image box absolutely inside its positioned container ({@code position:absolute} plus
     * {@code top/right/bottom/left}). Takes one to four values in CSS {@code inset} shorthand order:
     * top, right, bottom, left.
     */
    public ImagePlacement offset(Length... values) {
        if (values == null || values.length < 1 || values.length > 4)
            throw new IllegalArgumentException("offset takes 1 to 4 values");
        for (Length value : values) Objects.requireNonNull(value, "offset values must not be null");
        Length top = values[0];
        Length right = values.length > 1 ? values[1] : top;
        Length bottom = values.length > 2 ? values[2] : top;
        Length left = values.length > 3 ? values[3] : right;
        return new ImagePlacement(fit, x, y, new Length[] { top, right, bottom, left }, width, height, opacity);
    }

    /** Sets the image box width and height. */
    public ImagePlacement size(Length width, Length height) {
        return new ImagePlacement(fit, x, y, offset, Objects.requireNonNull(width, "width"),
                Objects.requireNonNull(height, "height"), opacity);
    }

    /** Sets the resting opacity (0 to 1). A {@code LOADED} fade-in ends at this opacity. */
    public ImagePlacement opacity(double value) {
        if (!(value >= 0 && value <= 1)) throw new IllegalArgumentException("opacity must be between 0 and 1");
        return new ImagePlacement(fit, x, y, offset, width, height, value);
    }

    public Fit getFit() {
        return fit;
    }

    public Double getOpacity() {
        return opacity;
    }

    /** CSS declarations for an {@code <img>} (or other replaced element). */
    public Map<String, String> toImageStyle() {
        return declarations(false);
    }

    /** CSS declarations for an element showing the image as its CSS background. */
    public Map<String, String> toBackgroundStyle() {
        return declarations(true);
    }

    /** Inline style text, for example {@code object-fit:cover;object-position:right center}. */
    public String toCssText(boolean background) {
        StringBuilder css = new StringBuilder();
        for (Map.Entry<String, String> entry : declarations(background).entrySet()) {
            if (css.length() > 0) css.append(';');
            css.append(entry.getKey()).append(':').append(entry.getValue());
        }
        return css.toString();
    }

    private Map<String, String> declarations(boolean background) {
        Map<String, String> css = new LinkedHashMap<>();
        if (offset != null) {
            css.put("position", "absolute");
            css.put("top", offset[0].toCss());
            css.put("right", offset[1].toCss());
            css.put("bottom", offset[2].toCss());
            css.put("left", offset[3].toCss());
        }
        if (width != null) {
            css.put("width", width.toCss());
            css.put("height", height.toCss());
        }
        if (background) {
            css.put("background-size", backgroundSize());
            css.put("background-position", x + " " + y);
            css.put("background-repeat", "no-repeat");
        } else {
            css.put("object-fit", fit == Fit.SCALE_DOWN ? "scale-down" : fit.name().toLowerCase());
            css.put("object-position", x + " " + y);
        }
        if (opacity != null) css.put("opacity", opacity == Math.rint(opacity)
                ? Long.toString(opacity.longValue()) : Double.toString(opacity));
        return Collections.unmodifiableMap(css);
    }

    private String backgroundSize() {
        switch (fit) {
            case COVER: return "cover";
            case FILL: return "100% 100%";
            case NONE: return "auto";
            default: return "contain";
        }
    }

    private static String keyword(Alignment value, String start, String end) {
        Objects.requireNonNull(value, "alignment");
        return value == Alignment.START ? start : value == Alignment.END ? end : "center";
    }

    private static String length(Length value, String name) {
        Objects.requireNonNull(value, name);
        if (value.isAuto()) throw new IllegalArgumentException("position " + name + " must not be auto");
        return value.toCss();
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof ImagePlacement)) return false;
        ImagePlacement that = (ImagePlacement) other;
        return toCssText(false).equals(that.toCssText(false)) && fit == that.fit;
    }

    @Override
    public int hashCode() {
        return toCssText(false).hashCode();
    }

    @Override
    public String toString() {
        return "ImagePlacement[" + toCssText(false) + "]";
    }
}
