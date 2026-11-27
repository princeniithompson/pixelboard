package com.akshaykadam.pixelboard.extension.settings;

final class GboardPatchesSettingsActivity$Material3SwitchTrackDrawable extends Drawable {
    private final Paint fillPaint;
    private boolean isChecked;
    private boolean isEnabled;
    private final Paint strokePaint;
    final GboardPatchesSettingsActivity this$0;

    GboardPatchesSettingsActivity$Material3SwitchTrackDrawable(GboardPatchesSettingsActivity p0) {
        this$0 = p0;
        new Drawable();
        new Paint(1);
        fillPaint = new Paint(..);
        new Paint(1);
        strokePaint = new Paint(..);
        isChecked = 0;
        isEnabled = 1;
        fillPaint.setStyle(Paint$Style.FILL);
        strokePaint.setStyle(Paint$Style.STROKE);
        GboardPatchesSettingsActivity.-$$Nest$mdp(p0, 2);
        strokePaint.setStrokeWidth(GboardPatchesSettingsActivity.-$$Nest$mdp(..));
        return;
    }

    public void draw(Canvas p0) {
        GboardPatchesSettingsActivity$Material3SwitchTrackDrawable.getBounds();
        Rect.height();
        if (if-eqz(isChecked)) goto L_46;
        if (if-eqz(isEnabled)) goto L_23;
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
      L_23:
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(accent, accent);
      L_2f:
        fillPaint.setColor(GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..));
        p0.drawRoundRect(v4, v5, v6, v7, v8, v8, fillPaint);
      L_46:
        if (if-eqz(isEnabled)) goto L_56;
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
      L_56:
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(switchTrackUnchecked, GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..));
      L_62:
        fillPaint.setColor(GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..));
        p0.drawRoundRect(v4, v5, v6, v7, v8, v8, fillPaint);
      L_77:
        return;
    }

    public int getIntrinsicHeight() {
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 32);
        return GboardPatchesSettingsActivity.-$$Nest$mdp(..);
    }

    public int getIntrinsicWidth() {
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 52);
        return GboardPatchesSettingsActivity.-$$Nest$mdp(..);
    }

    public int getOpacity() {
        return -3;
    }

    public boolean isStateful() {
        return 1;
    }

    protected boolean onStateChange(int[] p0) {
      L_7:
        if (if-ge(0, v0)) goto L_1b;
        if (if-ne(v6, 16842912)) goto L_12;
      L_12:
        if (if-ne(v6, 16842910)) goto L_18;
      L_18:
      L_1b:
        if (if-ne(isChecked, 1)) goto L_25;
        if (if-eq(isEnabled, 1)) goto L_24;
      L_24:
        return 0;
      L_25:
        isChecked = 1;
        isEnabled = 1;
        GboardPatchesSettingsActivity$Material3SwitchTrackDrawable.invalidateSelf();
        return 1;
    }

    public void setAlpha(int p0) {
        fillPaint.setAlpha(p0);
        strokePaint.setAlpha(p0);
        return;
    }

    public void setColorFilter(ColorFilter p0) {
        fillPaint.setColorFilter(p0);
        strokePaint.setColorFilter(p0);
        return;
    }

}
