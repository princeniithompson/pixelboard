package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$RefreshScope extends Enum {
    private static final GboardPatchesSettingsContract$RefreshScope[] $VALUES;
    public static final GboardPatchesSettingsContract$RefreshScope FULL_SCREEN;
    public static final GboardPatchesSettingsContract$RefreshScope LIVE_STATUS_ONLY;
    public static final GboardPatchesSettingsContract$RefreshScope NONE;

    private static GboardPatchesSettingsContract$RefreshScope[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsContract$RefreshScope("NONE", 0);
        NONE = new GboardPatchesSettingsContract$RefreshScope(..);
        new GboardPatchesSettingsContract$RefreshScope("FULL_SCREEN", 1);
        FULL_SCREEN = new GboardPatchesSettingsContract$RefreshScope(..);
        new GboardPatchesSettingsContract$RefreshScope("LIVE_STATUS_ONLY", 2);
        LIVE_STATUS_ONLY = new GboardPatchesSettingsContract$RefreshScope(..);
        GboardPatchesSettingsContract$RefreshScope.$values();
        $VALUES = GboardPatchesSettingsContract$RefreshScope.$values(..);
        return;
    }

    private GboardPatchesSettingsContract$RefreshScope(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsContract$RefreshScope valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsContract$RefreshScope.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsContract$RefreshScope[] values() {
        GboardPatchesSettingsContract$RefreshScope[].clone();
        return GboardPatchesSettingsContract$RefreshScope[].clone(..);
    }

}
