package dev.reuise.core;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Immutable configuration for a small, decorative emoji particle burst.
 *
 * <p>Particles are drawn in an absolutely positioned, {@code aria-hidden},
 * {@code pointer-events:none} layer and animate only {@code transform} and
 * {@code opacity}, so the host never changes size. Particle nodes are removed
 * after each burst. No burst plays when reduced motion is requested, while the
 * document is hidden or when the Web Animations API is unavailable.
 *
 * <p>Used by {@code RotatingText} items (see {@link dev.reuise.core.text.RotatingTextItem#burst})
 * and by the frontend {@code dev.reuise.web.frontend.effect.ParticleBurst} player, which can
 * also be called directly, for example from a button click handler.
 */
public final class EmojiBurst {
    /** Point of the target element the particles spread from. */
    public enum Origin { WORD_CENTER, WORD_END }

    public static final int MAX_EMOJI = 12;
    public static final int MAX_COUNT = 24;

    private final List<String> emoji;
    private final int count;
    private final int spreadPixels;
    private final int durationMillis;
    private final double sizeEm;
    private final boolean rise;
    private final Origin origin;

    private EmojiBurst(List<String> emoji, int count, int spreadPixels, int durationMillis, double sizeEm,
            boolean rise, Origin origin) {
        if (emoji == null || emoji.isEmpty()) throw new IllegalArgumentException("EmojiBurst needs at least one emoji");
        if (emoji.size() > MAX_EMOJI) throw new IllegalArgumentException("EmojiBurst supports at most " + MAX_EMOJI + " emoji");
        for (String value : emoji) validateEmoji(value);
        if (count < 1 || count > MAX_COUNT) throw new IllegalArgumentException("count must be between 1 and " + MAX_COUNT);
        if (spreadPixels < 0 || spreadPixels > 400) throw new IllegalArgumentException("spreadPixels must be between 0 and 400");
        if (durationMillis < 50 || durationMillis > 5000) throw new IllegalArgumentException("durationMillis must be between 50 and 5000");
        if (!(sizeEm > 0 && sizeEm <= 4)) throw new IllegalArgumentException("sizeEm must be greater than 0 and at most 4");
        this.emoji = Collections.unmodifiableList(new ArrayList<>(emoji));
        this.count = count;
        this.spreadPixels = spreadPixels;
        this.durationMillis = durationMillis;
        this.sizeEm = sizeEm;
        this.rise = rise;
        this.origin = Objects.requireNonNull(origin, "origin");
    }

    private static void validateEmoji(String value) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException("Emoji must not be empty");
        if (value.length() > 32) throw new IllegalArgumentException("Emoji must be at most 32 characters: " + value);
        for (int i = 0; i < value.length(); i++)
            if (value.charAt(i) < 0x20 || value.charAt(i) == 0x7f)
                throw new IllegalArgumentException("Emoji must not contain control characters");
    }

    /** A burst cycling through the given emoji. Defaults: 7 particles, 60px spread, 900ms, 0.6em, rising, word centre. */
    public static EmojiBurst of(String... emoji) {
        return new EmojiBurst(emoji == null ? null : Arrays.asList(emoji), 7, 60, 900, 0.6, true, Origin.WORD_CENTER);
    }

    public List<String> getEmoji() { return emoji; }
    public int getCount() { return count; }
    public int getSpreadPixels() { return spreadPixels; }
    public int getDurationMillis() { return durationMillis; }
    public double getSizeEm() { return sizeEm; }
    public boolean isRise() { return rise; }
    public Origin getOrigin() { return origin; }

    /** Number of particles, 1 to 24. */
    public EmojiBurst withCount(int value) {
        return new EmojiBurst(emoji, value, spreadPixels, durationMillis, sizeEm, rise, origin);
    }

    /** Maximum distance particles travel from the origin, 0 to 400 pixels. */
    public EmojiBurst withSpreadPixels(int value) {
        return new EmojiBurst(emoji, count, value, durationMillis, sizeEm, rise, origin);
    }

    /** Lifetime of each particle, 50 to 5000 milliseconds. */
    public EmojiBurst withDurationMillis(int value) {
        return new EmojiBurst(emoji, count, spreadPixels, value, sizeEm, rise, origin);
    }

    /** Particle font size relative to the host font size, greater than 0 and at most 4. */
    public EmojiBurst withSizeEm(double value) {
        return new EmojiBurst(emoji, count, spreadPixels, durationMillis, value, rise, origin);
    }

    /** Whether particles drift upward while fading out. */
    public EmojiBurst withRise(boolean value) {
        return new EmojiBurst(emoji, count, spreadPixels, durationMillis, sizeEm, value, origin);
    }

    public EmojiBurst withOrigin(Origin value) {
        return new EmojiBurst(emoji, count, spreadPixels, durationMillis, sizeEm, rise, value);
    }

    /** Compact text form used for markup attributes and option maps; see {@link #decode(String)}. */
    public String encode() {
        StringBuilder out = new StringBuilder();
        out.append(count).append('|').append(spreadPixels).append('|').append(durationMillis).append('|')
                .append(formatSize()).append('|').append(rise ? '1' : '0').append('|')
                .append(origin == Origin.WORD_END ? "end" : "center").append('|');
        for (int i = 0; i < emoji.size(); i++) {
            if (i > 0) out.append(',');
            String value = emoji.get(i);
            for (int c = 0; c < value.length(); c++) {
                char ch = value.charAt(c);
                if (ch == '\\' || ch == '|' || ch == ',') out.append('\\');
                out.append(ch);
            }
        }
        return out.toString();
    }

    private String formatSize() {
        long scaled = Math.round(sizeEm * 1000);
        String whole = Long.toString(scaled / 1000);
        long fraction = scaled % 1000;
        if (fraction == 0) return whole;
        String digits = Long.toString(1000 + fraction).substring(1);
        while (digits.endsWith("0")) digits = digits.substring(0, digits.length() - 1);
        return whole + "." + digits;
    }

    /**
     * Parses {@link #encode()} output.
     *
     * @throws IllegalArgumentException when the value is malformed or out of range
     */
    public static EmojiBurst decode(String value) {
        if (value == null) throw new IllegalArgumentException("EmojiBurst value is missing");
        List<String> fields = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < value.length() && fields.size() < 6; i++) {
            if (value.charAt(i) == '|') {
                fields.add(value.substring(start, i));
                start = i + 1;
            }
        }
        if (fields.size() != 6) throw new IllegalArgumentException("Malformed EmojiBurst: " + value);
        List<String> emoji = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        for (int i = start; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (ch == '\\') {
                if (++i >= value.length()) throw new IllegalArgumentException("Malformed EmojiBurst escape: " + value);
                current.append(value.charAt(i));
            } else if (ch == ',') {
                emoji.add(current.toString());
                current.setLength(0);
            } else if (ch == '|') {
                throw new IllegalArgumentException("Malformed EmojiBurst: " + value);
            } else {
                current.append(ch);
            }
        }
        emoji.add(current.toString());
        String origin = fields.get(5);
        if (!"center".equals(origin) && !"end".equals(origin))
            throw new IllegalArgumentException("Unknown EmojiBurst origin: " + origin);
        String rise = fields.get(4);
        if (!"1".equals(rise) && !"0".equals(rise)) throw new IllegalArgumentException("Malformed EmojiBurst rise: " + rise);
        try {
            return new EmojiBurst(emoji, Integer.parseInt(fields.get(0)), Integer.parseInt(fields.get(1)),
                    Integer.parseInt(fields.get(2)), Double.parseDouble(fields.get(3)), "1".equals(rise),
                    "end".equals(origin) ? Origin.WORD_END : Origin.WORD_CENTER);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Malformed EmojiBurst number: " + value);
        }
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof EmojiBurst)) return false;
        EmojiBurst that = (EmojiBurst) other;
        return count == that.count && spreadPixels == that.spreadPixels && durationMillis == that.durationMillis
                && Double.compare(sizeEm, that.sizeEm) == 0 && rise == that.rise && origin == that.origin
                && emoji.equals(that.emoji);
    }

    @Override
    public int hashCode() {
        return Objects.hash(emoji, count, spreadPixels, durationMillis, sizeEm, rise, origin);
    }

    @Override
    public String toString() {
        return "EmojiBurst[" + encode() + "]";
    }
}
