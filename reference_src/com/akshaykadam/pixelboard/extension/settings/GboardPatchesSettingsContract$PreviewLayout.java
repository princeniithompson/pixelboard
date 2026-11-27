package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$PreviewLayout extends Enum {
    private static final GboardPatchesSettingsContract$PreviewLayout[] $VALUES;
    public static final GboardPatchesSettingsContract$PreviewLayout SIDE_BY_SIDE;
    public static final GboardPatchesSettingsContract$PreviewLayout STACKED;

    private static GboardPatchesSettingsContract$PreviewLayout[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsContract$PreviewLayout("SIDE_BY_SIDE", 0);
        SIDE_BY_SIDE = new GboardPatchesSettingsContract$PreviewLayout(..);
        new GboardPatchesSettingsContract$PreviewLayout("STACKED", 1);
        STACKED = new GboardPatchesSettingsContract$PreviewLayout(..);
        GboardPatchesSettingsContract$PreviewLayout.$values();
        $VALUES = GboardPatchesSettingsContract$PreviewLayout.$values(..);
        return;
    }

    private GboardPatchesSettingsContract$PreviewLayout(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsContract$PreviewLayout valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsContract$PreviewLayout.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsContract$PreviewLayout[] values() {
        GboardPatchesSettingsContract$PreviewLayout[].clone();
        return GboardPatchesSettingsContract$PreviewLayout[].clone(..);
    }

}
