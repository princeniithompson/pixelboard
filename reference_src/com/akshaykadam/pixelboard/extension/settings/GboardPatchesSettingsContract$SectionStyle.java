package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$SectionStyle extends Enum {
    private static final GboardPatchesSettingsContract$SectionStyle[] $VALUES;
    public static final GboardPatchesSettingsContract$SectionStyle ADVANCED;
    public static final GboardPatchesSettingsContract$SectionStyle CHANGELOG;
    public static final GboardPatchesSettingsContract$SectionStyle DEFAULT;

    private static GboardPatchesSettingsContract$SectionStyle[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsContract$SectionStyle("DEFAULT", 0);
        DEFAULT = new GboardPatchesSettingsContract$SectionStyle(..);
        new GboardPatchesSettingsContract$SectionStyle("ADVANCED", 1);
        ADVANCED = new GboardPatchesSettingsContract$SectionStyle(..);
        new GboardPatchesSettingsContract$SectionStyle("CHANGELOG", 2);
        CHANGELOG = new GboardPatchesSettingsContract$SectionStyle(..);
        GboardPatchesSettingsContract$SectionStyle.$values();
        $VALUES = GboardPatchesSettingsContract$SectionStyle.$values(..);
        return;
    }

    private GboardPatchesSettingsContract$SectionStyle(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsContract$SectionStyle valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsContract$SectionStyle.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsContract$SectionStyle[] values() {
        GboardPatchesSettingsContract$SectionStyle[].clone();
        return GboardPatchesSettingsContract$SectionStyle[].clone(..);
    }

}
