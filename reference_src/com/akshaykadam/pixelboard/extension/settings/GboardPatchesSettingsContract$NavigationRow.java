package com.akshaykadam.pixelboard.extension.settings;

public class GboardPatchesSettingsContract$NavigationRow extends GboardPatchesSettingsContract$Row {
    private final Runnable action;
    private final boolean showChevron;
    private final String trailingText;

    public GboardPatchesSettingsContract$NavigationRow(CharSequence p0, String p1, String p2, boolean p3, Runnable p4) {
        new GboardPatchesSettingsContract$NavigationRow(p0, p1, p2, p3, p4, 0, 1);
        return;
    }

    public GboardPatchesSettingsContract$NavigationRow(CharSequence p0, String p1, String p2, boolean p3, Runnable p4, GboardPatchesSettingsContract$PreviewSpec p5) {
        new GboardPatchesSettingsContract$NavigationRow(p0, p1, p2, p3, p4, p5, 1);
        return;
    }

    public GboardPatchesSettingsContract$NavigationRow(CharSequence p0, String p1, String p2, boolean p3, Runnable p4, GboardPatchesSettingsContract$PreviewSpec p5, boolean p6) {
        new GboardPatchesSettingsContract$Row(p0, p1, p3, p5);
        action = p4;
        trailingText = p2;
        showChevron = p6;
        return;
    }

    public GboardPatchesSettingsContract$NavigationRow(CharSequence p0, String p1, String p2, boolean p3, Runnable p4, boolean p5) {
        new GboardPatchesSettingsContract$NavigationRow(p0, p1, p2, p3, p4, 0, p5);
        return;
    }

    public GboardPatchesSettingsContract$NavigationRow(CharSequence p0, String p1, boolean p2, Runnable p3) {
        new GboardPatchesSettingsContract$NavigationRow(p0, p1, 0, p2, p3, 0, 1);
        return;
    }

    public Runnable getAction() {
        return action;
    }

    public String getTrailingText() {
        return trailingText;
    }

    public boolean shouldShowChevron() {
        return showChevron;
    }

}
