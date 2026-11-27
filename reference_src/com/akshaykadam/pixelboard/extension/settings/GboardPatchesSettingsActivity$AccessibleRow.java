package com.akshaykadam.pixelboard.extension.settings;

final class GboardPatchesSettingsActivity$AccessibleRow extends LinearLayout {
    private static final int ACTION_PREVIEW = 1346502657;
    private CharSequence accessibilityClassName;
    private Runnable previewAction;
    private CharSequence previewLabel;
    private CompoundButton stateControl;

    GboardPatchesSettingsActivity$AccessibleRow(Context p0) {
        new LinearLayout(p0);
        return;
    }

    void describeAs(CompoundButton p0, Class p1) {
        stateControl = p0;
        p1.getName();
        accessibilityClassName = Class.getName(..);
        p0.setImportantForAccessibility(2);
        return;
    }

    public CharSequence getAccessibilityClassName() {
        if (if-eqz(accessibilityClassName)) goto L_7;
      L_7:
        LinearLayout.getAccessibilityClassName();
      L_b:
        return LinearLayout.getAccessibilityClassName(..);
    }

    public void onInitializeAccessibilityEvent(AccessibilityEvent p0) {
        LinearLayout.onInitializeAccessibilityEvent(p0);
        if (if-eqz(stateControl)) goto L_10;
        stateControl.isChecked();
        p0.setChecked(CompoundButton.isChecked(..));
      L_10:
        return;
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo p0) {
        LinearLayout.onInitializeAccessibilityNodeInfo(p0);
        if (if-eqz(stateControl)) goto L_14;
        p0.setCheckable(1);
        stateControl.isChecked();
        p0.setChecked(CompoundButton.isChecked(..));
      L_14:
        if (if-eqz(previewAction)) goto L_2b;
        GboardPatchesSettingsActivity$AccessibleRow.isEnabled();
        if (if-eqz(GboardPatchesSettingsActivity$AccessibleRow.isEnabled(..))) goto L_2b;
        new AccessibilityNodeInfo$AccessibilityAction(1346502657, previewLabel);
        p0.addAction(new AccessibilityNodeInfo$AccessibilityAction(..));
      L_2b:
        return;
    }

    public boolean performAccessibilityAction(int p0, Bundle p1) {
        if (if-ne(p0, 1346502657)) goto L_16;
        if (if-eqz(previewAction)) goto L_16;
        GboardPatchesSettingsActivity$AccessibleRow.isEnabled();
        if (if-eqz(GboardPatchesSettingsActivity$AccessibleRow.isEnabled(..))) goto L_16;
        previewAction.run();
        return 1;
      L_16:
        LinearLayout.performAccessibilityAction(1, p1);
        return LinearLayout.performAccessibilityAction(..);
    }

    void setPreviewAction(CharSequence p0, Runnable p1) {
        previewLabel = p0;
        previewAction = p1;
        return;
    }

}
