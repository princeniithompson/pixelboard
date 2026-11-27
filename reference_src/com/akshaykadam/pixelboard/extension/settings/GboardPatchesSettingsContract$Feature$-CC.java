package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$Feature$-CC {
    public static List $default$getNavigationChildren(GboardPatchesSettingsContract$Feature p0) {
        return Collections.EMPTY_LIST;
    }

    public static boolean $default$isAvailable(GboardPatchesSettingsContract$Feature p0, Context p1) {
        return 1;
    }

    public static void $default$onHidden(GboardPatchesSettingsContract$Feature p0, GboardPatchesSettingsContract$FeatureHost p1) {
        return;
    }

    public static void $default$onVisible(GboardPatchesSettingsContract$Feature p0, GboardPatchesSettingsContract$FeatureHost p1) {
        return;
    }

    public static void $default$openRootEntry(GboardPatchesSettingsContract$Feature p0, GboardPatchesSettingsContract$FeatureHost p1) {
        GboardPatchesSettingsContract.openFeature(p1, p0);
        return;
    }

    public static boolean $default$requiresOfflineSpeechLanguages(GboardPatchesSettingsContract$Feature p0) {
        return 0;
    }

}
