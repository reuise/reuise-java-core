package dev.reuise.core.text;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import dev.reuise.core.EmojiBurst;

/**
 * Typed builder for {@code RotatingText} items, which are stored as maps with the keys
 * {@code text}, {@code color} and {@code burst}.
 *
 * <pre>{@code
 * options.setItems(RotatingTextItem.list(
 *     RotatingTextItem.of("Engaging.").color("#007d8b").burst(EmojiBurst.of("\uD83C\uDF89", "\uD83D\uDCAC")),
 *     RotatingTextItem.of("Powerful.").color("#148373").burst(EmojiBurst.of("\u26A1", "\uD83D\uDE80"))));
 * }</pre>
 */
public final class RotatingTextItem {
    public static final String TEXT = "text";
    public static final String COLOR = "color";
    public static final String BURST = "burst";

    private final String text;
    private final String color;
    private final EmojiBurst burst;

    private RotatingTextItem(String text, String color, EmojiBurst burst) {
        this.text = Objects.requireNonNull(text, "text");
        this.color = color;
        this.burst = burst;
    }

    public static RotatingTextItem of(String text) {
        return new RotatingTextItem(text, null, null);
    }

    /** Text colour: hex, a CSS named colour, or a colour/var() function. */
    public RotatingTextItem color(String value) {
        return new RotatingTextItem(text, value, burst);
    }

    /**
     * Plays the burst each time this item becomes visible by rotation; never for the initially
     * displayed item, while hidden, off screen, or under reduced motion.
     */
    public RotatingTextItem burst(EmojiBurst value) {
        return new RotatingTextItem(text, color, value);
    }

    public String getText() { return text; }
    public String getColor() { return color; }
    public EmojiBurst getBurst() { return burst; }

    public Map<String, String> toMap() {
        Map<String, String> map = new HashMap<>();
        map.put(TEXT, text);
        if (color != null) map.put(COLOR, color);
        if (burst != null) map.put(BURST, burst.encode());
        return map;
    }

    public static List<Map<String, String>> list(RotatingTextItem... items) {
        List<Map<String, String>> list = new ArrayList<>();
        if (items != null) for (RotatingTextItem item : items) list.add(Objects.requireNonNull(item, "item").toMap());
        return list;
    }
}
