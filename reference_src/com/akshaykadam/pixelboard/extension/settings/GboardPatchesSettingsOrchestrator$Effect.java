package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsOrchestrator$Effect {
    private final long delayMs;
    private final Object feature;
    private final int generation;
    private final GboardPatchesSettingsOrchestrator$EffectKind kind;
    private final Object payload;

    private GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind p0, int p1, Object p2, long p3) {
        new GboardPatchesSettingsOrchestrator$Effect(p0, p1, p2, p3, v5, 0);
        return;
    }

    GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind p0, int p1, Object p2, long p3, GboardPatchesSettingsOrchestrator-IA p4) {
        new GboardPatchesSettingsOrchestrator$Effect(p0, p1, p2, p3, v5);
        return;
    }

    private GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind p0, int p1, Object p2, long p3, Object p4) {
        new Object();
        kind = p0;
        generation = p1;
        feature = p2;
        delayMs = p3;
        payload = p4;
        return;
    }

    GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind p0, int p1, Object p2, long p3, Object p4, GboardPatchesSettingsOrchestrator-IA p5) {
        new GboardPatchesSettingsOrchestrator$Effect(p0, p1, p2, p3, v5, p4);
        return;
    }

    public long getDelayMs() {
        return delayMs;
    }

    public Object getFeature() {
        return feature;
    }

    public int getGeneration() {
        return generation;
    }

    public GboardPatchesSettingsOrchestrator$EffectKind getKind() {
        return kind;
    }

    public Object getPayload() {
        return payload;
    }

}
