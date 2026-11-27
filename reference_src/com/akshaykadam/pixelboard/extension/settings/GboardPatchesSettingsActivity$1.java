package com.akshaykadam.pixelboard.extension.settings;

class GboardPatchesSettingsActivity$1 extends ArrayAdapter {
    final GboardPatchesSettingsActivity this$0;
    final int val$checkedIndex;

    GboardPatchesSettingsActivity$1(GboardPatchesSettingsActivity p0, Context p1, int p2, String[] p3, int p4) {
        val$checkedIndex = p4;
        this$0 = p0;
        new ArrayAdapter(p1, p2, p3);
        return;
    }

    public View getView(int p0, View p1, ViewGroup p2) {
        if (if-eqz(p2)) goto L_16;
        p1.getChildAt(0);
        p1.getChildAt(1);
      L_16:
        GboardPatchesSettingsActivity$1.getContext();
        new GboardPatchesSettingsActivity$AccessibleRow(GboardPatchesSettingsActivity$1.getContext(..));
        GboardPatchesSettingsActivity$AccessibleRow.setOrientation(0);
        GboardPatchesSettingsActivity$AccessibleRow.setGravity(16);
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 20);
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 12);
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 20);
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 12);
        GboardPatchesSettingsActivity$AccessibleRow.setPadding(GboardPatchesSettingsActivity.-$$Nest$mdp(..), GboardPatchesSettingsActivity.-$$Nest$mdp(..), GboardPatchesSettingsActivity.-$$Nest$mdp(..), GboardPatchesSettingsActivity.-$$Nest$mdp(..));
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 48);
        GboardPatchesSettingsActivity$AccessibleRow.setMinimumHeight(GboardPatchesSettingsActivity.-$$Nest$mdp(..));
        GboardPatchesSettingsActivity$1.getContext();
        new RadioButton(GboardPatchesSettingsActivity$1.getContext(..));
        new RadioButton(..).setClickable(0);
        new RadioButton(..).setFocusable(0);
        GboardPatchesSettingsActivity$AccessibleRow.describeAs(new RadioButton(..), RadioButton.class);
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(textSecondary, 1058642330);
        new ColorStateList(v4, v5);
        new RadioButton(..).setButtonTintList(new ColorStateList(..));
        new LinearLayout$LayoutParams(-2, -2);
        GboardPatchesSettingsActivity$AccessibleRow.addView(new RadioButton(..), new LinearLayout$LayoutParams(..));
        GboardPatchesSettingsActivity$1.getContext();
        new TextView(GboardPatchesSettingsActivity$1.getContext(..));
        new TextView(..).setTextSize(2, 16.0f);
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        new TextView(..).setTextColor(textPrimary);
        new TextView(..).setGravity(8388627);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(0, -2, 1.0f);
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 16);
        leftMargin = GboardPatchesSettingsActivity.-$$Nest$mdp(..);
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 16);
        new LinearLayout$LayoutParams(..).setMarginStart(GboardPatchesSettingsActivity.-$$Nest$mdp(..));
        new TextView(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(new TextView(..));
      L_e9:
        GboardPatchesSettingsActivity$1.getItem(p0);
        new TextView(..).setText(GboardPatchesSettingsActivity$1.getItem(..));
        if (if-ne(p0, val$checkedIndex)) goto L_f7;
      L_f7:
      L_f8:
        new RadioButton(..).setChecked(0);
        return new GboardPatchesSettingsActivity$AccessibleRow(..);
    }

}
