package com.akshaykadam.pixelboard.extension.settings;

public class GboardPatchesSettingsContract$ToggleRow extends GboardPatchesSettingsContract$Row {
    private final boolean checked;
    private final GboardPatchesSettingsContract$ToggleAction toggleAction;

    public GboardPatchesSettingsContract$ToggleRow(CharSequence p0, String p1, String p2, boolean p3, boolean p4, GboardPatchesSettingsContract$ToggleAction p5) {
        new GboardPatchesSettingsContract$ToggleRow(p0, p1, p3, p4, p5, 0, p2);
        return;
    }

    public GboardPatchesSettingsContract$ToggleRow(CharSequence p0, String p1, boolean p2, boolean p3, GboardPatchesSettingsContract$ToggleAction p4) {
        new GboardPatchesSettingsContract$ToggleRow(p0, p1, p2, p3, p4, 0, 0);
        return;
    }

    public GboardPatchesSettingsContract$ToggleRow(CharSequence p0, String p1, boolean p2, boolean p3, GboardPatchesSettingsContract$ToggleAction p4, GboardPatchesSettingsContract$PreviewSpec p5) {
        new GboardPatchesSettingsContract$ToggleRow(p0, p1, p2, p3, p4, p5, 0);
        return;
    }

    public GboardPatchesSettingsContract$ToggleRow(CharSequence p0, String p1, boolean p2, boolean p3, GboardPatchesSettingsContract$ToggleAction p4, GboardPatchesSettingsContract$PreviewSpec p5, String p6) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2, p5, p6);
        checked = p3;
        toggleAction = p4;
        return;
    }

    public GboardPatchesSettingsContract$ToggleAction getToggleAction() {
        return toggleAction;
    }

    public boolean isChecked() {
        return checked;
    }

}
