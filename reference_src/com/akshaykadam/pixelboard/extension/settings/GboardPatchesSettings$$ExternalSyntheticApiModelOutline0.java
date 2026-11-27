package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettings$$ExternalSyntheticApiModelOutline0 {
    public static int m() {
        WindowInsets$Type.systemBars();
        return WindowInsets$Type.systemBars(..);
    }

    public static int m(Insets p0) {
        return top;
    }

    public static long m(LongSupplier p0) {
        p0.getAsLong();
        return LongSupplier.getAsLong(..);
    }

    public static Context m(Context p0) {
        p0.createDeviceProtectedStorageContext();
        return Context.createDeviceProtectedStorageContext(..);
    }

    public static Intent m(Context p0, BroadcastReceiver p1, IntentFilter p2, int p3) {
        p0.registerReceiver(p1, p2, p3);
        return Context.registerReceiver(..);
    }

    public static Insets m(WindowInsets p0, int p1) {
        p0.getInsets(p1);
        return WindowInsets.getInsets(..);
    }

    public static LocaleList m(Configuration p0) {
        p0.getLocales();
        return Configuration.getLocales(..);
    }

    public static LocaleList m(Locale[] p0) {
        new LocaleList(p0);
        return new LocaleList(..);
    }

    public static WindowInsetsController m(Window p0) {
        p0.getInsetsController();
        return Window.getInsetsController(..);
    }

    public static CharSequence m(View p0) {
        p0.getAccessibilityPaneTitle();
        return View.getAccessibilityPaneTitle(..);
    }

    public static Object m(Supplier p0) {
        p0.get();
        return Supplier.get(..);
    }

    public static List m(RecognitionSupport p0) {
        p0.getInstalledOnDeviceLanguages();
        return RecognitionSupport.getInstalledOnDeviceLanguages(..);
    }

    public static Locale m(LocaleList p0, int p1) {
        p0.get(p1);
        return LocaleList.get(..);
    }

    public static Executor m(GboardPatchesSettingsActivity p0) {
        p0.getMainExecutor();
        return GboardPatchesSettingsActivity.getMainExecutor(..);
    }

    public static void m() {
        return;
    }

    public static void m(Configuration p0, LocaleList p1) {
        p0.setLocales(p1);
        return;
    }

    public static void m(SpeechRecognizer p0, Intent p1, Executor p2, RecognitionSupportCallback p3) {
        p0.checkRecognitionSupport(p1, p2, p3);
        return;
    }

    public static void m(View p0, CharSequence p1) {
        p0.setAccessibilityPaneTitle(p1);
        return;
    }

    public static void m(Window p0, boolean p1) {
        p0.setDecorFitsSystemWindows(p1);
        return;
    }

    public static void m(WindowInsetsController p0, int p1, int p2) {
        p0.setSystemBarsAppearance(p1, p2);
        return;
    }

    public static void m(EditorInfo p0, String[] p1) {
        contentMimeTypes = p1;
        return;
    }

    public static void m(ImageButton p0, CharSequence p1) {
        p0.setTooltipText(p1);
        return;
    }

    public static void m(TextView p0, boolean p1) {
        p0.setAccessibilityHeading(p1);
        return;
    }

    public static boolean m(Context p0) {
        p0.isDeviceProtectedStorage();
        return Context.isDeviceProtectedStorage(..);
    }

    public static boolean m(Context p0, Context p1, String p2) {
        p0.moveSharedPreferencesFrom(p1, p2);
        return Context.moveSharedPreferencesFrom(..);
    }

    public static boolean m(PackageManager p0) {
        p0.canRequestPackageInstalls();
        return PackageManager.canRequestPackageInstalls(..);
    }

    public static boolean m(LocaleList p0) {
        p0.isEmpty();
        return LocaleList.isEmpty(..);
    }

    public static boolean m(UserManager p0) {
        p0.isUserUnlocked();
        return UserManager.isUserUnlocked(..);
    }

    public static boolean m(Set p0, Predicate p1) {
        p0.removeIf(p1);
        return Set.removeIf(..);
    }

    public static int m$1(Insets p0) {
        return bottom;
    }

    public static void m$1(View p0, CharSequence p1) {
        p0.setTooltipText(p1);
        return;
    }

    public static int m$2(Insets p0) {
        return right;
    }

    public static void m$2(View p0, CharSequence p1) {
        p0.setStateDescription(p1);
        return;
    }

}
