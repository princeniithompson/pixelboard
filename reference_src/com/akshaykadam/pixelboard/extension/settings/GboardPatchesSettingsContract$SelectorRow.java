package com.akshaykadam.pixelboard.extension.settings;

public class GboardPatchesSettingsContract$SelectorRow extends GboardPatchesSettingsContract$Row {
    private final Runnable action;
    private final String currentValue;

    public GboardPatchesSettingsContract$SelectorRow(CharSequence p0, String p1, String p2, boolean p3, Runnable p4) {
        new GboardPatchesSettingsContract$SelectorRow(p0, p1, p2, p3, p4, 0);
        return;
    }

    public GboardPatchesSettingsContract$SelectorRow(CharSequence p0, String p1, String p2, boolean p3, Runnable p4, GboardPatchesSettingsContract$PreviewSpec p5) {
        new GboardPatchesSettingsContract$Row(p0, p1, p3, p5);
        currentValue = p2;
        action = p4;
        return;
    }

    public Runnable getAction() {
        return action;
    }

    public String getCurrentValue() {
        return currentValue;
    }

}
