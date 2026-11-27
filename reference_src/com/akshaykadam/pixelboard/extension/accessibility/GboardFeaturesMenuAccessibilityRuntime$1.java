package com.akshaykadam.pixelboard.extension.accessibility;

class GboardFeaturesMenuAccessibilityRuntime$1 {
    int attempts;
    final View val$view;

    GboardFeaturesMenuAccessibilityRuntime$1(View p0) {
        val$view = p0;
        new Object();
        attempts = 0;
        return;
    }

    public void run() {
        GboardFeaturesMenuAccessibilityRuntime.isVisible(val$view);
        if (if-nez(GboardFeaturesMenuAccessibilityRuntime.isVisible(..))) goto L_9;
        return;
      L_9:
        GboardFeaturesMenuAccessibilityRuntime.findFirstAccessibleAction(val$view);
        if (if-eqz(GboardFeaturesMenuAccessibilityRuntime.findFirstAccessibleAction(..))) goto L_18;
        View.performAccessibilityAction(64, 0);
      L_18:
        if (if-ge(attempts, 3)) goto L_2b;
        attempts = attempts;
        View.postDelayed(this, 50L, 64);
      L_2b:
        View.performAccessibilityAction(64, 50L);
      L_30:
      L_32:
        return;
    }

}
