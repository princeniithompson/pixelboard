package com.akshaykadam.pixelboard.extension.settings.keyboardpreview;

final class GboardKeyboardPreviewController$RichContentSinkEditText extends EditText {
    GboardKeyboardPreviewController$RichContentSinkEditText(Context p0) {
        new EditText(p0);
        return;
    }

    private InputConnection buildRichContentSink(InputConnection p0) {
        new GboardKeyboardPreviewController$RichContentSinkEditText$1(this, p0, 0);
        return new GboardKeyboardPreviewController$RichContentSinkEditText$1(..);
    }

    public InputConnection onCreateInputConnection(EditorInfo p0) {
        EditText.onCreateInputConnection(p0);
        if (if-eqz(EditText.onCreateInputConnection(..))) goto L_1a;
        GboardKeyboardPreviewController.-$$Nest$sfgetRICH_CONTENT_MIME_TYPES();
        String[].clone();
        contentMimeTypes = String[].clone(..);
        GboardKeyboardPreviewController$RichContentSinkEditText.buildRichContentSink(EditText.onCreateInputConnection(..));
        return GboardKeyboardPreviewController$RichContentSinkEditText.buildRichContentSink(..);
      L_1a:
        return EditText.onCreateInputConnection(..);
      L_1d:
        Log.w("GboardPatches", "Failed to create keyboard preview input connection", GboardKeyboardPreviewController$RichContentSinkEditText.buildRichContentSink(..));
      L_26:
        return 0;
    }

}
