package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsOrchestrator$Event {
    private final Object feature;
    private final int generation;
    private final GboardPatchesSettingsOrchestrator$Event$Kind kind;
    private final List path;
    private final Object payload;
    private final long refreshIntervalMs;

    static Object -$$Nest$fgetfeature(GboardPatchesSettingsOrchestrator$Event p0) {
        return feature;
    }

    static int -$$Nest$fgetgeneration(GboardPatchesSettingsOrchestrator$Event p0) {
        return generation;
    }

    static GboardPatchesSettingsOrchestrator$Event$Kind -$$Nest$fgetkind(GboardPatchesSettingsOrchestrator$Event p0) {
        return kind;
    }

    static List -$$Nest$fgetpath(GboardPatchesSettingsOrchestrator$Event p0) {
        return path;
    }

    static Object -$$Nest$fgetpayload(GboardPatchesSettingsOrchestrator$Event p0) {
        return payload;
    }

    static long -$$Nest$fgetrefreshIntervalMs(GboardPatchesSettingsOrchestrator$Event p0) {
        return refreshIntervalMs;
    }

    private GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind p0, Object p1, List p2, int p3, long p4) {
        new GboardPatchesSettingsOrchestrator$Event(p0, p1, p2, p3, p4, v6, 0);
        return;
    }

    private GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind p0, Object p1, List p2, int p3, long p4, Object p5) {
        new Object();
        kind = p0;
        feature = p1;
        path = p2;
        generation = p3;
        refreshIntervalMs = p4;
        payload = p5;
        return;
    }

    public static GboardPatchesSettingsOrchestrator$Event back() {
        GboardPatchesSettingsOrchestrator$Event.simple(GboardPatchesSettingsOrchestrator$Event$Kind.BACK);
        return GboardPatchesSettingsOrchestrator$Event.simple(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event fatal() {
        GboardPatchesSettingsOrchestrator$Event.simple(GboardPatchesSettingsOrchestrator$Event$Kind.FATAL);
        return GboardPatchesSettingsOrchestrator$Event.simple(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event featureIntent(Object p0) {
        Collections.emptyList();
        new GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind.FEATURE_INTENT, 0, Collections.emptyList(..), 0, 0L, v6, p0);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event modalDismissed() {
        GboardPatchesSettingsOrchestrator$Event.simple(GboardPatchesSettingsOrchestrator$Event$Kind.MODAL_DISMISSED);
        return GboardPatchesSettingsOrchestrator$Event.simple(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event modalShown() {
        GboardPatchesSettingsOrchestrator$Event.simple(GboardPatchesSettingsOrchestrator$Event$Kind.MODAL_SHOWN);
        return GboardPatchesSettingsOrchestrator$Event.simple(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event open(Object p0) {
        Collections.emptyList();
        new GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind.OPEN, p0, Collections.emptyList(..), 0, 0L, v6);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event pause() {
        GboardPatchesSettingsOrchestrator$Event.simple(GboardPatchesSettingsOrchestrator$Event$Kind.PAUSE);
        return GboardPatchesSettingsOrchestrator$Event.simple(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event recoveryFailed(int p0) {
        Collections.emptyList();
        new GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind.RECOVERY_FAILED, 0, Collections.emptyList(..), p0, 0L, v6);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event recoveryReady(int p0, long p1) {
        Collections.emptyList();
        new GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind.RECOVERY_READY, 0, Collections.emptyList(..), p0, p1, v6);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event renderFailed(int p0) {
        Collections.emptyList();
        new GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind.RENDER_FAILED, 0, Collections.emptyList(..), p0, 0L, v6);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event renderReady(int p0, long p1) {
        Collections.emptyList();
        new GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind.RENDER_READY, 0, Collections.emptyList(..), p0, p1, v6);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event replacePath(List p0) {
        if (if-nez(p0)) goto L_8;
        Collections.emptyList();
      L_8:
        new ArrayList(Collections.emptyList(..));
      L_e:
        new GboardPatchesSettingsOrchestrator$Event(GboardPatchesSettingsOrchestrator$Event$Kind.REPLACE_PATH, 0, new ArrayList(..), 0, 0L, v7);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event requestRender() {
        GboardPatchesSettingsOrchestrator$Event.simple(GboardPatchesSettingsOrchestrator$Event$Kind.REQUEST_RENDER);
        return GboardPatchesSettingsOrchestrator$Event.simple(..);
    }

    public static GboardPatchesSettingsOrchestrator$Event resume() {
        GboardPatchesSettingsOrchestrator$Event.simple(GboardPatchesSettingsOrchestrator$Event$Kind.RESUME);
        return GboardPatchesSettingsOrchestrator$Event.simple(..);
    }

    private static GboardPatchesSettingsOrchestrator$Event simple(GboardPatchesSettingsOrchestrator$Event$Kind p0) {
        Collections.emptyList();
        new GboardPatchesSettingsOrchestrator$Event(p0, 0, Collections.emptyList(..), 0, 0L, v6);
        return new GboardPatchesSettingsOrchestrator$Event(..);
    }

}
