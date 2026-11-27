package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$PanelStyle extends Enum {
    private static final GboardPatchesSettingsContract$PanelStyle[] $VALUES;
    public static final GboardPatchesSettingsContract$PanelStyle CARD;
    public static final GboardPatchesSettingsContract$PanelStyle FLAT;

    private static GboardPatchesSettingsContract$PanelStyle[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsContract$PanelStyle("CARD", 0);
        CARD = new GboardPatchesSettingsContract$PanelStyle(..);
        new GboardPatchesSettingsContract$PanelStyle("FLAT", 1);
        FLAT = new GboardPatchesSettingsContract$PanelStyle(..);
        GboardPatchesSettingsContract$PanelStyle.$values();
        $VALUES = GboardPatchesSettingsContract$PanelStyle.$values(..);
        return;
    }

    private GboardPatchesSettingsContract$PanelStyle(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsContract$PanelStyle valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsContract$PanelStyle.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsContract$PanelStyle[] values() {
        GboardPatchesSettingsContract$PanelStyle[].clone();
        return GboardPatchesSettingsContract$PanelStyle[].clone(..);
    }

}
