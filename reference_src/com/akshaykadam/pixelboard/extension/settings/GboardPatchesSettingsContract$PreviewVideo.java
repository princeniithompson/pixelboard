package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$PreviewVideo extends GboardPatchesSettingsContract$PreviewMedia {
    private final String assetPath;

    private GboardPatchesSettingsContract$PreviewVideo(String p0, String p1) {
        new GboardPatchesSettingsContract$PreviewMedia(p1);
        assetPath = p0;
        return;
    }

    public static GboardPatchesSettingsContract$PreviewVideo fromAsset(String p0, String p1) {
        new GboardPatchesSettingsContract$PreviewVideo(p0, p1);
        return new GboardPatchesSettingsContract$PreviewVideo(..);
    }

    public String getAssetPath() {
        return assetPath;
    }

}
