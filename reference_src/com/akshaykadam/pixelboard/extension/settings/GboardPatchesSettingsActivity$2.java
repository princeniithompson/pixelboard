package com.akshaykadam.pixelboard.extension.settings;

class GboardPatchesSettingsActivity$2 extends View {
    private final Paint paint;
    private final Path path;
    final GboardPatchesSettingsActivity this$0;

    GboardPatchesSettingsActivity$2(GboardPatchesSettingsActivity p0, Context p1) {
        this$0 = p0;
        new View(p1);
        new Paint(1);
        paint = new Paint(..);
        new Path();
        path = new Path(..);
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
        View.onDraw(p0);
        GboardPatchesSettingsActivity$2.getResources();
        Resources.getDisplayMetrics();
        GboardPatchesSettingsActivity$2.getWidth();
        GboardPatchesSettingsActivity$2.getHeight();
        GboardPatchesSettingsActivity.-$$Nest$fgetpalette(this$0);
        paint.setColor(accent);
        path.reset();
        path.moveTo(1083137065, 14.5f);
        path.cubicTo(v9, v10, v11, v14, v20, v14);
        path.cubicTo(v18, v14, v15, v16, v15, 11.75f);
        path.cubicTo(v15, v15, v18, v19, v20, v19);
        path.cubicTo(path, v19, v10, v11, path, v18);
        p0.drawPath(path, paint);
        path.reset();
        path.moveTo(path, GboardPatchesSettingsActivity$2.getHeight(..));
        path.lineTo(path, v18);
        path.lineTo(GboardPatchesSettingsActivity$2.getWidth(..), v18);
        p0.drawPath(path, paint);
        return;
    }

}
