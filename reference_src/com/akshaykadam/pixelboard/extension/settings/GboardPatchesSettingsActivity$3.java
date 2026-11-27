package com.akshaykadam.pixelboard.extension.settings;

class GboardPatchesSettingsActivity$3 extends View {
    private final Paint bgPaint;
    private final Paint paint;
    private final Path path;
    final GboardPatchesSettingsActivity this$0;

    GboardPatchesSettingsActivity$3(GboardPatchesSettingsActivity p0, Context p1) {
        this$0 = p0;
        new View(p1);
        new Paint(1);
        bgPaint = new Paint(..);
        new Paint(1);
        paint = new Paint(..);
        new Path();
        path = new Path(..);
        bgPaint.setStyle(Paint$Style.FILL);
        paint.setStyle(Paint$Style.STROKE);
        paint.setStrokeCap(Paint$Cap.ROUND);
        paint.setStrokeJoin(Paint$Join.ROUND);
        new View(..).getResources();
        Resources.getDisplayMetrics();
        paint.setStrokeWidth(density);
        return;
    }

    public CharSequence getAccessibilityClassName() {
        Button.class.getName();
        return Class.getName(..);
    }

    protected void onDraw(Canvas p0) {
        GboardPatchesSettingsActivity$3.getResources();
        Resources.getDisplayMetrics();
        GboardPatchesSettingsActivity$3.getWidth();
        GboardPatchesSettingsActivity$3.getHeight();
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        bgPaint.setColor(backButtonBackground);
        p0.drawCircle(GboardPatchesSettingsActivity$3.getWidth(..), GboardPatchesSettingsActivity$3.getHeight(..), 20.0f, bgPaint);
        View.onDraw(p0);
        GboardPatchesSettingsActivity$3.getWidth();
        GboardPatchesSettingsActivity$3.getHeight();
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        paint.setColor(textPrimary);
        path.reset();
        path.moveTo(19.5f, 12.0f);
        path.lineTo(1090099610, 12.0f);
        path.moveTo(GboardPatchesSettingsActivity$3.getWidth(..), 7.0f);
        path.lineTo(1090099610, 12.0f);
        path.lineTo(GboardPatchesSettingsActivity$3.getWidth(..), GboardPatchesSettingsActivity$3.getHeight(..));
        GboardPatchesSettingsActivity$3.getResources();
        Resources.getConfiguration();
        Resources.getConfiguration(..).getLayoutDirection();
        if (if-ne(Configuration.getLayoutDirection(..), 1)) goto L_98;
      L_98:
      L_99:
        if (if-eqz(0)) goto L_a5;
        p0.save();
        p0.scale(-1.0f, 1.0f, GboardPatchesSettingsActivity$3.getWidth(..), GboardPatchesSettingsActivity$3.getHeight(..));
      L_a5:
        p0.drawPath(path, paint);
        if (if-eqz(0)) goto L_b1;
        p0.restore();
      L_b1:
        return;
    }

}
