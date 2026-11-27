package com.akshaykadam.pixelboard.extension.settings;

final class GboardPatchesSettingsScrollState {
    private final List featureScrollBackStack;
    private int rootScrollY;

    GboardPatchesSettingsScrollState() {
        new Object();
        new ArrayList();
        featureScrollBackStack = new ArrayList(..);
        return;
    }

    void enterFeature(boolean p0, int p1) {
        Math.max(0, p1);
        if (if-eqz(p0)) goto L_f;
        rootScrollY = Math.max(..);
        featureScrollBackStack.clear();
      L_f:
        Integer.valueOf(Math.max(..));
        featureScrollBackStack.add(Integer.valueOf(..));
      L_18:
        return;
    }

    int leaveFeature(boolean p0) {
        if (if-eqz(p0)) goto L_d;
        rootScrollY = 0;
        featureScrollBackStack.clear();
        return rootScrollY;
      L_d:
        featureScrollBackStack.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_16;
        return featureScrollBackStack;
      L_16:
        featureScrollBackStack.size();
        featureScrollBackStack.remove(List.size(..));
        List.remove(..).intValue();
        return Integer.intValue(..);
    }

    void resetForDirectPath(int p0) {
        rootScrollY = 0;
        featureScrollBackStack.clear();
      L_9:
        if (if-ge(0, p0)) goto L_17;
        Integer.valueOf(0);
        featureScrollBackStack.add(Integer.valueOf(..));
      L_17:
        return;
    }

}
