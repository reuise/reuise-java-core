package dev.reuise.core.menu;

/** Rendering layer for a MenuButton popup. */
public enum PopupLayer {
    /** Keeps the popup in its existing containing block. */
    INLINE,
    /** Uses the browser popover top layer without moving the popup's DOM nodes. */
    TOP
}
