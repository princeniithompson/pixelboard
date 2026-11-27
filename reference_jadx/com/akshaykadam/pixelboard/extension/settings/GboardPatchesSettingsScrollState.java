package com.akshaykadam.pixelboard.extension.settings;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
final class GboardPatchesSettingsScrollState {
    private final List<Integer> featureScrollBackStack = new ArrayList();
    private int rootScrollY;

    GboardPatchesSettingsScrollState() {
    }

    void enterFeature(boolean z, int i) {
        int max = Math.max(0, i);
        if (z) {
            this.rootScrollY = max;
            this.featureScrollBackStack.clear();
        } else {
            this.featureScrollBackStack.add(Integer.valueOf(max));
        }
    }

    int leaveFeature(boolean z) {
        if (z) {
            int i = this.rootScrollY;
            this.rootScrollY = 0;
            this.featureScrollBackStack.clear();
            return i;
        }
        if (this.featureScrollBackStack.isEmpty()) {
            return 0;
        }
        return this.featureScrollBackStack.remove(this.featureScrollBackStack.size() - 1).intValue();
    }

    void resetForDirectPath(int i) {
        this.rootScrollY = 0;
        this.featureScrollBackStack.clear();
        for (int i2 = 0; i2 < i; i2++) {
            this.featureScrollBackStack.add(0);
        }
    }
}
