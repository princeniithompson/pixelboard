package com.akshaykadam.pixelboard.extension.settings;

final class GboardPatchesSettingsActivity$Material3SwitchThumbDrawable extends Drawable {
    private final Paint checkPaint;
    private final Path checkPath;
    private boolean isChecked;
    private boolean isEnabled;
    final GboardPatchesSettingsActivity this$0;
    private final Paint thumbPaint;

    GboardPatchesSettingsActivity$Material3SwitchThumbDrawable(GboardPatchesSettingsActivity p0) {
        this$0 = p0;
        new Drawable();
        new Paint(1);
        thumbPaint = new Paint(..);
        new Paint(1);
        checkPaint = new Paint(..);
        new Path();
        checkPath = new Path(..);
        isChecked = 0;
        isEnabled = 1;
        thumbPaint.setStyle(Paint$Style.FILL);
        checkPaint.setStyle(Paint$Style.STROKE);
        checkPaint.setStrokeCap(Paint$Cap.ROUND);
        checkPaint.setStrokeJoin(Paint$Join.ROUND);
        GboardPatchesSettingsActivity.-$$Nest$mdp(p0, 1074580685);
        checkPaint.setStrokeWidth(GboardPatchesSettingsActivity.-$$Nest$mdp(..));
        return;
    }

    public void draw(Canvas p0) {
        GboardPatchesSettingsActivity$Material3SwitchThumbDrawable.getBounds();
        Rect.exactCenterX();
        Rect.exactCenterY();
        this$0.getResources();
        Resources.getDisplayMetrics();
        if (if-eqz(isChecked)) goto L_9e;
        if (if-eqz(isEnabled)) goto L_2e;
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
      L_2e:
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(onPrimary, 1058642330);
      L_3a:
        thumbPaint.setColor(GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..));
        p0.drawCircle(Rect.exactCenterX(..), Rect.exactCenterY(..), 12.0f, thumbPaint);
        if (if-eqz(isEnabled)) goto L_54;
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
      L_54:
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(accent, 1058642330);
      L_60:
        checkPaint.setColor(GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..));
        checkPath.reset();
        checkPath.moveTo(1082549862, 1045220557);
        checkPath.lineTo(1067030938, 3.0f);
        checkPath.lineTo(Rect.exactCenterX(..), Rect.exactCenterY(..));
        p0.drawPath(checkPath, checkPaint);
      L_9e:
        if (if-eqz(isEnabled)) goto L_ad;
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
      L_ad:
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(switchThumbUnchecked, 1052938076);
      L_bc:
        thumbPaint.setColor(GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..));
        p0.drawCircle(checkPaint, checkPath, density, thumbPaint);
      L_c7:
        return;
    }

    public int getIntrinsicHeight() {
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 32);
        return GboardPatchesSettingsActivity.-$$Nest$mdp(..);
    }

    public int getIntrinsicWidth() {
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 32);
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
        GboardPatchesSettingsActivity$Material3SwitchThumbDrawable.invalidateSelf();
        return 1;
    }

    public void setAlpha(int p0) {
        thumbPaint.setAlpha(p0);
        checkPaint.setAlpha(p0);
        return;
    }

    public void setColorFilter(ColorFilter p0) {
        thumbPaint.setColorFilter(p0);
        checkPaint.setColorFilter(p0);
        return;
    }

}
