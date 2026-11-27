package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$StatusTone extends Enum {
    private static final GboardPatchesSettingsContract$StatusTone[] $VALUES;
    public static final GboardPatchesSettingsContract$StatusTone INFO;
    public static final GboardPatchesSettingsContract$StatusTone NEUTRAL;
    public static final GboardPatchesSettingsContract$StatusTone WARNING;

    private static GboardPatchesSettingsContract$StatusTone[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsContract$StatusTone("NEUTRAL", 0);
        NEUTRAL = new GboardPatchesSettingsContract$StatusTone(..);
        new GboardPatchesSettingsContract$StatusTone("INFO", 1);
        INFO = new GboardPatchesSettingsContract$StatusTone(..);
        new GboardPatchesSettingsContract$StatusTone("WARNING", 2);
        WARNING = new GboardPatchesSettingsContract$StatusTone(..);
        GboardPatchesSettingsContract$StatusTone.$values();
        $VALUES = GboardPatchesSettingsContract$StatusTone.$values(..);
        return;
    }

    private GboardPatchesSettingsContract$StatusTone(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsContract$StatusTone valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsContract$StatusTone.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsContract$StatusTone[] values() {
        GboardPatchesSettingsContract$StatusTone[].clone();
        return GboardPatchesSettingsContract$StatusTone[].clone(..);
    }

}
