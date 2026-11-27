package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$ActionRow extends GboardPatchesSettingsContract$Row {
    private final Runnable action;
    private final boolean showChevron;

    public GboardPatchesSettingsContract$ActionRow(CharSequence p0, String p1, boolean p2, Runnable p3) {
        new GboardPatchesSettingsContract$ActionRow(p0, p1, p2, 1, p3, 0);
        return;
    }

    public GboardPatchesSettingsContract$ActionRow(CharSequence p0, String p1, boolean p2, Runnable p3, GboardPatchesSettingsContract$PreviewSpec p4) {
        new GboardPatchesSettingsContract$ActionRow(p0, p1, p2, 1, p3, p4);
        return;
    }

    public GboardPatchesSettingsContract$ActionRow(CharSequence p0, String p1, boolean p2, boolean p3, Runnable p4) {
        new GboardPatchesSettingsContract$ActionRow(p0, p1, p2, p3, p4, 0);
        return;
    }

    public GboardPatchesSettingsContract$ActionRow(CharSequence p0, String p1, boolean p2, boolean p3, Runnable p4, GboardPatchesSettingsContract$PreviewSpec p5) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2, p5);
        action = p4;
        showChevron = p3;
        return;
    }

    public Runnable getAction() {
        return action;
    }

    public boolean shouldShowChevron() {
        return showChevron;
    }

}
