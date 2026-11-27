package com.akshaykadam.pixelboard.extension.settings;

class GboardPatchesSettingsActivity$6 extends Drawable {
    private final Paint paint;
    private final Path path;
    final GboardPatchesSettingsActivity this$0;
    final int val$color;

    GboardPatchesSettingsActivity$6(GboardPatchesSettingsActivity p0, int p1) {
        val$color = p1;
        this$0 = p0;
        new Drawable();
        new Paint(1);
        paint = new Paint(..);
        new Path();
        path = new Path(..);
        paint.setStyle(Paint$Style.FILL);
        paint.setColor(val$color);
        return;
    }

    public void draw(Canvas p0) {
        GboardPatchesSettingsActivity$6.getBounds();
        Rect.width();
        if (if-lez(Rect.width(..))) goto L_15;
        Rect.width();
      L_15:
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 24);
      L_1b:
        Rect.height();
        if (if-lez(Rect.height(..))) goto L_26;
        Rect.height();
      L_26:
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, Rect.height(..));
      L_2c:
        p0.save();
        p0.translate(left, top);
        Math.min(GboardPatchesSettingsActivity.-$$Nest$mdp(..), GboardPatchesSettingsActivity.-$$Nest$mdp(..));
        path.reset();
        path.moveTo(1099772723, 1087058739);
        path.cubicTo(v7, v8, v9, v10, v16, v10);
        path.cubicTo(v14, v10, v13, v14, v13, v16);
        path.cubicTo(v13, v13, v14, v13, v16, v13);
        path.cubicTo(v18, v13, v20, v21, v22, v23);
        path.lineTo(1099772723, v23);
        path.cubicTo(v13, v13, v14, v13, v16, v13);
        path.cubicTo(v13, v13, v14, 1098184131, v14, v16);
        path.cubicTo(v14, v13, v13, v14, v16, v14);
        path.cubicTo(v18, v14, v20, v21, v22, v23);
        path.lineTo(13.0f, Math.min(..));
        path.lineTo(v13, Math.min(..));
        path.lineTo(v13, v10);
        path.close();
        p0.drawPath(path, paint);
        p0.restore();
        return;
    }

    public int getIntrinsicHeight() {
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 24);
        return GboardPatchesSettingsActivity.-$$Nest$mdp(..);
    }

    public int getIntrinsicWidth() {
        GboardPatchesSettingsActivity.-$$Nest$mdp(this$0, 24);
        return GboardPatchesSettingsActivity.-$$Nest$mdp(..);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int p0) {
        paint.setAlpha(p0);
        return;
    }

    public void setColorFilter(ColorFilter p0) {
        paint.setColorFilter(p0);
        return;
    }

}
