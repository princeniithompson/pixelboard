package com.akshaykadam.pixelboard.extension.settings;

final class GboardPatchesSettingsOrchestrator$Event$Kind extends Enum {
    private static final GboardPatchesSettingsOrchestrator$Event$Kind[] $VALUES;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind BACK;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind FATAL;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind FEATURE_INTENT;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind MODAL_DISMISSED;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind MODAL_SHOWN;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind OPEN;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind PAUSE;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind RECOVERY_FAILED;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind RECOVERY_READY;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind RENDER_FAILED;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind RENDER_READY;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind REPLACE_PATH;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind REQUEST_RENDER;
    public static final GboardPatchesSettingsOrchestrator$Event$Kind RESUME;

    private static GboardPatchesSettingsOrchestrator$Event$Kind[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsOrchestrator$Event$Kind("RESUME", 0);
        RESUME = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("PAUSE", 1);
        PAUSE = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("REQUEST_RENDER", 2);
        REQUEST_RENDER = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("OPEN", 3);
        OPEN = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("REPLACE_PATH", 4);
        REPLACE_PATH = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("BACK", 5);
        BACK = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("RENDER_READY", 6);
        RENDER_READY = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("RENDER_FAILED", 7);
        RENDER_FAILED = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("RECOVERY_READY", 8);
        RECOVERY_READY = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("RECOVERY_FAILED", 9);
        RECOVERY_FAILED = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("FATAL", 10);
        FATAL = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("FEATURE_INTENT", 11);
        FEATURE_INTENT = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("MODAL_SHOWN", 12);
        MODAL_SHOWN = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        new GboardPatchesSettingsOrchestrator$Event$Kind("MODAL_DISMISSED", 13);
        MODAL_DISMISSED = new GboardPatchesSettingsOrchestrator$Event$Kind(..);
        GboardPatchesSettingsOrchestrator$Event$Kind.$values();
        $VALUES = GboardPatchesSettingsOrchestrator$Event$Kind.$values(..);
        return;
    }

    private GboardPatchesSettingsOrchestrator$Event$Kind(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsOrchestrator$Event$Kind valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsOrchestrator$Event$Kind.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event$Kind[] values() {
        GboardPatchesSettingsOrchestrator$Event$Kind[].clone();
        return GboardPatchesSettingsOrchestrator$Event$Kind[].clone(..);
    }

}
