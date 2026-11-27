package com.akshaykadam.pixelboard.extension.settings.keyboardpreview;

public final class GboardKeyboardPreviewController {
    private static final int BUTTON_MARGIN_DP = 16;
    private static final int BUTTON_SIZE_DP = 56;
    private static final int CONTENT_CLEARANCE_DP = 88;
    private static final String[] RICH_CONTENT_MIME_TYPES = null;
    private static final String TAG = "GboardPatches";
    private static final int TARGET_KEYBOARD_DRAWABLE_ID = 0x7F0804A6;
    private final int accentColor;
    private final Activity activity;
    private final int iconColor;
    private ImageButton launcher;
    private final Runnable onDialogDismissed;
    private final Runnable onDialogShown;
    private final Supplier targetPackageNames;

    public static void $r8$lambda$2VjBfMLI2tw1Jg_wS-GD7MPoAkQ(GboardKeyboardPreviewController p0, FrameLayout p1) {
        p0.lambda$attachTo$0(p1);
        return;
    }

    public static void $r8$lambda$4ghPbScIRMKfsDoKyXSU09K3s8k(GboardKeyboardPreviewController p0, EditText p1) {
        p0.lambda$showPreviewDialog$2(p1);
        return;
    }

    public static void $r8$lambda$HrDSKMvjZbLLI5umhXK7wSShrKg(GboardKeyboardPreviewController p0, int p1, int p2) {
        p0.lambda$updateSafeAreaInsets$0(p1, p2);
        return;
    }

    public static void $r8$lambda$JipASGiL7HcaklOENsWbfC-WRd8(GboardKeyboardPreviewController p0, View p1) {
        p0.lambda$buildLauncher$0(p1);
        return;
    }

