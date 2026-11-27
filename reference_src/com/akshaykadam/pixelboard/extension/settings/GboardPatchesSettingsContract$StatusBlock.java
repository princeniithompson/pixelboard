package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$StatusBlock {
    private final String summary;
    private final String title;
    private final GboardPatchesSettingsContract$StatusTone tone;

    public GboardPatchesSettingsContract$StatusBlock(String p0, String p1) {
        new GboardPatchesSettingsContract$StatusBlock(p0, p1, GboardPatchesSettingsContract$StatusTone.NEUTRAL);
        return;
    }

    public GboardPatchesSettingsContract$StatusBlock(String p0, String p1, GboardPatchesSettingsContract$StatusTone p2) {
        new Object();
        title = p0;
        summary = p1;
        if (if-nez(p2)) goto L_b;
      L_b:
        tone = GboardPatchesSettingsContract$StatusTone.NEUTRAL;
        return;
    }

    public String getSummary() {
        return summary;
    }

    public String getTitle() {
        return title;
    }

    public GboardPatchesSettingsContract$StatusTone getTone() {
        return tone;
    }

}
