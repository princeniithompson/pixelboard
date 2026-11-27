package com.akshaykadam.pixelboard.extension.settings;

class GboardPatchesSettingsActivity$5 extends View$AccessibilityDelegate {
    final GboardPatchesSettingsActivity this$0;
    final String val$rowKey;

    GboardPatchesSettingsActivity$5(GboardPatchesSettingsActivity p0, String p1) {
        val$rowKey = p1;
        this$0 = p0;
        new View$AccessibilityDelegate();
        return;
    }

    public boolean performAccessibilityAction(View p0, int p1, Bundle p2) {
        if (if-ne(p1, 64)) goto L_b;
        GboardPatchesSettingsActivity.-$$Nest$fputaccessibilityFocusedRowKey(this$0, val$rowKey);
      L_b:
        View$AccessibilityDelegate.performAccessibilityAction(p0, p1, p2);
        return View$AccessibilityDelegate.performAccessibilityAction(..);
    }

}
