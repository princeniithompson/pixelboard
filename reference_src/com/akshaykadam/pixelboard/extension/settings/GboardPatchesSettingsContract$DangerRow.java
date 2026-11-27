package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$DangerRow extends GboardPatchesSettingsContract$CommandRow {
    private final String confirmMessage;
    private final String confirmTitle;

    public GboardPatchesSettingsContract$DangerRow(CharSequence p0, String p1, boolean p2, Runnable p3, String p4, String p5) {
        new GboardPatchesSettingsContract$CommandRow(p0, p1, p2, p3);
        confirmTitle = p4;
        confirmMessage = p5;
        return;
    }

    public String getConfirmMessage() {
        return confirmMessage;
    }

    public String getConfirmTitle() {
        return confirmTitle;
    }

}
