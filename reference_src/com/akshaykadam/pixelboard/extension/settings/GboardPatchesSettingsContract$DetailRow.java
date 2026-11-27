package com.akshaykadam.pixelboard.extension.settings;

public class GboardPatchesSettingsContract$DetailRow extends GboardPatchesSettingsContract$Row {
    private final boolean monospace;

    public GboardPatchesSettingsContract$DetailRow(CharSequence p0, String p1, boolean p2) {
        new GboardPatchesSettingsContract$DetailRow(p0, p1, p2, 0);
        return;
    }

    public GboardPatchesSettingsContract$DetailRow(CharSequence p0, String p1, boolean p2, boolean p3) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2);
        monospace = p3;
        return;
    }

    public boolean isMonospace() {
        return monospace;
    }

}
