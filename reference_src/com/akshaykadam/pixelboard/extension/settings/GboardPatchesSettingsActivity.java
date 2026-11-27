package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsActivity extends Activity {
    private static final String ABOUT_AUTHOR_URL = "https://github.com/Akshayykadam";
    private static final String ABOUT_PATCH_REPOSITORY_URL = "https://github.com/Akshayykadam/PixelBoard";
    public static final String ACTION_UPDATES = "com.akshaykadam.pixelboard.action.UPDATES";
    private static final String DOCUMENT_PICKER_FAILED = "Unable to open file picker.";
    private static final String DOCUMENT_READ_FAILED = "Failed to import file.";
    private static final String DOCUMENT_TYPE_FALLBACK = "text/plain";
    private static final String DOCUMENT_WRITE_FAILED = "Failed to export file.";
    private static final String ENTER_PREF_HEADER_EXTRA = "ENTER_PREF_HEADER";
    public static final String EXTRA_NAVIGATION_PATH = "com.akshaykadam.pixelboard.extension.extra.PATCHES_NAVIGATION_PATH";
    private static final String GBOARD_PACKAGE_REVERSED_DEV = "com.akshaykadam.pixelboard";
    private static final String GBOARD_PACKAGE_STABLE = "com.google.android.inputmethod.latin";
    private static final String GBOARD_SETTINGS_ACTIVITY_CLASS = "com.google.android.apps.inputmethod.latin.preference.SettingsActivity";
    private static final String LIVE_TRANSCRIBE_PACKAGE_NAME = "com.google.audio.hearing.visualization.accessibility.scribe";
    private static final String LIVE_TRANSCRIBE_PLAY_STORE_URL = "https://play.google.com/store/apps/details?id=com.google.audio.hearing.visualization.accessibility.scribe";
    private static final int NO_SCROLL_POSITION_REQUESTED = 0xFFFFFFFF;
    private static final long OFFLINE_SPEECH_LANGUAGE_QUERY_TIMEOUT_MS = 10000L;
    private static final String PLAY_STORE_PACKAGE_NAME = "com.android.vending";
    private static final int REQUEST_CREATE_BINARY_DOCUMENT = 18248;
    private static final int REQUEST_CREATE_TEXT_DOCUMENT = 18242;
    private static final int REQUEST_OPEN_BINARY_DOCUMENT = 18249;
    private static final int REQUEST_OPEN_DOCUMENT_TREE = 18246;
    private static final int REQUEST_OPEN_TEXT_DOCUMENT = 18243;
    private static final int REQUEST_RUNTIME_PERMISSION = 18247;
    private static final long RESTART_CRASH_RECOVERY_RESTORE_DELAY_MS = 2000L;
    private static final long RESTART_DELAY_MS = 500L;
    private static final long RESTART_ICON_ROTATION_DURATION_MS = 700L;
    private static final String SPEECH_SERVICES_PACKAGE_NAME = "com.google.android.tts";
    private static final String SPEECH_SERVICES_PLAY_STORE_URL = "https://play.google.com/store/apps/details?id=com.google.android.tts";
    private static final String SPEECH_SERVICES_RECOGNITION_SERVICE_CLASS_NAME = "com.google.android.apps.speech.tts.googletts.service.GoogleTTSRecognitionService";
    private static final String SUPPORTED_DEVELOPER_OPTIONS_TARGET_VERSION = "18.0.3.954559732-release-arm64-v8a";
    private static final String TAG = "GboardPatches";
    private static final int TOOLBAR_HEIGHT_DP = 56;
    private static final String TOOLBAR_TITLE_PATCHES = "Patches";
    private final Map accessibilityFocusKeyByDepth;
    private String accessibilityFocusedRowKey;
    private int appliedScreenDepth;
    private Object backInvokedCallback;
    private final ExecutorService backgroundStateExecutor;
    private LinearLayout contentColumn;
    private ScrollView contentScrollView;
    private final Runnable deferredRenderRunnable;
    private boolean featureLifecycleEnabled;
    private List features;
    private boolean featuresInitialized;
    private TextView footerVersionView;
    private TextView headerBadgeView;
    private TextView headerSummaryView;
    private TextView headerTitleView;
    private boolean initialFeatureFromIntentHandled;
    private GboardKeyboardPreviewController keyboardPreviewController;
    private GboardPatchesSettingsContract$Feature lifecycleVisibleFeature;
    private int offlineSpeechLanguageQueryGeneration;
    private Runnable offlineSpeechLanguageQueryTimeoutRunnable;
    private GboardPatchesSettingsContract$OfflineSpeechLanguages offlineSpeechLanguages;
    private SpeechRecognizer offlineSpeechRecognizer;
    private GboardPatchesSettingsActivity$Palette palette;
    private LinearLayout panelContainer;
    private GboardPatchesSettingsContract$BinaryDocumentConsumer pendingBinaryDocumentReader;
    private GboardPatchesSettingsActivity$PendingBinaryDocumentWrite pendingBinaryDocumentWrite;
    private GboardPatchesSettingsContract$StringValueConsumer pendingDocumentTreeConsumer;
    private GboardPatchesSettingsContract$BooleanValueConsumer pendingPermissionConsumer;
    private GboardPatchesSettingsContract$StringValueConsumer pendingTextDocumentReader;
    private GboardPatchesSettingsActivity$PendingTextDocumentWrite pendingTextDocumentWrite;
    private int requestedScrollYOnNextScreenApply;
    private View restartButton;
    private ObjectAnimator restartButtonAnimator;
    private final Map rowIconAnimators;
    private final Map rowViewsByAccessibilityKey;
    private LinearLayout screenActionContainer;
    private final ExecutorService screenBuildExecutor;
    private final Object screenBuildLock;
    private final Handler screenRefreshHandler;
    private final Runnable screenRefreshRunnable;
    private final GboardPatchesSettingsScrollState scrollState;
    private final GboardPatchesSettingsOrchestrator settingsOrchestrator;
    private boolean standaloneFeatureMode;
    private TextView toolbarTitleView;
    private FrameLayout toolbarView;

    public static void $r8$lambda$-ostHVTOkHqAlJDUuQXJM2dZBvM(GboardPatchesSettingsActivity p0, String p1, int p2, DialogInterface p3, int p4) {
        p0.lambda$showUnsupportedDeveloperOptionsPackageDialog$0(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$0OvkuqGvcqBhVFQEwTJUVc7Q7EI(GboardPatchesSettingsActivity p0, String p1, Runnable p2, String p3, GboardPatchesSettingsContract$StringValueConsumer p4) {
        p0.lambda$showChoiceDialog$1(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$0pR6CZ32t9ZzlyR3VLpDGZBgt6Y(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$PreviewSpec p1, View p2) {
        p0.lambda$buildPreviewButton$0(p1, p2);
        return;
    }

    public static void $r8$lambda$1F63XISj7KRKOoWzKJ_qVR3pvj4(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$PreviewSpec p1) {
        p0.lambda$buildPreviewButton$1(p1);
        return;
    }

    public static Object $r8$lambda$2qgLD5VkuD-tqLtnQiCuYeXraO4(GboardPatchesSettingsActivity p0, Object p1, Method p2, Object[] p3) {
        p0.lambda$registerBackCallback$0(p1, p2, p3);
        return GboardPatchesSettingsActivity.lambda$registerBackCallback$0(..);
    }

    public static void $r8$lambda$3BVMZ-jB477pxhB3HY6EppWDgQY(GboardPatchesSettingsActivity p0, LinearLayout p1, GboardPatchesSettingsContract$SelectorRow p2, View p3) {
        p0.lambda$createSelectorRow$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$3rd3At9k1H6_3TWUPs8F5tUpC3M(GboardPatchesSettingsActivity p0, String p1, GboardPatchesSettingsContract$BooleanValueConsumer p2) {
        p0.lambda$requestRuntimePermission$0(p1, p2);
        return;
    }

    public static void $r8$lambda$4gPDmoerJ6GV7T6-OpmYNZ9vd5Q(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$StringListConsumer p1, List p2) {
        p0.lambda$showMultiChoiceDialog$3(p1, p2);
        return;
    }

    public static void $r8$lambda$74nioJ8eyUEKRNrie_MqjvpRZSM(GboardPatchesSettingsActivity p0, int p1) {
        p0.lambda$queryOfflineSpeechLanguages$0(p1);
        return;
    }

    public static void $r8$lambda$A2a5e4nAwlCccSDAkfuU0gpd8UI(GboardPatchesSettingsActivity p0, Context p1, ArrayList p2) {
        p0.lambda$requestGboardRestart$0(p1, p2);
        return;
    }

    public static void $r8$lambda$A_ZQc1QlaJo6Ue8BUAGrs6LzxD0(GboardPatchesSettingsActivity p0, int p1, GboardPatchesSettingsContract$Screen p2, GboardPatchesSettingsContract$Feature p3) {
        p0.lambda$buildAndApplyCurrentScreen$1(p1, p2, p3);
        return;
    }

    public static List $r8$lambda$BPeSQ30rNvgI_6uWRF5tfEG9bFc(GboardPatchesSettingsActivity p0) {
        p0.targetSettingsPackages();
        return GboardPatchesSettingsActivity.targetSettingsPackages(..);
    }

    public static void $r8$lambda$Bju-RJyBYPe0iMHSVn_94YKKOds(GboardPatchesSettingsActivity p0, Runnable p1, DialogInterface p2, int p3) {
        p0.lambda$showConfirmDialog$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$D1oeezy8nRWDqJzU52cEldSX6_U(GboardPatchesSettingsActivity p0, View p1) {
        p0.lambda$buildBackButton$0(p1);
        return;
    }

    public static void $r8$lambda$DNcRRhs0P-npeo6y9FOL5ffpoIM(GboardPatchesSettingsActivity p0, String p1) {
        p0.lambda$openBatteryOptimizationSettings$0(p1);
        return;
    }

    public static void $r8$lambda$DP8uoM1a_PDn0BvNonbrFdsThl4(GboardPatchesSettingsActivity p0, Context p1) {
        p0.lambda$scheduleRestartCrashRecoveryGuardRestore$0(p1);
        return;
    }

    public static void $r8$lambda$EFL3Ll81si3erHTpIm5Ps9BifWQ(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$PreviewSpec p1) {
        p0.lambda$createRowView$0(p1);
        return;
    }

    public static void $r8$lambda$EJrYd-xWRgVwCeifWiMB_WXQZfo(GboardPatchesSettingsActivity p0, GboardPatchesSettingsActivity$AccessibleRow p1, Switch p2, View p3) {
        p0.lambda$createToggleRow$2(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$EYB8i4Gx7JR84TuztOK-FKlg1D8(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$ToggleRow p1, boolean p2) {
        p0.lambda$createToggleRow$1(p1, p2);
        return;
    }

    public static void $r8$lambda$FNdx8nI6Xn84BYkYJnP1wg-wmow(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$TextValueConsumer p1, EditText p2, AlertDialog p3, View p4) {
        p0.lambda$showTextInputDialog$1(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$Ga6b7SpldUEcVD8l2R3eZ8L3rik(GboardPatchesSettingsActivity p0, List p1) {
        p0.lambda$openInitialFeatureFromIntentIfNeeded$0(p1);
        return;
    }

    public static void $r8$lambda$Ii_KPOuICCjMm2M7YITL6Qa3VvQ(GboardPatchesSettingsActivity p0, View p1) {
        p0.lambda$buildRestartButton$1(p1);
        return;
    }

    public static void $r8$lambda$J7c3vcBYlwTMOp8uAAOljKmYJO0(GboardPatchesSettingsActivity p0, GboardPatchesSettingsActivity$AccessibleRow p1, ImageView p2, GboardPatchesSettingsContract$CommandRow p3, View p4) {
        p0.lambda$createCommandRow$0(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$N9i6gVRv1nFwVTtLVshx4QbaUtY(GboardPatchesSettingsActivity p0, SharedPreferences p1, boolean p2) {
        p0.lambda$buildRootScreen$4(p1, p2);
        return;
    }

    public static void $r8$lambda$OpYKOvSb8eQWJZ02s5GG1J57NrM(GboardPatchesSettingsActivity p0, GboardPatchesSettingsActivity$AccessibleRow p1, GboardPatchesSettingsContract$RadioRow p2, View p3) {
        p0.lambda$createRadioRow$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$OtGbqOLQBjUA723XTP4Xxa4dx-4(GboardPatchesSettingsActivity p0, int p1) {
        p0.lambda$enqueueScreenBuild$0(p1);
        return;
    }

    public static void $r8$lambda$QhCrSNpOdnDVY71xvzkOevxKPpE(GboardPatchesSettingsActivity p0, Runnable[] p1, DialogInterface p2) {
        p0.lambda$showChoiceDialog$3(p1, p2);
        return;
    }

    public static void $r8$lambda$R7lX_c68MYqCH1wpZDiydI7j8JI(GboardPatchesSettingsActivity p0, View p1, GboardPatchesSettingsContract$DangerRow p2, View p3) {
        p0.lambda$createDangerRow$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$ScinhRRqyVvOsTH_vrw9Ovarew8(GboardPatchesSettingsActivity p0, int p1) {
        p0.lambda$scrollContentToPositionAfterLayout$0(p1);
        return;
    }

    public static void $r8$lambda$TX19KOhz1f1ntXOsnuftk-EIF00(GboardPatchesSettingsActivity p0, LinearLayout p1, GboardPatchesSettingsContract$NavigationRow p2, View p3) {
        p0.lambda$createNavigationRow$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$TosTNrpbeg9IU38MndogmEQJbsw(GboardPatchesSettingsActivity p0, FrameLayout p1) {
        p0.lambda$buildPreviewVideoView$2(p1);
        return;
    }

    public static void $r8$lambda$Xo7UTuc-bUrYkUDvznuPGH64ydw(GboardPatchesSettingsActivity p0, List p1) {
        p0.lambda$restoreNavigationPathFromIntent$0(p1);
        return;
    }

    public static void $r8$lambda$Ym8Afq46MlqERLwaxcPQtE38oNA(GboardPatchesSettingsActivity p0, String p1) {
        p0.lambda$openAllFilesAccessSettings$0(p1);
        return;
    }

    public static void $r8$lambda$Z7bCJ7lWbG1dE1OiSVlOAyqehaY(GboardPatchesSettingsActivity p0) {
        p0.initializeFeaturesAndRenderSafely();
        return;
    }

    public static void $r8$lambda$cX6WjpOkeM0FcJvbBwk5JxauC1E(GboardPatchesSettingsActivity p0, SharedPreferences p1, Context p2, boolean p3) {
        p0.lambda$buildRootScreen$3(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$cqrpB2A-e_4kJsjwmNtXnJnz4TU(GboardPatchesSettingsActivity p0, DialogInterface p1) {
        p0.lambda$showConfirmDialog$1(p1);
        return;
    }

    public static void $r8$lambda$fxQagPYhAMbYEH0S13bBMV0wPjk(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$ToggleRow p1, CompoundButton p2, boolean p3) {
        p0.lambda$createToggleRow$0(p1, p2, p3);
        return;
    }

    public static void $r8$lambda$gzQ3Ra1oFGxhUuw-znXKMK_ETpc(GboardPatchesSettingsActivity p0, List p1, DialogInterface p2) {
        p0.lambda$showPreviewDialog$0(p1, p2);
        return;
    }

    public static void $r8$lambda$h2AHj8CetLOubjP_kdbiOMZk8zE(GboardPatchesSettingsActivity p0, int p1, IllegalStateException p2) {
        p0.lambda$buildAndApplyCurrentScreen$0(p1, p2);
        return;
    }

    public static void $r8$lambda$iKzD5lsUYDaV2QlCGGuc12UTc6s(GboardPatchesSettingsActivity p0, String p1, Runnable p2, String p3, GboardPatchesSettingsContract$StringValueConsumer p4) {
        p0.lambda$showChoiceDialog$2(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$j8QN9AhhZ4P8ol_9sKjT13GxUKc(GboardPatchesSettingsActivity p0, DialogInterface p1) {
        p0.lambda$showUnsupportedDeveloperOptionsPackageDialog$1(p1);
        return;
    }

    public static void $r8$lambda$jIQYvZlYh24YwV3obHKKauHX7ac(GboardPatchesSettingsActivity p0, String[] p1, boolean[] p2, Runnable[] p3, GboardPatchesSettingsContract$StringListConsumer p4, AlertDialog p5, View p6) {
        p0.lambda$showMultiChoiceDialog$2(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static void $r8$lambda$kPk4TCss6nMNfRhxrAfXYjxN-Eg(GboardPatchesSettingsActivity p0, EditText p1, GboardPatchesSettingsContract$PositiveIntegerConsumer p2, AlertDialog p3, View p4) {
        p0.lambda$showPositiveIntegerDialog$1(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$l37EB0SKdq9z0yZ6EmETx1l2zo0(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$ManagedDialogAction p1) {
        p0.lambda$showManagedDialog$0(p1);
        return;
    }

    public static boolean $r8$lambda$l_v62QWUEKMAO0dEX9hBwUH6dD0(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$PreviewVideo p1, FrameLayout p2, MediaPlayer p3, int p4, int p5) {
        p0.lambda$buildPreviewVideoView$1(p1, p2, p3, p4, p5);
        return GboardPatchesSettingsActivity.lambda$buildPreviewVideoView$1(..);
    }

    public static void $r8$lambda$mAEpNbqaCYNxxMU2vZeTKBFunlE(GboardPatchesSettingsActivity p0, String p1) {
        p0.lambda$showMessage$0(p1);
        return;
    }

    public static void $r8$lambda$mMZS_o8Z61Tep16yl3_kpCXtLok(GboardPatchesSettingsActivity p0, VideoView p1, FrameLayout p2, boolean p3, MediaPlayer p4) {
        p0.lambda$buildPreviewVideoView$0(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$phNh4SO0XcpzJjat9be0oWksKNg(GboardPatchesSettingsActivity p0, SharedPreferences p1, boolean p2) {
        p0.lambda$buildRootScreen$0(p1, p2);
        return;
    }

    public static void $r8$lambda$pz1fVnbFPveLwvLfYW_N6XcySW4(GboardPatchesSettingsActivity p0, Runnable[] p1, DialogInterface p2) {
        p0.lambda$showMultiChoiceDialog$5(p1, p2);
        return;
    }

    public static boolean $r8$lambda$qk5gNeEUIefGZCeMcb5yY-JTh-4(GboardPatchesSettingsActivity p0, View p1) {
        p0.lambda$buildRestartButton$0(p1);
        return GboardPatchesSettingsActivity.lambda$buildRestartButton$0(..);
    }

    public static void $r8$lambda$rFM2FNl4NJnR_K3rI2v96Dmixao(GboardPatchesSettingsActivity p0) {
        p0.renderCurrentScreenSafely();
        return;
    }

    public static void $r8$lambda$sNQSL77EHeh-KCGev6jCOuaUQgo(GboardPatchesSettingsActivity p0, AlertDialog p1, GboardPatchesSettingsContract$TextValueConsumer p2, EditText p3, DialogInterface p4) {
        p0.lambda$showTextInputDialog$0(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$sQ2ezTF5-eTJAcYIW9sOIk2i4yc(GboardPatchesSettingsActivity p0, DialogInterface p1) {
        p0.lambda$showTextInputDialog$2(p1);
        return;
    }

    public static void $r8$lambda$tATvAOWeO0-KKBCaeBMvwtmO-Jc(GboardPatchesSettingsActivity p0, DialogInterface p1) {
        p0.lambda$showPositiveIntegerDialog$2(p1);
        return;
    }

    public static void $r8$lambda$wDoNBYS6CKk6OclKG_FJgC_zhhw(GboardPatchesSettingsActivity p0, AlertDialog p1, EditText p2, GboardPatchesSettingsContract$PositiveIntegerConsumer p3, DialogInterface p4) {
        p0.lambda$showPositiveIntegerDialog$0(p1, p2, p3, p4);
        return;
    }

    public static void $r8$lambda$weQQ2MQudDD5pIqn6MbuL141Svw(GboardPatchesSettingsActivity p0, GboardPatchesSettingsContract$PreviewSpec p1) {
        p0.lambda$createRowView$1(p1);
        return;
    }

    public static void $r8$lambda$x_fGQr7hnPfiAz2Ar1vnOlhkVQ0(GboardPatchesSettingsActivity p0, String[] p1, Runnable[] p2, String p3, Runnable p4, GboardPatchesSettingsContract$StringValueConsumer p5, DialogInterface p6, int p7) {
        p0.lambda$showChoiceDialog$0(p1, p2, p3, p4, p5, p6, p7);
        return;
    }

    public static void $r8$lambda$xlO4b047Q8r4WqD-xjeE9rpVp3M(GboardPatchesSettingsActivity p0, AlertDialog p1, String[] p2, boolean[] p3, Runnable[] p4, GboardPatchesSettingsContract$StringListConsumer p5, DialogInterface p6) {
        p0.lambda$showMultiChoiceDialog$1(p1, p2, p3, p4, p5, p6);
        return;
    }

    public static WindowInsets $r8$lambda$zjf5ovORmWbLi8jOILrq6jm8XmM(GboardPatchesSettingsActivity p0, View p1, WindowInsets p2) {
        p0.lambda$installWindowInsetsHandling$0(p1, p2);
        return GboardPatchesSettingsActivity.lambda$installWindowInsetsHandling$0(..);
    }

    static int -$$Nest$fgetofflineSpeechLanguageQueryGeneration(GboardPatchesSettingsActivity p0) {
        return offlineSpeechLanguageQueryGeneration;
    }

    static GboardPatchesSettingsActivity$Palette -$$Nest$fgetpalette(GboardPatchesSettingsActivity p0) {
        return palette;
    }

    static void -$$Nest$fputaccessibilityFocusedRowKey(GboardPatchesSettingsActivity p0, String p1) {
        accessibilityFocusedRowKey = p1;
        return;
    }

    static void -$$Nest$mcompleteOfflineSpeechLanguageQuery(GboardPatchesSettingsActivity p0, int p1, GboardPatchesSettingsContract$OfflineSpeechLanguages p2) {
        p0.completeOfflineSpeechLanguageQuery(p1, p2);
        return;
    }

    static int -$$Nest$mdp(GboardPatchesSettingsActivity p0, float p1) {
        p0.dp(p1);
        return GboardPatchesSettingsActivity.dp(..);
    }

    static int -$$Nest$mdp(GboardPatchesSettingsActivity p0, int p1) {
        p0.dp(p1);
        return GboardPatchesSettingsActivity.dp(..);
    }

    static int -$$Nest$smblendAlpha(int p0, float p1) {
        GboardPatchesSettingsActivity.blendAlpha(p0, p1);
        return GboardPatchesSettingsActivity.blendAlpha(..);
    }

    public GboardPatchesSettingsActivity() {
        new Activity();
        new GboardPatchesSettingsOrchestrator();
        settingsOrchestrator = new GboardPatchesSettingsOrchestrator(..);
        new GboardPatchesSettingsScrollState();
        scrollState = new GboardPatchesSettingsScrollState(..);
        new HashMap();
        rowViewsByAccessibilityKey = new HashMap(..);
        new HashMap();
        accessibilityFocusKeyByDepth = new HashMap(..);
        new WeakHashMap();
        rowIconAnimators = new WeakHashMap(..);
        appliedScreenDepth = -1;
        Looper.getMainLooper();
        new Handler(Looper.getMainLooper(..));
        screenRefreshHandler = new Handler(..);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda8(new Activity(..));
        screenRefreshRunnable = new GboardPatchesSettingsActivity$$ExternalSyntheticLambda8(..);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda9(new Activity(..));
        deferredRenderRunnable = new GboardPatchesSettingsActivity$$ExternalSyntheticLambda9(..);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda10();
        Executors.newSingleThreadExecutor(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda10(..));
        screenBuildExecutor = Executors.newSingleThreadExecutor(..);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda11();
        Executors.newSingleThreadExecutor(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda11(..));
        backgroundStateExecutor = Executors.newSingleThreadExecutor(..);
        new Object();
        screenBuildLock = new Object(..);
        requestedScrollYOnNextScreenApply = 0;
        GboardPatchesSettingsContract$OfflineSpeechLanguages.loading();
        offlineSpeechLanguages = GboardPatchesSettingsContract$OfflineSpeechLanguages.loading(..);
        return;
    }

    private boolean applyOrchestration(GboardPatchesSettingsOrchestrator$Transition p0) {
        p0.getEffects();
        List.iterator();
      L_b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5c;
        List.iterator(..).next();
        Iterator.next(..).getKind();
        GboardPatchesSettingsOrchestrator$EffectKind.ordinal();
        Iterator.next(..).getPayload();
        if (if-eqz(GboardPatchesSettingsOrchestrator$Effect.getPayload(..))) goto L_5b;
        GboardPatchesSettingsContract$Intent.apply(this);
        GboardPatchesSettingsActivity.cancelDeferredRender();
        GboardPatchesSettingsActivity.cancelScheduledScreenRefresh();
        GboardPatchesSettingsOrchestrator$Effect.getDelayMs();
        GboardPatchesSettingsActivity.scheduleScreenRefresh(GboardPatchesSettingsOrchestrator$Effect.getDelayMs(..), GboardPatchesSettingsActivity$8.$SwitchMap$com$akshaykadam$pixelboard$extension$settings$GboardPatchesSettingsOrchestrator$EffectKind);
        if (if-ne(requestedScrollYOnNextScreenApply, -1)) goto L_5b;
        GboardPatchesSettingsActivity.requestScrollPositionOnNextScreenApply(0);
        GboardPatchesSettingsActivity.refreshOfflineSpeechLanguagesForCurrentFeature();
        requestedScrollYOnNextScreenApply.getGeneration();
        GboardPatchesSettingsActivity.enqueueScreenBuild(GboardPatchesSettingsOrchestrator$Effect.getGeneration(..));
      L_5b:
      L_5c:
        GboardPatchesSettingsActivity.syncVisibleFeatureLifecycle();
        return 1;
    }

    private void applyPanelStyle(GboardPatchesSettingsContract$PanelStyle p0) {
        if (if-nez(panelContainer)) goto L_5;
        return;
      L_5:
        panelContainer.setBackground(0);
        panelContainer.setPadding(0, 0, 0, 0);
        return;
    }

    private void applyScreen(GboardPatchesSettingsContract$Screen p0) {
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getBackStack();
        List.size();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        if (if-nez(GboardPatchesSettingsOrchestrator$State.getCurrent(..))) goto L_17;
      L_17:
      L_18:
        if (if-ltz(appliedScreenDepth)) goto L_2a;
        Integer.valueOf(appliedScreenDepth);
        accessibilityFocusKeyByDepth.put(Integer.valueOf(..), accessibilityFocusedRowKey);
      L_2a:
        rowViewsByAccessibilityKey.clear();
        p0.getToolbarTitle();
        toolbarTitleView.setText(GboardPatchesSettingsContract$Screen.getToolbarTitle(..));
        if (if-eqz(restartButton)) goto L_4c;
        p0.isRestartActionVisible();
        if (if-eqz(GboardPatchesSettingsContract$Screen.isRestartActionVisible(..))) goto L_48;
      L_48:
      L_49:
        restartButton.setVisibility(8);
      L_4c:
        p0.getHeaderBadge();
        headerBadgeView.setText(GboardPatchesSettingsContract$Screen.getHeaderBadge(..));
        p0.getHeaderTitle();
        headerTitleView.setText(GboardPatchesSettingsContract$Screen.getHeaderTitle(..));
        p0.getHeaderSummary();
        headerSummaryView.setText(GboardPatchesSettingsContract$Screen.getHeaderSummary(..));
        p0.getHeaderSummary();
        TextUtils.isEmpty(GboardPatchesSettingsContract$Screen.getHeaderSummary(..));
        if (if-eqz(TextUtils.isEmpty(..))) goto L_75;
      L_75:
      L_76:
        headerSummaryView.setVisibility(0);
        p0.getPanelStyle();
        GboardPatchesSettingsActivity.applyPanelStyle(GboardPatchesSettingsContract$Screen.getPanelStyle(..));
        GboardPatchesSettingsActivity.stopRowIconAnimations();
        panelContainer.removeAllViews();
        p0.getStatusBlocks();
        List.iterator();
      L_90:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_a6;
        List.iterator(..).next();
        GboardPatchesSettingsActivity.createStatusBlockView(Iterator.next(..));
        panelContainer.addView(GboardPatchesSettingsActivity.createStatusBlockView(..));
      L_a6:
        p0.getSections();
        List.iterator();
      L_ae:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_c4;
        List.iterator(..).next();
        GboardPatchesSettingsActivity.createSectionView(Iterator.next(..));
        panelContainer.addView(GboardPatchesSettingsActivity.createSectionView(..));
      L_c4:
        screenActionContainer.removeAllViews();
        p0.getPrimaryAction();
        if (if-nez(GboardPatchesSettingsContract$Screen.getPrimaryAction(..))) goto L_d5;
        screenActionContainer.setVisibility(8);
      L_d5:
        Collections.singletonList(screenActionContainer);
        new GboardPatchesSettingsContract$Section(0, Collections.singletonList(..));
        GboardPatchesSettingsActivity.createSectionView(new GboardPatchesSettingsContract$Section(..));
        screenActionContainer.addView(GboardPatchesSettingsActivity.createSectionView(..));
        screenActionContainer.setVisibility(0);
      L_ed:
        GboardPatchesSettingsActivity.consumeRequestedScrollPositionOnNextScreenApply();
        if (if-ltz(GboardPatchesSettingsActivity.consumeRequestedScrollPositionOnNextScreenApply(..))) goto L_f6;
        GboardPatchesSettingsActivity.scrollContentToPositionAfterLayout(GboardPatchesSettingsActivity.consumeRequestedScrollPositionOnNextScreenApply(..));
      L_f6:
        GboardPatchesSettingsActivity.restoreAccessibilityFocus(List.size(..));
        return;
    }

    private void applySwitchTint(Switch p0) {
        p0.setThumbTintList(0);
        p0.setTrackTintList(0);
        new GboardPatchesSettingsActivity$Material3SwitchTrackDrawable(this);
        p0.setTrackDrawable(new GboardPatchesSettingsActivity$Material3SwitchTrackDrawable(..));
        new GboardPatchesSettingsActivity$Material3SwitchThumbDrawable(this);
        p0.setThumbDrawable(new GboardPatchesSettingsActivity$Material3SwitchThumbDrawable(..));
        GboardPatchesSettingsActivity.dp(52);
        p0.setSwitchMinWidth(GboardPatchesSettingsActivity.dp(..));
        p0.setThumbTextPadding(0);
        p0.setShowText(0);
        return;
    }

    private void bindActionRowState(LinearLayout p0, TextView p1, TextView p2, TextView p3, boolean p4) {
        p0.setEnabled(p4);
        p0.setClickable(p4);
        if (if-eqz(p4)) goto L_d;
      L_d:
      L_f:
        p1.setTextColor(textDisabled);
        if (if-eqz(p4)) goto L_19;
      L_19:
      L_1b:
        p2.setTextColor(textDisabled);
        if (if-eqz(p3)) goto L_2c;
        if (if-eqz(p4)) goto L_27;
      L_27:
      L_29:
        p3.setTextColor(textDisabled);
      L_2c:
        if (if-eqz(p4)) goto L_31;
      L_31:
      L_34:
        p0.setAlpha(1064011039);
        return;
    }

    private void bindSelectorRowState(LinearLayout p0, TextView p1, TextView p2, LinearLayout p3, TextView p4, boolean p5) {
        GboardPatchesSettingsActivity.bindActionRowState(p0, p1, p2, p4, p5);
        if (if-eqz(p3)) goto L_27;
      L_c:
        p3.getChildCount();
        if (if-ge(0, LinearLayout.getChildCount(..))) goto L_27;
        p3.getChildAt(0);
        LinearLayout.getChildAt(..).setEnabled(p5);
        if (if-eqz(p5)) goto L_1e;
      L_1e:
      L_21:
        LinearLayout.getChildAt(..).setAlpha(1063675494);
      L_27:
        return;
    }

    private void bindSwitchRowState(LinearLayout p0, TextView p1, TextView p2, LinearLayout p3, Switch p4, boolean p5) {
        p0.setEnabled(p5);
        p0.setClickable(p5);
        p4.setEnabled(p5);
        if (if-eqz(p5)) goto L_10;
      L_10:
      L_12:
        p1.setTextColor(textDisabled);
        if (if-eqz(p5)) goto L_1c;
      L_1c:
      L_1e:
        p2.setTextColor(textDisabled);
        if (if-eqz(p3)) goto L_40;
      L_26:
        p3.getChildCount();
        if (if-ge(0, LinearLayout.getChildCount(..))) goto L_40;
        p3.getChildAt(0);
        LinearLayout.getChildAt(..).setEnabled(p5);
        if (if-eqz(p5)) goto L_37;
      L_37:
      L_3a:
        LinearLayout.getChildAt(..).setAlpha(1063675494);
      L_40:
        if (if-eqz(p5)) goto L_43;
      L_43:
      L_46:
        p0.setAlpha(1064011039);
        return;
    }

    private static int blendAlpha(int p0, float p1) {
        Color.alpha(p0);
        Math.round(Color.alpha(..));
        Color.red(p0);
        Color.green(p0);
        Color.blue(p0);
        Color.argb(Math.round(..), Color.red(..), Color.green(..), Color.blue(..));
        return Color.argb(..);
    }

    private void buildAndApplyCurrentScreen(int p0) {
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.isFatal();
        if (if-eqz(GboardPatchesSettingsOrchestrator$State.isFatal(..))) goto L_d;
        return;
      L_d:
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        GboardPatchesSettingsActivity.ensureFeaturesInitialized();
        GboardPatchesSettingsActivity.openInitialFeatureFromIntentIfNeeded();
        if (if-eqz(GboardPatchesSettingsActivity.openInitialFeatureFromIntentIfNeeded(..))) goto L_23;
        return;
      L_23:
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        if (if-nez(GboardPatchesSettingsOrchestrator$State.getCurrent(..))) goto L_36;
        GboardPatchesSettingsActivity.buildRootScreen();
      L_36:
        GboardPatchesSettingsContract$Feature.buildScreen(this);
      L_3a:
      L_41:
        Log.w("GboardPatches", "Failed to render settings screen", GboardPatchesSettingsOrchestrator$State.getCurrent(..));
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        GboardPatchesSettingsActivity.buildFeatureErrorScreen(GboardPatchesSettingsOrchestrator$State.getCurrent(..));
      L_58:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda57(this, p0, GboardPatchesSettingsActivity.buildFeatureErrorScreen(..), GboardPatchesSettingsContract$Feature.buildScreen(..));
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda57(..));
        return;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda56(this, p0, GboardPatchesSettingsActivity.buildFeatureErrorScreen(..));
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda56(..));
        return;
    }

    private View buildBackButton() {
        new GboardPatchesSettingsActivity$3(this, this);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_navigate_up);
        View.setContentDescription(GboardPatchesSettingsActivity.text(..));
        GboardPatchesSettingsActivity.dp(48);
        GboardPatchesSettingsActivity.dp(48);
        new LinearLayout$LayoutParams(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        View.setLayoutParams(new LinearLayout$LayoutParams(..));
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.buildRippleDrawable(GboardPatchesSettingsActivity.dp(..));
        View.setBackground(GboardPatchesSettingsActivity.buildRippleDrawable(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda16(this);
        View.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda16(..));
        return new GboardPatchesSettingsActivity$3(..);
    }

    private GboardPatchesSettingsActivity$AccessibleRow buildBaseRow() {
        new GboardPatchesSettingsActivity$AccessibleRow(this);
        GboardPatchesSettingsActivity$AccessibleRow.setOrientation(0);
        GboardPatchesSettingsActivity$AccessibleRow.setGravity(16);
        GboardPatchesSettingsActivity.dp(64);
        GboardPatchesSettingsActivity$AccessibleRow.setMinimumHeight(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity$AccessibleRow.setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.buildRippleDrawable(0);
        GboardPatchesSettingsActivity$AccessibleRow.setBackground(GboardPatchesSettingsActivity.buildRippleDrawable(..));
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity$AccessibleRow.setLayoutParams(new LinearLayout$LayoutParams(..));
        return new GboardPatchesSettingsActivity$AccessibleRow(..);
    }

    private TextView buildBetaBadge(String p0) {
        new TextView(this);
        new TextView(..).setText(p0);
        new TextView(..).setTextColor(accent);
        new TextView(..).setTextSize(2, 10.0f);
        Typeface.create("sans-serif-medium", 1);
        new TextView(..).setTypeface(Typeface.create(..));
        new TextView(..).setAllCaps(1);
        GboardPatchesSettingsActivity.dp(6);
        GboardPatchesSettingsActivity.dp(2);
        GboardPatchesSettingsActivity.dp(6);
        GboardPatchesSettingsActivity.dp(2);
        new TextView(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        new TextView(..).setGravity(17);
        GboardPatchesSettingsActivity.dp(4);
        GboardPatchesSettingsActivity.buildCardDrawable(infoContainer, surfaceStroke, GboardPatchesSettingsActivity.dp(..));
        new TextView(..).setBackground(GboardPatchesSettingsActivity.buildCardDrawable(..));
        return new TextView(..);
    }

    private Drawable buildCardDrawable(int p0, int p1, int p2) {
        new GradientDrawable();
        new GradientDrawable(..).setColor(p0);
        new GradientDrawable(..).setCornerRadius(p0);
        if (if-eqz(p1)) goto L_16;
        GboardPatchesSettingsActivity.dp(1);
        new GradientDrawable(..).setStroke(GboardPatchesSettingsActivity.dp(..), p1);
      L_16:
        return new GradientDrawable(..);
    }

    private TextView buildChevronView() {
        new TextView(this);
        GboardPatchesSettingsActivity.getResources();
        Resources.getConfiguration();
        Resources.getConfiguration(..).getLayoutDirection();
        if (if-ne(Configuration.getLayoutDirection(..), 1)) goto L_1b;
        new TextView(..).setText("‹");
      L_1b:
        new TextView(..).setText("›");
      L_20:
        new TextView(..).setImportantForAccessibility(2);
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 22.0f);
        new TextView(..).setTypeface(Typeface.DEFAULT_BOLD);
        new TextView(..).setGravity(16);
        return new TextView(..);
    }

    private Drawable buildChipDrawable(int p0, int p1) {
        new GradientDrawable();
        new GradientDrawable(..).setColor(p0);
        GboardPatchesSettingsActivity.dp(999);
        new GradientDrawable(..).setCornerRadius(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(1);
        new GradientDrawable(..).setStroke(GboardPatchesSettingsActivity.dp(..), p1);
        return new GradientDrawable(..);
    }

    private View buildContentView() {
        new FrameLayout(this);
        new FrameLayout(..).setBackgroundColor(windowBackground);
        new ViewGroup$LayoutParams(-1, -1);
        new FrameLayout(..).setLayoutParams(new ViewGroup$LayoutParams(..));
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new FrameLayout$LayoutParams(-1, -1);
        new LinearLayout(..).setLayoutParams(new FrameLayout$LayoutParams(..));
        new FrameLayout(..).addView(new LinearLayout(..));
        GboardPatchesSettingsActivity.buildToolbar();
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildToolbar(..));
        new ScrollView(this);
        contentScrollView = new ScrollView(..);
        contentScrollView.setClipToPadding(0);
        contentScrollView.setFillViewport(1);
        contentScrollView.setOverScrollMode(1);
        new LinearLayout$LayoutParams(-1, 0, 1.0f);
        contentScrollView.setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout(this);
        contentColumn = new LinearLayout(..);
        contentColumn.setOrientation(1);
        contentColumn.setGravity(8388611);
        contentColumn.setTextAlignment(5);
        GboardPatchesSettingsActivity.dp(16);
        contentColumn.setPadding(0, 0, 0, GboardPatchesSettingsActivity.dp(..));
        new ViewGroup$LayoutParams(-1, -1);
        contentColumn.setLayoutParams(new ViewGroup$LayoutParams(..));
        GboardPatchesSettingsActivity.buildHeaderCard();
        contentColumn.addView(GboardPatchesSettingsActivity.buildHeaderCard(..));
        GboardPatchesSettingsActivity.buildPanelCard();
        contentColumn.addView(GboardPatchesSettingsActivity.buildPanelCard(..));
        contentScrollView.addView(contentColumn);
        new LinearLayout(..).addView(contentScrollView);
        new LinearLayout(this);
        screenActionContainer = new LinearLayout(..);
        screenActionContainer.setOrientation(1);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(8);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        screenActionContainer.setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        screenActionContainer.setVisibility(8);
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(screenActionContainer, new LinearLayout$LayoutParams(..));
        new TextView(this);
        footerVersionView = new TextView(..);
        GboardPatchesSettingsActivity.resolvePatchVersion();
        new StringBuilder();
        new StringBuilder(..).append("PixelBoard ");
        StringBuilder.append(..).append(GboardPatchesSettingsActivity.resolvePatchVersion(..));
        StringBuilder.append(..).toString();
        footerVersionView.setText(StringBuilder.toString(..));
        footerVersionView.setTextSize(2, 13.0f);
        footerVersionView.setTextColor(textSecondary);
        footerVersionView.setGravity(17);
        GboardPatchesSettingsActivity.dp(12);
        GboardPatchesSettingsActivity.dp(24);
        footerVersionView.setPadding(0, GboardPatchesSettingsActivity.dp(..), 0, GboardPatchesSettingsActivity.dp(..));
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(footerVersionView, new LinearLayout$LayoutParams(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda13(this);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(this);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(this);
        new GboardKeyboardPreviewController(this, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda13(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(..), accent, windowBackground);
        keyboardPreviewController = new GboardKeyboardPreviewController(..);
        keyboardPreviewController.attachTo(new FrameLayout(..));
        return new FrameLayout(..);
    }

    private TextView buildCurrentValueChip(String p0) {
        new TextView(this);
        new TextView(..).setText(p0);
        new TextView(..).setTextColor(accent);
        new TextView(..).setTextSize(2, 13.0f);
        Typeface.create("sans-serif-medium", 0);
        new TextView(..).setTypeface(Typeface.create(..));
        new TextView(..).setMaxLines(1);
        new TextView(..).setEllipsize(TextUtils$TruncateAt.END);
        new TextView(..).setGravity(8388627);
        new TextView(..).setTextAlignment(5);
        new TextView(..).setPadding(0, 0, 0, 0);
        return new TextView(..);
    }

    private LinearLayout buildDetailRowContainer() {
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(8388611);
        new LinearLayout(..).setTextAlignment(5);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        return new LinearLayout(..);
    }

    private View buildFatalFallbackView() {
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(17);
        new LinearLayout(..).setBackgroundColor(windowBackground);
        GboardPatchesSettingsActivity.dp(24);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        new ViewGroup$LayoutParams(-1, -1);
        new LinearLayout(..).setLayoutParams(new ViewGroup$LayoutParams(..));
        new TextView(this);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_fatal_fallback_title);
        new TextView(..).setText(GboardPatchesSettingsActivity.text(..));
        new TextView(..).setTextColor(textPrimary);
        new TextView(..).setTextSize(2, 22.0f);
        new TextView(..).setTypeface(Typeface.DEFAULT_BOLD);
        new TextView(..).setGravity(1);
        new TextView(this);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_fatal_fallback_summary);
        new TextView(..).setText(GboardPatchesSettingsActivity.text(..));
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 14.0f);
        new TextView(..).setGravity(1);
        new TextView(..).setLineSpacing(0, 1066611507);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(12);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(new TextView(..));
        new LinearLayout(..).addView(new TextView(..), new LinearLayout$LayoutParams(..));
        return new LinearLayout(..);
    }

    private GboardPatchesSettingsContract$Screen buildFeatureErrorScreen(GboardPatchesSettingsContract$Feature p0) {
        if (if-eqz(p0)) goto L_8;
        p0.getEntryTitle();
      L_8:
      L_b:
        new ArrayList();
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_error_row_title);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_error_row_summary);
        new GboardPatchesSettingsContract$StatusBlock(GboardPatchesSettingsActivity.text(..), GboardPatchesSettingsActivity.text(..), GboardPatchesSettingsContract$StatusTone.WARNING);
        new ArrayList(..).add(new GboardPatchesSettingsContract$StatusBlock(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_header_badge);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_error_header_title);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_error_header_summary);
        Collections.emptyList();
        new GboardPatchesSettingsContract$Screen("Patches", GboardPatchesSettingsActivity.text(..), GboardPatchesSettingsActivity.text(..), GboardPatchesSettingsActivity.text(..), new ArrayList(..), Collections.emptyList(..));
        return new GboardPatchesSettingsContract$Screen(..);
    }

    private View buildHeaderCard() {
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(8388611);
        new LinearLayout(..).setTextAlignment(5);
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.buildCardDrawable(surfaceAlt, surfaceStroke, GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).setBackground(GboardPatchesSettingsActivity.buildCardDrawable(..));
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(20);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout(..).setVisibility(8);
        new TextView(this);
        headerBadgeView = new TextView(..);
        headerBadgeView.setAllCaps(1);
        headerBadgeView.setTextColor(accent);
        headerBadgeView.setTypeface(Typeface.DEFAULT_BOLD);
        headerBadgeView.setTextSize(2, 12.0f);
        headerBadgeView.setGravity(8388611);
        headerBadgeView.setTextAlignment(5);
        new TextView(this);
        headerTitleView = new TextView(..);
        headerTitleView.setTextColor(textPrimary);
        headerTitleView.setTypeface(Typeface.DEFAULT_BOLD);
        headerTitleView.setTextSize(2, 24.0f);
        headerTitleView.setGravity(8388611);
        headerTitleView.setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(8);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        headerTitleView.setLayoutParams(new LinearLayout$LayoutParams(..));
        new TextView(this);
        headerSummaryView = new TextView(..);
        headerSummaryView.setTextColor(textSecondary);
        headerSummaryView.setTextSize(2, 14.0f);
        headerSummaryView.setLineSpacing(0, 1066192077);
        headerSummaryView.setGravity(8388611);
        headerSummaryView.setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(6);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        headerSummaryView.setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout(..).addView(headerBadgeView);
        new LinearLayout(..).addView(headerTitleView);
        new LinearLayout(..).addView(headerSummaryView);
        return new LinearLayout(..);
    }

    private Drawable buildInteractiveButtonDrawable(int p0, int p1, int p2) {
        new GradientDrawable();
        new GradientDrawable(..).setColor(p0);
        new GradientDrawable(..).setCornerRadius(p0);
        if (if-eqz(p1)) goto L_16;
        GboardPatchesSettingsActivity.dp(1);
        new GradientDrawable(..).setStroke(GboardPatchesSettingsActivity.dp(..), p1);
      L_16:
        new GradientDrawable();
        new GradientDrawable(..).setColor(-1);
        new GradientDrawable(..).setCornerRadius(p0);
        ColorStateList.valueOf(pressedOverlay);
        new RippleDrawable(ColorStateList.valueOf(..), new GradientDrawable(..), new GradientDrawable(..));
        return new RippleDrawable(..);
    }

    private View buildPanelCard() {
        new LinearLayout(this);
        panelContainer = new LinearLayout(..);
        panelContainer.setOrientation(1);
        panelContainer.setBackground(0);
        new LinearLayout$LayoutParams(-1, -2);
        topMargin = 0;
        panelContainer.setLayoutParams(new LinearLayout$LayoutParams(..));
        panelContainer.setPadding(0, 0, 0, 0);
        return panelContainer;
    }

    private View buildPreviewButton(GboardPatchesSettingsContract$Row p0) {
        p0.getPreviewSpec();
        if (if-nez(GboardPatchesSettingsContract$Row.getPreviewSpec(..))) goto L_8;
        return 0;
      L_8:
        new TextView(this);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_preview_label);
        new TextView(..).setText(GboardPatchesSettingsActivity.text(..));
        new TextView(..).setTextColor(accent);
        new TextView(..).setTextSize(2, 12.0f);
        new TextView(..).setTypeface(Typeface.DEFAULT_BOLD);
        GboardPatchesSettingsActivity.dp(10);
        GboardPatchesSettingsActivity.dp(6);
        GboardPatchesSettingsActivity.dp(10);
        GboardPatchesSettingsActivity.dp(6);
        new TextView(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.buildChipDrawable(infoContainer, surfaceStroke);
        new TextView(..).setBackground(GboardPatchesSettingsActivity.buildChipDrawable(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda55(this, 0);
        new TextView(..).setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda55(..));
        new TextView(..).setImportantForAccessibility(2);
        return new TextView(..);
    }

    private View buildPreviewImageView(String p0, GboardPatchesSettingsContract$PreviewImage p1, boolean p2) {
        p1.getAssetPath();
        GboardPatchesSettingsActivity.decodePreviewBitmap(GboardPatchesSettingsContract$PreviewImage.getAssetPath(..));
        if (if-nez(GboardPatchesSettingsActivity.decodePreviewBitmap(..))) goto L_c;
        return 0;
      L_c:
        new ImageView(this);
        new ImageView(..).setAdjustViewBounds(1);
        new ImageView(..).setScaleType(ImageView$ScaleType.FIT_CENTER);
        if (if-eqz(p2)) goto L_1f;
      L_1f:
      L_21:
        GboardPatchesSettingsActivity.dp(420);
        new ImageView(..).setMaxHeight(GboardPatchesSettingsActivity.dp(..));
        new ImageView(..).setImageBitmap(GboardPatchesSettingsActivity.decodePreviewBitmap(..));
        new ImageView(..).setContentDescription(0);
        return new ImageView(..);
    }

    private View buildPreviewMediaCard(String p0, GboardPatchesSettingsContract$PreviewMedia p1, boolean p2, List p3) {
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(1);
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.buildCardDrawable(surfaceAlt, surfaceStroke, GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).setBackground(GboardPatchesSettingsActivity.buildCardDrawable(..));
        if (if-eqz(p2)) goto L_2d;
        GboardPatchesSettingsActivity.dp(10);
      L_2d:
        GboardPatchesSettingsActivity.dp(16);
      L_31:
        if (if-eqz(p2)) goto L_3a;
        GboardPatchesSettingsActivity.dp(12);
      L_3a:
        GboardPatchesSettingsActivity.dp(16);
      L_3e:
        if (if-eqz(p2)) goto L_45;
        GboardPatchesSettingsActivity.dp(10);
      L_45:
        GboardPatchesSettingsActivity.dp(16);
      L_49:
        if (if-eqz(p2)) goto L_50;
        GboardPatchesSettingsActivity.dp(12);
      L_50:
        GboardPatchesSettingsActivity.dp(GboardPatchesSettingsActivity.dp(..));
      L_54:
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        if (if-eqz(GboardPatchesSettingsActivity.dp(..))) goto L_64;
        GboardPatchesSettingsActivity.buildPreviewImageView(p0, p1, p2);
      L_64:
        if (if-eqz(GboardPatchesSettingsActivity.dp(..))) goto L_70;
        GboardPatchesSettingsActivity.buildPreviewVideoView(GboardPatchesSettingsActivity.buildPreviewImageView(..), p1, p2, p1);
      L_70:
      L_71:
        if (if-eqz(0)) goto L_8b;
        0.getLayoutParams();
        if (if-eqz(View.getLayoutParams(..))) goto L_82;
        new LinearLayout(..).addView(0, View.getLayoutParams(..));
      L_82:
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(0, new LinearLayout$LayoutParams(..));
      L_8a:
      L_8b:
        new TextView(this);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_preview_load_failed);
        new TextView(..).setText(GboardPatchesSettingsActivity.text(..));
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 13.0f);
        new LinearLayout(..).addView(new TextView(..));
      L_a6:
        p1.getCaption();
        if (if-eqz(GboardPatchesSettingsContract$PreviewMedia.getCaption(..))) goto L_ea;
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_ea;
        new TextView(this);
        new TextView(..).setText(GboardPatchesSettingsContract$PreviewMedia.getCaption(..));
        new TextView(..).setTextColor(textPrimary);
        if (if-eqz(p2)) goto L_c5;
      L_c5:
        new TextView(..).setTextSize(2, 12.0f);
        new TextView(..).setTypeface(Typeface.DEFAULT_BOLD);
        new LinearLayout$LayoutParams(-1, -2);
        if (if-eqz(p2)) goto L_db;
        GboardPatchesSettingsActivity.dp(8);
      L_db:
        GboardPatchesSettingsActivity.dp(12);
      L_df:
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new TextView(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new TextView(..).setGravity(1);
        new LinearLayout(..).addView(new TextView(..));
      L_ea:
        return new LinearLayout(..);
    }

    private View buildPreviewVideoView(String p0, GboardPatchesSettingsContract$PreviewVideo p1, boolean p2, List p3) {
        GboardPatchesSettingsActivity.resolvePreviewVideoUri(p1);
        if (if-nez(GboardPatchesSettingsActivity.resolvePreviewVideoUri(..))) goto L_8;
        return 0;
      L_8:
        new FrameLayout(this);
        new FrameLayout(..).setForegroundGravity(17);
        if (if-eqz(p2)) goto L_19;
      L_19:
      L_1b:
        GboardPatchesSettingsActivity.dp(420);
        new FrameLayout$LayoutParams(-1, GboardPatchesSettingsActivity.dp(..));
        new FrameLayout(..).setLayoutParams(new FrameLayout$LayoutParams(..));
        new VideoView(this);
        new VideoView(..).setVideoURI(GboardPatchesSettingsActivity.resolvePreviewVideoUri(..));
        new VideoView(..).setContentDescription(0);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda26(this, new VideoView(..), new FrameLayout(..), p2);
        new VideoView(..).setOnPreparedListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda26(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda27(this, p1, new FrameLayout(..));
        new VideoView(..).setOnErrorListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda27(..));
        new FrameLayout$LayoutParams(-1, -1);
        new FrameLayout(..).addView(new VideoView(..), new FrameLayout$LayoutParams(..));
        p3.add(new VideoView(..));
        return new FrameLayout(..);
    }

    private View buildRestartButton() {
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_restart_action);
        new GboardPatchesSettingsActivity$2(this, this);
        restartButton = new GboardPatchesSettingsActivity$2(..);
        restartButton.setContentDescription(GboardPatchesSettingsActivity.text(..));
        GboardPatchesSettingsActivity.dp(48);
        GboardPatchesSettingsActivity.dp(48);
        new LinearLayout$LayoutParams(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        restartButton.setLayoutParams(new LinearLayout$LayoutParams(..));
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.buildRippleDrawable(GboardPatchesSettingsActivity.dp(..));
        restartButton.setBackground(GboardPatchesSettingsActivity.buildRippleDrawable(..));
        restartButton.setTooltipText(GboardPatchesSettingsActivity.text(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda76(this);
        restartButton.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda76(..));
        return restartButton;
    }

    private Drawable buildRippleDrawable(int p0) {
        new GradientDrawable();
        new GradientDrawable(..).setColor(-1);
        new GradientDrawable(..).setCornerRadius(p0);
        ColorStateList.valueOf(pressedOverlay);
        new RippleDrawable(ColorStateList.valueOf(..), 0, new GradientDrawable(..));
        return new RippleDrawable(..);
    }

    private GboardPatchesSettingsContract$Screen buildRootScreen() {
        GboardAiWritingToolsSettings.preferences(this);
        GboardAdvancedVoiceSettings.preferences(this);
        GboardPatchesSettings.preferences(this);
        if (if-eqz(GboardAiWritingToolsSettings.preferences(..))) goto L_34;
        GboardAiWritingToolsSettings.ensureDefaults(GboardAiWritingToolsSettings.preferences(..));
        SharedPreferences.getBoolean("pref_defaults_migrated_v4", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_34;
        SharedPreferences.edit();
        SharedPreferences.edit(..).putBoolean("pref_ai_writing_tools_enabled", 1);
        SharedPreferences$Editor.putBoolean("pref_ai_writing_tools_all_keyboards_enabled", 1);
        SharedPreferences$Editor.putBoolean("pref_defaults_migrated_v4", 1);
        SharedPreferences$Editor.apply();
      L_34:
        if (if-eqz(GboardAdvancedVoiceSettings.preferences(..))) goto L_4d;
        SharedPreferences.getBoolean("pref_defaults_migrated_v4", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_4d;
        SharedPreferences.edit();
        SharedPreferences.edit(..).putBoolean("pref_advanced_voice_typing_enabled", 1);
        SharedPreferences$Editor.putBoolean("pref_defaults_migrated_v4", 1);
        SharedPreferences$Editor.apply();
      L_4d:
        if (if-eqz(GboardPatchesSettings.preferences(..))) goto L_58;
        GboardRoundedKeysSettings.ensureDefaults(this, GboardPatchesSettings.preferences(..));
        GboardGoogleSansSettings.ensureDefaults(this, GboardPatchesSettings.preferences(..));
        GboardUndoSettings.ensureDefaults(this, GboardPatchesSettings.preferences(..));
      L_58:
        if (if-eqz(GboardAiWritingToolsSettings.preferences(..))) goto L_63;
        GboardAiWritingToolsSettings.readEnabled(GboardAiWritingToolsSettings.preferences(..));
        if (if-eqz(GboardAiWritingToolsSettings.readEnabled(..))) goto L_61;
      L_61:
      L_63:
      L_64:
        if (if-eqz(GboardAiWritingToolsSettings.preferences(..))) goto L_6f;
        GboardAiWritingToolsSettings.readAllKeyboardsEnabled(GboardAiWritingToolsSettings.preferences(..));
        if (if-eqz(GboardAiWritingToolsSettings.readAllKeyboardsEnabled(..))) goto L_6d;
      L_6d:
      L_6f:
      L_70:
        if (if-eqz(GboardAdvancedVoiceSettings.preferences(..))) goto L_7b;
        GboardAdvancedVoiceSettings.readEnabled(GboardAdvancedVoiceSettings.preferences(..));
        if (if-eqz(GboardAdvancedVoiceSettings.readEnabled(..))) goto L_79;
      L_79:
      L_7b:
      L_7c:
        if (if-eqz(GboardPatchesSettings.preferences(..))) goto L_88;
        GboardRoundedKeysSettings.readEnabled(GboardPatchesSettings.preferences(..));
        if (if-eqz(GboardRoundedKeysSettings.readEnabled(..))) goto L_85;
      L_85:
      L_88:
      L_8a:
        if (if-eqz(GboardPatchesSettings.preferences(..))) goto L_95;
        GboardEmojiSettings.readFrequentEmojisEnabled(GboardPatchesSettings.preferences(..));
        if (if-eqz(GboardEmojiSettings.readFrequentEmojisEnabled(..))) goto L_95;
      L_95:
      L_97:
        new ArrayList();
        GboardSettingsText.get(this, R$string.gboard_patches_ai_writing_tools_enabled_title);
        GboardSettingsText.get(this, R$string.gboard_patches_ai_writing_tools_enabled_summary);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda3(this, GboardAiWritingToolsSettings.preferences(..));
        new GboardPatchesSettingsContract$ToggleRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, 1, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda3(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        GboardSettingsText.get(this, R$string.gboard_patches_ai_writing_tools_all_keyboards_title);
        GboardSettingsText.get(this, R$string.gboard_patches_ai_writing_tools_all_keyboards_summary);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda4(GboardAiWritingToolsSettings.preferences(..));
        new GboardPatchesSettingsContract$ToggleRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, 1, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda4(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        GboardSettingsText.get(this, R$string.gboard_patches_advanced_voice_enabled_title);
        GboardSettingsText.get(this, R$string.gboard_patches_advanced_voice_enabled_summary);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda5(GboardAdvancedVoiceSettings.preferences(..));
        new GboardPatchesSettingsContract$ToggleRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, 1, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda5(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        GboardSettingsText.get(this, R$string.gboard_patches_rounded_keys_enabled_title);
        GboardSettingsText.get(this, R$string.gboard_patches_rounded_keys_enabled_summary);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda6(this, GboardPatchesSettings.preferences(..), this);
        new GboardPatchesSettingsContract$ToggleRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, 1, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda6(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        GboardSettingsText.get(this, R$string.gboard_patches_frequently_used_emojis_title);
        GboardSettingsText.get(this, R$string.gboard_patches_frequently_used_emojis_summary);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda7(this, GboardPatchesSettings.preferences(..));
        new GboardPatchesSettingsContract$ToggleRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, 0, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda7(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        new ArrayList();
        GboardSettingsText.get(this, R$string.gboard_patches_section_features);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$Section(..));
        GboardSettingsText.get(this, R$string.gboard_patches_activity_title);
        Collections.emptyList();
        GboardPatchesSettingsContract$RefreshPolicy.none();
        new GboardPatchesSettingsContract$Screen(GboardSettingsText.get(..), 0, 0, 0, Collections.emptyList(..), new ArrayList(..), GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT);
        return new GboardPatchesSettingsContract$Screen(..);
    }

    private TextView buildRowSummary(String p0, boolean p1) {
        new TextView(this);
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 14.0f);
        GboardPatchesSettingsActivity.dp(2);
        new TextView(..).setLineSpacing(GboardPatchesSettingsActivity.dp(..), 1066611507);
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(4);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new TextView(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new TextView(..).setText(p0);
        TextUtils.isEmpty(p0);
        if (if-eqz(TextUtils.isEmpty(..))) goto L_45;
      L_45:
      L_46:
        new TextView(..).setVisibility(0);
        if (if-nez(p1)) goto L_51;
        GboardPatchesSettingsActivity.isLikelyMonospace(p0);
        if (if-eqz(GboardPatchesSettingsActivity.isLikelyMonospace(..))) goto L_61;
      L_51:
        new TextView(..).setTypeface(Typeface.MONOSPACE);
        new TextView(..).setTextSize(2, 12.0f);
        new TextView(..).setLineSpacing(0, 1.0f);
      L_61:
        return new TextView(..);
    }

    private LinearLayout buildRowTextColumn(boolean p0) {
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(8388627);
        new LinearLayout(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(0, -2, 1.0f);
        gravity = 16;
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        if (if-eqz(p0)) goto L_2b;
        GboardPatchesSettingsActivity.dp(16);
      L_2b:
      L_2c:
        new LinearLayout(..).setPaddingRelative(0, 0, 0, 0);
        return new LinearLayout(..);
    }

    private TextView buildRowTitle(CharSequence p0) {
        new TextView(this);
        new TextView(..).setTextColor(textPrimary);
        new TextView(..).setTextSize(2, 16.0f);
        Typeface.create("sans-serif", 0);
        new TextView(..).setTypeface(Typeface.create(..));
        new TextView(..).setLineSpacing(0, 1066611507);
        new TextView(..).setGravity(8388627);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        new TextView(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new TextView(..).setText(p0);
        return new TextView(..);
    }

    private LinearLayout buildSectionContainer(boolean p0) {
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(8388611);
        new LinearLayout(..).setTextAlignment(5);
        new LinearLayout(..).setBackground(0);
        new LinearLayout$LayoutParams(-1, -2);
        topMargin = 0;
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout(..).setPadding(0, 0, 0, 0);
        return new LinearLayout(..);
    }

    private TextView buildSectionSummary(String p0, boolean p1) {
        new TextView(this);
        new TextView(..).setText(p0);
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 13.0f);
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(20);
        leftMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(20);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(20);
        new LinearLayout$LayoutParams(..).setMarginStart(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(20);
        new LinearLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(4);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(8);
        bottomMargin = GboardPatchesSettingsActivity.dp(..);
        new TextView(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        TextUtils.isEmpty(p0);
        if (if-eqz(TextUtils.isEmpty(..))) goto L_5d;
      L_5d:
      L_5e:
        new TextView(..).setVisibility(0);
        if (if-nez(p1)) goto L_69;
        GboardPatchesSettingsActivity.isLikelyMonospace(p0);
        if (if-eqz(GboardPatchesSettingsActivity.isLikelyMonospace(..))) goto L_73;
      L_69:
        new TextView(..).setTypeface(Typeface.MONOSPACE);
        new TextView(..).setTextSize(2, 12.0f);
      L_73:
        return new TextView(..);
    }

    private TextView buildSectionTitle(String p0) {
        new TextView(this);
        new TextView(..).setText(p0);
        new TextView(..).setTextColor(accent);
        new TextView(..).setTextSize(2, 14.0f);
        new TextView(..).setTypeface(Typeface.DEFAULT_BOLD);
        new TextView(..).setAllCaps(0);
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(6);
        new TextView(..).setPaddingRelative(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        new LinearLayout$LayoutParams(-1, -2);
        new TextView(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        if (if-lt(Build$VERSION.SDK_INT, 28)) goto L_55;
        new TextView(..).setAccessibilityHeading(1);
      L_55:
        return new TextView(..);
    }

    private LinearLayout buildSelectorSupportLine(GboardPatchesSettingsContract$SelectorRow p0) {
        p0.getCurrentValue();
        if (if-eqz(GboardPatchesSettingsContract$SelectorRow.getCurrentValue(..))) goto L_14;
        p0.getCurrentValue();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_14;
      L_14:
      L_15:
        GboardPatchesSettingsActivity.buildPreviewButton(p0);
        if (if-nez(0)) goto L_1f;
        if (if-nez(GboardPatchesSettingsActivity.buildPreviewButton(..))) goto L_1f;
        return 0;
      L_1f:
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(0);
        new LinearLayout(..).setGravity(8388627);
        new LinearLayout(..).setTextAlignment(5);
        new LinearLayout(..).setBaselineAligned(0);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(4);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        if (if-eqz(0)) goto L_7b;
        0.getCurrentValue();
        GboardPatchesSettingsActivity.buildCurrentValueChip(GboardPatchesSettingsContract$SelectorRow.getCurrentValue(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_current_value_label);
        0.getCurrentValue();
        new StringBuilder();
        new StringBuilder(..).append(GboardPatchesSettingsActivity.text(..));
        StringBuilder.append(..).append(": ");
        StringBuilder.append(..).append(GboardPatchesSettingsContract$SelectorRow.getCurrentValue(..));
        StringBuilder.append(..).toString();
        TextView.setContentDescription(StringBuilder.toString(..));
        GboardPatchesSettingsActivity.supportChipLayoutParams(0);
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildCurrentValueChip(..), GboardPatchesSettingsActivity.supportChipLayoutParams(..));
      L_7b:
        if (if-eqz(GboardPatchesSettingsActivity.buildPreviewButton(..))) goto L_8c;
        if (if-eqz(0)) goto L_85;
        GboardPatchesSettingsActivity.dp(8);
      L_85:
        GboardPatchesSettingsActivity.supportChipLayoutParams(GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildPreviewButton(..), GboardPatchesSettingsActivity.supportChipLayoutParams(..));
      L_8c:
        return new LinearLayout(..);
    }

    private TextView buildSupportLineLabel(String p0) {
        new TextView(this);
        new TextView(..).setText(p0);
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 11.0f);
        new TextView(..).setTypeface(Typeface.DEFAULT_BOLD);
        new TextView(..).setAllCaps(1);
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        return new TextView(..);
    }

    private LinearLayout buildToggleSupportLine(GboardPatchesSettingsContract$ToggleRow p0) {
        GboardPatchesSettingsActivity.buildPreviewButton(p0);
        if (if-nez(GboardPatchesSettingsActivity.buildPreviewButton(..))) goto L_8;
        return 0;
      L_8:
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(0);
        new LinearLayout(..).setGravity(8388627);
        new LinearLayout(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(10);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout(..).addView(0);
        return new LinearLayout(..);
    }

    private View buildToolbar() {
        new FrameLayout(this);
        toolbarView = new FrameLayout(..);
        toolbarView.setBackgroundColor(windowBackground);
        GboardPatchesSettingsActivity.dp(56);
        new LinearLayout$LayoutParams(-1, GboardPatchesSettingsActivity.dp(..));
        toolbarView.setLayoutParams(new LinearLayout$LayoutParams(..));
        GboardPatchesSettingsActivity.buildBackButton();
        GboardPatchesSettingsActivity.dp(48);
        GboardPatchesSettingsActivity.dp(48);
        new FrameLayout$LayoutParams(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), 8388627);
        GboardPatchesSettingsActivity.dp(4);
        leftMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(4);
        new FrameLayout$LayoutParams(..).setMarginStart(GboardPatchesSettingsActivity.dp(..));
        new TextView(this);
        toolbarTitleView = new TextView(..);
        toolbarTitleView.setTextColor(textPrimary);
        toolbarTitleView.setTextSize(2, 20.0f);
        Typeface.create("sans-serif-medium", 0);
        toolbarTitleView.setTypeface(Typeface.create(..));
        toolbarTitleView.setSingleLine(1);
        toolbarTitleView.setEllipsize(TextUtils$TruncateAt.END);
        toolbarTitleView.setGravity(8388627);
        toolbarTitleView.setTextAlignment(5);
        if (if-lt(Build$VERSION.SDK_INT, 28)) goto L_8d;
        toolbarTitleView.setAccessibilityHeading(1);
      L_8d:
        new FrameLayout$LayoutParams(-1, -2, 8388627);
        GboardPatchesSettingsActivity.dp(56);
        leftMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(56);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(56);
        new FrameLayout$LayoutParams(..).setMarginStart(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(56);
        new FrameLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        toolbarTitleView.setLayoutParams(new FrameLayout$LayoutParams(..));
        GboardPatchesSettingsActivity.buildRestartButton();
        GboardPatchesSettingsActivity.dp(48);
        GboardPatchesSettingsActivity.dp(48);
        new FrameLayout$LayoutParams(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), 8388629);
        GboardPatchesSettingsActivity.dp(4);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(4);
        new FrameLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        toolbarView.addView(toolbarTitleView);
        toolbarView.addView(GboardPatchesSettingsActivity.buildBackButton(..), new FrameLayout$LayoutParams(..));
        toolbarView.addView(GboardPatchesSettingsActivity.buildRestartButton(..), new FrameLayout$LayoutParams(..));
        return toolbarView;
    }

    private TextView buildTrailingValue(String p0) {
        new TextView(this);
        new TextView(..).setText(p0);
        new TextView(..).setTextColor(accent);
        new TextView(..).setTextSize(2, 13.0f);
        new TextView(..).setTypeface(Typeface.DEFAULT_BOLD);
        new TextView(..).setGravity(16);
        return new TextView(..);
    }

    private void cancelDeferredRender() {
        if (if-eqz(panelContainer)) goto L_7;
      L_7:
        GboardPatchesSettingsActivity.getWindow();
        Window.getDecorView();
      L_f:
        if (if-eqz(Window.getDecorView(..))) goto L_16;
        Window.getDecorView(..).removeCallbacks(deferredRenderRunnable);
      L_16:
        return;
    }

    private void cancelOfflineSpeechLanguageQuery() {
        offlineSpeechLanguageQueryGeneration = offlineSpeechLanguageQueryGeneration;
        GboardPatchesSettingsActivity.cancelOfflineSpeechLanguageQueryTimeout();
        GboardPatchesSettingsActivity.destroyOfflineSpeechRecognizer();
        return;
    }

    private void cancelOfflineSpeechLanguageQueryTimeout() {
        if (if-nez(offlineSpeechLanguageQueryTimeoutRunnable)) goto L_5;
        return;
      L_5:
        screenRefreshHandler.removeCallbacks(offlineSpeechLanguageQueryTimeoutRunnable);
        offlineSpeechLanguageQueryTimeoutRunnable = 0;
        return;
    }

    private void cancelScheduledScreenRefresh() {
        screenRefreshHandler.removeCallbacks(screenRefreshRunnable);
        return;
    }

    private void coldRestartGboard(Context p0, ArrayList p1) {
        new ComponentName(p0, GboardPatchesSettingsActivity.class);
        Intent.makeRestartActivityTask(new ComponentName(..));
        Intent.makeRestartActivityTask(..).putStringArrayListExtra("com.akshaykadam.pixelboard.extension.extra.PATCHES_NAVIGATION_PATH", p1);
        p0.getPackageName();
        Intent.makeRestartActivityTask(..).setPackage(Context.getPackageName(..));
        p0.startActivity(Intent.makeRestartActivityTask(..));
        System.exit(0);
        GboardPatchesSettingsActivity.handleRestartFailure("Failed to cold restart Gboard", 0);
      L_25:
        return;
    }

    private void completeOfflineSpeechLanguageQuery(int p0, GboardPatchesSettingsContract$OfflineSpeechLanguages p1) {
        if (if-eq(p0, offlineSpeechLanguageQueryGeneration)) goto L_5;
        return;
      L_5:
        offlineSpeechLanguageQueryGeneration = offlineSpeechLanguageQueryGeneration;
        GboardPatchesSettingsActivity.cancelOfflineSpeechLanguageQueryTimeout();
        offlineSpeechLanguages = p1;
        GboardPatchesSettingsActivity.destroyOfflineSpeechRecognizer();
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
        return;
    }

    private void configureWindow() {
        GboardPatchesSettingsActivity.getActionBar();
        if (if-eqz(GboardPatchesSettingsActivity.getActionBar(..))) goto L_d;
        GboardPatchesSettingsActivity.getActionBar();
        ActionBar.hide();
      L_d:
        GboardPatchesSettingsActivity.getWindow();
        new ColorDrawable(windowBackground);
        Window.setBackgroundDrawable(new ColorDrawable(..));
        if (if-lt(Build$VERSION.SDK_INT, 30)) goto L_4a;
        Window.setDecorFitsSystemWindows(0);
        Window.getInsetsController();
        if (if-eqz(Window.getInsetsController(..))) goto L_4a;
        GboardPatchesSettingsActivity.getResources();
        Resources.getConfiguration();
        if (if-ne(uiMode, 32)) goto L_3f;
      L_3f:
      L_40:
        if (if-eqz(0)) goto L_46;
      L_46:
      L_47:
        Window.getInsetsController(..).setSystemBarsAppearance(8, 8);
      L_4a:
        Window.setStatusBarColor(windowBackground);
        Window.setNavigationBarColor(windowBackground);
        return;
    }

    private int consumeRequestedScrollPositionOnNextScreenApply() {
        requestedScrollYOnNextScreenApply = -1;
        return requestedScrollYOnNextScreenApply;
    }

    private static boolean containsEffect(GboardPatchesSettingsOrchestrator$Transition p0, GboardPatchesSettingsOrchestrator$EffectKind p1) {
        p0.getEffects();
        List.iterator();
      L_8:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1d;
        List.iterator(..).next();
        Iterator.next(..).getKind();
        if (if-ne(GboardPatchesSettingsOrchestrator$Effect.getKind(..), p1)) goto L_1c;
        return 1;
      L_1c:
      L_1d:
        return 0;
    }

    private View createChangelogSectionView(GboardPatchesSettingsContract$Section p0) {
        GboardPatchesSettingsActivity.buildSectionContainer(0);
        p0.getItems();
        if (if-eqz(GboardPatchesSettingsContract$Section.getItems(..))) goto L_2f0;
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_15;
      L_15:
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(8388611);
        new LinearLayout(..).setTextAlignment(5);
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.buildCardDrawable(surfaceAlt, 0, GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).setBackground(GboardPatchesSettingsActivity.buildCardDrawable(..));
        new LinearLayout(..).setClipToOutline(1);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(16);
        leftMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout$LayoutParams(..).setMarginStart(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(4);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(12);
        bottomMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.dp(20);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        new TextView(this);
        new TextView(..).setText("WHAT'S NEW");
        new TextView(..).setTextColor(accent);
        new TextView(..).setTextSize(2, 12.0f);
        Typeface.create("sans-serif-medium", 1);
        new TextView(..).setTypeface(Typeface.create(..));
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(new TextView(..), new LinearLayout$LayoutParams(..));
        new TextView(this);
        p0.getTitle();
        if (if-eqz(GboardPatchesSettingsContract$Section.getTitle(..))) goto L_c9;
        String.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_cb;
      L_c9:
      L_cb:
        new TextView(..).setText("PixelBoard v1.3.4");
        new TextView(..).setTextColor(textPrimary);
        new TextView(..).setTextSize(2, 20.0f);
        Typeface.create("sans-serif-medium", 1);
        new TextView(..).setTypeface(Typeface.create(..));
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(4);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(new TextView(..), new LinearLayout$LayoutParams(..));
        p0.getDescription();
        if (if-eqz(GboardPatchesSettingsContract$Section.getDescription(..))) goto L_104;
        String.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_106;
      L_104:
      L_106:
        new TextView(this);
        new TextView(..).setText("Highlights and key improvements in this release");
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 14.0f);
        GboardPatchesSettingsActivity.dp(2);
        new TextView(..).setLineSpacing(GboardPatchesSettingsActivity.dp(..), 1066611507);
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(3);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(new TextView(..), new LinearLayout$LayoutParams(..));
        new View(this);
        new View(..).setBackgroundColor(windowBackground);
        GboardPatchesSettingsActivity.dp(1.5f);
        new LinearLayout$LayoutParams(-1, GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(16);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        bottomMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(new View(..), new LinearLayout$LayoutParams(..));
      L_162:
        List.size();
        if (if-ge(0, List.size(..))) goto L_2ec;
        List.get(0);
        List.size();
        if (if-ne(0, List.size(..))) goto L_179;
      L_179:
      L_17a:
        if (if-eqz(16)) goto L_208;
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(0);
        new LinearLayout(..).setGravity(17);
        GboardPatchesSettingsActivity.blendAlpha(accent, 1039516303);
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.buildInteractiveButtonDrawable(GboardPatchesSettingsActivity.blendAlpha(..), 0, GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).setBackground(GboardPatchesSettingsActivity.buildInteractiveButtonDrawable(..));
        GboardPatchesSettingsActivity.dp(18);
        GboardPatchesSettingsActivity.dp(12);
        GboardPatchesSettingsActivity.dp(18);
        GboardPatchesSettingsActivity.dp(12);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).setClickable(1);
        new LinearLayout(..).setFocusable(1);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda30(List.get(..));
        new LinearLayout(..).setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda30(..));
        new TextView(this);
        List.get(..).getTitle();
        new TextView(..).setText(GboardPatchesSettingsContract$CommandRow.getTitle(..));
        new TextView(..).setTextColor(accent);
        new TextView(..).setTextSize(2, 14.0f);
        Typeface.create("sans-serif-medium", 1);
        new TextView(..).setTypeface(Typeface.create(..));
        new LinearLayout(..).addView(new TextView(..));
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(6);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(new LinearLayout(..), new LinearLayout$LayoutParams(..));
      L_208:
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(8388611);
        new LinearLayout(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        if (if-eqz(8388611)) goto L_22a;
      L_22a:
        GboardPatchesSettingsActivity.dp(16);
      L_22e:
        bottomMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        1066611507.getTitle();
        if (if-eqz(GboardPatchesSettingsContract$Row.getTitle(..))) goto L_242;
        1066611507.getTitle();
        CharSequence.toString();
      L_242:
      L_244:
        "".startsWith("[");
        if (if-eqz(String.startsWith(..))) goto L_25f;
        "".indexOf(93);
        if (if-lez(String.indexOf(..))) goto L_25f;
        "".substring(String.indexOf(..));
        String.substring(..).trim();
      L_25f:
        new TextView(this);
        new TextView(..).setText(String.trim(..));
        new TextView(..).setTextColor(textPrimary);
        new TextView(..).setTextSize(2, 16.0f);
        Typeface.create("sans-serif-medium", 1);
        new TextView(..).setTypeface(Typeface.create(..));
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(new TextView(..), new LinearLayout$LayoutParams(..));
        1066611507.getSummary();
        if (if-eqz(GboardPatchesSettingsContract$Row.getSummary(..))) goto L_2d4;
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_2d4;
        new TextView(this);
        new TextView(..).setText(GboardPatchesSettingsContract$Row.getSummary(..));
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 14.0f);
        GboardPatchesSettingsActivity.dp(2);
        new TextView(..).setLineSpacing(GboardPatchesSettingsActivity.dp(..), 1066611507);
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(4);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(new TextView(..), new LinearLayout$LayoutParams(..));
      L_2d4:
      L_2db:
        new LinearLayout(..).addView(new LinearLayout(..));
      L_2de:
      L_2ec:
        LinearLayout.addView(new LinearLayout(..));
        return GboardPatchesSettingsActivity.buildSectionContainer(..);
      L_2f0:
        return GboardPatchesSettingsActivity.buildSectionContainer(..);
    }

    private View createCommandRow(GboardPatchesSettingsContract$CommandRow p0) {
        GboardPatchesSettingsActivity.buildBaseRow();
        p0.getIconDrawable();
        if (if-nez(GboardPatchesSettingsContract$CommandRow.getIconDrawable(..))) goto L_16;
        if (if-eqz(v2)) goto L_16;
        GboardPatchesSettingsActivity.createSyncIcon(accent);
      L_16:
        if (if-eqz(GboardPatchesSettingsActivity.createSyncIcon(..))) goto L_50;
        new ImageView(this);
        new ImageView(..).setImageDrawable(GboardPatchesSettingsActivity.createSyncIcon(..));
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.dp(24);
        new LinearLayout$LayoutParams(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(16);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        gravity = 16;
        GboardPatchesSettingsActivity$AccessibleRow.addView(new ImageView(..), new LinearLayout$LayoutParams(..));
        p0.isAnimating();
        if (if-eqz(GboardPatchesSettingsContract$CommandRow.isAnimating(..))) goto L_4e;
        GboardPatchesSettingsActivity.startRowIconAnimation(new ImageView(..));
      L_4e:
      L_50:
      L_52:
        GboardPatchesSettingsActivity.buildRowTextColumn(1);
        p0.getTitle();
        GboardPatchesSettingsActivity.buildRowTitle(GboardPatchesSettingsContract$CommandRow.getTitle(..));
        p0.getSummary();
        GboardPatchesSettingsActivity.buildRowSummary(GboardPatchesSettingsContract$CommandRow.getSummary(..), 0);
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTitle(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowSummary(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(GboardPatchesSettingsActivity.buildRowTextColumn(..));
        GboardPatchesSettingsActivity.buildPreviewButton(p0);
        if (if-eqz(GboardPatchesSettingsActivity.buildPreviewButton(..))) goto L_84;
        GboardPatchesSettingsActivity.dp(10);
        GboardPatchesSettingsActivity.trailingLayoutParams(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(GboardPatchesSettingsActivity.buildPreviewButton(..), GboardPatchesSettingsActivity.trailingLayoutParams(..));
      L_84:
        p0.isEnabled();
        GboardPatchesSettingsActivity.bindActionRowState(GboardPatchesSettingsActivity.buildBaseRow(..), GboardPatchesSettingsActivity.buildRowTitle(..), GboardPatchesSettingsActivity.buildRowSummary(..), 0, GboardPatchesSettingsContract$CommandRow.isEnabled(..));
        p0.isAnimating();
        if (if-eqz(GboardPatchesSettingsContract$CommandRow.isAnimating(..))) goto L_98;
        GboardPatchesSettingsActivity$AccessibleRow.setAlpha(1.0f);
      L_98:
        if (if-eqz(1.0f)) goto L_b8;
        p0.isEnabled();
        if (if-nez(GboardPatchesSettingsContract$CommandRow.isEnabled(..))) goto L_a8;
        p0.isAnimating();
        if (if-eqz(GboardPatchesSettingsContract$CommandRow.isAnimating(..))) goto L_b8;
      L_a8:
        TextView.setTextColor(accent);
        Typeface.create("sans-serif-medium", 0);
        TextView.setTypeface(Typeface.create(..));
      L_b8:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda71(this, GboardPatchesSettingsActivity.buildBaseRow(..), 0, p0);
        GboardPatchesSettingsActivity$AccessibleRow.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda71(..));
        return GboardPatchesSettingsActivity.buildBaseRow(..);
    }

    private View createDangerRow(GboardPatchesSettingsContract$DangerRow p0) {
        GboardPatchesSettingsActivity.createCommandRow(p0);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda43(this, GboardPatchesSettingsActivity.createCommandRow(..), p0);
        View.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda43(..));
        return GboardPatchesSettingsActivity.createCommandRow(..);
    }

    private View createDetailRow(GboardPatchesSettingsContract$DetailRow p0) {
        GboardPatchesSettingsActivity.buildDetailRowContainer();
        p0.getTitle();
        GboardPatchesSettingsActivity.buildRowTitle(GboardPatchesSettingsContract$DetailRow.getTitle(..));
        p0.getSummary();
        p0.isMonospace();
        GboardPatchesSettingsActivity.buildRowSummary(GboardPatchesSettingsContract$DetailRow.getSummary(..), GboardPatchesSettingsContract$DetailRow.isMonospace(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTitle(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowSummary(..));
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$DetailRow.isEnabled(..))) goto L_29;
      L_29:
      L_2d:
        TextView.setTextColor(textDisabled);
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$DetailRow.isEnabled(..))) goto L_3b;
      L_3b:
      L_3f:
        TextView.setTextColor(textDisabled);
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$DetailRow.isEnabled(..))) goto L_4b;
      L_4b:
      L_4e:
        LinearLayout.setAlpha(1064011039);
        return GboardPatchesSettingsActivity.buildDetailRowContainer(..);
    }

    private View createNavigationRow(GboardPatchesSettingsContract$NavigationRow p0) {
        GboardPatchesSettingsActivity.buildBaseRow();
        GboardPatchesSettingsActivity.buildRowTextColumn(1);
        p0.getTitle();
        GboardPatchesSettingsActivity.buildRowTitle(GboardPatchesSettingsContract$NavigationRow.getTitle(..));
        p0.getSummary();
        GboardPatchesSettingsActivity.buildRowSummary(GboardPatchesSettingsContract$NavigationRow.getSummary(..), 0);
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTitle(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowSummary(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTextColumn(..));
        p0.getTrailingText();
        if (if-eqz(GboardPatchesSettingsContract$NavigationRow.getTrailingText(..))) goto L_48;
        p0.getTrailingText();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_48;
        p0.getTrailingText();
        GboardPatchesSettingsActivity.buildTrailingValue(GboardPatchesSettingsContract$NavigationRow.getTrailingText(..));
        GboardPatchesSettingsActivity.dp(10);
        GboardPatchesSettingsActivity.trailingLayoutParams(GboardPatchesSettingsActivity.dp(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildTrailingValue(..), GboardPatchesSettingsActivity.trailingLayoutParams(..));
      L_48:
        GboardPatchesSettingsActivity.buildPreviewButton(p0);
        if (if-eqz(GboardPatchesSettingsActivity.buildPreviewButton(..))) goto L_59;
        GboardPatchesSettingsActivity.dp(10);
        GboardPatchesSettingsActivity.trailingLayoutParams(GboardPatchesSettingsActivity.dp(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildPreviewButton(..), GboardPatchesSettingsActivity.trailingLayoutParams(..));
      L_59:
        p0.shouldShowChevron();
        if (if-eqz(GboardPatchesSettingsContract$NavigationRow.shouldShowChevron(..))) goto L_69;
        GboardPatchesSettingsActivity.buildChevronView();
        LinearLayout.addView(GboardPatchesSettingsActivity.buildChevronView(..));
      L_69:
      L_6b:
        p0.isEnabled();
        GboardPatchesSettingsActivity.bindActionRowState(GboardPatchesSettingsActivity.buildBaseRow(..), GboardPatchesSettingsActivity.buildRowTitle(..), GboardPatchesSettingsActivity.buildRowSummary(..), 0, GboardPatchesSettingsContract$NavigationRow.isEnabled(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda53(this, GboardPatchesSettingsActivity.buildBaseRow(..), p0);
        LinearLayout.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda53(..));
        return GboardPatchesSettingsActivity.buildBaseRow(..);
    }

    private View createRadioRow(GboardPatchesSettingsContract$RadioRow p0) {
        GboardPatchesSettingsActivity.buildBaseRow();
        p0.getIconDrawable();
        if (if-eqz(GboardPatchesSettingsContract$RadioRow.getIconDrawable(..))) goto L_3a;
        new ImageView(this);
        p0.getIconDrawable();
        new ImageView(..).setImageDrawable(GboardPatchesSettingsContract$RadioRow.getIconDrawable(..));
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.dp(24);
        new LinearLayout$LayoutParams(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(16);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        gravity = 16;
        GboardPatchesSettingsActivity$AccessibleRow.addView(new ImageView(..), new LinearLayout$LayoutParams(..));
      L_3a:
        GboardPatchesSettingsActivity.buildRowTextColumn(1);
        p0.getTitle();
        GboardPatchesSettingsActivity.buildRowTitle(GboardPatchesSettingsContract$RadioRow.getTitle(..));
        Typeface.create("sans-serif-medium", 0);
        TextView.setTypeface(Typeface.create(..));
        p0.getSummary();
        GboardPatchesSettingsActivity.buildRowSummary(GboardPatchesSettingsContract$RadioRow.getSummary(..), 0);
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTitle(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowSummary(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(GboardPatchesSettingsActivity.buildRowTextColumn(..));
        GboardPatchesSettingsActivity.buildChevronView();
        new LinearLayout$LayoutParams(-2, -2);
        gravity = 16;
        GboardPatchesSettingsActivity.dp(12);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(12);
        new LinearLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(GboardPatchesSettingsActivity.buildChevronView(..), new LinearLayout$LayoutParams(..));
        new View(this);
        GboardPatchesSettingsActivity.blendAlpha(textSecondary, 0.25f);
        new View(..).setBackgroundColor(GboardPatchesSettingsActivity.blendAlpha(..));
        GboardPatchesSettingsActivity.dp(1);
        GboardPatchesSettingsActivity.dp(28);
        new LinearLayout$LayoutParams(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        gravity = 16;
        GboardPatchesSettingsActivity.dp(16);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(new View(..), new LinearLayout$LayoutParams(..));
        new RadioButton(this);
        new RadioButton(..).setClickable(0);
        new RadioButton(..).setFocusable(0);
        GboardPatchesSettingsActivity.blendAlpha(textSecondary, 0.5f);
        new ColorStateList(v9, v10);
        new RadioButton(..).setButtonTintList(new ColorStateList(..));
        p0.isChecked();
        new RadioButton(..).setChecked(GboardPatchesSettingsContract$RadioRow.isChecked(..));
        new LinearLayout$LayoutParams(-2, -2);
        gravity = 16;
        GboardPatchesSettingsActivity$AccessibleRow.addView(new RadioButton(..), new LinearLayout$LayoutParams(..));
        GboardPatchesSettingsActivity$AccessibleRow.describeAs(new RadioButton(..), RadioButton.class);
        p0.isEnabled();
        GboardPatchesSettingsActivity$AccessibleRow.setEnabled(GboardPatchesSettingsContract$RadioRow.isEnabled(..));
        p0.isEnabled();
        GboardPatchesSettingsActivity$AccessibleRow.setClickable(GboardPatchesSettingsContract$RadioRow.isEnabled(..));
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$RadioRow.isEnabled(..))) goto L_11b;
      L_11b:
      L_11f:
        TextView.setTextColor(textDisabled);
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$RadioRow.isEnabled(..))) goto L_12d;
      L_12d:
      L_131:
        TextView.setTextColor(textDisabled);
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$RadioRow.isEnabled(..))) goto L_141;
      L_141:
      L_142:
        TextView.setAlpha(1053609165);
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$RadioRow.isEnabled(..))) goto L_14c;
      L_14c:
        new View(..).setAlpha(1.0f);
        p0.isEnabled();
        new RadioButton(..).setEnabled(GboardPatchesSettingsContract$RadioRow.isEnabled(..));
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsContract$RadioRow.isEnabled(..))) goto L_15d;
      L_15d:
      L_160:
        GboardPatchesSettingsActivity$AccessibleRow.setAlpha(1058642330);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda58(this, GboardPatchesSettingsActivity.buildBaseRow(..), p0);
        GboardPatchesSettingsActivity$AccessibleRow.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda58(..));
        return GboardPatchesSettingsActivity.buildBaseRow(..);
    }

    static GboardPatchesSettingsContract$Screen createRootScreen(GboardPatchesSettingsContract$FeatureHost p0, List p1, String p2, String p3, Runnable p4, Runnable p5) {
        new ArrayList();
        if (if-nez(p0)) goto L_9;
      L_9:
        p0.getContext();
      L_d:
        p1.iterator();
      L_11:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_34;
        List.iterator(..).next();
        Iterator.next(..).getEntryTitle();
        Iterator.next(..).getEntrySummary();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda73(Iterator.next(..), p0);
        new GboardPatchesSettingsContract$NavigationRow(GboardPatchesSettingsContract$Feature.getEntryTitle(..), GboardPatchesSettingsContract$Feature.getEntrySummary(..), 1, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda73(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$NavigationRow(..));
      L_34:
        new ArrayList();
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_language_title);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_language_summary);
        GboardPatchesSettingsActivity.currentLanguageLabel(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda74(p0);
        new GboardPatchesSettingsContract$SelectorRow(GboardSettingsText.get(..), GboardSettingsText.get(..), GboardPatchesSettingsActivity.currentLanguageLabel(..), 1, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda74(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$SelectorRow(..));
        new ArrayList();
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_about_author_title);
        new GboardPatchesSettingsContract$CommandRow(GboardSettingsText.get(..), p2, 1, p4);
        new ArrayList(..).add(new GboardPatchesSettingsContract$CommandRow(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_about_patch_version_title);
        new GboardPatchesSettingsContract$CommandRow(GboardSettingsText.get(..), p3, 1, p5);
        new ArrayList(..).add(new GboardPatchesSettingsContract$CommandRow(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_activity_title);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_header_badge);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_header_title);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_header_summary);
        Collections.emptyList();
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_section_features);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_section_about);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_section_preferences);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        Arrays.asList(3);
        new GboardPatchesSettingsContract$Screen(GboardSettingsText.get(..), GboardSettingsText.get(..), GboardSettingsText.get(..), GboardSettingsText.get(..), Collections.emptyList(..), Arrays.asList(..));
        return new GboardPatchesSettingsContract$Screen(..);
    }

    private View createRowContentView(GboardPatchesSettingsContract$Row p0) {
        if (if-eqz(v0)) goto L_b;
        GboardPatchesSettingsActivity.createToggleRow(p0);
        return GboardPatchesSettingsActivity.createToggleRow(..);
      L_b:
        if (if-eqz(v0)) goto L_16;
        GboardPatchesSettingsActivity.createNavigationRow(GboardPatchesSettingsActivity.createToggleRow(..));
        return GboardPatchesSettingsActivity.createNavigationRow(..);
      L_16:
        if (if-eqz(v0)) goto L_21;
        GboardPatchesSettingsActivity.createSelectorRow(GboardPatchesSettingsActivity.createNavigationRow(..));
        return GboardPatchesSettingsActivity.createSelectorRow(..);
      L_21:
        if (if-eqz(v0)) goto L_2c;
        GboardPatchesSettingsActivity.createRadioRow(GboardPatchesSettingsActivity.createSelectorRow(..));
        return GboardPatchesSettingsActivity.createRadioRow(..);
      L_2c:
        if (if-eqz(v0)) goto L_37;
        GboardPatchesSettingsActivity.createDetailRow(GboardPatchesSettingsActivity.createRadioRow(..));
        return GboardPatchesSettingsActivity.createDetailRow(..);
      L_37:
        if (if-eqz(v0)) goto L_42;
        GboardPatchesSettingsActivity.createDangerRow(GboardPatchesSettingsActivity.createDetailRow(..));
        return GboardPatchesSettingsActivity.createDangerRow(..);
      L_42:
        if (if-eqz(v0)) goto L_4d;
        GboardPatchesSettingsActivity.createCommandRow(GboardPatchesSettingsActivity.createDangerRow(..));
        return GboardPatchesSettingsActivity.createCommandRow(..);
      L_4d:
        if (if-eqz(v0)) goto L_75;
        GboardPatchesSettingsContract$SwitchRow.getTitle();
        GboardPatchesSettingsContract$SwitchRow.getSummary();
        GboardPatchesSettingsContract$SwitchRow.isEnabled();
        GboardPatchesSettingsContract$SwitchRow.isChecked();
        GboardPatchesSettingsContract$SwitchRow.getToggleAction();
        GboardPatchesSettingsContract$SwitchRow.getPreviewSpec();
        new GboardPatchesSettingsContract$ToggleRow(GboardPatchesSettingsContract$SwitchRow.getTitle(..), GboardPatchesSettingsContract$SwitchRow.getSummary(..), GboardPatchesSettingsContract$SwitchRow.isEnabled(..), GboardPatchesSettingsContract$SwitchRow.isChecked(..), GboardPatchesSettingsContract$SwitchRow.getToggleAction(..), GboardPatchesSettingsContract$SwitchRow.getPreviewSpec(..));
        GboardPatchesSettingsActivity.createToggleRow(new GboardPatchesSettingsContract$ToggleRow(..));
        return GboardPatchesSettingsActivity.createToggleRow(..);
      L_75:
        if (if-eqz(new GboardPatchesSettingsContract$ToggleRow(..))) goto L_be;
        GboardPatchesSettingsContract$ActionRow.shouldShowChevron();
        if (if-eqz(GboardPatchesSettingsContract$ActionRow.shouldShowChevron(..))) goto L_a0;
        GboardPatchesSettingsContract$ActionRow.getTitle();
        GboardPatchesSettingsContract$ActionRow.getSummary();
        GboardPatchesSettingsContract$ActionRow.isEnabled();
        GboardPatchesSettingsContract$ActionRow.getAction();
        GboardPatchesSettingsContract$ActionRow.getPreviewSpec();
        new GboardPatchesSettingsContract$NavigationRow(GboardPatchesSettingsContract$ActionRow.getTitle(..), GboardPatchesSettingsContract$ActionRow.getSummary(..), 0, GboardPatchesSettingsContract$ActionRow.isEnabled(..), GboardPatchesSettingsContract$ActionRow.getAction(..), GboardPatchesSettingsContract$ActionRow.getPreviewSpec(..));
        GboardPatchesSettingsActivity.createNavigationRow(new GboardPatchesSettingsContract$NavigationRow(..));
        return GboardPatchesSettingsActivity.createNavigationRow(..);
      L_a0:
        GboardPatchesSettingsContract$ActionRow.getTitle();
        GboardPatchesSettingsContract$ActionRow.getSummary();
        GboardPatchesSettingsContract$ActionRow.isEnabled();
        GboardPatchesSettingsContract$ActionRow.getAction();
        GboardPatchesSettingsContract$ActionRow.getPreviewSpec();
        new GboardPatchesSettingsContract$CommandRow(GboardPatchesSettingsContract$ActionRow.getTitle(..), GboardPatchesSettingsContract$ActionRow.getSummary(..), GboardPatchesSettingsContract$ActionRow.isEnabled(..), GboardPatchesSettingsContract$ActionRow.getAction(..), GboardPatchesSettingsContract$ActionRow.getPreviewSpec(..));
        GboardPatchesSettingsActivity.createCommandRow(new GboardPatchesSettingsContract$CommandRow(..));
        return GboardPatchesSettingsActivity.createCommandRow(..);
      L_be:
        if (if-eqz(new GboardPatchesSettingsContract$CommandRow(..))) goto L_e2;
        GboardPatchesSettingsContract$InfoRow.getTitle();
        GboardPatchesSettingsContract$InfoRow.getSummary();
        GboardPatchesSettingsContract$InfoRow.isEnabled();
        GboardPatchesSettingsContract$InfoRow.getSummary();
        GboardPatchesSettingsActivity.isLikelyMonospace(GboardPatchesSettingsContract$InfoRow.getSummary(..));
        new GboardPatchesSettingsContract$DetailRow(GboardPatchesSettingsContract$InfoRow.getTitle(..), GboardPatchesSettingsContract$InfoRow.getSummary(..), GboardPatchesSettingsContract$InfoRow.isEnabled(..), GboardPatchesSettingsActivity.isLikelyMonospace(..));
        GboardPatchesSettingsActivity.createDetailRow(new GboardPatchesSettingsContract$DetailRow(..));
        return GboardPatchesSettingsActivity.createDetailRow(..);
      L_e2:
        Object.getClass();
        Object.getClass(..).getName();
        new StringBuilder();
        new StringBuilder(..).append("Unsupported row type: ");
        StringBuilder.append(..).append(Class.getName(..));
        StringBuilder.append(..).toString();
        new IllegalArgumentException(StringBuilder.toString(..));
        throw new IllegalArgumentException(..);
    }

    private View createRowView(GboardPatchesSettingsContract$Row p0) {
        GboardPatchesSettingsActivity.createRowContentView(p0);
        p0.getPreviewSpec();
        if (if-eqz(GboardPatchesSettingsContract$Row.getPreviewSpec(..))) goto L_1f;
        if (if-eqz(v1)) goto L_1f;
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_preview_label);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda31(this, GboardPatchesSettingsContract$Row.getPreviewSpec(..));
        GboardPatchesSettingsActivity$AccessibleRow.setPreviewAction(GboardPatchesSettingsActivity.text(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda31(..));
      L_1f:
        return GboardPatchesSettingsActivity.createRowContentView(..);
    }

    private View createSectionView(GboardPatchesSettingsContract$Section p0) {
        p0.getStyle();
        if (if-ne(GboardPatchesSettingsContract$Section.getStyle(..), GboardPatchesSettingsContract$SectionStyle.CHANGELOG)) goto L_d;
        GboardPatchesSettingsActivity.createChangelogSectionView(p0);
        return GboardPatchesSettingsActivity.createChangelogSectionView(..);
      L_d:
        GboardPatchesSettingsContract$Section.getStyle();
        if (if-ne(GboardPatchesSettingsContract$Section.getStyle(..), GboardPatchesSettingsContract$SectionStyle.ADVANCED)) goto L_1a;
      L_1a:
      L_1b:
        GboardPatchesSettingsActivity.buildSectionContainer(0);
        GboardPatchesSettingsContract$Section.getTitle();
        if (if-eqz(GboardPatchesSettingsContract$Section.getTitle(..))) goto L_3a;
        GboardPatchesSettingsContract$Section.getTitle();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_3a;
        GboardPatchesSettingsContract$Section.getTitle();
        GboardPatchesSettingsActivity.buildSectionTitle(GboardPatchesSettingsContract$Section.getTitle(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildSectionTitle(..));
      L_3a:
        GboardPatchesSettingsContract$Section.getDescription();
        if (if-eqz(GboardPatchesSettingsContract$Section.getDescription(..))) goto L_55;
        GboardPatchesSettingsContract$Section.getDescription();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_55;
        GboardPatchesSettingsContract$Section.getDescription();
        GboardPatchesSettingsActivity.buildSectionSummary(GboardPatchesSettingsContract$Section.getDescription(..), 0);
        LinearLayout.addView(GboardPatchesSettingsActivity.buildSectionSummary(..));
      L_55:
        GboardPatchesSettingsContract$Section.getItems();
        if (if-eqz(GboardPatchesSettingsContract$Section.getItems(..))) goto L_100;
        List.isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_100;
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        new LinearLayout(..).setGravity(8388611);
        new LinearLayout(..).setTextAlignment(5);
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.buildCardDrawable(surfaceAlt, 0, GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).setBackground(GboardPatchesSettingsActivity.buildCardDrawable(..));
        new LinearLayout(..).setClipToOutline(1);
        new LinearLayout$LayoutParams(-1, -2);
        GboardPatchesSettingsActivity.dp(16);
        leftMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout$LayoutParams(..).setMarginStart(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(16);
        new LinearLayout$LayoutParams(..).setMarginEnd(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.dp(4);
        topMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(12);
        bottomMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        List.iterator();
      L_c4:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_fd;
        List.iterator(..).next();
        if (if-nez(1)) goto L_ec;
        new View(this);
        new View(..).setBackgroundColor(windowBackground);
        GboardPatchesSettingsActivity.dp(1.5f);
        new LinearLayout$LayoutParams(-1, GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).addView(new View(..), new LinearLayout$LayoutParams(..));
      L_ec:
        GboardPatchesSettingsActivity.createRowView(Iterator.next(..));
        Iterator.next(..).getTitle();
        GboardPatchesSettingsActivity.trackAccessibilityFocus(GboardPatchesSettingsActivity.createRowView(..), GboardPatchesSettingsContract$Row.getTitle(..));
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.createRowView(..));
      L_fd:
        LinearLayout.addView(new LinearLayout(..));
      L_100:
        return GboardPatchesSettingsActivity.buildSectionContainer(..);
    }

    private View createSelectorRow(GboardPatchesSettingsContract$SelectorRow p0) {
        GboardPatchesSettingsActivity.buildBaseRow();
        GboardPatchesSettingsActivity.buildRowTextColumn(1);
        p0.getTitle();
        GboardPatchesSettingsActivity.buildRowTitle(GboardPatchesSettingsContract$SelectorRow.getTitle(..));
        p0.getSummary();
        GboardPatchesSettingsActivity.buildRowSummary(GboardPatchesSettingsContract$SelectorRow.getSummary(..), 0);
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTitle(..));
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowSummary(..));
        GboardPatchesSettingsActivity.buildSelectorSupportLine(p0);
        if (if-eqz(GboardPatchesSettingsActivity.buildSelectorSupportLine(..))) goto L_29;
        LinearLayout.addView(GboardPatchesSettingsActivity.buildSelectorSupportLine(..));
      L_29:
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTextColumn(..));
        GboardPatchesSettingsActivity.buildChevronView();
        LinearLayout.addView(GboardPatchesSettingsActivity.buildChevronView(..));
        p0.isEnabled();
        GboardPatchesSettingsActivity.bindSelectorRowState(GboardPatchesSettingsActivity.buildBaseRow(..), GboardPatchesSettingsActivity.buildRowTitle(..), GboardPatchesSettingsActivity.buildRowSummary(..), GboardPatchesSettingsActivity.buildSelectorSupportLine(..), GboardPatchesSettingsActivity.buildChevronView(..), GboardPatchesSettingsContract$SelectorRow.isEnabled(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda19(this, GboardPatchesSettingsActivity.buildBaseRow(..), p0);
        LinearLayout.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda19(..));
        return GboardPatchesSettingsActivity.buildBaseRow(..);
    }

    private View createStatusBlockView(GboardPatchesSettingsContract$StatusBlock p0) {
        GboardPatchesSettingsActivity.buildSectionContainer(0);
        p0.getTone();
        GboardPatchesSettingsActivity.toneBackground(GboardPatchesSettingsContract$StatusBlock.getTone(..));
        GboardPatchesSettingsActivity.dp(20);
        GboardPatchesSettingsActivity.buildCardDrawable(GboardPatchesSettingsActivity.toneBackground(..), surfaceStroke, GboardPatchesSettingsActivity.dp(..));
        LinearLayout.setBackground(GboardPatchesSettingsActivity.buildCardDrawable(..));
        p0.getTitle();
        GboardPatchesSettingsActivity.buildSectionTitle(GboardPatchesSettingsContract$StatusBlock.getTitle(..));
        p0.getTone();
        if (if-ne(GboardPatchesSettingsContract$StatusBlock.getTone(..), GboardPatchesSettingsContract$StatusTone.WARNING)) goto L_53;
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_warning_label);
        p0.getTitle();
        new StringBuilder();
        new StringBuilder(..).append(GboardPatchesSettingsActivity.text(..));
        StringBuilder.append(..).append(": ");
        StringBuilder.append(..).append(GboardPatchesSettingsContract$StatusBlock.getTitle(..));
        StringBuilder.append(..).toString();
        TextView.setContentDescription(StringBuilder.toString(..));
      L_53:
        LinearLayout.addView(GboardPatchesSettingsActivity.buildSectionTitle(..));
        p0.getSummary();
        GboardPatchesSettingsActivity.buildSectionSummary(GboardPatchesSettingsContract$StatusBlock.getSummary(..), 0);
        LinearLayout.addView(GboardPatchesSettingsActivity.buildSectionSummary(..));
        return GboardPatchesSettingsActivity.buildSectionContainer(..);
    }

    private Drawable createSyncIcon(int p0) {
        new GboardPatchesSettingsActivity$6(this, p0);
        return new GboardPatchesSettingsActivity$6(..);
    }

    private View createToggleRow(GboardPatchesSettingsContract$ToggleRow p0) {
        GboardPatchesSettingsActivity.buildBaseRow();
        GboardPatchesSettingsActivity.buildRowTextColumn(1);
        p0.getTitle();
        GboardPatchesSettingsActivity.buildRowTitle(GboardPatchesSettingsContract$ToggleRow.getTitle(..));
        p0.getSummary();
        GboardPatchesSettingsActivity.buildRowSummary(GboardPatchesSettingsContract$ToggleRow.getSummary(..), 0);
        p0.getBadge();
        if (if-eqz(GboardPatchesSettingsContract$ToggleRow.getBadge(..))) goto L_76;
        p0.getBadge();
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_76;
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(0);
        new LinearLayout(..).setGravity(8388627);
        new LinearLayout(..).setTextAlignment(5);
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout$LayoutParams(-2, -2);
        TextView.setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildRowTitle(..));
        p0.getBadge();
        GboardPatchesSettingsActivity.buildBetaBadge(GboardPatchesSettingsContract$ToggleRow.getBadge(..));
        new LinearLayout$LayoutParams(-2, -2);
        GboardPatchesSettingsActivity.dp(8);
        leftMargin = GboardPatchesSettingsActivity.dp(..);
        GboardPatchesSettingsActivity.dp(8);
        new LinearLayout$LayoutParams(..).setMarginStart(GboardPatchesSettingsActivity.dp(..));
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildBetaBadge(..), new LinearLayout$LayoutParams(..));
        LinearLayout.addView(new LinearLayout(..));
      L_76:
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowTitle(..));
      L_79:
        LinearLayout.addView(GboardPatchesSettingsActivity.buildRowSummary(..));
        GboardPatchesSettingsActivity.buildToggleSupportLine(p0);
        if (if-eqz(GboardPatchesSettingsActivity.buildToggleSupportLine(..))) goto L_86;
        LinearLayout.addView(GboardPatchesSettingsActivity.buildToggleSupportLine(..));
      L_86:
        new Switch(this);
        new LinearLayout$LayoutParams(-2, -2);
        new Switch(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        new Switch(..).setShowText(0);
        GboardPatchesSettingsActivity.applySwitchTint(new Switch(..));
        p0.isChecked();
        new Switch(..).setChecked(GboardPatchesSettingsContract$ToggleRow.isChecked(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda44(this, p0);
        new Switch(..).setOnCheckedChangeListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda44(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(GboardPatchesSettingsActivity.buildRowTextColumn(..));
        GboardPatchesSettingsActivity$AccessibleRow.addView(new Switch(..));
        GboardPatchesSettingsActivity$AccessibleRow.describeAs(new Switch(..), Switch.class);
        p0.isEnabled();
        GboardPatchesSettingsActivity.bindSwitchRowState(GboardPatchesSettingsActivity.buildBaseRow(..), GboardPatchesSettingsActivity.buildRowTitle(..), GboardPatchesSettingsActivity.buildRowSummary(..), GboardPatchesSettingsActivity.buildToggleSupportLine(..), new Switch(..), GboardPatchesSettingsContract$ToggleRow.isEnabled(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda45(this, GboardPatchesSettingsActivity.buildBaseRow(..), new Switch(..));
        GboardPatchesSettingsActivity$AccessibleRow.setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda45(..));
        return GboardPatchesSettingsActivity.buildBaseRow(..);
    }

    private static String currentLanguageLabel(Context p0) {
        if (if-nez(p0)) goto L_4;
      L_4:
        GboardPatchesSettings.preferences(p0);
      L_8:
        GboardSettingsLocaleManager.readLanguagePreference(GboardPatchesSettings.preferences(..));
        "en".equals(GboardSettingsLocaleManager.readLanguagePreference(..));
        if (if-eqz(String.equals(..))) goto L_1b;
        GboardSettingsText.get(p0, R$string.gboard_patches_language_english_label);
        return GboardSettingsText.get(..);
      L_1b:
        GboardSettingsText.get(GboardSettingsText.get(..), R$string.gboard_patches_language_english_label);
        GboardSettingsText.format(GboardSettingsText.get(..), R$string.gboard_patches_language_system_value, v1);
        return GboardSettingsText.format(..);
    }

    private int currentScrollY() {
        if (if-nez(contentScrollView)) goto L_6;
      L_6:
        contentScrollView.getScrollY();
      L_c:
        return ScrollView.getScrollY(..);
    }

    private Bitmap decodePreviewBitmap(String p0) {
        GboardPatchesSettingsActivity.getAssets();
        AssetManager.open(p0);
        BitmapFactory.decodeStream(AssetManager.open(..));
        if (if-eqz(AssetManager.open(..))) goto L_11;
        AssetManager.open(..).close();
      L_11:
        return BitmapFactory.decodeStream(..);
        if (if-eqz(AssetManager.open(..))) goto L_1d;
        AssetManager.open(..).close();
        BitmapFactory.decodeStream(..).addSuppressed(AssetManager.open(..));
      L_1d:
        throw BitmapFactory.decodeStream(..);
        new StringBuilder();
        new StringBuilder(..).append("Failed to load preview asset: ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), AssetManager.open(..));
        return 0;
    }

    private void destroyOfflineSpeechRecognizer() {
        if (if-nez(offlineSpeechRecognizer)) goto L_5;
        return;
      L_5:
        offlineSpeechRecognizer.destroy();
      L_b:
        offlineSpeechRecognizer = 0;
        Log.w("GboardPatches", "Failed to destroy on-device speech recognizer", offlineSpeechRecognizer);
      L_17:
        return;
        offlineSpeechRecognizer = 0;
        throw offlineSpeechRecognizer;
    }

    private void detachKeyboardPreviewSafely() {
        keyboardPreviewController = 0;
        if (if-nez(keyboardPreviewController)) goto L_8;
        return;
      L_8:
        keyboardPreviewController.detach();
        Log.w("GboardPatches", "Failed to detach keyboard preview", keyboardPreviewController);
      L_16:
        return;
    }

    private int dp(float p0) {
        GboardPatchesSettingsActivity.getResources();
        Resources.getDisplayMetrics();
        Math.round(p0);
        return Math.round(..);
    }

    private int dp(int p0) {
        GboardPatchesSettingsActivity.getResources();
        Resources.getDisplayMetrics();
        Math.round(p0);
        return Math.round(..);
    }

    private void enqueueScreenBuild(int p0) {
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda72(this, p0);
        screenBuildExecutor.execute(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda72(..));
      L_c:
        return;
    }

    private void ensureFeaturesInitialized() {
        if (if-eqz(featuresInitialized)) goto L_5;
        return;
      L_5:
        if (if-eqz(featuresInitialized)) goto L_e;
        return;
      L_e:
        GboardPatchesSettingsFeatureRegistry.features(this);
        features = GboardPatchesSettingsFeatureRegistry.features(..);
        featuresInitialized = 1;
        return;
        new IllegalStateException("Failed to resolve patches settings features", 1);
        throw new IllegalStateException(..);
        throw 1;
    }

    private void goBackOrFinish() {
        GboardPatchesSettingsActivity.navigateBack();
        if (if-eqz(GboardPatchesSettingsActivity.navigateBack(..))) goto L_9;
        GboardPatchesSettingsActivity.finish();
      L_9:
        return;
    }

    private void handleCreateBinaryDocumentResult(int p0, Intent p1) {
        pendingBinaryDocumentWrite = 0;
        if (if-ne(p0, -1)) goto L_62;
        if (if-eqz(p1)) goto L_62;
        p1.getData();
        if (if-eqz(Intent.getData(..))) goto L_62;
        if (if-nez(pendingBinaryDocumentWrite)) goto L_13;
      L_13:
        GboardPatchesSettingsActivity.getContentResolver();
        p1.getData();
        ContentResolver.openOutputStream(Intent.getData(..), "wt");
        if (if-eqz(ContentResolver.openOutputStream(..))) goto L_3c;
        ContentResolver.openOutputStream(..).write(data);
        ContentResolver.openOutputStream(..).flush();
        if (if-eqz(completionAction)) goto L_34;
        completionAction.run();
      L_34:
        if (if-eqz(ContentResolver.openOutputStream(..))) goto L_39;
        ContentResolver.openOutputStream(..).close();
      L_39:
      L_3c:
        new IOException("Content resolver returned null output stream");
        throw new IOException(..);
      L_44:
        if (if-eqz(ContentResolver.openOutputStream(..))) goto L_4e;
        ContentResolver.openOutputStream(..).close();
        new IOException(..).addSuppressed(ContentResolver.openOutputStream(..));
      L_4e:
        throw new IOException(..);
        Log.w("GboardPatches", "Failed to write selected binary document", ContentResolver.openOutputStream(..));
        Toast.makeText(this, "Failed to export file.", 0);
        Toast.makeText(..).show();
      L_61:
        return;
      L_62:
        return;
    }

    private void handleCreateTextDocumentResult(int p0, Intent p1) {
        pendingTextDocumentWrite = 0;
        if (if-ne(p0, -1)) goto L_39;
        if (if-eqz(p1)) goto L_39;
        p1.getData();
        if (if-eqz(Intent.getData(..))) goto L_39;
        if (if-nez(pendingTextDocumentWrite)) goto L_13;
      L_13:
        p1.getData();
        GboardPatchesSettingsActivity.writeTextDocument(Intent.getData(..), text);
        if (if-eqz(completionAction)) goto L_25;
        completionAction.run();
      L_25:
        Log.w("GboardPatches", "Failed to write selected document", completionAction);
        Toast.makeText(this, "Failed to export file.", 0);
        Toast.makeText(..).show();
      L_38:
        return;
      L_39:
        return;
    }

    private void handleOpenBinaryDocumentResult(int p0, Intent p1) {
        pendingBinaryDocumentReader = 0;
        GboardPatchesSettingsActivity.selectedDocumentUri(p1);
        if (if-ne(p0, -1)) goto L_3d;
        if (if-eqz(GboardPatchesSettingsActivity.selectedDocumentUri(..))) goto L_3d;
        if (if-nez(pendingBinaryDocumentReader)) goto L_11;
      L_11:
        GboardPatchesSettingsActivity.queryDisplayName(GboardPatchesSettingsActivity.selectedDocumentUri(..));
        GboardPatchesSettingsActivity.getContentResolver();
        ContentResolver.getType(GboardPatchesSettingsActivity.selectedDocumentUri(..));
        GboardPatchesSettingsActivity.readBinaryDocument(GboardPatchesSettingsActivity.selectedDocumentUri(..));
        new GboardPatchesSettingsContract$BinaryDocument(GboardPatchesSettingsActivity.queryDisplayName(..), ContentResolver.getType(..), GboardPatchesSettingsActivity.readBinaryDocument(..));
        pendingBinaryDocumentReader.accept(new GboardPatchesSettingsContract$BinaryDocument(..));
        Log.w("GboardPatches", "Failed to read selected binary document", new GboardPatchesSettingsContract$BinaryDocument(..));
        Toast.makeText(this, "Failed to import file.", 0);
        Toast.makeText(..).show();
      L_3c:
        return;
      L_3d:
        return;
    }

    private void handleOpenDocumentTreeResult(int p0, Intent p1) {
        pendingDocumentTreeConsumer = 0;
        if (if-ne(p0, -1)) goto L_44;
        if (if-eqz(p1)) goto L_44;
        p1.getData();
        if (if-eqz(Intent.getData(..))) goto L_44;
        if (if-nez(pendingDocumentTreeConsumer)) goto L_13;
      L_13:
        p1.getData();
        p1.getFlags();
        if (if-nez(-1)) goto L_22;
        return;
      L_22:
        GboardPatchesSettingsActivity.getContentResolver();
        ContentResolver.takePersistableUriPermission(Intent.getData(..), Intent.getFlags(..));
        Intent.getData(..).toString();
        pendingDocumentTreeConsumer.accept(Uri.toString(..));
        Log.w("GboardPatches", "Failed to persist selected document tree", Uri.toString(..));
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
      L_43:
        return;
      L_44:
        return;
    }

    private void handleOpenTextDocumentResult(int p0, Intent p1) {
        pendingTextDocumentReader = 0;
        GboardPatchesSettingsActivity.selectedDocumentUri(p1);
        if (if-ne(p0, -1)) goto L_2c;
        if (if-eqz(GboardPatchesSettingsActivity.selectedDocumentUri(..))) goto L_2c;
        if (if-nez(pendingTextDocumentReader)) goto L_11;
      L_11:
        GboardPatchesSettingsActivity.readTextDocument(GboardPatchesSettingsActivity.selectedDocumentUri(..));
        pendingTextDocumentReader.accept(GboardPatchesSettingsActivity.readTextDocument(..));
        Log.w("GboardPatches", "Failed to read selected document", GboardPatchesSettingsActivity.readTextDocument(..));
        Toast.makeText(this, "Failed to import file.", 0);
        Toast.makeText(..).show();
      L_2b:
        return;
      L_2c:
        return;
    }

    private void handleRestartFailure(String p0, Throwable p1) {
        GboardRestartCrashRecoveryGuard.restoreIfPending(this);
        if (if-nez(GboardRestartCrashRecoveryGuard.restoreIfPending(..))) goto L_d;
        Log.w("GboardPatches", "Failed to roll back Gboard restart guard");
      L_d:
      L_f:
        Log.w("GboardPatches", p0, p1);
      L_14:
        GboardPatchesSettingsActivity.setRestartButtonPending(0);
        GboardPatchesSettingsActivity.showRestartFailure();
        Log.w("GboardPatches", "Failed to show Gboard restart error", 0);
      L_24:
        return;
    }

    private void initializeFeaturesAndRenderSafely() {
        GboardPatchesSettingsOrchestrator$Event.requestRender();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.requestRender(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

    private void installWindowInsetsHandling(View p0) {
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda17(this);
        p0.setOnApplyWindowInsetsListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda17(..));
        p0.requestApplyInsets();
        return;
    }

    private boolean isLatestScreenBuild(int p0) {
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getRenderGeneration();
        if (if-ne(p0, GboardPatchesSettingsOrchestrator$State.getRenderGeneration(..))) goto L_e;
      L_e:
      L_f:
        return 0;
    }

    private boolean isLikelyMonospace(String p0) {
        if (if-eqz(p0)) goto L_54;
        p0.contains("\n");
        if (if-eqz(String.contains(..))) goto L_54;
        p0.contains("|--");
        if (if-nez(String.contains(..))) goto L_52;
        p0.contains("`--");
        if (if-nez(String.contains(..))) goto L_52;
        p0.contains("├─");
        if (if-nez(String.contains(..))) goto L_52;
        p0.contains("└─");
        if (if-nez(String.contains(..))) goto L_52;
        p0.contains("\n  |");
        if (if-nez(String.contains(..))) goto L_52;
        p0.startsWith("[PC]");
        if (if-nez(String.startsWith(..))) goto L_52;
        p0.startsWith("[This device]");
        if (if-nez(String.startsWith(..))) goto L_52;
        p0.startsWith("http://");
        if (if-nez(String.startsWith(..))) goto L_52;
        p0.startsWith("https://");
        if (if-eqz(String.startsWith(..))) goto L_54;
      L_52:
      L_54:
      L_55:
        return 0;
    }

    private boolean isRecognitionServiceAvailable(ComponentName p0) {
        GboardPatchesSettingsActivity.getPackageManager();
        PackageManager.getServiceInfo(p0, 0);
        if (if-eqz(enabled)) goto L_1a;
        if (if-eqz(applicationInfo)) goto L_1a;
        if (if-eqz(enabled)) goto L_1a;
      L_1a:
        return 1;
        enabled.flattenToShortString();
        new StringBuilder();
        new StringBuilder(..).append("Failed to inspect Speech Services recognition service: ");
        StringBuilder.append(..).append(ComponentName.flattenToShortString(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), applicationInfo);
        return 1;
        StringBuilder.toString(..).flattenToShortString();
        new StringBuilder();
        new StringBuilder(..).append("Speech Services recognition service is unavailable: ");
        StringBuilder.append(..).append(ComponentName.flattenToShortString(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..));
        return 1;
    }

    private boolean isScreenReaderActive() {
        GboardPatchesSettingsActivity.getSystemService("accessibility");
        if (if-eqz(GboardPatchesSettingsActivity.getSystemService(..))) goto L_19;
        AccessibilityManager.isEnabled();
        if (if-eqz(AccessibilityManager.isEnabled(..))) goto L_19;
        AccessibilityManager.isTouchExplorationEnabled();
        if (if-eqz(AccessibilityManager.isTouchExplorationEnabled(..))) goto L_19;
      L_19:
      L_1a:
        return 0;
    }

    static boolean isSupportedDeveloperOptionsTargetVersion(String p0) {
        "18.0.3.954559732-release-arm64-v8a".equals(p0);
        if (if-nez(String.equals(..))) goto L_23;
        "18.3.1.977415014-release-arm64-v8a".equals(p0);
        if (if-nez(String.equals(..))) goto L_23;
        "18.4.1.985164140-release-arm64-v8a".equals(p0);
        if (if-nez(String.equals(..))) goto L_23;
        "18.5.3.993608717-release-arm64-v8a".equals(p0);
        if (if-eqz(String.equals(..))) goto L_21;
      L_21:
      L_23:
      L_24:
        return 1;
    }

    private static boolean isSupportedTargetPackage(String p0) {
        String.equals(p0);
        if (if-nez(String.equals(..))) goto L_1b;
        "com.akshaykadam.pixelboard".equals(p0);
        if (if-nez(String.equals(..))) goto L_1b;
        if (if-eqz(p0)) goto L_19;
        p0.startsWith("com.akshaykadam.pixelboard");
        if (if-eqz(String.startsWith(..))) goto L_19;
      L_19:
      L_1b:
      L_1c:
        return 1;
    }

    private void lambda$buildAndApplyCurrentScreen$0(int p0, IllegalStateException p1) {
        GboardPatchesSettingsActivity.isLatestScreenBuild(p0);
        if (if-eqz(GboardPatchesSettingsActivity.isLatestScreenBuild(..))) goto L_2d;
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.isFatal();
        if (if-nez(GboardPatchesSettingsOrchestrator$State.isFatal(..))) goto L_2d;
        GboardPatchesSettingsActivity.isFinishing();
        if (if-eqz(GboardPatchesSettingsActivity.isFinishing(..))) goto L_19;
      L_19:
        p1.getCause();
        if (if-nez(IllegalStateException.getCause(..))) goto L_21;
      L_21:
        p1.getCause();
      L_25:
        p1.getMessage();
        GboardPatchesSettingsActivity.showFatalFallbackScreen(IllegalStateException.getMessage(..), IllegalStateException.getCause(..));
        return;
      L_2d:
        return;
    }

    private void lambda$buildAndApplyCurrentScreen$1(int p0, GboardPatchesSettingsContract$Screen p1, GboardPatchesSettingsContract$Feature p2) {
        GboardPatchesSettingsActivity.isFinishing();
        if (if-nez(GboardPatchesSettingsActivity.isFinishing(..))) goto L_86;
        GboardPatchesSettingsActivity.isDestroyed();
        if (if-eqz(GboardPatchesSettingsActivity.isDestroyed(..))) goto L_e;
      L_e:
        p1.getRefreshIntervalMs();
        GboardPatchesSettingsOrchestrator$Event.renderReady(p0, GboardPatchesSettingsContract$Screen.getRefreshIntervalMs(..), v2);
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.renderReady(..));
        GboardPatchesSettingsActivity.containsEffect(GboardPatchesSettingsOrchestrator.accept(..), GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RENDER);
        if (if-eqz(GboardPatchesSettingsActivity.containsEffect(..))) goto L_85;
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.isFatal();
        if (if-eqz(GboardPatchesSettingsOrchestrator$State.isFatal(..))) goto L_31;
      L_31:
        GboardPatchesSettingsActivity.applyScreen(p1);
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        Log.w("GboardPatches", "Failed to apply settings screen", p1);
        GboardPatchesSettingsOrchestrator$Event.renderFailed(p0);
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.renderFailed(..));
        GboardPatchesSettingsActivity.containsEffect(GboardPatchesSettingsOrchestrator.accept(..), GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RECOVERY);
        if (if-nez(GboardPatchesSettingsActivity.containsEffect(..))) goto L_53;
        return;
      L_53:
        GboardPatchesSettingsActivity.buildFeatureErrorScreen(p2);
        GboardPatchesSettingsContract$Screen.getRefreshIntervalMs();
        GboardPatchesSettingsOrchestrator$Event.recoveryReady(p0, GboardPatchesSettingsContract$Screen.getRefreshIntervalMs(..), v4);
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.recoveryReady(..));
        GboardPatchesSettingsActivity.containsEffect(GboardPatchesSettingsOrchestrator.accept(..), GboardPatchesSettingsOrchestrator$EffectKind.APPLY_RECOVERY);
        if (if-nez(GboardPatchesSettingsActivity.containsEffect(..))) goto L_6f;
        return;
      L_6f:
        GboardPatchesSettingsActivity.applyScreen(GboardPatchesSettingsActivity.buildFeatureErrorScreen(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        Log.w("GboardPatches", "Failed to apply feature error screen", GboardPatchesSettingsOrchestrator.accept(..));
        Throwable.addSuppressed(p1);
      L_81:
        GboardPatchesSettingsActivity.showFatalFallbackScreen("Failed to apply settings screen", GboardPatchesSettingsOrchestrator.accept(..));
      L_84:
        return;
      L_85:
        return;
      L_86:
        return;
    }

    private void lambda$buildBackButton$0(View p0) {
        GboardPatchesSettingsActivity.goBackOrFinish();
        return;
    }

    private void lambda$buildPreviewButton$0(GboardPatchesSettingsContract$PreviewSpec p0, View p1) {
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda25(this, p0);
        GboardPatchesSettingsActivity.runSafely("show row preview", new GboardPatchesSettingsActivity$$ExternalSyntheticLambda25(..));
        return;
    }

    private void lambda$buildPreviewButton$1(GboardPatchesSettingsContract$PreviewSpec p0) {
        GboardPatchesSettingsActivity.showPreviewDialog(p0);
        return;
    }

    private void lambda$buildPreviewVideoView$0(VideoView p0, FrameLayout p1, boolean p2, MediaPlayer p3) {
        GboardPatchesSettingsActivity.preparePreviewVideo(p3, p0, p1, p2);
        return;
    }

    private boolean lambda$buildPreviewVideoView$1(GboardPatchesSettingsContract$PreviewVideo p0, FrameLayout p1, MediaPlayer p2, int p3, int p4) {
        p0.getAssetPath();
        new StringBuilder();
        new StringBuilder(..).append("Failed to prepare preview video asset: ");
        StringBuilder.append(..).append(GboardPatchesSettingsContract$PreviewVideo.getAssetPath(..));
        StringBuilder.append(..).append(", what=");
        StringBuilder.append(..).append(p3);
        StringBuilder.append(..).append(", extra=");
        StringBuilder.append(..).append(p4);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda18(this, p1);
        p1.post(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda18(..));
        return 1;
    }

    private void lambda$buildPreviewVideoView$2(FrameLayout p0) {
        GboardPatchesSettingsActivity.showPreviewVideoLoadError(p0);
        return;
    }

    private boolean lambda$buildRestartButton$0(View p0) {
        GboardPatchesSettingsActivity.showSafeToast(R$string.gboard_patches_restart_action);
        return 1;
    }

    private void lambda$buildRestartButton$1(View p0) {
        GboardPatchesSettingsActivity.requestGboardRestart();
        return;
    }

    private void lambda$buildRootScreen$0(SharedPreferences p0, boolean p1) {
        if (if-eqz(p0)) goto L_8;
        GboardAiWritingToolsSettings.writeEnabled(p0, p1);
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
      L_8:
        return;
    }

    static void lambda$buildRootScreen$1(SharedPreferences p0, boolean p1) {
        if (if-eqz(p0)) goto L_5;
        GboardAiWritingToolsSettings.writeAllKeyboardsEnabled(p0, p1);
      L_5:
        return;
    }

    static void lambda$buildRootScreen$2(SharedPreferences p0, boolean p1) {
        if (if-eqz(p0)) goto L_5;
        GboardAdvancedVoiceSettings.writeEnabled(p0, p1);
      L_5:
        return;
    }

    private void lambda$buildRootScreen$3(SharedPreferences p0, Context p1, boolean p2) {
        if (if-eqz(p0)) goto L_b;
        GboardRoundedKeysSettings.writeEnabled(p0, p2);
        GboardRoundedKeysSettings.applyToGboardPreferences(p1, p2);
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
      L_b:
        return;
    }

    private void lambda$buildRootScreen$4(SharedPreferences p0, boolean p1) {
        if (if-eqz(p0)) goto L_8;
        GboardEmojiSettings.writeFrequentEmojisEnabled(p0, p1);
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
      L_8:
        return;
    }

    static void lambda$createChangelogSectionView$0(GboardPatchesSettingsContract$CommandRow p0, View p1) {
        p0.getAction();
        if (if-eqz(GboardPatchesSettingsContract$CommandRow.getAction(..))) goto L_d;
        p0.getAction();
        Runnable.run();
      L_d:
        return;
    }

    private void lambda$createCommandRow$0(GboardPatchesSettingsActivity$AccessibleRow p0, ImageView p1, GboardPatchesSettingsContract$CommandRow p2, View p3) {
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsActivity$AccessibleRow.isEnabled(..))) goto L_14;
        if (if-eqz(p1)) goto L_b;
        GboardPatchesSettingsActivity.startRowIconAnimation(p1);
      L_b:
        p2.getAction();
        GboardPatchesSettingsActivity.runSafely("handle command row", GboardPatchesSettingsContract$CommandRow.getAction(..));
      L_14:
        return;
    }

    private void lambda$createDangerRow$0(View p0, GboardPatchesSettingsContract$DangerRow p1, View p2) {
        p0.isEnabled();
        if (if-eqz(View.isEnabled(..))) goto L_16;
        p1.getConfirmTitle();
        p1.getConfirmMessage();
        p1.getAction();
        GboardPatchesSettingsActivity.showConfirmDialog(GboardPatchesSettingsContract$DangerRow.getConfirmTitle(..), GboardPatchesSettingsContract$DangerRow.getConfirmMessage(..), GboardPatchesSettingsContract$DangerRow.getAction(..));
      L_16:
        return;
    }

    private void lambda$createNavigationRow$0(LinearLayout p0, GboardPatchesSettingsContract$NavigationRow p1, View p2) {
        p0.isEnabled();
        if (if-eqz(LinearLayout.isEnabled(..))) goto L_f;
        p1.getAction();
        GboardPatchesSettingsActivity.runSafely("handle navigation row", GboardPatchesSettingsContract$NavigationRow.getAction(..));
      L_f:
        return;
    }

    private void lambda$createRadioRow$0(GboardPatchesSettingsActivity$AccessibleRow p0, GboardPatchesSettingsContract$RadioRow p1, View p2) {
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsActivity$AccessibleRow.isEnabled(..))) goto L_15;
        p1.getSelectAction();
        if (if-eqz(GboardPatchesSettingsContract$RadioRow.getSelectAction(..))) goto L_15;
        p1.getSelectAction();
        GboardPatchesSettingsActivity.runSafely("select radio row", GboardPatchesSettingsContract$RadioRow.getSelectAction(..));
      L_15:
        return;
    }

    static void lambda$createRootScreen$0(GboardPatchesSettingsContract$Feature p0, GboardPatchesSettingsContract$FeatureHost p1) {
        p0.openRootEntry(p1);
        return;
    }

    static void lambda$createRootScreen$1(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsActivity.showLanguageDialog(p0);
        return;
    }

    private void lambda$createRowView$0(GboardPatchesSettingsContract$PreviewSpec p0) {
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda2(this, p0);
        GboardPatchesSettingsActivity.runSafely("show row preview", new GboardPatchesSettingsActivity$$ExternalSyntheticLambda2(..));
        return;
    }

    private void lambda$createRowView$1(GboardPatchesSettingsContract$PreviewSpec p0) {
        GboardPatchesSettingsActivity.showPreviewDialog(p0);
        return;
    }

    private void lambda$createSelectorRow$0(LinearLayout p0, GboardPatchesSettingsContract$SelectorRow p1, View p2) {
        p0.isEnabled();
        if (if-eqz(LinearLayout.isEnabled(..))) goto L_f;
        p1.getAction();
        GboardPatchesSettingsActivity.runSafely("handle selector row", GboardPatchesSettingsContract$SelectorRow.getAction(..));
      L_f:
        return;
    }

    private void lambda$createToggleRow$0(GboardPatchesSettingsContract$ToggleRow p0, CompoundButton p1, boolean p2) {
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda68(this, p0, p2);
        backgroundStateExecutor.execute(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda68(..));
      L_c:
        return;
    }

    private void lambda$createToggleRow$1(GboardPatchesSettingsContract$ToggleRow p0, boolean p1) {
        p0.getToggleAction();
        GboardPatchesSettingsContract$ToggleAction.accept(p1);
        Log.w("GboardPatches", "Failed to toggle switch row", GboardPatchesSettingsContract$ToggleRow.getToggleAction(..));
      L_10:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda70(this);
        GboardPatchesSettingsActivity.postToDecorView(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda70(..));
        return;
    }

    private void lambda$createToggleRow$2(GboardPatchesSettingsActivity$AccessibleRow p0, Switch p1, View p2) {
        p0.isEnabled();
        if (if-eqz(GboardPatchesSettingsActivity$AccessibleRow.isEnabled(..))) goto L_13;
        Objects.requireNonNull(p1);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda61(p1);
        GboardPatchesSettingsActivity.runSafely("toggle switch row", new GboardPatchesSettingsActivity$$ExternalSyntheticLambda61(..));
      L_13:
        return;
    }

    private void lambda$enqueueScreenBuild$0(int p0) {
        GboardPatchesSettingsActivity.buildAndApplyCurrentScreen(p0);
        return;
    }

    private WindowInsets lambda$installWindowInsetsHandling$0(View p0, WindowInsets p1) {
        GboardPatchesSettingsActivity.resolveTopInset(p1);
        GboardPatchesSettingsActivity.updateToolbarInsets(GboardPatchesSettingsActivity.resolveTopInset(..));
        GboardPatchesSettingsActivity.resolveBottomInset(p1);
        if (if-eqz(contentScrollView)) goto L_21;
        if (if-nez(keyboardPreviewController)) goto L_16;
      L_16:
        keyboardPreviewController.contentBottomPadding(GboardPatchesSettingsActivity.resolveBottomInset(..));
      L_1c:
        contentScrollView.setPadding(0, 0, 0, GboardKeyboardPreviewController.contentBottomPadding(..));
      L_21:
        if (if-eqz(screenActionContainer)) goto L_3f;
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(8);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.dp(16);
        screenActionContainer.setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
      L_3f:
        if (if-eqz(footerVersionView)) goto L_55;
        GboardPatchesSettingsActivity.dp(12);
        GboardPatchesSettingsActivity.dp(24);
        footerVersionView.setPadding(0, GboardPatchesSettingsActivity.dp(..), 0, GboardPatchesSettingsActivity.dp(..));
      L_55:
        if (if-eqz(keyboardPreviewController)) goto L_62;
        GboardPatchesSettingsActivity.resolveRightInset(p1);
        keyboardPreviewController.updateSafeAreaInsets(GboardPatchesSettingsActivity.resolveRightInset(..), GboardPatchesSettingsActivity.resolveBottomInset(..));
      L_62:
        Log.w("GboardPatches", "Failed to apply patches settings insets", GboardPatchesSettingsActivity.resolveBottomInset(..));
      L_6d:
        return p1;
    }

    static Thread lambda$new$0(Runnable p0) {
        new Thread(p0, "GboardPatchesScreenBuild");
        new Thread(..).setDaemon(1);
        return new Thread(..);
    }

    static Thread lambda$new$1(Runnable p0) {
        new Thread(p0, "GboardPatchesBackgroundState");
        new Thread(..).setDaemon(1);
        return new Thread(..);
    }

    private void lambda$openAllFilesAccessSettings$0(String p0) {
        GboardPatchesSettingsActivity.openAllFilesAccessSettings(p0);
        return;
    }

    private void lambda$openBatteryOptimizationSettings$0(String p0) {
        GboardPatchesSettingsActivity.openBatteryOptimizationSettings(p0);
        return;
    }

    private void lambda$openInitialFeatureFromIntentIfNeeded$0(List p0) {
        scrollState.resetForDirectPath(0);
        GboardPatchesSettingsActivity.requestScrollPositionOnNextScreenApply(0);
        GboardPatchesSettingsOrchestrator$Event.replacePath(p0);
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.replacePath(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

    private void lambda$queryOfflineSpeechLanguages$0(int p0) {
        if (if-eq(p0, offlineSpeechLanguageQueryGeneration)) goto L_5;
        return;
      L_5:
        Log.w("GboardPatches", "Speech Services recognition support query timed out");
        GboardPatchesSettingsContract$OfflineSpeechLanguages.error();
        GboardPatchesSettingsActivity.completeOfflineSpeechLanguageQuery(p0, GboardPatchesSettingsContract$OfflineSpeechLanguages.error(..));
        return;
    }

    private Object lambda$registerBackCallback$0(Object p0, Method p1, Object[] p2) {
        p1.getDeclaringClass();
        if (if-ne(Method.getDeclaringClass(..), Object.class)) goto L_49;
        p1.getName();
        "hashCode".equals(Method.getName(..));
        if (if-eqz(String.equals(..))) goto L_1e;
        System.identityHashCode(p0);
        Integer.valueOf(System.identityHashCode(..));
        return Integer.valueOf(..);
      L_1e:
        p1.getName();
        "equals".equals(Method.getName(..));
        if (if-eqz(String.equals(..))) goto L_3a;
        if (if-eqz(p2)) goto L_32;
        if (if-lez(String.equals(..))) goto L_32;
      L_32:
        if (if-ne(Integer.valueOf(..), 0)) goto L_35;
      L_35:
        Boolean.valueOf(1);
        return Boolean.valueOf(..);
      L_3a:
        1.getName();
        "toString".equals(Method.getName(..));
        if (if-eqz(String.equals(..))) goto L_49;
        return "GboardPatchesOnBackInvokedCallbackProxy";
      L_49:
        1.getName();
        "onBackInvoked".equals(Method.getName(..));
        if (if-eqz(String.equals(..))) goto L_5e;
        GboardPatchesSettingsActivity.navigateToRootIfNeeded();
        if (if-nez(GboardPatchesSettingsActivity.navigateToRootIfNeeded(..))) goto L_5e;
        GboardPatchesSettingsActivity.finish();
      L_5e:
        return 0;
    }

    private void lambda$requestGboardRestart$0(Context p0, ArrayList p1) {
        GboardPatchesSettingsActivity.coldRestartGboard(p0, p1);
        return;
    }

    private void lambda$requestRuntimePermission$0(String p0, GboardPatchesSettingsContract$BooleanValueConsumer p1) {
        GboardPatchesSettingsActivity.requestRuntimePermission(p0, p1);
        return;
    }

    static boolean lambda$restoreAccessibilityFocus$0(int p0, Integer p1) {
        p1.intValue();
        if (if-lt(Integer.intValue(..), p0)) goto L_8;
      L_8:
      L_9:
        return 0;
    }

    static void lambda$restoreAccessibilityFocus$1(View p0) {
        p0.performAccessibilityAction(64, 0);
        return;
    }

    private void lambda$restoreNavigationPathFromIntent$0(List p0) {
        p0.size();
        scrollState.resetForDirectPath(List.size(..));
        GboardPatchesSettingsActivity.requestScrollPositionOnNextScreenApply(0);
        GboardPatchesSettingsOrchestrator$Event.replacePath(p0);
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.replacePath(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

    private void lambda$scheduleRestartCrashRecoveryGuardRestore$0(Context p0) {
        GboardPatchesSettingsActivity.restoreRestartCrashRecoveryGuard(p0);
        return;
    }

    private void lambda$scrollContentToPositionAfterLayout$0(int p0) {
        if (if-nez(contentScrollView)) goto L_5;
        return;
      L_5:
        contentScrollView.scrollTo(0, p0);
        return;
    }

    private void lambda$showChoiceDialog$0(String[] p0, Runnable[] p1, String p2, Runnable p3, GboardPatchesSettingsContract$StringValueConsumer p4, DialogInterface p5, int p6) {
        if (if-ltz(p6)) goto L_18;
        if (if-lt(p6, v0)) goto L_6;
      L_6:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda51(this, p2, p3, v5, p4);
        p5.dismiss();
        return;
      L_18:
        return;
    }

    private void lambda$showChoiceDialog$1(String p0, Runnable p1, String p2, GboardPatchesSettingsContract$StringValueConsumer p3) {
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda28(this, p0, p1, p2, p3);
        GboardPatchesSettingsActivity.runSafely("handle choice dialog selection", new GboardPatchesSettingsActivity$$ExternalSyntheticLambda28(..));
        return;
    }

    private void lambda$showChoiceDialog$2(String p0, Runnable p1, String p2, GboardPatchesSettingsContract$StringValueConsumer p3) {
        if (if-eqz(p0)) goto L_e;
        if (if-eqz(p1)) goto L_e;
        p0.equals(p2);
        if (if-eqz(String.equals(..))) goto L_e;
        p1.run();
      L_e:
        p3.accept(p2);
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
      L_14:
        return;
    }

    private void lambda$showChoiceDialog$3(Runnable[] p0, DialogInterface p1) {
        GboardPatchesSettingsActivity.onManagedDialogDismissed();
        if (if-nez(v0)) goto L_c;
        return;
      L_c:
        GboardPatchesSettingsActivity.postToDecorView(v0);
        return;
    }

    private void lambda$showConfirmDialog$0(Runnable p0, DialogInterface p1, int p2) {
        GboardPatchesSettingsActivity.runSafely("confirm settings action", p0);
        return;
    }

    private void lambda$showConfirmDialog$1(DialogInterface p0) {
        GboardPatchesSettingsActivity.onManagedDialogDismissed();
        return;
    }

    static void lambda$showLanguageDialog$0() {
        return;
    }

    static void lambda$showLanguageDialog$1(Context p0, GboardPatchesSettingsContract$FeatureHost p1, String p2) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        GboardSettingsLocaleManager.writeLanguagePreference(p0, p2);
        if (if-eqz(p2)) goto L_10;
        p0.recreate();
      L_10:
        GboardPatchesSettingsContract.refresh(p1);
      L_13:
        return;
    }

    private void lambda$showManagedDialog$0(GboardPatchesSettingsContract$ManagedDialogAction p0) {
        GboardPatchesSettingsActivity.showManagedDialog(p0);
        return;
    }

    private void lambda$showMessage$0(String p0) {
        GboardPatchesSettingsActivity.showMessage(p0);
        return;
    }

    static void lambda$showMultiChoiceDialog$0(boolean[] p0, DialogInterface p1, int p2, boolean p3) {
        if (if-ltz(p2)) goto L_7;
        if (if-ge(p2, p1)) goto L_7;
      L_7:
        return;
    }

    private void lambda$showMultiChoiceDialog$1(AlertDialog p0, String[] p1, boolean[] p2, Runnable[] p3, GboardPatchesSettingsContract$StringListConsumer p4, DialogInterface p5) {
        GboardPatchesSettingsActivity.tintDialogButtons(p0);
        p0.getButton(-1);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda54(this, p1, p2, p3, p4, p0);
        AlertDialog.getButton(..).setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda54(..));
        return;
    }

    private void lambda$showMultiChoiceDialog$2(String[] p0, boolean[] p1, Runnable[] p2, GboardPatchesSettingsContract$StringListConsumer p3, AlertDialog p4, View p5) {
        new ArrayList();
      L_7:
        if (if-ge(0, v2)) goto L_16;
        if (if-eqz(v2)) goto L_13;
        new ArrayList(..).add(v2);
      L_13:
      L_16:
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_1d;
        return;
      L_1d:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda34(this, p3, new ArrayList(..));
        p4.dismiss();
        return;
    }

    private void lambda$showMultiChoiceDialog$3(GboardPatchesSettingsContract$StringListConsumer p0, List p1) {
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda66(p0, p1);
        GboardPatchesSettingsActivity.runSafely("handle multi-choice dialog selection", new GboardPatchesSettingsActivity$$ExternalSyntheticLambda66(..));
        return;
    }

    static void lambda$showMultiChoiceDialog$4(GboardPatchesSettingsContract$StringListConsumer p0, List p1) {
        p0.accept(p1);
        return;
    }

    private void lambda$showMultiChoiceDialog$5(Runnable[] p0, DialogInterface p1) {
        GboardPatchesSettingsActivity.onManagedDialogDismissed();
        if (if-eqz(v0)) goto L_e;
        GboardPatchesSettingsActivity.postToDecorView(v0);
      L_e:
        return;
    }

    private void lambda$showPositiveIntegerDialog$0(AlertDialog p0, EditText p1, GboardPatchesSettingsContract$PositiveIntegerConsumer p2, DialogInterface p3) {
        GboardPatchesSettingsActivity.tintDialogButtons(p0);
        p0.getButton(-1);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda12(this, p1, p2, p0);
        AlertDialog.getButton(..).setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda12(..));
        return;
    }

    private void lambda$showPositiveIntegerDialog$1(EditText p0, GboardPatchesSettingsContract$PositiveIntegerConsumer p1, AlertDialog p2, View p3) {
        p0.getText();
        EditText.getText(..).toString();
        GboardPatchesSettingsActivity.parsePositiveInteger(Object.toString(..));
        if (if-gtz(GboardPatchesSettingsActivity.parsePositiveInteger(..))) goto L_18;
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_error_positive);
        p0.setError(GboardPatchesSettingsActivity.text(..));
        return;
      L_18:
        GboardPatchesSettingsContract$PositiveIntegerConsumer.accept(GboardPatchesSettingsActivity.parsePositiveInteger(..));
        p2.dismiss();
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
        Log.w("GboardPatches", "Failed to persist positive integer setting", GboardPatchesSettingsActivity.text(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_error_save_failed);
        p0.setError(GboardPatchesSettingsActivity.text(..));
        IllegalArgumentException.getMessage();
        p0.setError(IllegalArgumentException.getMessage(..));
      L_3c:
      L_3d:
        return;
    }

    private void lambda$showPositiveIntegerDialog$2(DialogInterface p0) {
        GboardPatchesSettingsActivity.onManagedDialogDismissed();
        return;
    }

    private void lambda$showPreviewDialog$0(List p0, DialogInterface p1) {
        p0.iterator();
      L_4:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1d;
        List.iterator(..).next();
        Iterator.next(..).stopPlayback();
        Log.w("GboardPatches", "Failed to stop preview video playback", Iterator.next(..));
      L_1c:
      L_1d:
        GboardPatchesSettingsActivity.onManagedDialogDismissed();
        return;
    }

    private void lambda$showTextInputDialog$0(AlertDialog p0, GboardPatchesSettingsContract$TextValueConsumer p1, EditText p2, DialogInterface p3) {
        GboardPatchesSettingsActivity.tintDialogButtons(p0);
        p0.getButton(-1);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda62(this, p1, p2, p0);
        AlertDialog.getButton(..).setOnClickListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda62(..));
        return;
    }

    private void lambda$showTextInputDialog$1(GboardPatchesSettingsContract$TextValueConsumer p0, EditText p1, AlertDialog p2, View p3) {
        p1.getText();
        if (if-nez(EditText.getText(..))) goto L_9;
      L_9:
        p1.getText();
        EditText.getText(..).toString();
      L_11:
        p0.accept(Object.toString(..));
        p2.dismiss();
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
        Log.w("GboardPatches", "Failed to persist text setting", p0);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_error_save_failed);
        p1.setError(GboardPatchesSettingsActivity.text(..));
        IllegalArgumentException.getMessage();
        p1.setError(IllegalArgumentException.getMessage(..));
      L_35:
      L_36:
        return;
    }

    private void lambda$showTextInputDialog$2(DialogInterface p0) {
        GboardPatchesSettingsActivity.onManagedDialogDismissed();
        return;
    }

    private void lambda$showUnsupportedDeveloperOptionsPackageDialog$0(String p0, int p1, DialogInterface p2, int p3) {
        GboardPatchesSettingsActivity.tryLaunchUnverifiedDeveloperOptions(p0, p1);
        return;
    }

    private void lambda$showUnsupportedDeveloperOptionsPackageDialog$1(DialogInterface p0) {
        GboardPatchesSettingsActivity.onManagedDialogDismissed();
        return;
    }

    static void lambda$updatePreviewVideoContainerHeight$0(FrameLayout p0, int p1, int p2, int p3, int p4) {
        p0.getWidth();
        if (if-gtz(FrameLayout.getWidth(..))) goto L_7;
        return;
      L_7:
        Math.round(FrameLayout.getWidth(..));
        Math.min(p4, Math.round(..));
        Math.max(p3, Math.min(..));
        p0.getLayoutParams();
        if (if-eqz(FrameLayout.getLayoutParams(..))) goto L_29;
        if (if-ne(height, Math.max(..))) goto L_23;
      L_23:
        height = Math.max(..);
        p0.setLayoutParams(FrameLayout.getLayoutParams(..));
        return;
      L_29:
        return;
    }

    private File materializePreviewVideoAsset(String p0) {
        GboardPatchesSettingsActivity.getAssets();
        AssetManager.open(p0);
        GboardPatchesSettingsActivity.getCacheDir();
        new File(GboardPatchesSettingsActivity.getCacheDir(..), "preview-videos");
        new File(..).exists();
        if (if-nez(File.exists(..))) goto L_44;
        new File(..).mkdirs();
        if (if-nez(File.mkdirs(..))) goto L_44;
        new File(..).getAbsolutePath();
        new StringBuilder();
        new StringBuilder(..).append("Failed to create preview video cache directory: ");
        StringBuilder.append(..).append(File.getAbsolutePath(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..));
        if (if-eqz(AssetManager.open(..))) goto L_43;
        AssetManager.open(..).close();
      L_43:
        return 0;
      L_44:
        GboardPatchesSettingsActivity.sanitizePreviewAssetFileName(p0);
        new File(StringBuilder.toString(..), GboardPatchesSettingsActivity.sanitizePreviewAssetFileName(..));
        new FileOutputStream(new File(..), 0);
      L_57:
        AssetManager.open(..).read(8192);
        if (if-gez(InputStream.read(..))) goto L_6b;
        new FileOutputStream(..).flush();
        new FileOutputStream(..).close();
        if (if-eqz(AssetManager.open(..))) goto L_6a;
        AssetManager.open(..).close();
      L_6a:
        return new File(..);
      L_6b:
        new FileOutputStream(..).write(8192, 0, InputStream.read(..));
        new FileOutputStream(..).close();
        new File(..).addSuppressed(new FileOutputStream(..));
      L_78:
        throw new File(..);
        if (if-eqz(AssetManager.open(..))) goto L_84;
        AssetManager.open(..).close();
        new FileOutputStream(..).addSuppressed(AssetManager.open(..));
      L_84:
        throw new FileOutputStream(..);
        new StringBuilder();
        new StringBuilder(..).append("Failed to materialize preview video asset: ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), AssetManager.open(..));
        return 0;
    }

    private boolean navigateBack() {
        if (if-eqz(standaloneFeatureMode)) goto L_6;
        return 1;
      L_6:
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        if (if-eqz(GboardPatchesSettingsOrchestrator$State.getCurrent(..))) goto L_23;
        GboardPatchesSettingsOrchestrator$State.getBackStack();
        List.isEmpty();
        scrollState.leaveFeature(List.isEmpty(..));
        GboardPatchesSettingsActivity.requestScrollPositionOnNextScreenApply(GboardPatchesSettingsScrollState.leaveFeature(..));
      L_23:
        GboardPatchesSettingsOrchestrator$Event.back();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.back(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return GboardPatchesSettingsActivity.applyOrchestration(..);
    }

    private boolean navigateToRootIfNeeded() {
        GboardPatchesSettingsActivity.navigateBack();
        return GboardPatchesSettingsActivity.navigateBack(..);
    }

    private static String normalizeMimeType(String p0) {
        if (if-eqz(p0)) goto L_11;
        p0.trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_11;
        p0.trim();
      L_11:
      L_13:
        return "text/plain";
    }

    private static String[] normalizeMimeTypes(String[] p0) {
        if (if-eqz(p0)) goto L_3c;
        if (if-nez(v1)) goto L_8;
      L_8:
        new ArrayList();
      L_10:
        if (if-ge(0, v2)) goto L_2a;
        if (if-eqz(v5)) goto L_27;
        String.trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_27;
        String.trim();
        new ArrayList(..).add(String.trim(..));
      L_27:
      L_2a:
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_33;
        new ArrayList(..).add("text/plain");
      L_33:
        new ArrayList(..).toArray(List.isEmpty(..));
        return List.toArray(..);
      L_3c:
        return v7;
    }

    private void openBatteryOptimizationSettingsFallback(String p0) {
        new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS");
        GboardPatchesSettingsActivity.startActivity(new Intent(..));
        Log.w("GboardPatches", "Failed to launch battery optimization settings", new Intent(..));
        if (if-nez(p0)) goto L_17;
      L_17:
        Toast.makeText(this, "", 1);
        Toast.makeText(..).show();
      L_1f:
        return;
    }

    private void openFeaturePath(GboardPatchesSettingsContract$Feature[] p0) {
        if (if-eqz(p0)) goto L_3d;
        if (if-nez(v0)) goto L_6;
      L_6:
        new ArrayList();
      L_e:
        if (if-ge(0, v1)) goto L_1a;
        if (if-eqz(v4)) goto L_17;
        new ArrayList(..).add(v4);
      L_17:
      L_1a:
        new ArrayList(..).isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_21;
        return;
      L_21:
        new ArrayList(..).size();
        scrollState.resetForDirectPath(List.size(..));
        GboardPatchesSettingsActivity.requestScrollPositionOnNextScreenApply(0);
        GboardPatchesSettingsOrchestrator$Event.replacePath(new ArrayList(..));
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.replacePath(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
      L_3d:
        return;
    }

    private boolean openGooglePlayListing(String p0, String p1) {
        new StringBuilder();
        new StringBuilder(..).append("market://details?id=");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Uri.parse(StringBuilder.toString(..));
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        new Intent(..).setPackage("com.android.vending");
        GboardPatchesSettingsActivity.tryStartActivity(new Intent(..));
        if (if-eqz(GboardPatchesSettingsActivity.tryStartActivity(..))) goto L_2b;
        return 1;
      L_2b:
        Uri.parse(p1);
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        GboardPatchesSettingsActivity.tryStartActivity(new Intent(..));
        return GboardPatchesSettingsActivity.tryStartActivity(..);
    }

    private boolean openInitialFeatureFromIntentIfNeeded() {
        if (if-eqz(initialFeatureFromIntentHandled)) goto L_6;
        return 0;
      L_6:
        initialFeatureFromIntentHandled = 1;
        GboardPatchesSettingsActivity.getIntent();
        if (if-nez(GboardPatchesSettingsActivity.getIntent(..))) goto L_10;
        return 0;
      L_10:
        Intent.getAction();
        String.equals(Intent.getAction(..));
        if (if-eqz(String.equals(..))) goto L_44;
        standaloneFeatureMode = 1;
        features.iterator();
      L_24:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_43;
        List.iterator(..).next();
        if (if-eqz(v5)) goto L_42;
        Collections.singletonList(Iterator.next(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda59(this, Collections.singletonList(..));
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda59(..));
        return 1;
      L_42:
      L_43:
      L_44:
        standaloneFeatureMode = Collections.singletonList(..);
      L_46:
        GboardPatchesSettingsActivity.restoreNavigationPathFromIntent(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda59(..));
        if (if-eqz(GboardPatchesSettingsActivity.restoreNavigationPathFromIntent(..))) goto L_4d;
        return 1;
      L_4d:
        return Collections.singletonList(..);
    }

    private int parsePositiveInteger(String p0) {
        if (if-nez(p0)) goto L_4;
        return -1;
      L_4:
        p0.trim();
        Integer.parseInt(String.trim(..));
        if (if-lez(Integer.parseInt(..))) goto L_f;
      L_f:
        return Integer.parseInt(..);
        return Integer.parseInt(..);
    }

    private void postToDecorView(Runnable p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        if (if-eqz(panelContainer)) goto L_a;
      L_a:
        GboardPatchesSettingsActivity.getWindow();
        Window.getDecorView();
      L_12:
        if (if-nez(Window.getDecorView(..))) goto L_18;
        p0.run();
        return;
      L_18:
        Window.getDecorView(..).post(p0);
        return;
    }

    private void preparePreviewVideo(MediaPlayer p0, VideoView p1, FrameLayout p2, boolean p3) {
        p0.setVolume(0, 0);
        p0.setLooping(1);
        p0.getVideoWidth();
        p0.getVideoHeight();
        GboardPatchesSettingsActivity.updatePreviewVideoContainerHeight(p2, MediaPlayer.getVideoWidth(..), MediaPlayer.getVideoHeight(..), p3);
        Log.w("GboardPatches", "Failed to configure preview video playback", MediaPlayer.getVideoHeight(..));
      L_1d:
        p1.start();
        Log.w("GboardPatches", "Failed to start preview video playback", MediaPlayer.getVideoHeight(..));
      L_27:
        return;
    }

    private String queryDisplayName(Uri p0) {
        GboardPatchesSettingsActivity.getContentResolver();
        ContentResolver.query(p0, v3, 0, 0, 0);
        if (if-eqz(ContentResolver.query(..))) goto L_38;
        ContentResolver.query(..).moveToFirst();
        if (if-eqz(Cursor.moveToFirst(..))) goto L_38;
        ContentResolver.query(..).getColumnIndex("_display_name");
        if (if-ltz(Cursor.getColumnIndex(..))) goto L_38;
        ContentResolver.query(..).getString(Cursor.getColumnIndex(..));
        if (if-eqz(ContentResolver.query(..))) goto L_29;
        ContentResolver.query(..).close();
      L_29:
        return Cursor.getString(..);
        if (if-eqz(ContentResolver.query(..))) goto L_37;
        ContentResolver.query(..).close();
        Cursor.getString(..).addSuppressed(Cursor.getString(..));
      L_37:
        throw Cursor.getString(..);
      L_38:
        if (if-eqz(Cursor.getString(..))) goto L_3d;
        Cursor.getString(..).close();
      L_3d:
      L_42:
        Cursor.getString(..).getLastPathSegment();
        return Uri.getLastPathSegment(..);
    }

    private void queryOfflineSpeechLanguages() {
        offlineSpeechLanguageQueryGeneration = offlineSpeechLanguageQueryGeneration;
        GboardPatchesSettingsActivity.cancelOfflineSpeechLanguageQueryTimeout();
        GboardPatchesSettingsActivity.destroyOfflineSpeechRecognizer();
        GboardPatchesSettingsContract$OfflineSpeechLanguages.loading();
        offlineSpeechLanguages = GboardPatchesSettingsContract$OfflineSpeechLanguages.loading(..);
        if (if-ge(Build$VERSION.SDK_INT, 33)) goto L_23;
        GboardPatchesSettingsContract$OfflineSpeechLanguages.unsupported();
        offlineSpeechLanguages = GboardPatchesSettingsContract$OfflineSpeechLanguages.unsupported(..);
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
        return;
      L_23:
        new ComponentName("com.google.android.tts", "com.google.android.apps.speech.tts.googletts.service.GoogleTTSRecognitionService");
        GboardPatchesSettingsActivity.isRecognitionServiceAvailable(new ComponentName(..));
        if (if-nez(GboardPatchesSettingsActivity.isRecognitionServiceAvailable(..))) goto L_3d;
        GboardPatchesSettingsContract$OfflineSpeechLanguages.unavailable();
        offlineSpeechLanguages = GboardPatchesSettingsContract$OfflineSpeechLanguages.unavailable(..);
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
        return;
      L_3d:
        SpeechRecognizer.createSpeechRecognizer(this, GboardPatchesSettingsContract$OfflineSpeechLanguages.unavailable(..));
        offlineSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(..);
        new Intent("android.speech.action.RECOGNIZE_SPEECH");
        new Intent(..).putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
        new Intent(..).putExtra("android.speech.extra.PREFER_OFFLINE", 1);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda67(this, offlineSpeechLanguageQueryGeneration);
        offlineSpeechLanguageQueryTimeoutRunnable = new GboardPatchesSettingsActivity$$ExternalSyntheticLambda67(..);
        screenRefreshHandler.postDelayed(offlineSpeechLanguageQueryTimeoutRunnable, 10000L, v6);
        GboardPatchesSettingsActivity.getMainExecutor();
        new GboardPatchesSettingsActivity$4(this, offlineSpeechLanguageQueryGeneration, GboardPatchesSettingsContract$OfflineSpeechLanguages.unavailable(..));
        offlineSpeechRecognizer.checkRecognitionSupport(new Intent(..), GboardPatchesSettingsActivity.getMainExecutor(..), new GboardPatchesSettingsActivity$4(..));
        Log.w("GboardPatches", "Failed to query installed on-device speech languages", GboardPatchesSettingsContract$OfflineSpeechLanguages.unavailable(..));
        GboardPatchesSettingsContract$OfflineSpeechLanguages.error();
        GboardPatchesSettingsActivity.completeOfflineSpeechLanguageQuery(offlineSpeechLanguageQueryGeneration, GboardPatchesSettingsContract$OfflineSpeechLanguages.error(..));
      L_87:
        return;
    }

    private byte[] readBinaryDocument(Uri p0) {
        GboardPatchesSettingsActivity.getContentResolver();
        ContentResolver.openInputStream(p0);
        if (if-eqz(ContentResolver.openInputStream(..))) goto L_2b;
        new ByteArrayOutputStream();
      L_13:
        ContentResolver.openInputStream(..).read(8192);
        if (if-eq(InputStream.read(..), -1)) goto L_1f;
        new ByteArrayOutputStream(..).write(8192, 0, InputStream.read(..));
      L_1f:
        new ByteArrayOutputStream(..).toByteArray();
        if (if-eqz(ContentResolver.openInputStream(..))) goto L_28;
        ContentResolver.openInputStream(..).close();
      L_28:
        return ByteArrayOutputStream.toByteArray(..);
      L_2b:
        new IOException("Content resolver returned null input stream");
        throw new IOException(..);
      L_33:
        if (if-eqz(ContentResolver.openInputStream(..))) goto L_3d;
        ContentResolver.openInputStream(..).close();
        new IOException(..).addSuppressed(ContentResolver.openInputStream(..));
      L_3d:
        throw new IOException(..);
    }

    private String readTextDocument(Uri p0) {
        GboardPatchesSettingsActivity.getContentResolver();
        ContentResolver.openInputStream(p0);
        if (if-eqz(ContentResolver.openInputStream(..))) goto L_30;
        new ByteArrayOutputStream();
      L_13:
        ContentResolver.openInputStream(..).read(4096);
        if (if-ltz(InputStream.read(..))) goto L_1e;
        new ByteArrayOutputStream(..).write(4096, 0, InputStream.read(..));
      L_1e:
        StandardCharsets.UTF_8.name();
        new ByteArrayOutputStream(..).toString(Charset.name(..));
        if (if-eqz(ContentResolver.openInputStream(..))) goto L_2d;
        ContentResolver.openInputStream(..).close();
      L_2d:
        return ByteArrayOutputStream.toString(..);
      L_30:
        new IOException("Content resolver returned null input stream.");
        throw new IOException(..);
      L_38:
        if (if-eqz(ContentResolver.openInputStream(..))) goto L_42;
        ContentResolver.openInputStream(..).close();
        new IOException(..).addSuppressed(ContentResolver.openInputStream(..));
      L_42:
        throw new IOException(..);
    }

    private void refreshOfflineSpeechLanguagesForCurrentFeature() {
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        if (if-eqz(GboardPatchesSettingsOrchestrator$State.getCurrent(..))) goto L_18;
        GboardPatchesSettingsContract$Feature.requiresOfflineSpeechLanguages();
        if (if-eqz(GboardPatchesSettingsContract$Feature.requiresOfflineSpeechLanguages(..))) goto L_18;
        GboardPatchesSettingsActivity.queryOfflineSpeechLanguages();
        return;
      L_18:
        offlineSpeechLanguageQueryGeneration = offlineSpeechLanguageQueryGeneration;
        GboardPatchesSettingsActivity.cancelOfflineSpeechLanguageQueryTimeout();
        GboardPatchesSettingsActivity.destroyOfflineSpeechRecognizer();
        return;
    }

    private void registerBackCallback() {
        if (if-ge(Build$VERSION.SDK_INT, 33)) goto L_7;
        return;
      L_7:
        Class.forName("android.window.OnBackInvokedCallback");
        Class.forName("android.window.OnBackInvokedDispatcher");
        Class.forName(..).getClassLoader();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda1(this);
        Proxy.newProxyInstance(Class.getClassLoader(..), v5, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda1(..));
        Activity.class.getMethod("getOnBackInvokedDispatcher", v8);
        Class.getMethod(..).invoke(this, "getOnBackInvokedDispatcher");
        if (if-nez(Method.invoke(..))) goto L_3b;
        return;
      L_3b:
        Class.forName(..).getField("PRIORITY_DEFAULT");
        Class.getField(..).getInt(0);
        Class.forName(..).getMethod("registerOnBackInvokedCallback", 2);
        Integer.valueOf(Field.getInt(..));
        Class.getMethod(..).invoke(Method.invoke(..), v2);
        backInvokedCallback = Proxy.newProxyInstance(..);
        Log.w("GboardPatches", "Failed to register platform back callback", Class.getMethod(..));
        backInvokedCallback = 0;
      L_6c:
        return;
    }

    private void renderCurrentScreenSafely() {
        GboardPatchesSettingsActivity.initializeFeaturesAndRenderSafely();
        return;
    }

    private void requestGboardRestart() {
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getBackStack();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        GboardPatchesNavigationPath.capture(GboardPatchesSettingsOrchestrator$State.getBackStack(..), GboardPatchesSettingsOrchestrator$State.getCurrent(..));
        GboardPatchesSettingsActivity.getApplicationContext();
        if (if-eqz(GboardPatchesSettingsActivity.getApplicationContext(..))) goto L_1c;
      L_1c:
      L_1d:
        GboardRestartCrashRecoveryGuard.prepare(this);
        if (if-nez(GboardRestartCrashRecoveryGuard.prepare(..))) goto L_2a;
        GboardPatchesSettingsActivity.handleRestartFailure("Failed to prepare safe Gboard restart", 0);
        return;
      L_2a:
        GboardPatchesSettingsActivity.setRestartButtonPending(1);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda69(this, this, "Failed to prepare safe Gboard restart");
        screenRefreshHandler.postDelayed(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda69(..), 500L, this);
        if (if-nez(Handler.postDelayed(..))) goto L_42;
        GboardPatchesSettingsActivity.handleRestartFailure("Failed to schedule Gboard restart", 0);
      L_42:
        GboardPatchesSettingsActivity.handleRestartFailure("Failed to request Gboard restart", "Failed to schedule Gboard restart");
      L_49:
        return;
    }

    private void requestScrollPositionOnNextScreenApply(int p0) {
        Math.max(0, p0);
        requestedScrollYOnNextScreenApply = Math.max(..);
        return;
    }

    private int resolveActivityTheme() {
        GboardPatchesSettingsActivity.getResources();
        if (if-lt(Build$VERSION.SDK_INT, 36)) goto L_12;
      L_12:
      L_13:
        GboardPatchesSettingsActivity.getPackageName();
        Resources.getIdentifier("style_0x7f150336", "style", GboardPatchesSettingsActivity.getPackageName(..));
        if (if-nez(Resources.getIdentifier(..))) goto L_29;
        GboardPatchesSettingsActivity.getResources();
        GboardPatchesSettingsActivity.getPackageName();
        Resources.getIdentifier("style_0x7f150336", "style", GboardPatchesSettingsActivity.getPackageName(..));
      L_29:
        if (if-nez(Resources.getIdentifier(..))) goto L_37;
        GboardPatchesSettingsActivity.getResources();
        GboardPatchesSettingsActivity.getPackageName();
        Resources.getIdentifier("style_0x7f150337", "style", GboardPatchesSettingsActivity.getPackageName(..));
      L_37:
        if (if-eqz(Resources.getIdentifier(..))) goto L_3a;
        return Resources.getIdentifier(..);
      L_3a:
      L_3c:
        GboardPatchesSettingsActivity.getPackageManager();
        new ComponentName(this, "com.google.android.apps.inputmethod.latin.preference.SettingsActivity");
        PackageManager.getActivityInfo(new ComponentName(..), 0);
        if (if-eqz(theme)) goto L_53;
        return theme;
      L_53:
      L_55:
        GboardPatchesSettingsActivity.getPackageManager();
        GboardPatchesSettingsActivity.getComponentName();
        PackageManager.getActivityInfo(GboardPatchesSettingsActivity.getComponentName(..), theme);
        if (if-eqz(theme)) goto L_68;
        return theme;
      L_68:
      L_6a:
        if (if-lt(Build$VERSION.SDK_INT, 31)) goto L_74;
        return 16974563;
      L_74:
        GboardPatchesSettingsActivity.getResources();
        Resources.getConfiguration();
        if (if-ne(uiMode, 32)) goto L_85;
      L_85:
        if (if-eqz(1)) goto L_8b;
      L_8b:
      L_8e:
        return 16974124;
    }

    private int resolveBottomInset(WindowInsets p0) {
        if (if-lt(Build$VERSION.SDK_INT, 30)) goto L_11;
        WindowInsets$Type.systemBars();
        p0.getInsets(WindowInsets$Type.systemBars(..));
        return bottom;
      L_11:
        bottom.getSystemWindowInsetBottom();
        return WindowInsets.getSystemWindowInsetBottom(..);
    }

    private int resolveCheckedIndex(String[] p0, String p1) {
      L_1:
        if (if-ge(0, v1)) goto L_10;
        String.equals(p1);
        if (if-eqz(String.equals(..))) goto L_d;
        return 0;
      L_d:
      L_10:
        return -1;
    }

    private String resolvePatchVersion() {
        "1.3.6".trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_11;
        "1.3.6".trim();
        return String.trim(..);
      L_11:
      L_13:
        GboardPatchesSettingsActivity.getPackageManager();
        GboardPatchesSettingsActivity.getPackageName();
        PackageManager.getPackageInfo(GboardPatchesSettingsActivity.getPackageName(..), 0);
        if (if-eqz(PackageManager.getPackageInfo(..))) goto L_29;
        if (if-eqz(versionName)) goto L_29;
        return versionName;
      L_29:
      L_2b:
        return "1.3.4";
    }

    private Uri resolvePreviewVideoAssetUri(String p0) {
        if (if-eqz(p0)) goto L_16;
        p0.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_a;
      L_a:
        GboardPatchesSettingsActivity.materializePreviewVideoAsset(p0);
        if (if-nez(GboardPatchesSettingsActivity.materializePreviewVideoAsset(..))) goto L_11;
        return 0;
      L_11:
        Uri.fromFile(GboardPatchesSettingsActivity.materializePreviewVideoAsset(..));
        return Uri.fromFile(..);
      L_16:
        return 0;
    }

    private Uri resolvePreviewVideoUri(GboardPatchesSettingsContract$PreviewVideo p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.getAssetPath();
        GboardPatchesSettingsActivity.resolvePreviewVideoAssetUri(GboardPatchesSettingsContract$PreviewVideo.getAssetPath(..));
        return GboardPatchesSettingsActivity.resolvePreviewVideoAssetUri(..);
    }

    private int resolveRightInset(WindowInsets p0) {
        if (if-lt(Build$VERSION.SDK_INT, 30)) goto L_11;
        WindowInsets$Type.systemBars();
        p0.getInsets(WindowInsets$Type.systemBars(..));
        return right;
      L_11:
        right.getSystemWindowInsetRight();
        return WindowInsets.getSystemWindowInsetRight(..);
    }

    private int resolveTopInset(WindowInsets p0) {
        if (if-lt(Build$VERSION.SDK_INT, 30)) goto L_11;
        WindowInsets$Type.systemBars();
        p0.getInsets(WindowInsets$Type.systemBars(..));
        return top;
      L_11:
        top.getSystemWindowInsetTop();
        return WindowInsets.getSystemWindowInsetTop(..);
    }

    private void restoreAccessibilityFocus(int p0) {
        appliedScreenDepth = p0;
        if (if-le(p0, appliedScreenDepth)) goto L_9;
      L_9:
        Integer.valueOf(p0);
        accessibilityFocusKeyByDepth.get(Integer.valueOf(..));
      L_15:
        accessibilityFocusKeyByDepth.keySet();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda32(p0);
        Map.keySet(..).removeIf(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda32(..));
        accessibilityFocusedRowKey = Map.get(..);
        if (if-ltz(appliedScreenDepth)) goto L_4c;
        GboardPatchesSettingsActivity.isScreenReaderActive();
        if (if-nez(GboardPatchesSettingsActivity.isScreenReaderActive(..))) goto L_2e;
      L_2e:
        if (if-nez(Map.get(..))) goto L_31;
      L_31:
        rowViewsByAccessibilityKey.get(Map.get(..));
      L_39:
        if (if-nez(Map.get(..))) goto L_3f;
        if (if-eq(p0, appliedScreenDepth)) goto L_3f;
      L_3f:
        if (if-nez(toolbarTitleView)) goto L_42;
        return;
      L_42:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda33(toolbarTitleView);
        GboardPatchesSettingsActivity.postToDecorView(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda33(..));
        return;
      L_4c:
        return;
    }

    private boolean restoreNavigationPathFromIntent(Intent p0) {
        p0.hasExtra("com.akshaykadam.pixelboard.extension.extra.PATCHES_NAVIGATION_PATH");
        if (if-nez(Intent.hasExtra(..))) goto L_a;
        return 0;
      L_a:
        p0.getStringArrayListExtra("com.akshaykadam.pixelboard.extension.extra.PATCHES_NAVIGATION_PATH");
        p0.removeExtra("com.akshaykadam.pixelboard.extension.extra.PATCHES_NAVIGATION_PATH");
        GboardPatchesNavigationPath.resolve(this, features, Intent.getStringArrayListExtra(..));
        if (if-eqz(Intent.getStringArrayListExtra(..))) goto L_34;
        Intent.getStringArrayListExtra(..).isEmpty();
        if (if-nez(ArrayList.isEmpty(..))) goto L_34;
        List.size();
        Intent.getStringArrayListExtra(..).size();
        if (if-eq(List.size(..), ArrayList.size(..))) goto L_2a;
      L_2a:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda39(this, GboardPatchesNavigationPath.resolve(..));
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda39(..));
        return 1;
      L_34:
        return 0;
    }

    private void restoreRestartCrashRecoveryGuard(Context p0) {
        GboardRestartCrashRecoveryGuard.restoreIfPending(p0);
        if (if-nez(GboardRestartCrashRecoveryGuard.restoreIfPending(..))) goto L_d;
        Log.w("GboardPatches", "Failed to restore Gboard crash recovery cleanup setting");
      L_d:
        Log.w("GboardPatches", "Failed to run Gboard crash recovery cleanup restoration", "Failed to restore Gboard crash recovery cleanup setting");
      L_16:
        return;
    }

    private void runSafely(String p0, Runnable p1) {
        p1.run();
        new StringBuilder();
        new StringBuilder(..).append("Failed to ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), p1);
        GboardPatchesSettingsActivity.renderCurrentScreenSafely();
      L_20:
        return;
    }

    private static String sanitizePreviewAssetFileName(String p0) {
        p0.replace(92, 47);
        String.replace(..).lastIndexOf(47);
        if (if-ltz(String.lastIndexOf(..))) goto L_14;
        String.replace(..).substring(String.lastIndexOf(..));
      L_14:
        String.substring(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_1d;
        return "preview-video.mp4";
      L_1d:
        return "preview-video.mp4";
    }

    private void scheduleDeferredRender() {
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.isFatal();
        if (if-eqz(GboardPatchesSettingsOrchestrator$State.isFatal(..))) goto L_d;
        return;
      L_d:
        if (if-eqz(panelContainer)) goto L_14;
      L_14:
        GboardPatchesSettingsActivity.getWindow();
        Window.getDecorView();
      L_1c:
        if (if-nez(Window.getDecorView(..))) goto L_22;
        GboardPatchesSettingsActivity.initializeFeaturesAndRenderSafely();
        return;
      L_22:
        Window.getDecorView(..).removeCallbacks(deferredRenderRunnable);
        Window.getDecorView(..).post(deferredRenderRunnable);
        return;
    }

    private void scheduleRestartCrashRecoveryGuardRestore() {
        GboardPatchesSettingsActivity.getApplicationContext();
        if (if-eqz(GboardPatchesSettingsActivity.getApplicationContext(..))) goto L_9;
      L_9:
      L_a:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda65(this, this);
        screenRefreshHandler.postDelayed(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda65(..), 2000L, v5);
        if (if-nez(Handler.postDelayed(..))) goto L_1e;
        Log.w("GboardPatches", "Failed to schedule Gboard crash recovery cleanup restoration");
      L_1e:
        Log.w("GboardPatches", "Failed to defer Gboard crash recovery cleanup restoration", "Failed to schedule Gboard crash recovery cleanup restoration");
      L_27:
        return;
    }

    private void scheduleScreenRefresh(long p0) {
        GboardPatchesSettingsActivity.cancelScheduledScreenRefresh();
        if (if-gtz(0L)) goto L_a;
        return;
      L_a:
        screenRefreshHandler.postDelayed(screenRefreshRunnable, p0, v4);
        return;
    }

    private void scrollContentToPositionAfterLayout(int p0) {
        if (if-nez(contentScrollView)) goto L_5;
        return;
      L_5:
        Math.max(0, p0);
        contentScrollView.scrollTo(0, Math.max(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda52(this, Math.max(..));
        contentScrollView.post(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda52(..));
        return;
    }

    private static Uri selectedDocumentUri(Intent p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getData();
        if (if-eqz(Intent.getData(..))) goto L_b;
        return Intent.getData(..);
      L_b:
        p0.getClipData();
        if (if-eqz(Intent.getClipData(..))) goto L_25;
        Intent.getClipData(..).getItemCount();
        if (if-nez(ClipData.getItemCount(..))) goto L_18;
      L_18:
        Intent.getClipData(..).getItemAt(0);
        if (if-nez(ClipData.getItemAt(..))) goto L_20;
      L_20:
        ClipData.getItemAt(..).getUri();
      L_24:
        return ClipData$Item.getUri(..);
      L_25:
        return ClipData$Item.getUri(..);
    }

    private void setRestartButtonPending(boolean p0) {
        if (if-nez(p0)) goto L_5;
        GboardPatchesSettingsActivity.stopRestartButtonAnimation();
      L_5:
        if (if-nez(restartButton)) goto L_a;
        return;
      L_a:
        if (if-nez(p0)) goto L_10;
      L_10:
      L_11:
        restartButton.setEnabled(0);
        restartButton.setAlpha(1.0f);
        if (if-eqz(p0)) goto L_24;
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_restarting);
      L_24:
      L_25:
        if (if-lt(Build$VERSION.SDK_INT, 30)) goto L_31;
        restartButton.setStateDescription(0);
      L_31:
        if (if-eqz(p0)) goto L_38;
        restartButton.announceForAccessibility(0);
      L_38:
        if (if-eqz(p0)) goto L_3d;
        GboardPatchesSettingsActivity.startRestartButtonAnimation();
      L_3d:
        Log.w("GboardPatches", "Failed to update Gboard restart action", p0);
      L_48:
        return;
    }

    private void showConfirmDialog(String p0, String p1, Runnable p2) {
        new AlertDialog$Builder(this);
        new AlertDialog$Builder(..).setTitle(p0);
        AlertDialog$Builder.setTitle(..).setMessage(p1);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_confirm_action);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda20(this, p2);
        AlertDialog$Builder.setMessage(..).setPositiveButton(GboardPatchesSettingsActivity.text(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda20(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_cancel);
        AlertDialog$Builder.setNegativeButton(GboardPatchesSettingsActivity.text(..), 0);
        AlertDialog$Builder.create();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda21(this);
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda21(..));
        AlertDialog$Builder.create(..).show();
        GboardPatchesSettingsActivity.onManagedDialogShown();
        GboardPatchesSettingsActivity.tintDialogButtons(AlertDialog$Builder.create(..));
        Log.w("GboardPatches", "Failed to show confirmation dialog", AlertDialog$Builder.create(..));
      L_45:
        return;
    }

    private void showDeveloperOptionsLaunchFailure(String p0) {
        GboardSettingsText.format(this, R$string.gboard_patches_developer_options_launch_failed, v2);
        Toast.makeText(this, GboardSettingsText.format(..), 1);
        Toast.makeText(..).show();
        return;
    }

    private void showFatalFallbackScreen(String p0, Throwable p1) {
        GboardPatchesSettingsOrchestrator$Event.fatal();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.fatal(..));
        GboardPatchesSettingsActivity.cancelScheduledScreenRefresh();
        GboardPatchesSettingsActivity.setRestartButtonPending(0);
        GboardPatchesSettingsActivity.stopRowIconAnimations();
        Log.e("GboardPatches", p0, p1);
        GboardPatchesSettingsActivity.detachKeyboardPreviewSafely();
        if (if-nez(palette)) goto L_2d;
        GboardPatchesSettingsActivity.getResources();
        Resources.getConfiguration();
        GboardPatchesSettingsActivity$Palette.forConfiguration(Resources.getConfiguration(..));
        palette = GboardPatchesSettingsActivity$Palette.forConfiguration(..);
      L_2d:
        toolbarView = 0;
        toolbarTitleView = 0;
        restartButton = 0;
        headerBadgeView = 0;
        headerTitleView = 0;
        headerSummaryView = 0;
        panelContainer = 0;
        contentScrollView = 0;
        contentColumn = 0;
        screenActionContainer = 0;
        GboardPatchesSettingsActivity.buildFatalFallbackView();
        GboardPatchesSettingsActivity.setContentView(GboardPatchesSettingsActivity.buildFatalFallbackView(..));
        return;
    }

    private static void showLanguageDialog(GboardPatchesSettingsContract$FeatureHost p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.getContext();
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_language_title);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_language_system_label);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_language_english_label);
        if (if-nez(GboardPatchesSettingsContract$FeatureHost.getContext(..))) goto L_29;
      L_29:
        GboardPatchesSettings.preferences(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        GboardSettingsLocaleManager.readLanguagePreference(GboardPatchesSettings.preferences(..));
      L_33:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda23();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda24(GboardPatchesSettingsContract$FeatureHost.getContext(..), p0);
        GboardPatchesSettingsContract.showChoiceDialog(p0, GboardSettingsText.get(..), v4, v5, GboardSettingsLocaleManager.readLanguagePreference(..), "", new GboardPatchesSettingsActivity$$ExternalSyntheticLambda23(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda24(..));
        return;
    }

    private void showPreviewVideoLoadError(FrameLayout p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.removeAllViews();
        new TextView(this);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_preview_load_failed);
        new TextView(..).setText(GboardPatchesSettingsActivity.text(..));
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 13.0f);
        new TextView(..).setGravity(17);
        new FrameLayout$LayoutParams(-1, -2, 17);
        p0.addView(new TextView(..), new FrameLayout$LayoutParams(..));
        return;
    }

    private void showRestartFailure() {
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_restart_failed);
        Toast.makeText(this, GboardPatchesSettingsActivity.text(..), 1);
        Toast.makeText(..).show();
        return;
    }

    private void showSafeToast(int p0) {
        GboardSettingsText.get(this, p0);
        Toast.makeText(this, GboardSettingsText.get(..), 0);
        Toast.makeText(..).show();
        Log.w("GboardPatches", "Failed to show navigation error message", Toast.makeText(..));
      L_17:
        return;
    }

    private void showUnsupportedDeveloperOptionsPackageDialog(String p0, int p1) {
        if (if-nez(p0)) goto L_4;
      L_4:
        new AlertDialog$Builder(this);
        new AlertDialog$Builder(..).setTitle(R$string.gboard_patches_developer_options_package_warning_title);
        GboardSettingsText.format(this, R$string.gboard_patches_developer_options_package_warning_message, v2);
        AlertDialog$Builder.setTitle(..).setMessage(GboardSettingsText.format(..));
        AlertDialog$Builder.setMessage(..).setNegativeButton(R$string.gboard_patches_dialog_close, 0);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda63(this, "", p1);
        AlertDialog$Builder.setPositiveButton(R$string.gboard_patches_developer_options_try_anyway, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda63(..));
        AlertDialog$Builder.create();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda64(this);
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda64(..));
        AlertDialog$Builder.create(..).show();
        GboardPatchesSettingsActivity.onManagedDialogShown();
        GboardPatchesSettingsActivity.tintDialogButtons(AlertDialog$Builder.create(..));
        Log.w("GboardPatches", "Unable to show unsupported Gboard package warning", AlertDialog$Builder.create(..));
        GboardPatchesSettingsActivity.showDeveloperOptionsLaunchFailure("");
      L_50:
        return;
    }

    private void startRestartButtonAnimation() {
        GboardPatchesSettingsActivity.stopRestartButtonAnimation();
        if (if-nez(restartButton)) goto L_8;
        return;
      L_8:
        ObjectAnimator.ofFloat(restartButton, View.ROTATION, 2);
        restartButtonAnimator = ObjectAnimator.ofFloat(..);
        restartButtonAnimator.setDuration(700L, 2);
        new LinearInterpolator();
        restartButtonAnimator.setInterpolator(new LinearInterpolator(..));
        restartButtonAnimator.setRepeatCount(-1);
        restartButtonAnimator.start();
        return;
    }

    private void startRowIconAnimation(View p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        rowIconAnimators.get(p0);
        if (if-eqz(Map.get(..))) goto L_14;
        Map.get(..).isRunning();
        if (if-eqz(ObjectAnimator.isRunning(..))) goto L_14;
        return;
      L_14:
        if (if-eqz(Map.get(..))) goto L_19;
        Map.get(..).cancel();
      L_19:
        ObjectAnimator.ofFloat(p0, View.ROTATION, 2);
        ObjectAnimator.ofFloat(..).setDuration(1000L, v2);
        new LinearInterpolator();
        ObjectAnimator.ofFloat(..).setInterpolator(new LinearInterpolator(..));
        ObjectAnimator.ofFloat(..).setRepeatCount(-1);
        ObjectAnimator.ofFloat(..).start();
        rowIconAnimators.put(p0, ObjectAnimator.ofFloat(..));
        return;
    }

    private void stopRestartButtonAnimation() {
        if (if-eqz(restartButtonAnimator)) goto L_c;
        restartButtonAnimator.cancel();
        restartButtonAnimator = 0;
      L_c:
        if (if-eqz(restartButton)) goto L_16;
        restartButton.setRotation(0);
      L_16:
        return;
    }

    private void stopRowIconAnimations() {
        rowIconAnimators.entrySet();
        Map.entrySet(..).iterator();
      L_a:
        Set.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2e;
        Set.iterator(..).next();
        Iterator.next(..).getValue();
        if (if-eqz(Map$Entry.getValue(..))) goto L_21;
        Map$Entry.getValue(..).cancel();
      L_21:
        Iterator.next(..).getKey();
        if (if-eqz(Map$Entry.getKey(..))) goto L_2d;
        Map$Entry.getKey(..).setRotation(0);
      L_2d:
      L_2e:
        rowIconAnimators.clear();
        return;
    }

    private LinearLayout$LayoutParams supportChipLayoutParams(int p0) {
        new LinearLayout$LayoutParams(-2, -2);
        leftMargin = p0;
        new LinearLayout$LayoutParams(..).setMarginStart(p0);
        return new LinearLayout$LayoutParams(..);
    }

    private void syncVisibleFeatureLifecycle() {
        if (if-eqz(featureLifecycleEnabled)) goto L_11;
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
      L_11:
      L_12:
        if (if-ne(0, lifecycleVisibleFeature)) goto L_17;
        return;
      L_17:
        lifecycleVisibleFeature = 0;
        if (if-eqz(lifecycleVisibleFeature)) goto L_29;
        lifecycleVisibleFeature.onHidden(this);
        Log.w("GboardPatches", "Failed to hide settings feature", lifecycleVisibleFeature);
      L_29:
        if (if-eqz(0)) goto L_35;
        0.onVisible(this);
        Log.w("GboardPatches", "Failed to show settings feature", 0);
      L_35:
        return;
    }

    private String targetPackageVersionName(String p0) {
        GboardPatchesSettingsActivity.getPackageManager();
        PackageManager.getPackageInfo(p0, 0);
        return versionName;
      L_f:
        return 0;
    }

    private List targetSettingsPackages() {
        new LinkedHashSet();
        GboardPatchesSettingsActivity.getPackageName();
        if (if-eqz(GboardPatchesSettingsActivity.getPackageName(..))) goto L_14;
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_14;
        new LinkedHashSet(..).add(GboardPatchesSettingsActivity.getPackageName(..));
      L_14:
        new LinkedHashSet(..).add("com.google.android.inputmethod.latin");
        new LinkedHashSet(..).add("com.akshaykadam.pixelboard");
        new ArrayList(new LinkedHashSet(..));
        return new ArrayList(..);
    }

    private String text(int p0) {
        GboardSettingsText.get(this, p0);
        return GboardSettingsText.get(..);
    }

    private void tintDialogButtons(AlertDialog p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.getWindow();
        if (if-eqz(AlertDialog.getWindow(..))) goto L_22;
        p0.getWindow();
        GboardPatchesSettingsActivity.dp(28);
        GboardPatchesSettingsActivity.buildCardDrawable(surfaceAlt, surfaceStroke, GboardPatchesSettingsActivity.dp(..));
        AlertDialog.getWindow(..).setBackgroundDrawable(GboardPatchesSettingsActivity.buildCardDrawable(..));
      L_22:
        p0.getListView();
        if (if-eqz(AlertDialog.getListView(..))) goto L_91;
        p0.getListView();
        AlertDialog.getListView(..).setDivider(0);
        GboardPatchesSettingsActivity.dp(16);
        GboardPatchesSettingsActivity.buildRippleDrawable(GboardPatchesSettingsActivity.dp(..));
        AlertDialog.getListView(..).setSelector(GboardPatchesSettingsActivity.buildRippleDrawable(..));
        AlertDialog.getListView(..).setOverScrollMode(2);
        GboardPatchesSettingsActivity.blendAlpha(textSecondary, 1058642330);
        new ColorStateList(v2, v3);
        new GboardPatchesSettingsActivity$7(this, new ColorStateList(..));
        AlertDialog.getListView(..).setOnHierarchyChangeListener(new GboardPatchesSettingsActivity$7(..));
      L_74:
        AlertDialog.getListView(..).getChildCount();
        if (if-ge(0, ListView.getChildCount(..))) goto L_91;
        AlertDialog.getListView(..).getChildAt(0);
        if (if-eqz(GboardPatchesSettingsActivity.blendAlpha(..))) goto L_8e;
        ListView.getChildAt(..).setTextColor(textPrimary);
        ListView.getChildAt(..).setCheckMarkTintList(new ColorStateList(..));
      L_8e:
      L_91:
        GboardPatchesSettingsActivity.getResources();
        Resources.getIdentifier("alertTitle", "id", "android");
        if (if-eqz(Resources.getIdentifier(..))) goto L_b0;
        p0.findViewById(Resources.getIdentifier(..));
        if (if-eqz(AlertDialog.findViewById(..))) goto L_b0;
        AlertDialog.findViewById(..).setTextColor(textPrimary);
      L_b0:
        p0.findViewById(16908299);
        if (if-eqz(AlertDialog.findViewById(..))) goto L_c2;
        AlertDialog.findViewById(..).setTextColor(textSecondary);
      L_c2:
      L_c4:
        p0.getButton(-1);
        if (if-eqz(AlertDialog.getButton(..))) goto L_d2;
        AlertDialog.getButton(..).setTextColor(accent);
      L_d2:
        p0.getButton(-2);
        if (if-eqz(AlertDialog.getButton(..))) goto L_e0;
        AlertDialog.getButton(..).setTextColor(accent);
      L_e0:
        p0.getButton(-3);
        if (if-eqz(AlertDialog.getButton(..))) goto L_ee;
        AlertDialog.getButton(..).setTextColor(accent);
      L_ee:
        return;
    }

    private int toneBackground(GboardPatchesSettingsContract$StatusTone p0) {
        if (if-ne(p0, GboardPatchesSettingsContract$StatusTone.WARNING)) goto L_9;
        return warningContainer;
      L_9:
        if (if-ne(warningContainer, GboardPatchesSettingsContract$StatusTone.INFO)) goto L_12;
        return infoContainer;
      L_12:
        return surfaceAlt;
    }

    private void trackAccessibilityFocus(View p0, CharSequence p1) {
        if (if-eqz(p1)) goto L_1b;
        p1.length();
        if (if-nez(CharSequence.length(..))) goto L_9;
      L_9:
        p1.toString();
        rowViewsByAccessibilityKey.put(CharSequence.toString(..), p0);
        new GboardPatchesSettingsActivity$5(this, CharSequence.toString(..));
        p0.setAccessibilityDelegate(new GboardPatchesSettingsActivity$5(..));
        return;
      L_1b:
        return;
    }

    private LinearLayout$LayoutParams trailingLayoutParams(int p0) {
        new LinearLayout$LayoutParams(-2, -2);
        rightMargin = p0;
        new LinearLayout$LayoutParams(..).setMarginEnd(p0);
        return new LinearLayout$LayoutParams(..);
    }

    private boolean tryLaunchTargetSettingsHeader(String p0, int p1) {
        GboardPatchesSettingsActivity.tryLaunchTargetSettingsHeader(p0, p1, 0);
        return GboardPatchesSettingsActivity.tryLaunchTargetSettingsHeader(..);
    }

    private boolean tryLaunchTargetSettingsHeader(String p0, int p1, boolean p2) {
        GboardPatchesSettingsActivity.targetPackageVersionName(p0);
        if (if-nez(p2)) goto L_e;
        GboardPatchesSettingsActivity.isSupportedDeveloperOptionsTargetVersion(GboardPatchesSettingsActivity.targetPackageVersionName(..));
        if (if-nez(GboardPatchesSettingsActivity.isSupportedDeveloperOptionsTargetVersion(..))) goto L_e;
        return 0;
      L_e:
        new Intent();
        new ComponentName(p0, "com.google.android.apps.inputmethod.latin.preference.SettingsActivity");
        new Intent(..).setComponent(new ComponentName(..));
        new Intent(..).putExtra("ENTER_PREF_HEADER", p1);
        GboardPatchesSettingsActivity.startActivity(new Intent(..));
        return 1;
      L_2a:
        return 0;
    }

    private void tryLaunchUnverifiedDeveloperOptions(String p0, int p1) {
        GboardPatchesSettingsActivity.tryLaunchTargetSettingsHeader(p0, p1, 1);
        if (if-nez(GboardPatchesSettingsActivity.tryLaunchTargetSettingsHeader(..))) goto L_a;
        GboardPatchesSettingsActivity.showDeveloperOptionsLaunchFailure(p0);
      L_a:
        new StringBuilder();
        new StringBuilder(..).append("Unable to open Developer options for ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), GboardPatchesSettingsActivity.tryLaunchTargetSettingsHeader(..));
        GboardPatchesSettingsActivity.showDeveloperOptionsLaunchFailure(p0);
      L_27:
        return;
    }

    private boolean tryStartActivity(Intent p0) {
        if (if-nez(p0)) goto L_6;
        return 0;
      L_6:
        GboardPatchesSettingsActivity.startActivity(p0);
        return 1;
        String.valueOf(1);
        new StringBuilder();
        new StringBuilder(..).append("Unexpected activity navigation failure: ");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), v2);
        return 0;
      L_2a:
        String.valueOf(StringBuilder.toString(..));
        new StringBuilder();
        new StringBuilder(..).append("Activity navigation attempt failed: ");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), v2);
        return 0;
    }

    private void unregisterBackCallback() {
        if (if-lt(Build$VERSION.SDK_INT, 33)) goto L_4b;
        if (if-nez(backInvokedCallback)) goto L_b;
      L_b:
        Class.forName("android.window.OnBackInvokedCallback");
        Class.forName("android.window.OnBackInvokedDispatcher");
        Activity.class.getMethod("getOnBackInvokedDispatcher", v5);
        Class.getMethod(..).invoke(this, "getOnBackInvokedDispatcher");
        if (if-eqz(Method.invoke(..))) goto L_3e;
        Class.forName(..).getMethod("unregisterOnBackInvokedCallback", 1);
        Class.getMethod(..).invoke(Method.invoke(..), v1);
      L_3e:
        Log.w("GboardPatches", "Failed to unregister platform back callback", Class.getMethod(..));
      L_47:
        backInvokedCallback = 0;
        return;
      L_4b:
        return;
    }

    private void updatePreviewVideoContainerHeight(FrameLayout p0, int p1, int p2, boolean p3) {
        if (if-eqz(p0)) goto L_2b;
        if (if-lez(p1)) goto L_2b;
        if (if-gtz(p2)) goto L_7;
      L_7:
        if (if-eqz(p3)) goto L_c;
      L_c:
      L_e:
        GboardPatchesSettingsActivity.dp(420);
        if (if-eqz(p3)) goto L_18;
      L_18:
      L_1a:
        GboardPatchesSettingsActivity.dp(140);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda29(p0, p2, p1, GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..));
        p0.post(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda29(..));
        return;
      L_2b:
        return;
    }

    private void updateToolbarInsets(int p0) {
        if (if-nez(toolbarView)) goto L_5;
        return;
      L_5:
        toolbarView.getLayoutParams();
        GboardPatchesSettingsActivity.dp(56);
        if (if-eq(height, GboardPatchesSettingsActivity.dp(..))) goto L_1d;
        height = GboardPatchesSettingsActivity.dp(..);
        toolbarView.setLayoutParams(FrameLayout.getLayoutParams(..));
      L_1d:
        toolbarView.setPadding(0, p0, 0, 0);
        return;
    }

    private void writeTextDocument(Uri p0, String p1) {
        GboardPatchesSettingsActivity.getContentResolver();
        ContentResolver.openOutputStream(p0, "wt");
        if (if-eqz(ContentResolver.openOutputStream(..))) goto L_23;
        if (if-eqz(p1)) goto L_f;
      L_f:
      L_11:
        "".getBytes(StandardCharsets.UTF_8);
        ContentResolver.openOutputStream(..).write(String.getBytes(..));
        ContentResolver.openOutputStream(..).flush();
        if (if-eqz(ContentResolver.openOutputStream(..))) goto L_22;
        ContentResolver.openOutputStream(..).close();
      L_22:
        return;
      L_23:
        new IOException("Content resolver returned null output stream.");
        throw new IOException(..);
        if (if-eqz(ContentResolver.openOutputStream(..))) goto L_36;
        ContentResolver.openOutputStream(..).close();
        new IOException(..).addSuppressed(ContentResolver.openOutputStream(..));
      L_36:
        throw new IOException(..);
    }

    protected void attachBaseContext(Context p0) {
        GboardSettingsLocaleManager.wrapContext(p0);
        Activity.attachBaseContext(GboardSettingsLocaleManager.wrapContext(..));
        return;
    }

    public void createBinaryDocument(String p0, String p1, byte[] p2, Runnable p3) {
        if (if-nez(p2)) goto L_8;
      L_8:
        p2.clone();
      L_e:
        new GboardPatchesSettingsActivity$PendingBinaryDocumentWrite(byte[].clone(..), p3);
        pendingBinaryDocumentWrite = new GboardPatchesSettingsActivity$PendingBinaryDocumentWrite(..);
        new Intent("android.intent.action.CREATE_DOCUMENT");
        new Intent(..).addCategory("android.intent.category.OPENABLE");
        Intent.addCategory(..).addFlags(2);
        GboardPatchesSettingsActivity.normalizeMimeType(p1);
        Intent.addFlags(..).setType(GboardPatchesSettingsActivity.normalizeMimeType(..));
        if (if-eqz(p0)) goto L_3e;
        GboardPatchesSettingsActivity$$ExternalSyntheticBackport0.m(p0);
        if (if-nez(GboardPatchesSettingsActivity$$ExternalSyntheticBackport0.m(..))) goto L_3e;
        p0.trim();
        Intent.setType(..).putExtra("android.intent.extra.TITLE", String.trim(..));
      L_3e:
        GboardPatchesSettingsActivity.startActivityForResult(Intent.setType(..), 18248);
        pendingBinaryDocumentWrite = 0;
        Log.w("GboardPatches", "Failed to launch binary document create picker", 18248);
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
      L_58:
        return;
    }

    public void createTextDocument(String p0, String p1, String p2, Runnable p3) {
        if (if-eqz(p2)) goto L_7;
      L_7:
      L_9:
        new GboardPatchesSettingsActivity$PendingTextDocumentWrite("", p3);
        pendingTextDocumentWrite = new GboardPatchesSettingsActivity$PendingTextDocumentWrite(..);
        new Intent("android.intent.action.CREATE_DOCUMENT");
        new Intent(..).addCategory("android.intent.category.OPENABLE");
        new Intent(..).addFlags(2);
        GboardPatchesSettingsActivity.normalizeMimeType(p1);
        new Intent(..).setType(GboardPatchesSettingsActivity.normalizeMimeType(..));
        if (if-eqz(p0)) goto L_3a;
        p0.trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_3a;
        p0.trim();
        new Intent(..).putExtra("android.intent.extra.TITLE", String.trim(..));
      L_3a:
        GboardPatchesSettingsActivity.startActivityForResult(new Intent(..), 18242);
      L_41:
        pendingTextDocumentWrite = 0;
        Log.w("GboardPatches", "Failed to launch document create picker", 18242);
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
        pendingTextDocumentWrite = "Failed to launch document create picker";
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
      L_5f:
        return;
    }

    public Context getContext() {
        return this;
    }

    public GboardPatchesSettingsContract$OfflineSpeechLanguages getOfflineSpeechLanguages() {
        return offlineSpeechLanguages;
    }

    protected void onActivityResult(int p0, int p1, Intent p2) {
        Activity.onActivityResult(p0, p1, p2);
        if (if-ne(p0, 18242)) goto L_b;
        GboardPatchesSettingsActivity.handleCreateTextDocumentResult(p1, p2);
        return;
      L_b:
        if (if-ne(p0, 18243)) goto L_13;
        GboardPatchesSettingsActivity.handleOpenTextDocumentResult(p1, p2);
        return;
      L_13:
        if (if-ne(p0, 18246)) goto L_1b;
        GboardPatchesSettingsActivity.handleOpenDocumentTreeResult(p1, p2);
        return;
      L_1b:
        if (if-ne(p0, 18248)) goto L_23;
        GboardPatchesSettingsActivity.handleCreateBinaryDocumentResult(p1, p2);
        return;
      L_23:
        if (if-ne(p0, 18249)) goto L_2a;
        GboardPatchesSettingsActivity.handleOpenBinaryDocumentResult(p1, p2);
      L_2a:
        return;
    }

    public void onBackPressed() {
        GboardPatchesSettingsActivity.navigateBack();
        if (if-nez(GboardPatchesSettingsActivity.navigateBack(..))) goto L_7;
        return;
      L_7:
        Activity.onBackPressed();
        return;
    }

    protected void onCreate(Bundle p0) {
        GboardPatchesSettingsActivity.resolveActivityTheme();
        GboardPatchesSettingsActivity.setTheme(GboardPatchesSettingsActivity.resolveActivityTheme(..));
        GboardPatchesSettingsActivity.getResources();
        GboardPatchesSettingsActivity.getPackageName();
        Resources.getIdentifier("dynamicColorThemeOverlay", "attr", GboardPatchesSettingsActivity.getPackageName(..));
        if (if-eqz(Resources.getIdentifier(..))) goto L_36;
        new TypedValue();
        GboardPatchesSettingsActivity.getTheme();
        Resources$Theme.resolveAttribute(Resources.getIdentifier(..), new TypedValue(..), 1);
        if (if-eqz(Resources$Theme.resolveAttribute(..))) goto L_36;
        if (if-eqz(data)) goto L_36;
        GboardPatchesSettingsActivity.getTheme();
        Resources$Theme.applyStyle(data, 1);
      L_36:
      L_38:
        GboardPatchesSettingsActivity.getResources();
        GboardPatchesSettingsActivity.getPackageName();
        Resources.getIdentifier("style_0x7f1504f7", "style", GboardPatchesSettingsActivity.getPackageName(..));
        if (if-eqz(Resources.getIdentifier(..))) goto L_51;
        GboardPatchesSettingsActivity.getTheme();
        Resources$Theme.applyStyle(Resources.getIdentifier(..), 1);
      L_51:
      L_53:
        Activity.onCreate(p0);
        GboardPatchesSettingsActivity.scheduleRestartCrashRecoveryGuardRestore();
        GboardPatchesSettingsActivity.getResources();
        Resources.getConfiguration();
        GboardPatchesSettingsActivity$Palette.forContext(this, Resources.getConfiguration(..));
        palette = GboardPatchesSettingsActivity$Palette.forContext(..);
        Collections.emptyList();
        features = Collections.emptyList(..);
        featuresInitialized = 0;
        GboardPatchesSettingsActivity.configureWindow();
        GboardPatchesSettingsActivity.buildContentView();
        GboardPatchesSettingsActivity.setContentView(GboardPatchesSettingsActivity.buildContentView(..));
        GboardPatchesSettingsActivity.installWindowInsetsHandling(GboardPatchesSettingsActivity.buildContentView(..));
        GboardPatchesSettingsActivity.registerBackCallback();
        GboardPatchesSettingsActivity.showFatalFallbackScreen("Failed to initialize patches settings activity", GboardPatchesSettingsActivity.buildContentView(..));
      L_87:
        return;
    }

    protected void onDestroy() {
        featureLifecycleEnabled = 0;
        GboardPatchesSettingsOrchestrator$Event.pause();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.pause(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        GboardPatchesSettingsActivity.setRestartButtonPending(0);
        GboardPatchesSettingsActivity.stopRowIconAnimations();
        GboardPatchesSettingsActivity.cancelDeferredRender();
        GboardPatchesSettingsActivity.cancelOfflineSpeechLanguageQuery();
        GboardPatchesSettingsActivity.unregisterBackCallback();
        GboardPatchesSettingsActivity.detachKeyboardPreviewSafely();
        screenBuildExecutor.shutdownNow();
        backgroundStateExecutor.shutdownNow();
        Activity.onDestroy();
        return;
    }

    public void onManagedDialogDismissed() {
        Looper.myLooper();
        Looper.getMainLooper();
        if (if-eq(Looper.myLooper(..), Looper.getMainLooper(..))) goto L_13;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(this);
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(..));
        return;
      L_13:
        GboardPatchesSettingsOrchestrator$Event.modalDismissed();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.modalDismissed(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

    public void onManagedDialogShown() {
        Looper.myLooper();
        Looper.getMainLooper();
        if (if-eq(Looper.myLooper(..), Looper.getMainLooper(..))) goto L_13;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(this);
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(..));
        return;
      L_13:
        GboardPatchesSettingsOrchestrator$Event.modalShown();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.modalShown(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

    protected void onNewIntent(Intent p0) {
        Activity.onNewIntent(p0);
        GboardPatchesSettingsActivity.setIntent(p0);
        GboardPatchesSettingsActivity.setRestartButtonPending(0);
        initialFeatureFromIntentHandled = 0;
        GboardPatchesSettingsActivity.scheduleDeferredRender();
        return;
    }

    protected void onPause() {
        featureLifecycleEnabled = 0;
        GboardPatchesSettingsOrchestrator$Event.pause();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.pause(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        GboardPatchesSettingsActivity.cancelDeferredRender();
        GboardPatchesSettingsActivity.cancelOfflineSpeechLanguageQuery();
        Activity.onPause();
        return;
    }

    public void onRequestPermissionsResult(int p0, String[] p1, int[] p2) {
        Activity.onRequestPermissionsResult(p0, p1, p2);
        if (if-eq(p0, 18247)) goto L_8;
        return;
      L_8:
        pendingPermissionConsumer = 0;
        if (if-eqz(pendingPermissionConsumer)) goto L_1d;
        if (if-eqz(p2)) goto L_1a;
        if (if-lez(v0)) goto L_1a;
        if (if-nez(p2)) goto L_1a;
      L_1a:
        pendingPermissionConsumer.accept(1);
      L_1d:
        return;
    }

    protected void onResume() {
        Activity.onResume();
        featureLifecycleEnabled = 1;
        GboardPatchesSettingsOrchestrator$Event.resume();
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.resume(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

    public void openAllFilesAccessSettings(String p0) {
        Looper.myLooper();
        Looper.getMainLooper();
        if (if-eq(Looper.myLooper(..), Looper.getMainLooper(..))) goto L_17;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda77(this, p0);
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda77(..));
        return;
      L_17:
        new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
        GboardPatchesSettingsActivity.getPackageName();
        new StringBuilder();
        new StringBuilder(..).append("package:");
        StringBuilder.append(..).append(GboardPatchesSettingsActivity.getPackageName(..));
        StringBuilder.append(..).toString();
        Uri.parse(StringBuilder.toString(..));
        new Intent(..).setData(Uri.parse(..));
        GboardPatchesSettingsActivity.startActivity(Intent.setData(..));
      L_41:
        Log.w("GboardPatches", "Failed to launch app all files access settings", Intent.setData(..));
        if (if-nez(p0)) goto L_4b;
      L_4b:
        Toast.makeText(this, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda77(..), 1);
        Toast.makeText(..).show();
        new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION");
        GboardPatchesSettingsActivity.startActivity(new Intent(..));
        Log.w("GboardPatches", "Failed to launch all files access settings", new Intent(..));
        if (if-nez(Toast.makeText(..))) goto L_68;
      L_68:
        Toast.makeText(this, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda77(..), 1);
        Toast.makeText(..).show();
      L_70:
        return;
    }

    public void openBatteryOptimizationSettings(String p0) {
        Looper.myLooper();
        Looper.getMainLooper();
        if (if-eq(Looper.myLooper(..), Looper.getMainLooper(..))) goto L_13;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda22(this, p0);
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda22(..));
        return;
      L_13:
        new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
        GboardPatchesSettingsActivity.getPackageName();
        new StringBuilder();
        new StringBuilder(..).append("package:");
        StringBuilder.append(..).append(GboardPatchesSettingsActivity.getPackageName(..));
        StringBuilder.append(..).toString();
        Uri.parse(StringBuilder.toString(..));
        new Intent(..).setData(Uri.parse(..));
        GboardPatchesSettingsActivity.startActivity(Intent.setData(..));
      L_3c:
        Log.w("GboardPatches", "Failed to launch app battery optimization settings", Intent.setData(..));
        GboardPatchesSettingsActivity.openBatteryOptimizationSettingsFallback(p0);
        GboardPatchesSettingsActivity.openBatteryOptimizationSettingsFallback(p0);
      L_4e:
        return;
    }

    public void openBinaryDocument(String[] p0, GboardPatchesSettingsContract$BinaryDocumentConsumer p1) {
        if (if-nez(p1)) goto L_3;
        return;
      L_3:
        pendingBinaryDocumentReader = p1;
        GboardPatchesSettingsActivity.normalizeMimeTypes(p0);
        new Intent("android.intent.action.OPEN_DOCUMENT");
        new Intent(..).addCategory("android.intent.category.OPENABLE");
        Intent.addCategory(..).addFlags(1);
        Intent.addFlags(..).putExtra("android.intent.extra.ALLOW_MULTIPLE", 0);
        if (if-ne("android.intent.extra.ALLOW_MULTIPLE", 1)) goto L_28;
      L_28:
      L_2a:
        Intent.putExtra(..).setType("*/*");
        if (if-le("*/*", 1)) goto L_36;
        Intent.setType(..).putExtra("android.intent.extra.MIME_TYPES", GboardPatchesSettingsActivity.normalizeMimeTypes(..));
      L_36:
        GboardPatchesSettingsActivity.startActivityForResult(Intent.setType(..), 18249);
        pendingBinaryDocumentReader = 0;
        Log.w("GboardPatches", "Failed to launch binary document open picker", 18249);
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
      L_50:
        return;
    }

    public void openDocumentTree(String p0, GboardPatchesSettingsContract$StringValueConsumer p1) {
        if (if-nez(p1)) goto L_5;
        return;
      L_5:
        pendingDocumentTreeConsumer = p1;
        new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        new Intent(..).addFlags(195);
        if (if-eqz(p0)) goto L_28;
        p0.startsWith("content://");
        if (if-eqz(String.startsWith(..))) goto L_28;
        Uri.parse(p0);
        new Intent(..).putExtra("android.provider.extra.INITIAL_URI", Uri.parse(..));
      L_28:
        GboardPatchesSettingsActivity.startActivityForResult(new Intent(..), 18246);
      L_2f:
        pendingDocumentTreeConsumer = 0;
        Log.w("GboardPatches", "Failed to launch document tree picker", 18246);
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
        pendingDocumentTreeConsumer = "Failed to launch document tree picker";
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
      L_4d:
        return;
    }

    public void openExternalUrl(String p0) {
        Uri.parse(p0);
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        new Intent(..).addFlags(0x4000000);
        GboardPatchesSettingsActivity.startActivity(new Intent(..));
      L_13:
        new StringBuilder();
        new StringBuilder(..).append("Failed to open external URL: ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), new Intent(..));
      L_30:
        return;
    }

    public void openFeature(GboardPatchesSettingsContract$Feature p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        settingsOrchestrator.snapshot();
        GboardPatchesSettingsOrchestrator$State.getCurrent();
        if (if-nez(GboardPatchesSettingsOrchestrator$State.getCurrent(..))) goto L_14;
      L_14:
      L_15:
        GboardPatchesSettingsActivity.currentScrollY();
        scrollState.enterFeature(0, GboardPatchesSettingsActivity.currentScrollY(..));
        GboardPatchesSettingsActivity.requestScrollPositionOnNextScreenApply(0);
        GboardPatchesSettingsOrchestrator$Event.open(p0);
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.open(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

    public void openLiveTranscribeLanguageManager() {
        GboardPatchesSettingsActivity.getPackageManager();
        PackageManager.getLaunchIntentForPackage("com.google.audio.hearing.visualization.accessibility.scribe");
        Log.w("GboardPatches", "Failed to resolve Live Transcribe launcher", PackageManager.getLaunchIntentForPackage(..));
      L_14:
        GboardPatchesSettingsActivity.tryStartActivity(0);
        if (if-eqz(GboardPatchesSettingsActivity.tryStartActivity(..))) goto L_1b;
        return;
      L_1b:
        GboardPatchesSettingsActivity.openGooglePlayListing("com.google.audio.hearing.visualization.accessibility.scribe", "https://play.google.com/store/apps/details?id=com.google.audio.hearing.visualization.accessibility.scribe");
        if (if-eqz(GboardPatchesSettingsActivity.openGooglePlayListing(..))) goto L_24;
        return;
      L_24:
        GboardPatchesSettingsActivity.showSafeToast(R$string.gboard_patches_advanced_voice_live_transcribe_open_failed);
        return;
    }

    public void openSpeechRecognitionAndSynthesisStoreListing() {
        GboardPatchesSettingsActivity.openGooglePlayListing("com.google.android.tts", "https://play.google.com/store/apps/details?id=com.google.android.tts");
        if (if-eqz(GboardPatchesSettingsActivity.openGooglePlayListing(..))) goto L_b;
        return;
      L_b:
        GboardPatchesSettingsActivity.showSafeToast(R$string.gboard_patches_advanced_voice_speech_services_open_failed);
        return;
    }

    public void openTargetSettingsHeader(int p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        GboardPatchesSettingsActivity.getPackageName();
        GboardPatchesSettingsActivity.isSupportedTargetPackage(GboardPatchesSettingsActivity.getPackageName(..));
        if (if-nez(GboardPatchesSettingsActivity.isSupportedTargetPackage(..))) goto L_11;
        GboardPatchesSettingsActivity.showUnsupportedDeveloperOptionsPackageDialog(GboardPatchesSettingsActivity.getPackageName(..), p0);
        return;
      L_11:
        GboardPatchesSettingsActivity.tryLaunchTargetSettingsHeader(GboardPatchesSettingsActivity.getPackageName(..), p0, 0);
        if (if-eqz(GboardPatchesSettingsActivity.tryLaunchTargetSettingsHeader(..))) goto L_19;
        return;
      L_19:
        new ActivityNotFoundException("No supported Gboard Developer options entry is available");
        throw new ActivityNotFoundException(..);
    }

    public void openTextDocument(String[] p0, GboardPatchesSettingsContract$StringValueConsumer p1) {
        if (if-nez(p1)) goto L_5;
        return;
      L_5:
        pendingTextDocumentReader = p1;
        new Intent("android.intent.action.OPEN_DOCUMENT");
        new Intent(..).addCategory("android.intent.category.OPENABLE");
        new Intent(..).addFlags(1);
        new Intent(..).putExtra("android.intent.extra.ALLOW_MULTIPLE", 0);
        GboardPatchesSettingsActivity.normalizeMimeTypes(p0);
        if (if-ne("android.intent.extra.ALLOW_MULTIPLE", 1)) goto L_27;
      L_27:
      L_29:
        new Intent(..).setType("*/*");
        if (if-le("*/*", 1)) goto L_34;
        new Intent(..).putExtra("android.intent.extra.MIME_TYPES", GboardPatchesSettingsActivity.normalizeMimeTypes(..));
      L_34:
        GboardPatchesSettingsActivity.startActivityForResult(new Intent(..), 18243);
      L_3a:
        pendingTextDocumentReader = 0;
        Log.w("GboardPatches", "Failed to launch document open picker", 18243);
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
        pendingTextDocumentReader = "Failed to launch document open picker";
        Toast.makeText(this, "Unable to open file picker.", 0);
        Toast.makeText(..).show();
      L_58:
        return;
    }

    public void refresh() {
        GboardPatchesSettingsActivity.initializeFeaturesAndRenderSafely();
        return;
    }

    public void requestRuntimePermission(String p0, GboardPatchesSettingsContract$BooleanValueConsumer p1) {
        Looper.myLooper();
        Looper.getMainLooper();
        if (if-eq(Looper.myLooper(..), Looper.getMainLooper(..))) goto L_13;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda46(this, p0, p1);
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda46(..));
        return;
      L_13:
        if (if-eqz(p0)) goto L_5e;
        GboardPatchesSettingsActivity$$ExternalSyntheticBackport0.m(p0);
        if (if-nez(GboardPatchesSettingsActivity$$ExternalSyntheticBackport0.m(..))) goto L_5e;
        if (if-nez(p1)) goto L_1e;
      L_1e:
        GboardPatchesSettingsActivity.checkSelfPermission(p0);
        if (if-nez(GboardPatchesSettingsActivity.checkSelfPermission(..))) goto L_29;
        p1.accept(1);
        return;
      L_29:
        if (if-eqz(pendingPermissionConsumer)) goto L_32;
        p1.accept(0);
        return;
      L_32:
        pendingPermissionConsumer = p1;
        GboardPatchesSettingsActivity.requestPermissions(GboardPatchesSettingsContract$BooleanValueConsumer.accept(..), 18247);
        pendingPermissionConsumer = 0;
        new StringBuilder();
        new StringBuilder(..).append("Failed to request runtime permission ");
        StringBuilder.append(..).append(1);
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), GboardPatchesSettingsContract$BooleanValueConsumer.accept(..));
        p1.accept(0);
      L_5d:
        return;
      L_5e:
        return;
    }

    public void requestTargetRestart() {
        GboardPatchesSettingsActivity.requestGboardRestart();
        return;
    }

    public void showChoiceDialog(String p0, String[] p1, String[] p2, String p3, String p4, Runnable p5, GboardPatchesSettingsContract$StringValueConsumer p6) {
        GboardPatchesSettingsActivity.resolveCheckedIndex(p2, p3);
        new GboardPatchesSettingsActivity$1(this, this, 0, p1, GboardPatchesSettingsActivity.resolveCheckedIndex(..));
        new AlertDialog$Builder(this);
        new AlertDialog$Builder(..).setTitle(p0);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda47(this, p2, v7, p4, p5, p6);
        AlertDialog$Builder.setTitle(..).setSingleChoiceItems(new GboardPatchesSettingsActivity$1(..), GboardPatchesSettingsActivity.resolveCheckedIndex(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda47(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_cancel);
        AlertDialog$Builder.setNegativeButton(GboardPatchesSettingsActivity.text(..), 0);
        AlertDialog$Builder.create();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda48(this, v7);
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda48(..));
        AlertDialog$Builder.create(..).show();
        GboardPatchesSettingsActivity.onManagedDialogShown();
        GboardPatchesSettingsActivity.tintDialogButtons(AlertDialog$Builder.create(..));
        Log.w("GboardPatches", "Failed to show choice dialog", AlertDialog$Builder.create(..));
      L_55:
        return;
    }

    public void showManagedDialog(GboardPatchesSettingsContract$ManagedDialogAction p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        Looper.myLooper();
        Looper.getMainLooper();
        if (if-eq(Looper.myLooper(..), Looper.getMainLooper(..))) goto L_16;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda40(this, p0);
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda40(..));
        return;
      L_16:
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(this);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(this);
        GboardManagedDialogRunner.run(p0, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(..));
        if (if-eqz(GboardManagedDialogRunner.run(..))) goto L_2d;
        Log.w("GboardPatches", "Failed to show managed settings dialog", GboardManagedDialogRunner.run(..));
      L_2d:
        return;
    }

    public void showMessage(String p0) {
        Looper.myLooper();
        Looper.getMainLooper();
        if (if-eq(Looper.myLooper(..), Looper.getMainLooper(..))) goto L_13;
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda38(this, p0);
        GboardPatchesSettingsActivity.runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda38(..));
        return;
      L_13:
        if (if-nez(p0)) goto L_17;
      L_17:
        Toast.makeText(this, "", 1);
        Toast.makeText(..).show();
        return;
    }

    public void showMultiChoiceDialog(String p0, String[] p1, String[] p2, boolean[] p3, String p4, GboardPatchesSettingsContract$StringListConsumer p5) {
        if (if-eqz(p1)) goto L_65;
        if (if-eqz(p2)) goto L_65;
        if (if-eqz(p3)) goto L_65;
        if (if-ne(v0, v1)) goto L_65;
        if (if-ne(v0, v1)) goto L_65;
        if (if-nez(p5)) goto L_12;
      L_12:
        p3.clone();
        new AlertDialog$Builder(this);
        new AlertDialog$Builder(..).setTitle(p0);
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda35(boolean[].clone(..));
        AlertDialog$Builder.setTitle(..).setMultiChoiceItems(p1, boolean[].clone(..), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda35(..));
        AlertDialog$Builder.setPositiveButton(p4, 0);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_cancel);
        AlertDialog$Builder.setNegativeButton(GboardPatchesSettingsActivity.text(..), 0);
        AlertDialog$Builder.create();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda36(this, AlertDialog$Builder.create(..), p2, boolean[].clone(..), v5, p5);
        AlertDialog$Builder.create(..).setOnShowListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda36(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda37(this, v5);
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda37(..));
        AlertDialog$Builder.create(..).show();
        GboardPatchesSettingsActivity.onManagedDialogShown();
        Log.w("GboardPatches", "Failed to show multi-choice dialog", new GboardPatchesSettingsActivity$$ExternalSyntheticLambda36(..));
      L_64:
        return;
      L_65:
      L_66:
        return;
    }

    public void showPositiveIntegerDialog(String p0, String p1, int p2, GboardPatchesSettingsContract$PositiveIntegerConsumer p3) {
        new EditText(this);
        new EditText(..).setInputType(2);
        new EditText(..).setHint(p1);
        Integer.toString(p2);
        new EditText(..).setText(Integer.toString(..));
        new EditText(..).setSelectAllOnFocus(1);
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.dp(8);
        GboardPatchesSettingsActivity.dp(24);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), 0);
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(new EditText(..), new LinearLayout$LayoutParams(..));
        new AlertDialog$Builder(this);
        new AlertDialog$Builder(..).setTitle(p0);
        AlertDialog$Builder.setTitle(..).setView(new LinearLayout(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_save);
        AlertDialog$Builder.setView(..).setPositiveButton(GboardPatchesSettingsActivity.text(..), 0);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_cancel);
        AlertDialog$Builder.setNegativeButton(GboardPatchesSettingsActivity.text(..), 0);
        AlertDialog$Builder.create();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda49(this, AlertDialog$Builder.create(..), new EditText(..), p3);
        AlertDialog$Builder.create(..).setOnShowListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda49(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda50(this);
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda50(..));
        AlertDialog$Builder.create(..).show();
        GboardPatchesSettingsActivity.onManagedDialogShown();
        new EditText(..).requestFocus();
        new EditText(..).getText();
        EditText.getText(..).length();
        new EditText(..).setSelection(Editable.length(..));
        Log.w("GboardPatches", "Failed to show positive integer dialog", Editable.length(..));
      L_90:
        return;
    }

    public void showPreviewDialog(GboardPatchesSettingsContract$PreviewSpec p0) {
        new ScrollView(this);
        new ScrollView(..).setFillViewport(1);
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.dp(8);
        GboardPatchesSettingsActivity.dp(24);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), 0);
        new ViewGroup$LayoutParams(-1, -2);
        new LinearLayout(..).setLayoutParams(new ViewGroup$LayoutParams(..));
        p0.getMessage();
        if (if-eqz(GboardPatchesSettingsContract$PreviewSpec.getMessage(..))) goto L_67;
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_67;
        new TextView(this);
        new TextView(..).setText(GboardPatchesSettingsContract$PreviewSpec.getMessage(..));
        new TextView(..).setTextColor(textSecondary);
        new TextView(..).setTextSize(2, 14.0f);
        new TextView(..).setLineSpacing(0, 1066192077);
        new TextView(..).setGravity(8388611);
        new TextView(..).setTextAlignment(5);
        new LinearLayout(..).addView(new TextView(..));
      L_67:
        p0.getMediaItems();
        new ArrayList();
        p0.getLayout();
        if (if-ne(GboardPatchesSettingsContract$PreviewSpec.getLayout(..), GboardPatchesSettingsContract$PreviewLayout.SIDE_BY_SIDE)) goto L_7b;
      L_7b:
      L_7c:
        if (if-eqz(0)) goto L_10f;
        List.size();
        if (if-gt(List.size(..), 1)) goto L_8a;
      L_8a:
      L_8b:
        List.size();
        if (if-ge(0, List.size(..))) goto L_14e;
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(0);
        new LinearLayout(..).setBaselineAligned(0);
        new LinearLayout$LayoutParams(-1, -2);
        if (if-nez(0)) goto L_a8;
        GboardPatchesSettingsActivity.dp(16);
      L_a8:
        GboardPatchesSettingsActivity.dp(12);
      L_ac:
        topMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).setLayoutParams(new LinearLayout$LayoutParams(..));
        p0.getTitle();
        List.get(0);
        GboardPatchesSettingsActivity.buildPreviewMediaCard(GboardPatchesSettingsContract$PreviewSpec.getTitle(..), List.get(..), 1, new ArrayList(..));
        new LinearLayout$LayoutParams(0, -2, 1.0f);
        GboardPatchesSettingsActivity.dp(6);
        rightMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildPreviewMediaCard(..), new LinearLayout$LayoutParams(..));
        List.size();
        if (if-ge(GboardPatchesSettingsActivity.dp(..), List.size(..))) goto L_f7;
        p0.getTitle();
        List.get(GboardPatchesSettingsActivity.dp(..));
        GboardPatchesSettingsActivity.buildPreviewMediaCard(GboardPatchesSettingsContract$PreviewSpec.getTitle(..), List.get(..), 1, new ArrayList(..));
        new LinearLayout$LayoutParams(0, -2, 1.0f);
        GboardPatchesSettingsActivity.dp(6);
        leftMargin = GboardPatchesSettingsActivity.dp(..);
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildPreviewMediaCard(..), new LinearLayout$LayoutParams(..));
      L_f7:
        new View(this);
        new LinearLayout$LayoutParams(0, 0, 1.0f);
        new LinearLayout(..).addView(new View(..), new LinearLayout$LayoutParams(..));
      L_104:
        new LinearLayout(..).addView(new LinearLayout(..));
      L_10f:
        List.iterator();
      L_114:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_14d;
        List.iterator(..).next();
        p0.getTitle();
        GboardPatchesSettingsActivity.buildPreviewMediaCard(GboardPatchesSettingsContract$PreviewSpec.getTitle(..), Iterator.next(..), 0, new ArrayList(..));
        new LinearLayout$LayoutParams(-1, -2);
        if (if-eqz(1)) goto L_13a;
        GboardPatchesSettingsActivity.dp(16);
      L_13a:
        GboardPatchesSettingsActivity.dp(12);
      L_142:
        topMargin = GboardPatchesSettingsActivity.dp(..);
        View.setLayoutParams(new LinearLayout$LayoutParams(..));
        new LinearLayout(..).addView(GboardPatchesSettingsActivity.buildPreviewMediaCard(..));
      L_14d:
      L_14e:
        new ScrollView(..).addView(new LinearLayout(..));
        new AlertDialog$Builder(this);
        p0.getTitle();
        new AlertDialog$Builder(..).setTitle(GboardPatchesSettingsContract$PreviewSpec.getTitle(..));
        AlertDialog$Builder.setTitle(..).setView(new ScrollView(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_close);
        AlertDialog$Builder.setView(..).setPositiveButton(GboardPatchesSettingsActivity.text(..), 0);
        AlertDialog$Builder.create();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda60(this, new ArrayList(..));
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda60(..));
        AlertDialog$Builder.create(..).show();
        GboardPatchesSettingsActivity.onManagedDialogShown();
        GboardPatchesSettingsActivity.tintDialogButtons(AlertDialog$Builder.create(..));
        Log.w("GboardPatches", "Failed to show preview dialog", AlertDialog$Builder.create(..));
      L_18b:
        return;
    }

    public void showTextInputDialog(String p0, String p1, String p2, GboardPatchesSettingsContract$TextValueConsumer p3) {
        new EditText(this);
        new EditText(..).setInputType(524289);
        new EditText(..).setHint(p1);
        if (if-nez(p2)) goto L_12;
      L_12:
        new EditText(..).setText("");
        new EditText(..).setSelectAllOnFocus(1);
        new LinearLayout(this);
        new LinearLayout(..).setOrientation(1);
        GboardPatchesSettingsActivity.dp(24);
        GboardPatchesSettingsActivity.dp(8);
        GboardPatchesSettingsActivity.dp(24);
        new LinearLayout(..).setPadding(GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), GboardPatchesSettingsActivity.dp(..), 0);
        new LinearLayout$LayoutParams(-1, -2);
        new LinearLayout(..).addView(new EditText(..), new LinearLayout$LayoutParams(..));
        new AlertDialog$Builder(this);
        new AlertDialog$Builder(..).setTitle(p0);
        AlertDialog$Builder.setTitle(..).setView(new LinearLayout(..));
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_save);
        AlertDialog$Builder.setView(..).setPositiveButton(GboardPatchesSettingsActivity.text(..), 0);
        GboardPatchesSettingsActivity.text(R$string.gboard_patches_dialog_cancel);
        AlertDialog$Builder.setNegativeButton(GboardPatchesSettingsActivity.text(..), 0);
        AlertDialog$Builder.create();
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda41(this, AlertDialog$Builder.create(..), p3, new EditText(..));
        AlertDialog$Builder.create(..).setOnShowListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda41(..));
        new GboardPatchesSettingsActivity$$ExternalSyntheticLambda42(this);
        AlertDialog$Builder.create(..).setOnDismissListener(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda42(..));
        AlertDialog$Builder.create(..).show();
        GboardPatchesSettingsActivity.onManagedDialogShown();
        new EditText(..).requestFocus();
        new EditText(..).getText();
        EditText.getText(..).length();
        new EditText(..).setSelection(Editable.length(..));
        Log.w("GboardPatches", "Failed to show text input dialog", Editable.length(..));
      L_92:
        return;
    }

    public void submit(GboardPatchesSettingsContract$Intent p0) {
        GboardPatchesSettingsOrchestrator$Event.featureIntent(p0);
        settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator$Event.featureIntent(..));
        GboardPatchesSettingsActivity.applyOrchestration(GboardPatchesSettingsOrchestrator.accept(..));
        return;
    }

}
