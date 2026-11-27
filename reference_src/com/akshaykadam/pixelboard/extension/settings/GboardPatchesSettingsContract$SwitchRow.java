package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$SwitchRow extends GboardPatchesSettingsContract$Row {
    private final boolean checked;
    private final GboardPatchesSettingsContract$ToggleAction toggleAction;

    public GboardPatchesSettingsContract$SwitchRow(CharSequence p0, String p1, boolean p2, boolean p3, GboardPatchesSettingsContract$ToggleAction p4) {
        new GboardPatchesSettingsContract$SwitchRow(p0, p1, p2, p3, p4, 0);
        return;
    }

    public GboardPatchesSettingsContract$SwitchRow(CharSequence p0, String p1, boolean p2, boolean p3, GboardPatchesSettingsContract$ToggleAction p4, GboardPatchesSettingsContract$PreviewSpec p5) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2, p5);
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
