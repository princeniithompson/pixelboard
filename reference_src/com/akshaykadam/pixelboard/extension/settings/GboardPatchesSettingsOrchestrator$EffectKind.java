package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsOrchestrator$EffectKind extends Enum {
    private static final GboardPatchesSettingsOrchestrator$EffectKind[] $VALUES;
    public static final GboardPatchesSettingsOrchestrator$EffectKind APPLY_RECOVERY;
    public static final GboardPatchesSettingsOrchestrator$EffectKind APPLY_RENDER;
    public static final GboardPatchesSettingsOrchestrator$EffectKind CANCEL_PENDING_RENDER;
    public static final GboardPatchesSettingsOrchestrator$EffectKind CANCEL_REFRESH;
    public static final GboardPatchesSettingsOrchestrator$EffectKind EXECUTE_INTENT;
    public static final GboardPatchesSettingsOrchestrator$EffectKind EXIT;
    public static final GboardPatchesSettingsOrchestrator$EffectKind REFRESH_DEPENDENCIES;
    public static final GboardPatchesSettingsOrchestrator$EffectKind REQUEST_RENDER;
    public static final GboardPatchesSettingsOrchestrator$EffectKind SCHEDULE_REFRESH;
    public static final GboardPatchesSettingsOrchestrator$EffectKind SCROLL_TO_TOP;
    public static final GboardPatchesSettingsOrchestrator$EffectKind SHOW_FATAL;

    private static GboardPatchesSettingsOrchestrator$EffectKind[] $values() {
        return v0;
    }

    static <clinit>() {
        new GboardPatchesSettingsOrchestrator$EffectKind("REQUEST_RENDER", 0);
        REQUEST_RENDER = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("APPLY_RENDER", 1);
        APPLY_RENDER = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("APPLY_RECOVERY", 2);
        APPLY_RECOVERY = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("REFRESH_DEPENDENCIES", 3);
        REFRESH_DEPENDENCIES = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("SCROLL_TO_TOP", 4);
        SCROLL_TO_TOP = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("SCHEDULE_REFRESH", 5);
        SCHEDULE_REFRESH = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("CANCEL_REFRESH", 6);
        CANCEL_REFRESH = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("CANCEL_PENDING_RENDER", 7);
        CANCEL_PENDING_RENDER = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("EXECUTE_INTENT", 8);
        EXECUTE_INTENT = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("EXIT", 9);
        EXIT = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        new GboardPatchesSettingsOrchestrator$EffectKind("SHOW_FATAL", 10);
        SHOW_FATAL = new GboardPatchesSettingsOrchestrator$EffectKind(..);
        GboardPatchesSettingsOrchestrator$EffectKind.$values();
        $VALUES = GboardPatchesSettingsOrchestrator$EffectKind.$values(..);
        return;
    }

    private GboardPatchesSettingsOrchestrator$EffectKind(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static GboardPatchesSettingsOrchestrator$EffectKind valueOf(String p0) {
        Enum.valueOf(GboardPatchesSettingsOrchestrator$EffectKind.class, p0);
        return Enum.valueOf(..);
    }

    public static GboardPatchesSettingsOrchestrator$EffectKind[] values() {
        GboardPatchesSettingsOrchestrator$EffectKind[].clone();
        return GboardPatchesSettingsOrchestrator$EffectKind[].clone(..);
    }

}
