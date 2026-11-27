package com.akshaykadam.pixelboard.extension.settings.keyboardpreview;

final class GboardKeyboardPreviewController$KeyboardIconDrawable extends Drawable {
    private final Paint paint;
    final GboardKeyboardPreviewController this$0;

    GboardKeyboardPreviewController$KeyboardIconDrawable(GboardKeyboardPreviewController p0, int p1) {
        this$0 = p0;
        new Drawable();
        new Paint(1);
        paint = new Paint(..);
        paint.setColor(p1);
        paint.setStrokeJoin(Paint$Join.ROUND);
        return;
    }

    private void drawKeyboardKey(Canvas p0, float p1, float p2, float p3, float p4) {
        p0.drawRect(p1, p2, p3, p4, paint);
        return;
    }

    public void draw(Canvas p0) {
        if (if-eqz(p0)) goto L_95;
        GboardKeyboardPreviewController$KeyboardIconDrawable.getBounds();
        Rect.isEmpty();
        if (if-eqz(Rect.isEmpty(..))) goto L_e;
      L_e:
        p0.save();
        GboardKeyboardPreviewController$KeyboardIconDrawable.getBounds();
        GboardKeyboardPreviewController$KeyboardIconDrawable.getBounds();
        p0.translate(left, top);
        GboardKeyboardPreviewController$KeyboardIconDrawable.getBounds();
        Rect.width();
        GboardKeyboardPreviewController$KeyboardIconDrawable.getBounds();
        Rect.height();
        p0.scale(Rect.width(..), Rect.height(..));
        paint.setStyle(Paint$Style.STROKE);
        paint.setStrokeWidth(80.0f);
        p0.drawRoundRect(120.0f, 240.0f, 840.0f, 720.0f, 40.0f, 40.0f, paint);
        paint.setStyle(Paint$Style.FILL);
      L_65:
        if (if-ge(0, 5)) goto L_84;
        GboardKeyboardPreviewController$KeyboardIconDrawable.drawKeyboardKey(p0, 200.0f, 320.0f, 840.0f, 400.0f);
        GboardKeyboardPreviewController$KeyboardIconDrawable.drawKeyboardKey(p0, 200.0f, 440.0f, 840.0f, 520.0f);
      L_84:
        GboardKeyboardPreviewController$KeyboardIconDrawable.drawKeyboardKey(p0, 320.0f, 560.0f, 640.0f, 640.0f);
        p0.restoreToCount(Canvas.save(..));
        return;
      L_95:
        return;
    }

    public int getIntrinsicHeight() {
        GboardKeyboardPreviewController.-$$Nest$mdp(this$0, 24);
        return GboardKeyboardPreviewController.-$$Nest$mdp(..);
    }

    public int getIntrinsicWidth() {
        GboardKeyboardPreviewController.-$$Nest$mdp(this$0, 24);
        return GboardKeyboardPreviewController.-$$Nest$mdp(..);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int p0) {
        paint.setAlpha(p0);
        GboardKeyboardPreviewController$KeyboardIconDrawable.invalidateSelf();
        return;
    }

    public void setColorFilter(ColorFilter p0) {
        paint.setColorFilter(p0);
        GboardKeyboardPreviewController$KeyboardIconDrawable.invalidateSelf();
        return;
    }

}
