package com.akshaykadam.pixelboard.extension.settings.keyboardpreview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.settings.GboardSettingsText;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;

/* loaded from: classes.dex */
public final class GboardKeyboardPreviewController {
    private static final int BUTTON_MARGIN_DP = 16;
    private static final int BUTTON_SIZE_DP = 56;
    private static final int CONTENT_CLEARANCE_DP = 88;
    private static final String[] RICH_CONTENT_MIME_TYPES = {"image/gif", "image/*"};
    private static final String TAG = "GboardPatches";
    private static final int TARGET_KEYBOARD_DRAWABLE_ID = 2131231910;
    private final int accentColor;
    private final Activity activity;
    private final int iconColor;
    private ImageButton launcher;
    private final Runnable onDialogDismissed;
    private final Runnable onDialogShown;
    private final Supplier<List<String>> targetPackageNames;

    public GboardKeyboardPreviewController(Activity activity, Supplier<List<String>> supplier, Runnable runnable, Runnable runnable2, int i, int i2) {
        this.activity = activity;
        this.targetPackageNames = supplier;
        this.onDialogShown = runnable;
        this.onDialogDismissed = runnable2;
        this.accentColor = i;
        this.iconColor = i2;
    }

    public void attachTo(final FrameLayout frameLayout) {
        runSafely("attach keyboard preview", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GboardKeyboardPreviewController.this.lambda$attachTo$0(frameLayout);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$attachTo$0(FrameLayout frameLayout) {
        if (frameLayout == null || this.launcher != null) {
            return;
        }
        this.launcher = buildLauncher();
        this.launcher.setVisibility(8);
        frameLayout.addView(this.launcher, launcherLayoutParams(0, 0));
    }

    public void updateSafeAreaInsets(final int i, final int i2) {
        runSafely("update keyboard preview insets", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                GboardKeyboardPreviewController.this.lambda$updateSafeAreaInsets$0(i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSafeAreaInsets$0(int i, int i2) {
        if (this.launcher != null) {
            this.launcher.setLayoutParams(launcherLayoutParams(i, i2));
        }
    }

    public int contentBottomPadding(int i) {
        try {
            return Math.max(0, i) + m9158dp(CONTENT_CLEARANCE_DP);
        } catch (Throwable th) {
            logWarningSafely("Failed to resolve keyboard preview content padding", th);
            return Math.max(0, i);
        }
    }

    public void detach() {
        runSafely("detach keyboard preview", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                GboardKeyboardPreviewController.this.lambda$detach$0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$detach$0() {
        if (this.launcher != null && (this.launcher.getParent() instanceof ViewGroup)) {
            ((ViewGroup) this.launcher.getParent()).removeView(this.launcher);
        }
        this.launcher = null;
    }

    private ImageButton buildLauncher() {
        ImageButton imageButton = new ImageButton(this.activity);
        imageButton.setBackground(buildLauncherBackground());
        imageButton.setImageDrawable(loadKeyboardDrawable());
        imageButton.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageButton.setPadding(m9158dp(16), m9158dp(16), m9158dp(16), m9158dp(16));
        String text = text(C0070R.string.gboard_patches_keyboard_preview_action);
        imageButton.setContentDescription(text);
        imageButton.setTooltipText(text);
        imageButton.setElevation(m9158dp(8));
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardKeyboardPreviewController.this.lambda$buildLauncher$0(view);
            }
        });
        return imageButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildLauncher$0(View view) {
        runSafely("open keyboard preview", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                GboardKeyboardPreviewController.this.showPreviewDialog();
            }
        });
    }

    private FrameLayout.LayoutParams launcherLayoutParams(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m9158dp(BUTTON_SIZE_DP), m9158dp(BUTTON_SIZE_DP), 8388693);
        layoutParams.rightMargin = m9158dp(16) + Math.max(0, i);
        layoutParams.bottomMargin = m9158dp(16) + Math.max(0, i2);
        return layoutParams;
    }

    private Drawable buildLauncherBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.accentColor);
        gradientDrawable.setShape(1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setShape(1);
        return new RippleDrawable(ColorStateList.valueOf(withAlpha(this.iconColor, 0.16f)), gradientDrawable, gradientDrawable2);
    }

    private Drawable loadKeyboardDrawable() {
        Iterator<String> it = suppliedTargetPackageNames().iterator();
        Drawable drawable = null;
        while (it.hasNext()) {
            try {
                drawable = this.activity.createPackageContext(it.next(), 0).getDrawable(C0070R.drawable.drawable_0x7f0804a6);
            } catch (Throwable th) {
            }
            if (drawable != null) {
                break;
            }
        }
        if (drawable != null) {
            Drawable mutate = drawable.mutate();
            mutate.setTint(this.iconColor);
            return mutate;
        }
        return new KeyboardIconDrawable(this.iconColor);
    }

    private List<String> suppliedTargetPackageNames() {
        try {
            List<String> list = this.targetPackageNames == null ? null : this.targetPackageNames.get();
            return list == null ? Collections.emptyList() : list;
        } catch (Throwable th) {
            logWarningSafely("Failed to resolve keyboard preview target packages", th);
            return Collections.emptyList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPreviewDialog() {
        LinearLayout linearLayout = new LinearLayout(this.activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m9158dp(24), m9158dp(8), m9158dp(24), m9158dp(8));
        final RichContentSinkEditText richContentSinkEditText = new RichContentSinkEditText(this.activity);
        richContentSinkEditText.setHint(text(C0070R.string.gboard_patches_keyboard_preview_input_accessibility));
        richContentSinkEditText.setInputType(16385);
        richContentSinkEditText.setSingleLine(true);
        linearLayout.addView(richContentSinkEditText, new LinearLayout.LayoutParams(-1, -2));
        final AlertDialog create = new AlertDialog.Builder(this.activity).setTitle(text(C0070R.string.gboard_patches_keyboard_preview_title)).setView(linearLayout).setPositiveButton(text(C0070R.string.gboard_patches_dialog_close), (DialogInterface.OnClickListener) null).create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                GboardKeyboardPreviewController.this.lambda$showPreviewDialog$0(create, richContentSinkEditText, dialogInterface);
            }
        });
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardKeyboardPreviewController.this.lambda$showPreviewDialog$4(dialogInterface);
            }
        });
        try {
            create.show();
            runCallbackSafely("notify keyboard preview shown", this.onDialogShown);
        } catch (Throwable th) {
            logWarningSafely("Failed to show keyboard preview dialog", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPreviewDialog$0(final AlertDialog alertDialog, final EditText editText, DialogInterface dialogInterface) {
        runSafely("initialize keyboard preview dialog", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                GboardKeyboardPreviewController.this.lambda$showPreviewDialog$1(alertDialog, editText);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPreviewDialog$1(AlertDialog alertDialog, final EditText editText) {
        Button button = alertDialog.getButton(-1);
        if (button != null) {
            button.setTextColor(this.accentColor);
        }
        Window window = alertDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(21);
        }
        editText.post(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                GboardKeyboardPreviewController.this.lambda$showPreviewDialog$2(editText);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPreviewDialog$2(final EditText editText) {
        runSafely("show keyboard from preview", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                GboardKeyboardPreviewController.this.lambda$showPreviewDialog$3(editText);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPreviewDialog$3(EditText editText) {
        editText.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) this.activity.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPreviewDialog$4(DialogInterface dialogInterface) {
        runCallbackSafely("notify keyboard preview dismissed", this.onDialogDismissed);
    }

    private void runCallbackSafely(String str, Runnable runnable) {
        runSafely(str, runnable);
    }

    private void runSafely(String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            runnable.run();
        } catch (Throwable th) {
            logWarningSafely("Failed to " + str, th);
        }
    }

    private void logWarningSafely(String str, Throwable th) {
        try {
            Log.w(TAG, str, th);
        } catch (Throwable th2) {
        }
    }

    private String text(int i) {
        return GboardSettingsText.get(this.activity, i);
    }

    private int withAlpha(int i, float f) {
        return Color.argb(Math.round(Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dp */
    public int m9158dp(int i) {
        return Math.round(i * this.activity.getResources().getDisplayMetrics().density);
    }

    private final class KeyboardIconDrawable extends Drawable {
        private final Paint paint = new Paint(1);

        KeyboardIconDrawable(int i) {
            this.paint.setColor(i);
            this.paint.setStrokeJoin(Paint.Join.ROUND);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (canvas == null || getBounds().isEmpty()) {
                return;
            }
            int save = canvas.save();
            canvas.translate(getBounds().left, getBounds().top);
            canvas.scale(getBounds().width() / 960.0f, getBounds().height() / 960.0f);
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(80.0f);
            canvas.drawRoundRect(120.0f, 240.0f, 840.0f, 720.0f, 40.0f, 40.0f, this.paint);
            this.paint.setStyle(Paint.Style.FILL);
            for (int i = 0; i < 5; i++) {
                float f = 200.0f + (i * 120.0f);
                float f2 = f + 80.0f;
                drawKeyboardKey(canvas, f, 320.0f, f2, 400.0f);
                drawKeyboardKey(canvas, f, 440.0f, f2, 520.0f);
            }
            drawKeyboardKey(canvas, 320.0f, 560.0f, 640.0f, 640.0f);
            canvas.restoreToCount(save);
        }

        private void drawKeyboardKey(Canvas canvas, float f, float f2, float f3, float f4) {
            canvas.drawRect(f, f2, f3, f4, this.paint);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.paint.setAlpha(i);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return GboardKeyboardPreviewController.this.m9158dp(24);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return GboardKeyboardPreviewController.this.m9158dp(24);
        }
    }

    private static final class RichContentSinkEditText extends EditText {
        RichContentSinkEditText(Context context) {
            super(context);
        }

        @Override // android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnection;
            try {
                inputConnection = super.onCreateInputConnection(editorInfo);
                if (inputConnection == null) {
                    return inputConnection;
                }
                try {
                    editorInfo.contentMimeTypes = (String[]) GboardKeyboardPreviewController.RICH_CONTENT_MIME_TYPES.clone();
                    return buildRichContentSink(inputConnection);
                } catch (Throwable th) {
                    th = th;
                    try {
                        Log.w(GboardKeyboardPreviewController.TAG, "Failed to create keyboard preview input connection", th);
                    } catch (Throwable th2) {
                    }
                    return inputConnection;
                }
            } catch (Throwable th3) {
                th = th3;
                inputConnection = null;
            }
        }

        private InputConnection buildRichContentSink(InputConnection inputConnection) {
            return new InputConnectionWrapper(inputConnection, false) { // from class: com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController.RichContentSinkEditText.1
                @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
                public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
                    return true;
                }
            };
        }
    }
}
