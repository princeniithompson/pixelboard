package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsOrchestrator$State {
    private final List backStack;
    private final Object current;
    private final boolean fatal;
    private final int modalCount;
    private final long refreshIntervalMs;
    private final int renderGeneration;
    private final boolean resumed;

    private GboardPatchesSettingsOrchestrator$State(Object p0, List p1, int p2, boolean p3, int p4, long p5, boolean p6) {
        new Object();
        current = p0;
        new ArrayList(p1);
        Collections.unmodifiableList(new ArrayList(..));
        backStack = Collections.unmodifiableList(..);
        renderGeneration = p2;
        resumed = p3;
        modalCount = p4;
        refreshIntervalMs = p5;
        fatal = p6;
        return;
    }

    GboardPatchesSettingsOrchestrator$State(Object p0, List p1, int p2, boolean p3, int p4, long p5, boolean p6, GboardPatchesSettingsOrchestrator-IA p7) {
        new GboardPatchesSettingsOrchestrator$State(p0, p1, p2, p3, p4, p5, v7, p6);
        return;
    }

    public List getBackStack() {
        return backStack;
    }

    public Object getCurrent() {
        return current;
    }

    public int getModalCount() {
        return modalCount;
    }

    public long getRefreshIntervalMs() {
        return refreshIntervalMs;
    }

    public int getRenderGeneration() {
        return renderGeneration;
    }

    public boolean isFatal() {
        return fatal;
    }

    public boolean isResumed() {
        return resumed;
    }

}
