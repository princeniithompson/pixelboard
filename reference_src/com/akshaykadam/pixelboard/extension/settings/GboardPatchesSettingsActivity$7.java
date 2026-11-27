package com.akshaykadam.pixelboard.extension.settings;

class GboardPatchesSettingsActivity$7 {
    final GboardPatchesSettingsActivity this$0;
    final ColorStateList val$radioTint;

    GboardPatchesSettingsActivity$7(GboardPatchesSettingsActivity p0, ColorStateList p1) {
        val$radioTint = p1;
        this$0 = p0;
        new Object();
        return;
    }

    public void onChildViewAdded(View p0, View p1) {
        if (if-eqz(p0)) goto L_16;
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        p1.setTextColor(textPrimary);
        p1.setCheckMarkTintList(val$radioTint);
      L_16:
        return;
    }

    public void onChildViewRemoved(View p0, View p1) {
        return;
    }

}
