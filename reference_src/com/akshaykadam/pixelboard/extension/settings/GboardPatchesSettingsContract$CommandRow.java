package com.akshaykadam.pixelboard.extension.settings;

public class GboardPatchesSettingsContract$CommandRow extends GboardPatchesSettingsContract$Row {
    private final Runnable action;
    private final boolean animating;
    private final Drawable iconDrawable;

    public GboardPatchesSettingsContract$CommandRow(CharSequence p0, String p1, boolean p2, Runnable p3) {
        new GboardPatchesSettingsContract$CommandRow(p0, p1, p2, p3, 0, 0, 0);
        return;
    }

    public GboardPatchesSettingsContract$CommandRow(CharSequence p0, String p1, boolean p2, Runnable p3, GboardPatchesSettingsContract$PreviewSpec p4) {
        new GboardPatchesSettingsContract$CommandRow(p0, p1, p2, p3, p4, 0, 0);
        return;
    }

    public GboardPatchesSettingsContract$CommandRow(CharSequence p0, String p1, boolean p2, Runnable p3, GboardPatchesSettingsContract$PreviewSpec p4, Drawable p5) {
        new GboardPatchesSettingsContract$CommandRow(p0, p1, p2, p3, p4, p5, 0);
        return;
    }

    public GboardPatchesSettingsContract$CommandRow(CharSequence p0, String p1, boolean p2, Runnable p3, GboardPatchesSettingsContract$PreviewSpec p4, Drawable p5, boolean p6) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2, p4);
        action = p3;
        iconDrawable = p5;
        animating = p6;
        return;
    }

    public Runnable getAction() {
        return action;
    }

    public Drawable getIconDrawable() {
        return iconDrawable;
    }

    public boolean isAnimating() {
        return animating;
    }

}
