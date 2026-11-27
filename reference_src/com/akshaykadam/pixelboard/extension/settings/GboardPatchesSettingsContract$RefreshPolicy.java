package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$RefreshPolicy {
    private static final GboardPatchesSettingsContract$RefreshPolicy NONE;
    private final long intervalMs;
    private final GboardPatchesSettingsContract$RefreshScope scope;

    static <clinit>() {
        new GboardPatchesSettingsContract$RefreshPolicy(0L, v2, GboardPatchesSettingsContract$RefreshScope.NONE);
        NONE = new GboardPatchesSettingsContract$RefreshPolicy(..);
        return;
    }

    public GboardPatchesSettingsContract$RefreshPolicy(long p0, GboardPatchesSettingsContract$RefreshScope p1) {
        new Object();
        Math.max(0L, v1, p0, v4);
        intervalMs = Math.max(..);
        if (if-nez(p1)) goto L_f;
      L_f:
        scope = GboardPatchesSettingsContract$RefreshScope.NONE;
        return;
    }

    public static GboardPatchesSettingsContract$RefreshPolicy fullScreen(long p0) {
        new GboardPatchesSettingsContract$RefreshPolicy(p0, v3, GboardPatchesSettingsContract$RefreshScope.FULL_SCREEN);
        return new GboardPatchesSettingsContract$RefreshPolicy(..);
    }

    public static GboardPatchesSettingsContract$RefreshPolicy liveStatusOnly(long p0) {
        new GboardPatchesSettingsContract$RefreshPolicy(p0, v3, GboardPatchesSettingsContract$RefreshScope.LIVE_STATUS_ONLY);
        return new GboardPatchesSettingsContract$RefreshPolicy(..);
    }

    public static GboardPatchesSettingsContract$RefreshPolicy none() {
        return GboardPatchesSettingsContract$RefreshPolicy.NONE;
    }

    public long getIntervalMs() {
        return intervalMs;
    }

    public GboardPatchesSettingsContract$RefreshScope getScope() {
        return scope;
    }

    public boolean isLiveStatusOnly() {
        if (if-ne(scope, GboardPatchesSettingsContract$RefreshScope.LIVE_STATUS_ONLY)) goto L_8;
      L_8:
      L_9:
        return 0;
    }

}
