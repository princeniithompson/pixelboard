package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$OfflineSpeechLanguages$Status extends Enum {
    private static final GboardPatchesSettingsContract$OfflineSpeechLanguages$Status[] $VALUES;
    public static final GboardPatchesSettingsContract$OfflineSpeechLanguages$Status AVAILABLE;
    public static final GboardPatchesSettingsContract$OfflineSpeechLanguages$Status ERROR;
    public static final GboardPatchesSettingsContract$OfflineSpeechLanguages$Status LOADING;
    public static final GboardPatchesSettingsContract$OfflineSpeechLanguages$Status UNAVAILABLE;
    public static final GboardPatchesSettingsContract$OfflineSpeechLanguages$Status UNSUPPORTED;

    private static GboardPatchesSettingsContract$OfflineSpeechLanguages$Status[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status("LOADING", 0);
        LOADING = new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status(..);
        new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status("AVAILABLE", 1);
        AVAILABLE = new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status(..);
        new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status("UNSUPPORTED", 2);
        UNSUPPORTED = new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status(..);
        new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status("UNAVAILABLE", 3);
        UNAVAILABLE = new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status(..);
        new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status("ERROR", 4);
        ERROR = new GboardPatchesSettingsContract$OfflineSpeechLanguages$Status(..);
        GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.$values();
        $VALUES = GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.$values(..);
        return;
    }

    private GboardPatchesSettingsContract$OfflineSpeechLanguages$Status(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsContract$OfflineSpeechLanguages$Status valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsContract$OfflineSpeechLanguages$Status[] values() {
        GboardPatchesSettingsContract$OfflineSpeechLanguages$Status[].clone();
        return GboardPatchesSettingsContract$OfflineSpeechLanguages$Status[].clone(..);
    }

}