    public static void $r8$lambda$Lm6ktdmH25gvyVdNNOqRC4X60eQ(GboardKeyboardPreviewController p0, AlertDialog p1, EditText p2, DialogInterface p3) {
        p0.lambda$showPreviewDialog$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$OXlZVP_-rvoQhMqEQmiZYU8HmiA(GboardKeyboardPreviewController p0) {
        p0.lambda$detach$0();
        return;
    }

    public static void $r8$lambda$f0Pt0tD7i0R39xiUT8hYdzUhKp8(GboardKeyboardPreviewController p0, DialogInterface p1) {
        p0.lambda$showPreviewDialog$4(p1);
        return;
    }

    public static void $r8$lambda$joYz2aVDvjV3Ysyx0aiiYtoO3PM(GboardKeyboardPreviewController p0, AlertDialog p1, EditText p2) {
        p0.lambda$showPreviewDialog$1(p1, p2);
        return;
    }

    public static void $r8$lambda$sNgYVgHUvQJ-n97N9w9O0vjPnfc(GboardKeyboardPreviewController p0, EditText p1) {
        p0.lambda$showPreviewDialog$3(p1);
        return;
    }

    public static void $r8$lambda$yHsNllpHabIcEaOcRBYWY86N2go(GboardKeyboardPreviewController p0) {
        p0.showPreviewDialog();
        return;
    }

    static int -$$Nest$mdp(GboardKeyboardPreviewController p0, int p1) {
        p0.dp(p1);
        return GboardKeyboardPreviewController.dp(..);
    }

    static String[] -$$Nest$sfgetRICH_CONTENT_MIME_TYPES() {
        return GboardKeyboardPreviewController.RICH_CONTENT_MIME_TYPES;
    }

    static <clinit>() {
        RICH_CONTENT_MIME_TYPES = v0;
        return;
    }

    public GboardKeyboardPreviewController(Activity p0, Supplier p1, Runnable p2, Runnable p3, int p4, int p5) {
        new Object();
        activity = p0;
        targetPackageNames = p1;
        onDialogShown = p2;
        onDialogDismissed = p3;
        accentColor = p4;
        iconColor = p5;
        return;
    }

    private ImageButton buildLauncher() {
        new ImageButton(activity);
        GboardKeyboardPreviewController.buildLauncherBackground();
        new ImageButton(..).setBackground(GboardKeyboardPreviewController.buildLauncherBackground(..));
        GboardKeyboardPreviewController.loadKeyboardDrawable();
        new ImageButton(..).setImageDrawable(GboardKeyboardPreviewController.loadKeyboardDrawable(..));
        new ImageButton(..).setScaleType(ImageView$ScaleType.CENTER_INSIDE);
        GboardKeyboardPreviewController.dp(16);
        GboardKeyboardPreviewController.dp(16);
        GboardKeyboardPreviewController.dp(16);
        GboardKeyboardPreviewController.dp(16);
        new ImageButton(..).setPadding(GboardKeyboardPreviewController.dp(..), GboardKeyboardPreviewController.dp(..), GboardKeyboardPreviewController.dp(..), GboardKeyboardPreviewController.dp(..));
        GboardKeyboardPreviewController.text(R$string.gboard_patches_keyboard_preview_action);
        new ImageButton(..).setContentDescription(GboardKeyboardPreviewController.text(..));
        new ImageButton(..).setTooltipText(GboardKeyboardPreviewController.text(..));
        GboardKeyboardPreviewController.dp(8);
        new ImageButton(..).setElevation(GboardKeyboardPreviewController.dp(..));
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda9(this);
        new ImageButton(..).setOnClickListener(new GboardKeyboardPreviewController$$ExternalSyntheticLambda9(..));
        return new ImageButton(..);
    }

    private Drawable buildLauncherBackground() {
        new GradientDrawable();
        new GradientDrawable(..).setColor(accentColor);
        new GradientDrawable(..).setShape(1);
        new GradientDrawable();
        new GradientDrawable(..).setColor(-1);
        new GradientDrawable(..).setShape(1);
        GboardKeyboardPreviewController.withAlpha(iconColor, 1042536202);
        ColorStateList.valueOf(GboardKeyboardPreviewController.withAlpha(..));
        new RippleDrawable(ColorStateList.valueOf(..), new GradientDrawable(..), new GradientDrawable(..));
        return new RippleDrawable(..);
    }

    private int dp(int p0) {
        activity.getResources();
        Activity.getResources(..).getDisplayMetrics();
        Math.round(p0);
        return Math.round(..);
    }

    private void lambda$attachTo$0(FrameLayout p0) {
        if (if-eqz(p0)) goto L_1f;
        if (if-eqz(launcher)) goto L_7;
      L_7:
        GboardKeyboardPreviewController.buildLauncher();
        launcher = GboardKeyboardPreviewController.buildLauncher(..);
        launcher.setVisibility(8);
        GboardKeyboardPreviewController.launcherLayoutParams(0, 0);
        p0.addView(launcher, GboardKeyboardPreviewController.launcherLayoutParams(..));
        return;
      L_1f:
        return;
    }

    private void lambda$buildLauncher$0(View p0) {
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda2(this);
        GboardKeyboardPreviewController.runSafely("open keyboard preview", new GboardKeyboardPreviewController$$ExternalSyntheticLambda2(..));
        return;
    }

    private void lambda$detach$0() {
        if (if-eqz(launcher)) goto L_1b;
        launcher.getParent();
        if (if-eqz(ImageButton.getParent(..))) goto L_1b;
        launcher.getParent();
        ImageButton.getParent(..).removeView(launcher);
      L_1b:
        launcher = 0;
        return;
    }

    private void lambda$showPreviewDialog$0(AlertDialog p0, EditText p1, DialogInterface p2) {
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda7(this, p0, p1);
        GboardKeyboardPreviewController.runSafely("initialize keyboard preview dialog", new GboardKeyboardPreviewController$$ExternalSyntheticLambda7(..));
        return;
    }

    private void lambda$showPreviewDialog$1(AlertDialog p0, EditText p1) {
        p0.getButton(-1);
        if (if-eqz(AlertDialog.getButton(..))) goto L_c;
        AlertDialog.getButton(..).setTextColor(accentColor);
      L_c:
        p0.getWindow();
        if (if-eqz(AlertDialog.getWindow(..))) goto L_17;
        AlertDialog.getWindow(..).setSoftInputMode(21);
      L_17:
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda6(this, p1);
        p1.post(new GboardKeyboardPreviewController$$ExternalSyntheticLambda6(..));
        return;
    }

    private void lambda$showPreviewDialog$2(EditText p0) {
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda8(this, p0);
        GboardKeyboardPreviewController.runSafely("show keyboard from preview", new GboardKeyboardPreviewController$$ExternalSyntheticLambda8(..));
        return;
    }

    private void lambda$showPreviewDialog$3(EditText p0) {
        p0.requestFocus();
        activity.getSystemService("input_method");
        if (if-eqz(Activity.getSystemService(..))) goto L_13;
        Activity.getSystemService(..).showSoftInput(p0, 1);
      L_13:
        return;
    }

    private void lambda$showPreviewDialog$4(DialogInterface p0) {
        GboardKeyboardPreviewController.runCallbackSafely("notify keyboard preview dismissed", onDialogDismissed);
        return;
    }

    private void lambda$updateSafeAreaInsets$0(int p0, int p1) {
        if (if-eqz(launcher)) goto L_d;
        GboardKeyboardPreviewController.launcherLayoutParams(p0, p1);
        launcher.setLayoutParams(GboardKeyboardPreviewController.launcherLayoutParams(..));
      L_d:
        return;
    }

    private FrameLayout$LayoutParams launcherLayoutParams(int p0, int p1) {
        GboardKeyboardPreviewController.dp(56);
        GboardKeyboardPreviewController.dp(56);
        new FrameLayout$LayoutParams(GboardKeyboardPreviewController.dp(..), GboardKeyboardPreviewController.dp(..), 8388693);
        GboardKeyboardPreviewController.dp(16);
        Math.max(0, p0);
        rightMargin = GboardKeyboardPreviewController.dp(..);
        GboardKeyboardPreviewController.dp(16);
        Math.max(0, p1);
        bottomMargin = GboardKeyboardPreviewController.dp(..);
        return new FrameLayout$LayoutParams(..);
    }

    private Drawable loadKeyboardDrawable() {
        GboardKeyboardPreviewController.suppliedTargetPackageNames();
        List.iterator();
      L_a:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2a;
        List.iterator(..).next();
        activity.createPackageContext(Iterator.next(..), 0);
        Activity.createPackageContext(..).getDrawable(0x7F0804A6);
        if (if-eqz(Context.getDrawable(..))) goto L_27;
      L_27:
      L_29:
      L_2a:
        if (if-eqz(Context.getDrawable(..))) goto L_36;
        Context.getDrawable(..).mutate();
        Drawable.mutate(..).setTint(iconColor);
        return Drawable.mutate(..);
      L_36:
        new GboardKeyboardPreviewController$KeyboardIconDrawable(this, iconColor);
        return new GboardKeyboardPreviewController$KeyboardIconDrawable(..);
    }

    private void logWarningSafely(String p0, Throwable p1) {
        Log.w("GboardPatches", p0, p1);
      L_7:
        return;
    }

    private void runCallbackSafely(String p0, Runnable p1) {
        GboardKeyboardPreviewController.runSafely(p0, p1);
        return;
    }

    private void runSafely(String p0, Runnable p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        p1.run();
        new StringBuilder();
        new StringBuilder(..).append("Failed to ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        GboardKeyboardPreviewController.logWarningSafely(StringBuilder.toString(..), p1);
      L_1e:
        return;
    }

    private void showPreviewDialog() {
        new LinearLayout(activity);
        new LinearLayout(..).setOrientation(1);
        GboardKeyboardPreviewController.dp(24);
        GboardKeyboardPreviewController.dp(8);
        GboardKeyboardPreviewController.dp(24);
        GboardKeyboardPreviewController.dp(8);
        new LinearLayout(..).setPadding(GboardKeyboardPreviewController.dp(..), GboardKeyboardPreviewController.dp(..), GboardKeyboardPreviewController.dp(..), GboardKeyboardPreviewController.dp(..));
        new GboardKeyboardPreviewController$RichContentSinkEditText(activity);
        GboardKeyboardPreviewController.text(R$string.gboard_patches_keyboard_preview_input_accessibility);
        EditText.setHint(GboardKeyboardPreviewController.text(..));
        EditText.setInputType(16385);
        EditText.setSingleLine(1);
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(new GboardKeyboardPreviewController$RichContentSinkEditText(..), new LinearLayout$LayoutParams(..));
        new AlertDialog$Builder(activity);
        GboardKeyboardPreviewController.text(R$string.gboard_patches_keyboard_preview_title);
        new AlertDialog$Builder(..).setTitle(GboardKeyboardPreviewController.text(..));
        AlertDialog$Builder.setTitle(..).setView(new LinearLayout(..));
        GboardKeyboardPreviewController.text(R$string.gboard_patches_dialog_close);
        AlertDialog$Builder.setView(..).setPositiveButton(GboardKeyboardPreviewController.text(..), 0);
        AlertDialog$Builder.create();
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda4(this, AlertDialog$Builder.create(..), new GboardKeyboardPreviewController$RichContentSinkEditText(..));
        AlertDialog$Builder.create(..).setOnShowListener(new GboardKeyboardPreviewController$$ExternalSyntheticLambda4(..));
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda5(this);
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardKeyboardPreviewController$$ExternalSyntheticLambda5(..));
        AlertDialog$Builder.create(..).show();
        GboardKeyboardPreviewController.runCallbackSafely("notify keyboard preview shown", onDialogShown);
        GboardKeyboardPreviewController.logWarningSafely("Failed to show keyboard preview dialog", "notify keyboard preview shown");
      L_89:
        return;
    }

    private List suppliedTargetPackageNames() {
        if (if-nez(targetPackageNames)) goto L_6;
      L_6:
        targetPackageNames.get();
      L_e:
        if (if-nez(Supplier.get(..))) goto L_14;
        Collections.emptyList();
      L_14:
        return Collections.emptyList(..);
        GboardKeyboardPreviewController.logWarningSafely("Failed to resolve keyboard preview target packages", Collections.emptyList(..));
        Collections.emptyList();
        return Collections.emptyList(..);
    }

    private String text(int p0) {
        GboardSettingsText.get(activity, p0);
        return GboardSettingsText.get(..);
    }

    private int withAlpha(int p0, float p1) {
        Color.alpha(p0);
        Math.round(Color.alpha(..));
        Color.red(p0);
        Color.green(p0);
        Color.blue(p0);
        Color.argb(Math.round(..), Color.red(..), Color.green(..), Color.blue(..));
        return Color.argb(..);
    }

    public void attachTo(FrameLayout p0) {
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda0(this, p0);
        GboardKeyboardPreviewController.runSafely("attach keyboard preview", new GboardKeyboardPreviewController$$ExternalSyntheticLambda0(..));
        return;
    }

    public int contentBottomPadding(int p0) {
        Math.max(0, p0);
        GboardKeyboardPreviewController.dp(88);
        return Math.max(..);
        GboardKeyboardPreviewController.logWarningSafely("Failed to resolve keyboard preview content padding", Math.max(..));
        Math.max(0, GboardKeyboardPreviewController.dp(..));
        return Math.max(..);
    }

    public void detach() {
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda1(this);
        GboardKeyboardPreviewController.runSafely("detach keyboard preview", new GboardKeyboardPreviewController$$ExternalSyntheticLambda1(..));
        return;
    }

    public void updateSafeAreaInsets(int p0, int p1) {
        new GboardKeyboardPreviewController$$ExternalSyntheticLambda3(this, p0, p1);
        GboardKeyboardPreviewController.runSafely("update keyboard preview insets", new GboardKeyboardPreviewController$$ExternalSyntheticLambda3(..));
        return;
    }

}
