package dev.reuise.core;

import java.util.Objects;

/** Immutable, typed CSS length: {@code px}, {@code %}, {@code rem}, {@code em}, viewport units, {@code auto} or {@code clamp()}. */
public final class Length {
    private static final Length AUTO = new Length("auto");
    private final String css;

    private Length(String css) {
        this.css = css;
    }

    public static Length px(double value) {
        return unit(value, "px");
    }

    public static Length percent(double value) {
        return unit(value, "%");
    }

    public static Length rem(double value) {
        return unit(value, "rem");
    }

    public static Length em(double value) {
        return unit(value, "em");
    }

    public static Length vw(double value) {
        return unit(value, "vw");
    }

    public static Length vh(double value) {
        return unit(value, "vh");
    }

    public static Length auto() {
        return AUTO;
    }

    /** {@code clamp(minimum, preferred, maximum)}; none of the arguments may be {@code auto}. */
    public static Length clamp(Length minimum, Length preferred, Length maximum) {
        for (Length value : new Length[] { minimum, preferred, maximum }) {
            Objects.requireNonNull(value, "clamp arguments must not be null");
            if (value.isAuto()) throw new IllegalArgumentException("clamp arguments must not be auto");
        }
        return new Length("clamp(" + minimum.css + ", " + preferred.css + ", " + maximum.css + ")");
    }

    private static Length unit(double value, String unit) {
        if (Double.isNaN(value) || Double.isInfinite(value))
            throw new IllegalArgumentException("Length must be finite: " + value);
        return new Length(number(value) + unit);
    }

    static String number(double value) {
        if (value == 0) return "0";
        if (value == Math.rint(value) && Math.abs(value) < 1e15) return Long.toString((long) value);
        return Double.toString(value);
    }

    public boolean isAuto() {
        return this == AUTO;
    }

    /** CSS text, for example {@code -40px}, {@code 100%} or {@code auto}. */
    public String toCss() {
        return css;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof Length && css.equals(((Length) other).css);
    }

    @Override
    public int hashCode() {
        return css.hashCode();
    }

    @Override
    public String toString() {
        return css;
    }
}
