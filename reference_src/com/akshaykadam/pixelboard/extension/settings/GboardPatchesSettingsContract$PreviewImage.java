package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$PreviewImage extends GboardPatchesSettingsContract$PreviewMedia {
    private final String assetPath;

    public GboardPatchesSettingsContract$PreviewImage(String p0, String p1) {
        new GboardPatchesSettingsContract$PreviewMedia(p1);
        assetPath = p0;
        return;
    }

    public String getAssetPath() {
        return assetPath;
    }

}
