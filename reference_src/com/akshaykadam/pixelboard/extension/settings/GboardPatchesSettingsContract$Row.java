package com.akshaykadam.pixelboard.extension.settings;

public abstract class GboardPatchesSettingsContract$Row {
    private final String badge;
    private final boolean enabled;
    private final GboardPatchesSettingsContract$PreviewSpec previewSpec;
    private final String summary;
    private final CharSequence title;

    protected GboardPatchesSettingsContract$Row(CharSequence p0, String p1, boolean p2) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2, 0, 0);
        return;
    }

    protected GboardPatchesSettingsContract$Row(CharSequence p0, String p1, boolean p2, GboardPatchesSettingsContract$PreviewSpec p3) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2, p3, 0);
        return;
    }

    protected GboardPatchesSettingsContract$Row(CharSequence p0, String p1, boolean p2, GboardPatchesSettingsContract$PreviewSpec p3, String p4) {
        new Object();
        title = p0;
        summary = p1;
        enabled = p2;
        previewSpec = p3;
        badge = p4;
        return;
    }

    public String getBadge() {
        return badge;
    }

    public GboardPatchesSettingsContract$PreviewSpec getPreviewSpec() {
        return previewSpec;
    }

    public String getSummary() {
        return summary;
    }

    public CharSequence getTitle() {
        return title;
    }

    public boolean isEnabled() {
        return enabled;
    }

}
