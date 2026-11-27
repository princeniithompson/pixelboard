package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsOrchestrator {
    private final List backStack;
    private Object current;
    private boolean fatal;
    private int modalCount;
    private long refreshIntervalMs;
    private int renderGeneration;
    private boolean resumed;

    public GboardPatchesSettingsOrchestrator() {
        new Object();
        new ArrayList();
        backStack = new ArrayList(..);
        return;
    }

    private void add(List p0, GboardPatchesSettingsOrchestrator$EffectKind p1) {
        new GboardPatchesSettingsOrchestrator$Effect(p1, renderGeneration, current, 0L, v5, 0);
        p0.add(new GboardPatchesSettingsOrchestrator$Effect(..));
        return;
    }

    private void cancelRefresh(List p0) {
        new GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind.CANCEL_REFRESH, renderGeneration, current, refreshIntervalMs, v5, 0);
        p0.add(new GboardPatchesSettingsOrchestrator$Effect(..));
        return;
    }

    private void enterFatal(List p0) {
        fatal = 1;
        renderGeneration = renderGeneration;
        GboardPatchesSettingsOrchestrator.cancelRefresh(p0);
        GboardPatchesSettingsOrchestrator.add(p0, GboardPatchesSettingsOrchestrator$EffectKind.SHOW_FATAL);
        return;
    }

    private boolean isCurrent(int p0) {
        if (if-ne(p0, renderGeneration)) goto L_6;
      L_6:
      L_7:
        return 0;
    }

    private void navigationEffects(List p0) {
        GboardPatchesSettingsOrchestrator.add(p0, GboardPatchesSettingsOrchestrator$EffectKind.REFRESH_DEPENDENCIES);
        GboardPatchesSettingsOrchestrator.add(p0, GboardPatchesSettingsOrchestrator$EffectKind.SCROLL_TO_TOP);
        GboardPatchesSettingsOrchestrator.requestRender(p0);
        return;
    }

    private void replacePath(List p0, List p1) {
        new ArrayList();
        p0.iterator();
      L_9:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_19;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_18;
        new ArrayList(..).add(Iterator.next(..));
      L_18:
      L_19:
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_20;
        return;
      L_20:
        backStack.clear();
        new ArrayList(..).size();
        new ArrayList(..).subList(0, List.size(..));
        backStack.addAll(List.subList(..));
        new ArrayList(..).size();
        new ArrayList(..).get(List.size(..));
        current = List.get(..);
        GboardPatchesSettingsOrchestrator.navigationEffects(p1);
        return;
    }

    private void requestRender(List p0) {
        renderGeneration = renderGeneration;
        new GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind.REQUEST_RENDER, renderGeneration, current, 0L, v6, 0);
        p0.add(new GboardPatchesSettingsOrchestrator$Effect(..));
        return;
    }

    private void scheduleRefreshIfAllowed(List p0) {
        if (if-eqz(resumed)) goto L_21;
        if (if-nez(modalCount)) goto L_21;
        if (if-lez(refreshIntervalMs)) goto L_21;
        new GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind.SCHEDULE_REFRESH, renderGeneration, current, refreshIntervalMs, v6, 0);
        p0.add(new GboardPatchesSettingsOrchestrator$Effect(..));
      L_21:
        return;
    }

    private GboardPatchesSettingsOrchestrator$Transition transition(List p0) {
        GboardPatchesSettingsOrchestrator.snapshot();
        new GboardPatchesSettingsOrchestrator$Transition(GboardPatchesSettingsOrchestrator.snapshot(..), p0, 0);
        return new GboardPatchesSettingsOrchestrator$Transition(..);
    }

    public GboardPatchesSettingsOrchestrator$Transition accept(GboardPatchesSettingsOrchestrator$Event p0) {
        if (if-nez(p0)) goto L_d;
        Collections.emptyList();
        GboardPatchesSettingsOrchestrator.transition(Collections.emptyList(..));
        return GboardPatchesSettingsOrchestrator.transition(..);
      L_d:
        new ArrayList();
        if (if-eqz(fatal)) goto L_1c;
        GboardPatchesSettingsOrchestrator.transition(new ArrayList(..));
        return GboardPatchesSettingsOrchestrator.transition(..);
      L_1c:
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetkind(GboardPatchesSettingsOrchestrator.transition(..));
        GboardPatchesSettingsOrchestrator$Event$Kind.ordinal();
        if (if-lez(modalCount)) goto L_35;
        modalCount = modalCount;
      L_35:
        GboardPatchesSettingsOrchestrator.scheduleRefreshIfAllowed(new ArrayList(..));
        modalCount = modalCount;
        GboardPatchesSettingsOrchestrator.cancelRefresh(new ArrayList(..));
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpayload(modalCount);
        if (if-eqz(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpayload(..))) goto L_138;
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpayload(modalCount);
        new GboardPatchesSettingsOrchestrator$Effect(GboardPatchesSettingsOrchestrator$EffectKind.EXECUTE_INTENT, renderGeneration, current, 0L, v7, GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpayload(..), 0);
        new ArrayList(..).add(new GboardPatchesSettingsOrchestrator$Effect(..));
        GboardPatchesSettingsOrchestrator.enterFatal(new ArrayList(..));
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(modalCount);
        GboardPatchesSettingsOrchestrator.isCurrent(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(..));
        if (if-eqz(GboardPatchesSettingsOrchestrator.isCurrent(..))) goto L_138;
        GboardPatchesSettingsOrchestrator.enterFatal(new ArrayList(..));
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(GboardPatchesSettingsOrchestrator.isCurrent(..));
        GboardPatchesSettingsOrchestrator.isCurrent(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(..));
        if (if-eqz(GboardPatchesSettingsOrchestrator.isCurrent(..))) goto L_138;
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetrefreshIntervalMs(GboardPatchesSettingsOrchestrator.isCurrent(..));
        Math.max(new GboardPatchesSettingsOrchestrator$Effect(..), GboardPatchesSettingsOrchestrator$EffectKind.EXECUTE_INTENT, GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetrefreshIntervalMs(..), current);
        refreshIntervalMs = Math.max(..);
        GboardPatchesSettingsOrchestrator.add(new ArrayList(..), GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RECOVERY);
        GboardPatchesSettingsOrchestrator.cancelRefresh(new ArrayList(..));
        GboardPatchesSettingsOrchestrator.scheduleRefreshIfAllowed(new ArrayList(..));
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RECOVERY);
        GboardPatchesSettingsOrchestrator.isCurrent(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(..));
        if (if-eqz(GboardPatchesSettingsOrchestrator.isCurrent(..))) goto L_138;
        GboardPatchesSettingsOrchestrator.add(new ArrayList(..), GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RECOVERY);
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RECOVERY);
        GboardPatchesSettingsOrchestrator.isCurrent(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetgeneration(..));
        if (if-eqz(GboardPatchesSettingsOrchestrator.isCurrent(..))) goto L_138;
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetrefreshIntervalMs(GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RECOVERY);
        Math.max(new GboardPatchesSettingsOrchestrator$Effect(..), GboardPatchesSettingsOrchestrator$EffectKind.EXECUTE_INTENT, GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetrefreshIntervalMs(..), current);
        refreshIntervalMs = Math.max(..);
        GboardPatchesSettingsOrchestrator.add(new ArrayList(..), GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RENDER);
        GboardPatchesSettingsOrchestrator.cancelRefresh(new ArrayList(..));
        GboardPatchesSettingsOrchestrator.scheduleRefreshIfAllowed(new ArrayList(..));
        if (if-nez(current)) goto L_d2;
        GboardPatchesSettingsOrchestrator.add(new ArrayList(..), GboardPatchesSettingsOrchestrator$EffectKind.EXIT);
      L_d2:
        backStack.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_dc;
      L_dc:
        backStack.size();
        backStack.remove(List.size(..));
      L_e9:
        current = List.remove(..);
        GboardPatchesSettingsOrchestrator.navigationEffects(new ArrayList(..));
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpath(List.remove(..));
        GboardPatchesSettingsOrchestrator.replacePath(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpath(..), new ArrayList(..));
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetfeature(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpath(..));
        if (if-eqz(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetfeature(..))) goto L_138;
        if (if-nez(current)) goto L_107;
        backStack.clear();
      L_107:
        backStack.add(current);
      L_10e:
        GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetfeature(GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetpath(..));
        current = GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetfeature(..);
        GboardPatchesSettingsOrchestrator.navigationEffects(new ArrayList(..));
        GboardPatchesSettingsOrchestrator.requestRender(new ArrayList(..));
        resumed = 0;
        renderGeneration = renderGeneration;
        GboardPatchesSettingsOrchestrator.add(new ArrayList(..), GboardPatchesSettingsOrchestrator$EffectKind.CANCEL_PENDING_RENDER);
        GboardPatchesSettingsOrchestrator.cancelRefresh(new ArrayList(..));
        resumed = GboardPatchesSettingsOrchestrator$Event.-$$Nest$fgetrefreshIntervalMs(..);
        GboardPatchesSettingsOrchestrator.add(new ArrayList(..), GboardPatchesSettingsOrchestrator$EffectKind.REFRESH_DEPENDENCIES);
        GboardPatchesSettingsOrchestrator.requestRender(new ArrayList(..));
      L_138:
        GboardPatchesSettingsOrchestrator.transition(new ArrayList(..));
        return GboardPatchesSettingsOrchestrator.transition(..);
        throw new ArrayList(..);
    }

    public GboardPatchesSettingsOrchestrator$State snapshot() {
        new GboardPatchesSettingsOrchestrator$State(current, backStack, renderGeneration, resumed, modalCount, refreshIntervalMs, v7, fatal, 0);
        return new GboardPatchesSettingsOrchestrator$State(..);
        throw new GboardPatchesSettingsOrchestrator$State(..);
    }

}
