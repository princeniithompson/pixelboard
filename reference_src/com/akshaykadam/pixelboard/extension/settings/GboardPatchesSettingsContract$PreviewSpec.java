package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$PreviewSpec {
    private final GboardPatchesSettingsContract$PreviewLayout layout;
    private final List mediaItems;
    private final String message;
    private final String title;

    public GboardPatchesSettingsContract$PreviewSpec(String p0, String p1, GboardPatchesSettingsContract$PreviewLayout p2, List p3) {
        new Object();
        title = p0;
        message = p1;
        layout = p2;
        new ArrayList(p3);
        Collections.unmodifiableList(new ArrayList(..));
        mediaItems = Collections.unmodifiableList(..);
        return;
    }

    public GboardPatchesSettingsContract$PreviewSpec(String p0, String p1, GboardPatchesSettingsContract$PreviewLayout p2, GboardPatchesSettingsContract$PreviewMedia[] p3) {
        Arrays.asList(p3);
        new GboardPatchesSettingsContract$PreviewSpec(p0, p1, p2, Arrays.asList(..));
        return;
    }

    public GboardPatchesSettingsContract$PreviewSpec(String p0, String p1, List p2) {
        new GboardPatchesSettingsContract$PreviewSpec(p0, p1, GboardPatchesSettingsContract$PreviewLayout.SIDE_BY_SIDE, p2);
        return;
    }

    public GboardPatchesSettingsContract$PreviewSpec(String p0, String p1, GboardPatchesSettingsContract$PreviewMedia[] p2) {
        Arrays.asList(p2);
        new GboardPatchesSettingsContract$PreviewSpec(p0, p1, GboardPatchesSettingsContract$PreviewLayout.SIDE_BY_SIDE, Arrays.asList(..));
        return;
    }

    public GboardPatchesSettingsContract$PreviewLayout getLayout() {
        return layout;
    }

    public List getMediaItems() {
        return mediaItems;
    }

    public String getMessage() {
        return message;
    }

    public String getTitle() {
        return title;
    }

}
