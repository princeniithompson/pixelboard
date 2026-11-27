package com.akshaykadam.pixelboard.extension.settings;

import android.R;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognitionSupport;
import android.speech.RecognitionSupportCallback;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import com.akshaykadam.pixelboard.extension.BuildConfig;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.advancedvoice.GboardAdvancedVoiceSettings;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsOrchestrator;
import com.akshaykadam.pixelboard.extension.settings.keyboardpreview.GboardKeyboardPreviewController;
import com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature;
import com.akshaykadam.pixelboard.extension.writingtools.GboardAiWritingToolsSettings;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.function.Predicate;
import java.util.function.Supplier;
import kotlin.p012io.ConstantsKt;

/* loaded from: classes.dex */
public final class GboardPatchesSettingsActivity extends Activity implements GboardPatchesSettingsContract.Host {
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
    private static final int NO_SCROLL_POSITION_REQUESTED = -1;
    private static final long OFFLINE_SPEECH_LANGUAGE_QUERY_TIMEOUT_MS = 10000;
    private static final String PLAY_STORE_PACKAGE_NAME = "com.android.vending";
    private static final int REQUEST_CREATE_BINARY_DOCUMENT = 18248;
    private static final int REQUEST_CREATE_TEXT_DOCUMENT = 18242;
    private static final int REQUEST_OPEN_BINARY_DOCUMENT = 18249;
    private static final int REQUEST_OPEN_DOCUMENT_TREE = 18246;
    private static final int REQUEST_OPEN_TEXT_DOCUMENT = 18243;
    private static final int REQUEST_RUNTIME_PERMISSION = 18247;
    private static final long RESTART_CRASH_RECOVERY_RESTORE_DELAY_MS = 2000;
    private static final long RESTART_DELAY_MS = 500;
    private static final long RESTART_ICON_ROTATION_DURATION_MS = 700;
    private static final String SPEECH_SERVICES_PACKAGE_NAME = "com.google.android.tts";
    private static final String SPEECH_SERVICES_PLAY_STORE_URL = "https://play.google.com/store/apps/details?id=com.google.android.tts";
    private static final String SPEECH_SERVICES_RECOGNITION_SERVICE_CLASS_NAME = "com.google.android.apps.speech.tts.googletts.service.GoogleTTSRecognitionService";
    private static final String SUPPORTED_DEVELOPER_OPTIONS_TARGET_VERSION = "18.0.3.954559732-release-arm64-v8a";
    private static final String TAG = "GboardPatches";
    private static final int TOOLBAR_HEIGHT_DP = 56;
    private static final String TOOLBAR_TITLE_PATCHES = "Patches";
    private String accessibilityFocusedRowKey;
    private Object backInvokedCallback;
    private LinearLayout contentColumn;
    private ScrollView contentScrollView;
    private boolean featureLifecycleEnabled;
    private List<GboardPatchesSettingsContract.Feature> features;
    private boolean featuresInitialized;
    private TextView footerVersionView;
    private TextView headerBadgeView;
    private TextView headerSummaryView;
    private TextView headerTitleView;
    private boolean initialFeatureFromIntentHandled;
    private GboardKeyboardPreviewController keyboardPreviewController;
    private GboardPatchesSettingsContract.Feature lifecycleVisibleFeature;
    private int offlineSpeechLanguageQueryGeneration;
    private Runnable offlineSpeechLanguageQueryTimeoutRunnable;
    private SpeechRecognizer offlineSpeechRecognizer;
    private Palette palette;
    private LinearLayout panelContainer;
    private GboardPatchesSettingsContract.BinaryDocumentConsumer pendingBinaryDocumentReader;
    private PendingBinaryDocumentWrite pendingBinaryDocumentWrite;
    private GboardPatchesSettingsContract.StringValueConsumer pendingDocumentTreeConsumer;
    private GboardPatchesSettingsContract.BooleanValueConsumer pendingPermissionConsumer;
    private GboardPatchesSettingsContract.StringValueConsumer pendingTextDocumentReader;
    private PendingTextDocumentWrite pendingTextDocumentWrite;
    private View restartButton;
    private ObjectAnimator restartButtonAnimator;
    private LinearLayout screenActionContainer;
    private boolean standaloneFeatureMode;
    private TextView toolbarTitleView;
    private FrameLayout toolbarView;
    private final GboardPatchesSettingsOrchestrator<GboardPatchesSettingsContract.Feature, GboardPatchesSettingsContract.Intent> settingsOrchestrator = new GboardPatchesSettingsOrchestrator<>();
    private final GboardPatchesSettingsScrollState scrollState = new GboardPatchesSettingsScrollState();
    private final Map<String, View> rowViewsByAccessibilityKey = new HashMap();
    private final Map<Integer, String> accessibilityFocusKeyByDepth = new HashMap();
    private final Map<View, ObjectAnimator> rowIconAnimators = new WeakHashMap();
    private int appliedScreenDepth = -1;
    private final Handler screenRefreshHandler = new Handler(Looper.getMainLooper());
    private final Runnable screenRefreshRunnable = new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda8
        @Override // java.lang.Runnable
        public final void run() {
            GboardPatchesSettingsActivity.this.refresh();
        }
    };
    private final Runnable deferredRenderRunnable = new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda9
        @Override // java.lang.Runnable
        public final void run() {
            GboardPatchesSettingsActivity.this.initializeFeaturesAndRenderSafely();
        }
    };
    private final ExecutorService screenBuildExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda10
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return GboardPatchesSettingsActivity.lambda$new$0(runnable);
        }
    });
    private final ExecutorService backgroundStateExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda11
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return GboardPatchesSettingsActivity.lambda$new$1(runnable);
        }
    });
    private final Object screenBuildLock = new Object();
    private int requestedScrollYOnNextScreenApply = 0;
    private volatile GboardPatchesSettingsContract.OfflineSpeechLanguages offlineSpeechLanguages = GboardPatchesSettingsContract.OfflineSpeechLanguages.loading();

    static /* synthetic */ Thread lambda$new$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "GboardPatchesScreenBuild");
        thread.setDaemon(true);
        return thread;
    }

    static /* synthetic */ Thread lambda$new$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "GboardPatchesBackgroundState");
        thread.setDaemon(true);
        return thread;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(GboardSettingsLocaleManager.wrapContext(context));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        setTheme(resolveActivityTheme());
        try {
            int identifier = getResources().getIdentifier("dynamicColorThemeOverlay", "attr", getPackageName());
            if (identifier != 0) {
                TypedValue typedValue = new TypedValue();
                if (getTheme().resolveAttribute(identifier, typedValue, true) && typedValue.data != 0) {
                    getTheme().applyStyle(typedValue.data, true);
                }
            }
        } catch (Throwable th) {
        }
        try {
            int identifier2 = getResources().getIdentifier("style_0x7f1504f7", "style", getPackageName());
            if (identifier2 != 0) {
                getTheme().applyStyle(identifier2, true);
            }
        } catch (Throwable th2) {
        }
        super.onCreate(bundle);
        try {
            scheduleRestartCrashRecoveryGuardRestore();
            this.palette = Palette.forContext(this, getResources().getConfiguration());
            this.features = Collections.emptyList();
            this.featuresInitialized = false;
            configureWindow();
            View buildContentView = buildContentView();
            setContentView(buildContentView);
            installWindowInsetsHandling(buildContentView);
            registerBackCallback();
        } catch (Throwable th3) {
            showFatalFallbackScreen("Failed to initialize patches settings activity", th3);
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        setRestartButtonPending(false);
        this.initialFeatureFromIntentHandled = false;
        scheduleDeferredRender();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.featureLifecycleEnabled = true;
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.resume()));
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.featureLifecycleEnabled = false;
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.pause()));
        cancelDeferredRender();
        cancelOfflineSpeechLanguageQuery();
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        this.featureLifecycleEnabled = false;
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.pause()));
        setRestartButtonPending(false);
        stopRowIconAnimations();
        cancelDeferredRender();
        cancelOfflineSpeechLanguageQuery();
        unregisterBackCallback();
        detachKeyboardPreviewSafely();
        this.screenBuildExecutor.shutdownNow();
        this.backgroundStateExecutor.shutdownNow();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (!navigateBack()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.FeatureHost
    public Context getContext() {
        return this;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host, com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.FeatureHost
    public void submit(GboardPatchesSettingsContract.Intent intent) {
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.featureIntent(intent)));
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.FeatureHost
    public GboardPatchesSettingsContract.OfflineSpeechLanguages getOfflineSpeechLanguages() {
        return this.offlineSpeechLanguages;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void refresh() {
        initializeFeaturesAndRenderSafely();
    }

    public void onManagedDialogShown() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(this));
        } else {
            applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.modalShown()));
        }
    }

    public void onManagedDialogDismissed() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runOnUiThread(new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(this));
        } else {
            applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.modalDismissed()));
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openFeature(GboardPatchesSettingsContract.Feature feature) {
        if (feature == null) {
            return;
        }
        this.scrollState.enterFeature(this.settingsOrchestrator.snapshot().getCurrent() == null, currentScrollY());
        requestScrollPositionOnNextScreenApply(0);
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.open(feature)));
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openTargetSettingsHeader(int i) {
        if (i == 0) {
            return;
        }
        String packageName = getPackageName();
        if (!isSupportedTargetPackage(packageName)) {
            showUnsupportedDeveloperOptionsPackageDialog(packageName, i);
        } else if (tryLaunchTargetSettingsHeader(packageName, i, false)) {
        } else {
            throw new ActivityNotFoundException("No supported Gboard Developer options entry is available");
        }
    }

    private boolean tryLaunchTargetSettingsHeader(String str, int i) {
        return tryLaunchTargetSettingsHeader(str, i, false);
    }

    private boolean tryLaunchTargetSettingsHeader(String str, int i, boolean z) {
        String targetPackageVersionName = targetPackageVersionName(str);
        if (!z && !isSupportedDeveloperOptionsTargetVersion(targetPackageVersionName)) {
            return false;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(str, GBOARD_SETTINGS_ACTIVITY_CLASS));
        intent.putExtra(ENTER_PREF_HEADER_EXTRA, i);
        try {
            startActivity(intent);
            return true;
        } catch (ActivityNotFoundException | SecurityException e) {
            return false;
        }
    }

    private void showUnsupportedDeveloperOptionsPackageDialog(final String str, final int i) {
        if (str == null) {
            str = BuildConfig.VERSION_NAME;
        }
        AlertDialog create = new AlertDialog.Builder(this).setTitle(C0070R.string.gboard_patches_developer_options_package_warning_title).setMessage(GboardSettingsText.format(this, C0070R.string.gboard_patches_developer_options_package_warning_message, str)).setNegativeButton(C0070R.string.gboard_patches_dialog_close, (DialogInterface.OnClickListener) null).setPositiveButton(C0070R.string.gboard_patches_developer_options_try_anyway, new DialogInterface.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda63
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                GboardPatchesSettingsActivity.this.lambda$showUnsupportedDeveloperOptionsPackageDialog$0(str, i, dialogInterface, i2);
            }
        }).create();
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda64
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showUnsupportedDeveloperOptionsPackageDialog$1(dialogInterface);
            }
        });
        try {
            create.show();
            onManagedDialogShown();
            tintDialogButtons(create);
        } catch (Throwable th) {
            Log.w(TAG, "Unable to show unsupported Gboard package warning", th);
            showDeveloperOptionsLaunchFailure(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showUnsupportedDeveloperOptionsPackageDialog$0(String str, int i, DialogInterface dialogInterface, int i2) {
        tryLaunchUnverifiedDeveloperOptions(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showUnsupportedDeveloperOptionsPackageDialog$1(DialogInterface dialogInterface) {
        onManagedDialogDismissed();
    }

    private void tryLaunchUnverifiedDeveloperOptions(String str, int i) {
        try {
            if (!tryLaunchTargetSettingsHeader(str, i, true)) {
                showDeveloperOptionsLaunchFailure(str);
            }
        } catch (Throwable th) {
            Log.w(TAG, "Unable to open Developer options for " + str, th);
            showDeveloperOptionsLaunchFailure(str);
        }
    }

    private void showDeveloperOptionsLaunchFailure(String str) {
        Toast.makeText(this, GboardSettingsText.format(this, C0070R.string.gboard_patches_developer_options_launch_failed, str), 1).show();
    }

    private String targetPackageVersionName(String str) {
        try {
            return getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (PackageManager.NameNotFoundException | SecurityException e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> targetSettingsPackages() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String packageName = getPackageName();
        if (packageName != null && !packageName.isEmpty()) {
            linkedHashSet.add(packageName);
        }
        linkedHashSet.add("com.google.android.inputmethod.latin");
        linkedHashSet.add(GBOARD_PACKAGE_REVERSED_DEV);
        return new ArrayList(linkedHashSet);
    }

    static boolean isSupportedDeveloperOptionsTargetVersion(String str) {
        return SUPPORTED_DEVELOPER_OPTIONS_TARGET_VERSION.equals(str) || "18.3.1.977415014-release-arm64-v8a".equals(str) || "18.4.1.985164140-release-arm64-v8a".equals(str) || "18.5.3.993608717-release-arm64-v8a".equals(str);
    }

    private static boolean isSupportedTargetPackage(String str) {
        return "com.google.android.inputmethod.latin".equals(str) || GBOARD_PACKAGE_REVERSED_DEV.equals(str) || (str != null && str.startsWith(GBOARD_PACKAGE_REVERSED_DEV));
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void showChoiceDialog(String str, String[] strArr, final String[] strArr2, String str2, final String str3, final Runnable runnable, final GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer) {
        final int resolveCheckedIndex = resolveCheckedIndex(strArr2, str2);
        final Runnable[] runnableArr = new Runnable[1];
        AlertDialog create = new AlertDialog.Builder(this).setTitle(str).setSingleChoiceItems(new ArrayAdapter<String>(this, this, 0, strArr) { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity.1
            final /* synthetic */ GboardPatchesSettingsActivity this$0;

            {
                this.this$0 = this;
            }

            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int i, View view, ViewGroup viewGroup) {
                AccessibleRow accessibleRow;
                RadioButton radioButton;
                TextView textView;
                if (view instanceof AccessibleRow) {
                    accessibleRow = (AccessibleRow) view;
                    radioButton = (RadioButton) accessibleRow.getChildAt(0);
                    textView = (TextView) accessibleRow.getChildAt(1);
                } else {
                    accessibleRow = new AccessibleRow(getContext());
                    accessibleRow.setOrientation(0);
                    accessibleRow.setGravity(16);
                    accessibleRow.setPadding(this.this$0.m9154dp(20), this.this$0.m9154dp(12), this.this$0.m9154dp(20), this.this$0.m9154dp(12));
                    accessibleRow.setMinimumHeight(this.this$0.m9154dp(48));
                    RadioButton radioButton2 = new RadioButton(getContext());
                    radioButton2.setClickable(false);
                    radioButton2.setFocusable(false);
                    accessibleRow.describeAs(radioButton2, RadioButton.class);
                    radioButton2.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{this.this$0.palette.accent, GboardPatchesSettingsActivity.blendAlpha(this.this$0.palette.textSecondary, 0.6f)}));
                    accessibleRow.addView(radioButton2, new LinearLayout.LayoutParams(-2, -2));
                    TextView textView2 = new TextView(getContext());
                    textView2.setTextSize(2, 16.0f);
                    textView2.setTextColor(this.this$0.palette.textPrimary);
                    textView2.setGravity(8388627);
                    textView2.setTextAlignment(5);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams.leftMargin = this.this$0.m9154dp(16);
                    layoutParams.setMarginStart(this.this$0.m9154dp(16));
                    textView2.setLayoutParams(layoutParams);
                    accessibleRow.addView(textView2);
                    radioButton = radioButton2;
                    textView = textView2;
                }
                textView.setText(getItem(i));
                radioButton.setChecked(i == resolveCheckedIndex);
                return accessibleRow;
            }
        }, resolveCheckedIndex, new DialogInterface.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda47
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                GboardPatchesSettingsActivity.this.lambda$showChoiceDialog$0(strArr2, runnableArr, str3, runnable, stringValueConsumer, dialogInterface, i);
            }
        }).setNegativeButton(text(C0070R.string.gboard_patches_dialog_cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda48
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showChoiceDialog$3(runnableArr, dialogInterface);
            }
        });
        try {
            create.show();
            onManagedDialogShown();
            tintDialogButtons(create);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to show choice dialog", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showChoiceDialog$0(String[] strArr, Runnable[] runnableArr, final String str, final Runnable runnable, final GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer, DialogInterface dialogInterface, int i) {
        if (i < 0 || i >= strArr.length) {
            return;
        }
        final String str2 = strArr[i];
        runnableArr[0] = new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda51
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$showChoiceDialog$1(str, runnable, str2, stringValueConsumer);
            }
        };
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showChoiceDialog$1(final String str, final Runnable runnable, final String str2, final GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer) {
        runSafely("handle choice dialog selection", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$showChoiceDialog$2(str, runnable, str2, stringValueConsumer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showChoiceDialog$2(String str, Runnable runnable, String str2, GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer) {
        if (str != null && runnable != null && str.equals(str2)) {
            runnable.run();
        } else {
            stringValueConsumer.accept(str2);
            renderCurrentScreenSafely();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showChoiceDialog$3(Runnable[] runnableArr, DialogInterface dialogInterface) {
        Runnable runnable = runnableArr[0];
        runnableArr[0] = null;
        onManagedDialogDismissed();
        if (runnable == null) {
            return;
        }
        postToDecorView(runnable);
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void showMultiChoiceDialog(String str, String[] strArr, final String[] strArr2, boolean[] zArr, String str2, final GboardPatchesSettingsContract.StringListConsumer stringListConsumer) {
        if (strArr == null || strArr2 == null || zArr == null || strArr.length != strArr2.length || strArr.length != zArr.length) {
            return;
        }
        if (stringListConsumer == null) {
            return;
        }
        final boolean[] zArr2 = (boolean[]) zArr.clone();
        final Runnable[] runnableArr = new Runnable[1];
        final AlertDialog create = new AlertDialog.Builder(this).setTitle(str).setMultiChoiceItems(strArr, zArr2, new DialogInterface.OnMultiChoiceClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda35
            @Override // android.content.DialogInterface.OnMultiChoiceClickListener
            public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
                GboardPatchesSettingsActivity.lambda$showMultiChoiceDialog$0(zArr2, dialogInterface, i, z);
            }
        }).setPositiveButton(str2, (DialogInterface.OnClickListener) null).setNegativeButton(text(C0070R.string.gboard_patches_dialog_cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda36
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showMultiChoiceDialog$1(create, strArr2, zArr2, runnableArr, stringListConsumer, dialogInterface);
            }
        });
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda37
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showMultiChoiceDialog$5(runnableArr, dialogInterface);
            }
        });
        try {
            create.show();
            onManagedDialogShown();
        } catch (Throwable th) {
            Log.w(TAG, "Failed to show multi-choice dialog", th);
        }
    }

    static /* synthetic */ void lambda$showMultiChoiceDialog$0(boolean[] zArr, DialogInterface dialogInterface, int i, boolean z) {
        if (i >= 0 && i < zArr.length) {
            zArr[i] = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMultiChoiceDialog$1(final AlertDialog alertDialog, final String[] strArr, final boolean[] zArr, final Runnable[] runnableArr, final GboardPatchesSettingsContract.StringListConsumer stringListConsumer, DialogInterface dialogInterface) {
        tintDialogButtons(alertDialog);
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda54
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$showMultiChoiceDialog$2(strArr, zArr, runnableArr, stringListConsumer, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMultiChoiceDialog$2(String[] strArr, boolean[] zArr, Runnable[] runnableArr, final GboardPatchesSettingsContract.StringListConsumer stringListConsumer, AlertDialog alertDialog, View view) {
        final ArrayList arrayList = new ArrayList();
        for (int i = 0; i < strArr.length; i++) {
            if (zArr[i]) {
                arrayList.add(strArr[i]);
            }
        }
        if (!arrayList.isEmpty()) {
            runnableArr[0] = new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda34
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$showMultiChoiceDialog$3(stringListConsumer, arrayList);
                }
            };
            alertDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMultiChoiceDialog$3(final GboardPatchesSettingsContract.StringListConsumer stringListConsumer, final List list) {
        runSafely("handle multi-choice dialog selection", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda66
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsContract.StringListConsumer.this.accept(list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMultiChoiceDialog$5(Runnable[] runnableArr, DialogInterface dialogInterface) {
        Runnable runnable = runnableArr[0];
        runnableArr[0] = null;
        onManagedDialogDismissed();
        if (runnable != null) {
            postToDecorView(runnable);
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void showPositiveIntegerDialog(String str, String str2, int i, final GboardPatchesSettingsContract.PositiveIntegerConsumer positiveIntegerConsumer) {
        final EditText editText = new EditText(this);
        editText.setInputType(2);
        editText.setHint(str2);
        editText.setText(Integer.toString(i));
        editText.setSelectAllOnFocus(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m9154dp(24), m9154dp(8), m9154dp(24), 0);
        linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        final AlertDialog create = new AlertDialog.Builder(this).setTitle(str).setView(linearLayout).setPositiveButton(text(C0070R.string.gboard_patches_dialog_save), (DialogInterface.OnClickListener) null).setNegativeButton(text(C0070R.string.gboard_patches_dialog_cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda49
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showPositiveIntegerDialog$0(create, editText, positiveIntegerConsumer, dialogInterface);
            }
        });
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda50
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showPositiveIntegerDialog$2(dialogInterface);
            }
        });
        try {
            create.show();
            onManagedDialogShown();
            editText.requestFocus();
            editText.setSelection(editText.getText().length());
        } catch (Throwable th) {
            Log.w(TAG, "Failed to show positive integer dialog", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPositiveIntegerDialog$0(final AlertDialog alertDialog, final EditText editText, final GboardPatchesSettingsContract.PositiveIntegerConsumer positiveIntegerConsumer, DialogInterface dialogInterface) {
        tintDialogButtons(alertDialog);
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$showPositiveIntegerDialog$1(editText, positiveIntegerConsumer, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPositiveIntegerDialog$1(EditText editText, GboardPatchesSettingsContract.PositiveIntegerConsumer positiveIntegerConsumer, AlertDialog alertDialog, View view) {
        int parsePositiveInteger = parsePositiveInteger(editText.getText().toString());
        if (parsePositiveInteger <= 0) {
            editText.setError(text(C0070R.string.gboard_patches_dialog_error_positive));
            return;
        }
        try {
            positiveIntegerConsumer.accept(parsePositiveInteger);
            alertDialog.dismiss();
            renderCurrentScreenSafely();
        } catch (IllegalArgumentException e) {
            editText.setError(e.getMessage());
        } catch (Throwable th) {
            Log.w(TAG, "Failed to persist positive integer setting", th);
            editText.setError(text(C0070R.string.gboard_patches_dialog_error_save_failed));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPositiveIntegerDialog$2(DialogInterface dialogInterface) {
        onManagedDialogDismissed();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void showTextInputDialog(String str, String str2, String str3, final GboardPatchesSettingsContract.TextValueConsumer textValueConsumer) {
        final EditText editText = new EditText(this);
        editText.setInputType(524289);
        editText.setHint(str2);
        if (str3 == null) {
            str3 = BuildConfig.VERSION_NAME;
        }
        editText.setText(str3);
        editText.setSelectAllOnFocus(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m9154dp(24), m9154dp(8), m9154dp(24), 0);
        linearLayout.addView(editText, new LinearLayout.LayoutParams(-1, -2));
        final AlertDialog create = new AlertDialog.Builder(this).setTitle(str).setView(linearLayout).setPositiveButton(text(C0070R.string.gboard_patches_dialog_save), (DialogInterface.OnClickListener) null).setNegativeButton(text(C0070R.string.gboard_patches_dialog_cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda41
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showTextInputDialog$0(create, textValueConsumer, editText, dialogInterface);
            }
        });
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda42
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showTextInputDialog$2(dialogInterface);
            }
        });
        try {
            create.show();
            onManagedDialogShown();
            editText.requestFocus();
            editText.setSelection(editText.getText().length());
        } catch (Throwable th) {
            Log.w(TAG, "Failed to show text input dialog", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTextInputDialog$0(final AlertDialog alertDialog, final GboardPatchesSettingsContract.TextValueConsumer textValueConsumer, final EditText editText, DialogInterface dialogInterface) {
        tintDialogButtons(alertDialog);
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda62
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$showTextInputDialog$1(textValueConsumer, editText, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTextInputDialog$1(GboardPatchesSettingsContract.TextValueConsumer textValueConsumer, EditText editText, AlertDialog alertDialog, View view) {
        try {
            textValueConsumer.accept(editText.getText() == null ? BuildConfig.VERSION_NAME : editText.getText().toString());
            alertDialog.dismiss();
            renderCurrentScreenSafely();
        } catch (IllegalArgumentException e) {
            editText.setError(e.getMessage());
        } catch (Throwable th) {
            Log.w(TAG, "Failed to persist text setting", th);
            editText.setError(text(C0070R.string.gboard_patches_dialog_error_save_failed));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showTextInputDialog$2(DialogInterface dialogInterface) {
        onManagedDialogDismissed();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    /* renamed from: showPreviewDialog, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$createRowView$1(GboardPatchesSettingsContract.PreviewSpec previewSpec) {
        ScrollView scrollView = new ScrollView(this);
        boolean z = true;
        scrollView.setFillViewport(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(m9154dp(24), m9154dp(8), m9154dp(24), 0);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        String message = previewSpec.getMessage();
        if (message != null && !message.isEmpty()) {
            TextView textView = new TextView(this);
            textView.setText(message);
            textView.setTextColor(this.palette.textSecondary);
            textView.setTextSize(2, 14.0f);
            textView.setLineSpacing(0.0f, 1.1f);
            textView.setGravity(8388611);
            textView.setTextAlignment(5);
            linearLayout.addView(textView);
        }
        List<GboardPatchesSettingsContract.PreviewMedia> mediaItems = previewSpec.getMediaItems();
        final ArrayList arrayList = new ArrayList();
        int i = 16;
        int i2 = 12;
        if (!(previewSpec.getLayout() == GboardPatchesSettingsContract.PreviewLayout.SIDE_BY_SIDE) || mediaItems.size() <= 1) {
            Iterator<GboardPatchesSettingsContract.PreviewMedia> it = mediaItems.iterator();
            while (it.hasNext()) {
                View buildPreviewMediaCard = buildPreviewMediaCard(previewSpec.getTitle(), it.next(), false, arrayList);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = z ? m9154dp(16) : m9154dp(12);
                buildPreviewMediaCard.setLayoutParams(layoutParams);
                linearLayout.addView(buildPreviewMediaCard);
                z = false;
            }
        } else {
            int i3 = 0;
            while (i3 < mediaItems.size()) {
                LinearLayout linearLayout2 = new LinearLayout(this);
                linearLayout2.setOrientation(0);
                linearLayout2.setBaselineAligned(false);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = i3 == 0 ? m9154dp(i) : m9154dp(i2);
                linearLayout2.setLayoutParams(layoutParams2);
                View buildPreviewMediaCard2 = buildPreviewMediaCard(previewSpec.getTitle(), mediaItems.get(i3), true, arrayList);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams3.rightMargin = m9154dp(6);
                linearLayout2.addView(buildPreviewMediaCard2, layoutParams3);
                int i4 = i3 + 1;
                if (i4 < mediaItems.size()) {
                    View buildPreviewMediaCard3 = buildPreviewMediaCard(previewSpec.getTitle(), mediaItems.get(i4), true, arrayList);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2, 1.0f);
                    layoutParams4.leftMargin = m9154dp(6);
                    linearLayout2.addView(buildPreviewMediaCard3, layoutParams4);
                } else {
                    linearLayout2.addView(new View(this), new LinearLayout.LayoutParams(0, 0, 1.0f));
                }
                linearLayout.addView(linearLayout2);
                i3 += 2;
                i = 16;
                i2 = 12;
            }
        }
        scrollView.addView(linearLayout);
        AlertDialog create = new AlertDialog.Builder(this).setTitle(previewSpec.getTitle()).setView(scrollView).setPositiveButton(text(C0070R.string.gboard_patches_dialog_close), (DialogInterface.OnClickListener) null).create();
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda60
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showPreviewDialog$0(arrayList, dialogInterface);
            }
        });
        try {
            create.show();
            onManagedDialogShown();
            tintDialogButtons(create);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to show preview dialog", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPreviewDialog$0(List list, DialogInterface dialogInterface) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((VideoView) it.next()).stopPlayback();
            } catch (Throwable th) {
                Log.w(TAG, "Failed to stop preview video playback", th);
            }
        }
        onManagedDialogDismissed();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    /* renamed from: showManagedDialog, reason: merged with bridge method [inline-methods] */
    public void lambda$showManagedDialog$0(final GboardPatchesSettingsContract.ManagedDialogAction managedDialogAction) {
        if (managedDialogAction == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda40
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$showManagedDialog$0(managedDialogAction);
                }
            });
            return;
        }
        Throwable run = GboardManagedDialogRunner.run(managedDialogAction, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(this), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(this));
        if (run != null) {
            Log.w(TAG, "Failed to show managed settings dialog", run);
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void createTextDocument(String str, String str2, String str3, Runnable runnable) {
        if (str3 == null) {
            str3 = BuildConfig.VERSION_NAME;
        }
        this.pendingTextDocumentWrite = new PendingTextDocumentWrite(str3, runnable);
        Intent intent = new Intent("android.intent.action.CREATE_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.addFlags(2);
        intent.setType(normalizeMimeType(str2));
        if (str != null && !str.trim().isEmpty()) {
            intent.putExtra("android.intent.extra.TITLE", str.trim());
        }
        try {
            startActivityForResult(intent, REQUEST_CREATE_TEXT_DOCUMENT);
        } catch (ActivityNotFoundException e) {
            this.pendingTextDocumentWrite = null;
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        } catch (Throwable th) {
            this.pendingTextDocumentWrite = null;
            Log.w(TAG, "Failed to launch document create picker", th);
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openTextDocument(String[] strArr, GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer) {
        String str;
        if (stringValueConsumer == null) {
            return;
        }
        this.pendingTextDocumentReader = stringValueConsumer;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.addFlags(1);
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
        String[] normalizeMimeTypes = normalizeMimeTypes(strArr);
        if (normalizeMimeTypes.length == 1) {
            str = normalizeMimeTypes[0];
        } else {
            str = "*/*";
        }
        intent.setType(str);
        if (normalizeMimeTypes.length > 1) {
            intent.putExtra("android.intent.extra.MIME_TYPES", normalizeMimeTypes);
        }
        try {
            startActivityForResult(intent, REQUEST_OPEN_TEXT_DOCUMENT);
        } catch (ActivityNotFoundException e) {
            this.pendingTextDocumentReader = null;
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        } catch (Throwable th) {
            this.pendingTextDocumentReader = null;
            Log.w(TAG, "Failed to launch document open picker", th);
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void createBinaryDocument(String str, String str2, byte[] bArr, Runnable runnable) {
        this.pendingBinaryDocumentWrite = new PendingBinaryDocumentWrite(bArr == null ? new byte[0] : (byte[]) bArr.clone(), runnable);
        Intent type = new Intent("android.intent.action.CREATE_DOCUMENT").addCategory("android.intent.category.OPENABLE").addFlags(2).setType(normalizeMimeType(str2));
        if (str != null && !GboardPatchesSettingsActivity$$ExternalSyntheticBackport0.m9155m(str)) {
            type.putExtra("android.intent.extra.TITLE", str.trim());
        }
        try {
            startActivityForResult(type, REQUEST_CREATE_BINARY_DOCUMENT);
        } catch (Throwable th) {
            this.pendingBinaryDocumentWrite = null;
            Log.w(TAG, "Failed to launch binary document create picker", th);
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openBinaryDocument(String[] strArr, GboardPatchesSettingsContract.BinaryDocumentConsumer binaryDocumentConsumer) {
        if (binaryDocumentConsumer == null) {
            return;
        }
        this.pendingBinaryDocumentReader = binaryDocumentConsumer;
        String[] normalizeMimeTypes = normalizeMimeTypes(strArr);
        Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").addCategory("android.intent.category.OPENABLE").addFlags(1).putExtra("android.intent.extra.ALLOW_MULTIPLE", false).setType(normalizeMimeTypes.length == 1 ? normalizeMimeTypes[0] : "*/*");
        if (normalizeMimeTypes.length > 1) {
            type.putExtra("android.intent.extra.MIME_TYPES", normalizeMimeTypes);
        }
        try {
            startActivityForResult(type, REQUEST_OPEN_BINARY_DOCUMENT);
        } catch (Throwable th) {
            this.pendingBinaryDocumentReader = null;
            Log.w(TAG, "Failed to launch binary document open picker", th);
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void requestTargetRestart() {
        requestGboardRestart();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openDocumentTree(String str, GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer) {
        if (stringValueConsumer == null) {
            return;
        }
        this.pendingDocumentTreeConsumer = stringValueConsumer;
        Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        intent.addFlags(195);
        if (str != null && str.startsWith("content://")) {
            try {
                intent.putExtra("android.provider.extra.INITIAL_URI", Uri.parse(str));
            } catch (Throwable th) {
            }
        }
        try {
            startActivityForResult(intent, REQUEST_OPEN_DOCUMENT_TREE);
        } catch (ActivityNotFoundException e) {
            this.pendingDocumentTreeConsumer = null;
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        } catch (Throwable th2) {
            this.pendingDocumentTreeConsumer = null;
            Log.w(TAG, "Failed to launch document tree picker", th2);
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    /* renamed from: requestRuntimePermission, reason: merged with bridge method [inline-methods] */
    public void lambda$requestRuntimePermission$0(final String str, final GboardPatchesSettingsContract.BooleanValueConsumer booleanValueConsumer) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda46
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$requestRuntimePermission$0(str, booleanValueConsumer);
                }
            });
            return;
        }
        if (str == null || GboardPatchesSettingsActivity$$ExternalSyntheticBackport0.m9155m(str) || booleanValueConsumer == null) {
            return;
        }
        if (checkSelfPermission(str) == 0) {
            booleanValueConsumer.accept(true);
            return;
        }
        if (this.pendingPermissionConsumer != null) {
            booleanValueConsumer.accept(false);
            return;
        }
        this.pendingPermissionConsumer = booleanValueConsumer;
        try {
            requestPermissions(new String[]{str}, REQUEST_RUNTIME_PERMISSION);
        } catch (Throwable th) {
            this.pendingPermissionConsumer = null;
            Log.w(TAG, "Failed to request runtime permission " + str, th);
            booleanValueConsumer.accept(false);
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    /* renamed from: openAllFilesAccessSettings, reason: merged with bridge method [inline-methods] */
    public void lambda$openAllFilesAccessSettings$0(final String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda77
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$openAllFilesAccessSettings$0(str);
                }
            });
            return;
        }
        try {
            startActivity(new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION").setData(Uri.parse("package:" + getPackageName())));
        } catch (ActivityNotFoundException e) {
            try {
                startActivity(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"));
            } catch (Throwable th) {
                Log.w(TAG, "Failed to launch all files access settings", th);
                if (str == null) {
                    str = BuildConfig.VERSION_NAME;
                }
                Toast.makeText(this, str, 1).show();
            }
        } catch (Throwable th2) {
            Log.w(TAG, "Failed to launch app all files access settings", th2);
            if (str == null) {
                str = BuildConfig.VERSION_NAME;
            }
            Toast.makeText(this, str, 1).show();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    /* renamed from: openBatteryOptimizationSettings, reason: merged with bridge method [inline-methods] */
    public void lambda$openBatteryOptimizationSettings$0(final String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$openBatteryOptimizationSettings$0(str);
                }
            });
            return;
        }
        try {
            startActivity(new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS").setData(Uri.parse("package:" + getPackageName())));
        } catch (ActivityNotFoundException e) {
            openBatteryOptimizationSettingsFallback(str);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to launch app battery optimization settings", th);
            openBatteryOptimizationSettingsFallback(str);
        }
    }

    private void openBatteryOptimizationSettingsFallback(String str) {
        try {
            startActivity(new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS"));
        } catch (Throwable th) {
            Log.w(TAG, "Failed to launch battery optimization settings", th);
            if (str == null) {
                str = BuildConfig.VERSION_NAME;
            }
            Toast.makeText(this, str, 1).show();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    /* renamed from: showMessage, reason: merged with bridge method [inline-methods] */
    public void lambda$showMessage$0(final String str) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda38
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$showMessage$0(str);
                }
            });
            return;
        }
        if (str == null) {
            str = BuildConfig.VERSION_NAME;
        }
        Toast.makeText(this, str, 1).show();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == REQUEST_CREATE_TEXT_DOCUMENT) {
            handleCreateTextDocumentResult(i2, intent);
            return;
        }
        if (i == REQUEST_OPEN_TEXT_DOCUMENT) {
            handleOpenTextDocumentResult(i2, intent);
            return;
        }
        if (i == REQUEST_OPEN_DOCUMENT_TREE) {
            handleOpenDocumentTreeResult(i2, intent);
        } else if (i == REQUEST_CREATE_BINARY_DOCUMENT) {
            handleCreateBinaryDocumentResult(i2, intent);
        } else if (i == REQUEST_OPEN_BINARY_DOCUMENT) {
            handleOpenBinaryDocumentResult(i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != REQUEST_RUNTIME_PERMISSION) {
            return;
        }
        GboardPatchesSettingsContract.BooleanValueConsumer booleanValueConsumer = this.pendingPermissionConsumer;
        this.pendingPermissionConsumer = null;
        if (booleanValueConsumer != null) {
            boolean z = false;
            if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
                z = true;
            }
            booleanValueConsumer.accept(z);
        }
    }

    private View buildPreviewMediaCard(String str, GboardPatchesSettingsContract.PreviewMedia previewMedia, boolean z, List<VideoView> list) {
        View view;
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.setBackground(buildCardDrawable(this.palette.surfaceAlt, this.palette.surfaceStroke, m9154dp(24)));
        linearLayout.setPadding(z ? m9154dp(10) : m9154dp(16), z ? m9154dp(12) : m9154dp(16), z ? m9154dp(10) : m9154dp(16), z ? m9154dp(12) : m9154dp(16));
        if (previewMedia instanceof GboardPatchesSettingsContract.PreviewImage) {
            view = buildPreviewImageView(str, (GboardPatchesSettingsContract.PreviewImage) previewMedia, z);
        } else if (!(previewMedia instanceof GboardPatchesSettingsContract.PreviewVideo)) {
            view = null;
        } else {
            view = buildPreviewVideoView(str, (GboardPatchesSettingsContract.PreviewVideo) previewMedia, z, list);
        }
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                linearLayout.addView(view, layoutParams);
            } else {
                linearLayout.addView(view, new LinearLayout.LayoutParams(-1, -2));
            }
        } else {
            TextView textView = new TextView(this);
            textView.setText(text(C0070R.string.gboard_patches_preview_load_failed));
            textView.setTextColor(this.palette.textSecondary);
            textView.setTextSize(2, 13.0f);
            linearLayout.addView(textView);
        }
        String caption = previewMedia.getCaption();
        if (caption != null && !caption.isEmpty()) {
            TextView textView2 = new TextView(this);
            textView2.setText(caption);
            textView2.setTextColor(this.palette.textPrimary);
            textView2.setTextSize(2, z ? 12.0f : 13.0f);
            textView2.setTypeface(Typeface.DEFAULT_BOLD);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.topMargin = z ? m9154dp(8) : m9154dp(12);
            textView2.setLayoutParams(layoutParams2);
            textView2.setGravity(1);
            linearLayout.addView(textView2);
        }
        return linearLayout;
    }

    private View buildPreviewImageView(String str, GboardPatchesSettingsContract.PreviewImage previewImage, boolean z) {
        Bitmap decodePreviewBitmap = decodePreviewBitmap(previewImage.getAssetPath());
        if (decodePreviewBitmap == null) {
            return null;
        }
        ImageView imageView = new ImageView(this);
        imageView.setAdjustViewBounds(true);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setMaxHeight(m9154dp(z ? 220 : 420));
        imageView.setImageBitmap(decodePreviewBitmap);
        imageView.setContentDescription(str);
        return imageView;
    }

    private View buildPreviewVideoView(String str, final GboardPatchesSettingsContract.PreviewVideo previewVideo, final boolean z, List<VideoView> list) {
        Uri resolvePreviewVideoUri = resolvePreviewVideoUri(previewVideo);
        if (resolvePreviewVideoUri == null) {
            return null;
        }
        final FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setForegroundGravity(17);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, m9154dp(z ? 220 : 420)));
        final VideoView videoView = new VideoView(this);
        videoView.setVideoURI(resolvePreviewVideoUri);
        videoView.setContentDescription(str);
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda26
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) {
                GboardPatchesSettingsActivity.this.lambda$buildPreviewVideoView$0(videoView, frameLayout, z, mediaPlayer);
            }
        });
        videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda27
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                boolean lambda$buildPreviewVideoView$1;
                lambda$buildPreviewVideoView$1 = GboardPatchesSettingsActivity.this.lambda$buildPreviewVideoView$1(previewVideo, frameLayout, mediaPlayer, i, i2);
                return lambda$buildPreviewVideoView$1;
            }
        });
        frameLayout.addView(videoView, new FrameLayout.LayoutParams(-1, -1));
        list.add(videoView);
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$buildPreviewVideoView$1(GboardPatchesSettingsContract.PreviewVideo previewVideo, final FrameLayout frameLayout, MediaPlayer mediaPlayer, int i, int i2) {
        Log.w(TAG, "Failed to prepare preview video asset: " + previewVideo.getAssetPath() + ", what=" + i + ", extra=" + i2);
        frameLayout.post(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$buildPreviewVideoView$2(frameLayout);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: preparePreviewVideo, reason: merged with bridge method [inline-methods] */
    public void lambda$buildPreviewVideoView$0(MediaPlayer mediaPlayer, VideoView videoView, FrameLayout frameLayout, boolean z) {
        try {
            mediaPlayer.setVolume(0.0f, 0.0f);
            mediaPlayer.setLooping(true);
            updatePreviewVideoContainerHeight(frameLayout, mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight(), z);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to configure preview video playback", th);
        }
        try {
            videoView.start();
        } catch (Throwable th2) {
            Log.w(TAG, "Failed to start preview video playback", th2);
        }
    }

    private void updatePreviewVideoContainerHeight(final FrameLayout frameLayout, final int i, final int i2, boolean z) {
        if (frameLayout == null || i <= 0 || i2 <= 0) {
            return;
        }
        final int m9154dp = m9154dp(z ? 220 : 420);
        final int m9154dp2 = m9154dp(z ? 96 : 140);
        frameLayout.post(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.lambda$updatePreviewVideoContainerHeight$0(frameLayout, i2, i, m9154dp2, m9154dp);
            }
        });
    }

    static /* synthetic */ void lambda$updatePreviewVideoContainerHeight$0(FrameLayout frameLayout, int i, int i2, int i3, int i4) {
        int width = frameLayout.getWidth();
        if (width <= 0) {
            return;
        }
        int max = Math.max(i3, Math.min(i4, Math.round(width * (i / i2))));
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null || layoutParams.height == max) {
            return;
        }
        layoutParams.height = max;
        frameLayout.setLayoutParams(layoutParams);
    }

    private Bitmap decodePreviewBitmap(String str) {
        try {
            InputStream open = getAssets().open(str);
            try {
                Bitmap decodeStream = BitmapFactory.decodeStream(open);
                if (open != null) {
                    open.close();
                }
                return decodeStream;
            } finally {
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to load preview asset: " + str, th);
            return null;
        }
    }

    private Uri resolvePreviewVideoUri(GboardPatchesSettingsContract.PreviewVideo previewVideo) {
        if (previewVideo == null) {
            return null;
        }
        return resolvePreviewVideoAssetUri(previewVideo.getAssetPath());
    }

    private Uri resolvePreviewVideoAssetUri(String str) {
        File materializePreviewVideoAsset;
        if (str == null || str.isEmpty() || (materializePreviewVideoAsset = materializePreviewVideoAsset(str)) == null) {
            return null;
        }
        return Uri.fromFile(materializePreviewVideoAsset);
    }

    private File materializePreviewVideoAsset(String str) {
        try {
            InputStream open = getAssets().open(str);
            try {
                File file = new File(getCacheDir(), "preview-videos");
                if (!file.exists() && !file.mkdirs()) {
                    Log.w(TAG, "Failed to create preview video cache directory: " + file.getAbsolutePath());
                    if (open != null) {
                        open.close();
                    }
                    return null;
                }
                File file2 = new File(file, sanitizePreviewAssetFileName(str));
                FileOutputStream fileOutputStream = new FileOutputStream(file2, false);
                try {
                    byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
                    while (true) {
                        int read = open.read(bArr);
                        if (read < 0) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (open != null) {
                        open.close();
                    }
                    return file2;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to materialize preview video asset: " + str, th);
            return null;
        }
    }

    private static String sanitizePreviewAssetFileName(String str) {
        String replace = str.replace('\\', '/');
        int lastIndexOf = replace.lastIndexOf(47);
        if (lastIndexOf >= 0) {
            replace = replace.substring(lastIndexOf + 1);
        }
        if (replace.isEmpty()) {
            return "preview-video.mp4";
        }
        return replace;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: showPreviewVideoLoadError, reason: merged with bridge method [inline-methods] */
    public void lambda$buildPreviewVideoView$2(FrameLayout frameLayout) {
        if (frameLayout == null) {
            return;
        }
        frameLayout.removeAllViews();
        TextView textView = new TextView(this);
        textView.setText(text(C0070R.string.gboard_patches_preview_load_failed));
        textView.setTextColor(this.palette.textSecondary);
        textView.setTextSize(2, 13.0f);
        textView.setGravity(17);
        frameLayout.addView(textView, new FrameLayout.LayoutParams(-1, -2, 17));
    }

    private void handleCreateTextDocumentResult(int i, Intent intent) {
        PendingTextDocumentWrite pendingTextDocumentWrite = this.pendingTextDocumentWrite;
        this.pendingTextDocumentWrite = null;
        if (i != -1 || intent == null || intent.getData() == null || pendingTextDocumentWrite == null) {
            return;
        }
        try {
            writeTextDocument(intent.getData(), pendingTextDocumentWrite.text);
            if (pendingTextDocumentWrite.completionAction != null) {
                pendingTextDocumentWrite.completionAction.run();
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to write selected document", th);
            Toast.makeText(this, DOCUMENT_WRITE_FAILED, 0).show();
        }
    }

    private void handleOpenTextDocumentResult(int i, Intent intent) {
        GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer = this.pendingTextDocumentReader;
        this.pendingTextDocumentReader = null;
        Uri selectedDocumentUri = selectedDocumentUri(intent);
        if (i != -1 || selectedDocumentUri == null || stringValueConsumer == null) {
            return;
        }
        try {
            stringValueConsumer.accept(readTextDocument(selectedDocumentUri));
        } catch (Throwable th) {
            Log.w(TAG, "Failed to read selected document", th);
            Toast.makeText(this, DOCUMENT_READ_FAILED, 0).show();
        }
    }

    private void handleCreateBinaryDocumentResult(int i, Intent intent) {
        PendingBinaryDocumentWrite pendingBinaryDocumentWrite = this.pendingBinaryDocumentWrite;
        this.pendingBinaryDocumentWrite = null;
        if (i != -1 || intent == null || intent.getData() == null || pendingBinaryDocumentWrite == null) {
            return;
        }
        try {
            OutputStream openOutputStream = getContentResolver().openOutputStream(intent.getData(), "wt");
            try {
                if (openOutputStream == null) {
                    throw new IOException("Content resolver returned null output stream");
                }
                openOutputStream.write(pendingBinaryDocumentWrite.data);
                openOutputStream.flush();
                if (pendingBinaryDocumentWrite.completionAction != null) {
                    pendingBinaryDocumentWrite.completionAction.run();
                }
                if (openOutputStream != null) {
                    openOutputStream.close();
                }
            } finally {
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to write selected binary document", th);
            Toast.makeText(this, DOCUMENT_WRITE_FAILED, 0).show();
        }
    }

    private void handleOpenBinaryDocumentResult(int i, Intent intent) {
        GboardPatchesSettingsContract.BinaryDocumentConsumer binaryDocumentConsumer = this.pendingBinaryDocumentReader;
        this.pendingBinaryDocumentReader = null;
        Uri selectedDocumentUri = selectedDocumentUri(intent);
        if (i != -1 || selectedDocumentUri == null || binaryDocumentConsumer == null) {
            return;
        }
        try {
            binaryDocumentConsumer.accept(new GboardPatchesSettingsContract.BinaryDocument(queryDisplayName(selectedDocumentUri), getContentResolver().getType(selectedDocumentUri), readBinaryDocument(selectedDocumentUri)));
        } catch (Throwable th) {
            Log.w(TAG, "Failed to read selected binary document", th);
            Toast.makeText(this, DOCUMENT_READ_FAILED, 0).show();
        }
    }

    private static Uri selectedDocumentUri(Intent intent) {
        ClipData.Item itemAt;
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        if (data != null) {
            return data;
        }
        ClipData clipData = intent.getClipData();
        if (clipData == null || clipData.getItemCount() == 0 || (itemAt = clipData.getItemAt(0)) == null) {
            return null;
        }
        return itemAt.getUri();
    }

    private String queryDisplayName(Uri uri) {
        Uri uri2;
        int columnIndex;
        try {
            uri2 = uri;
            try {
                Cursor query = getContentResolver().query(uri2, new String[]{"_display_name"}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst() && (columnIndex = query.getColumnIndex("_display_name")) >= 0) {
                            String string = query.getString(columnIndex);
                            if (query != null) {
                                query.close();
                            }
                            return string;
                        }
                    } finally {
                    }
                }
                if (query != null) {
                    query.close();
                }
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
            uri2 = uri;
        }
        return uri2.getLastPathSegment();
    }

    private byte[] readBinaryDocument(Uri uri) throws IOException {
        InputStream openInputStream = getContentResolver().openInputStream(uri);
        try {
            if (openInputStream == null) {
                throw new IOException("Content resolver returned null input stream");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[ConstantsKt.DEFAULT_BUFFER_SIZE];
            while (true) {
                int read = openInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (openInputStream != null) {
                openInputStream.close();
            }
            return byteArray;
        } catch (Throwable th) {
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void handleOpenDocumentTreeResult(int i, Intent intent) {
        GboardPatchesSettingsContract.StringValueConsumer stringValueConsumer = this.pendingDocumentTreeConsumer;
        this.pendingDocumentTreeConsumer = null;
        if (i != -1 || intent == null || intent.getData() == null || stringValueConsumer == null) {
            return;
        }
        Uri data = intent.getData();
        int flags = intent.getFlags() & 3;
        if ((flags & 1) == 0) {
            return;
        }
        try {
            getContentResolver().takePersistableUriPermission(data, flags);
            stringValueConsumer.accept(data.toString());
        } catch (Throwable th) {
            Log.w(TAG, "Failed to persist selected document tree", th);
            Toast.makeText(this, DOCUMENT_PICKER_FAILED, 0).show();
        }
    }

    private void writeTextDocument(Uri uri, String str) throws IOException {
        OutputStream openOutputStream = getContentResolver().openOutputStream(uri, "wt");
        try {
            if (openOutputStream == null) {
                throw new IOException("Content resolver returned null output stream.");
            }
            if (str == null) {
                str = BuildConfig.VERSION_NAME;
            }
            openOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            openOutputStream.flush();
            if (openOutputStream != null) {
                openOutputStream.close();
            }
        } catch (Throwable th) {
            if (openOutputStream != null) {
                try {
                    openOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private String readTextDocument(Uri uri) throws IOException {
        InputStream openInputStream = getContentResolver().openInputStream(uri);
        try {
            if (openInputStream == null) {
                throw new IOException("Content resolver returned null input stream.");
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[ConstantsKt.DEFAULT_BLOCK_SIZE];
            while (true) {
                int read = openInputStream.read(bArr);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            if (openInputStream != null) {
                openInputStream.close();
            }
            return byteArrayOutputStream2;
        } catch (Throwable th) {
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static String normalizeMimeType(String str) {
        if (str != null && !str.trim().isEmpty()) {
            return str.trim();
        }
        return DOCUMENT_TYPE_FALLBACK;
    }

    private static String[] normalizeMimeTypes(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return new String[]{DOCUMENT_TYPE_FALLBACK};
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (str != null && !str.trim().isEmpty()) {
                arrayList.add(str.trim());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(DOCUMENT_TYPE_FALLBACK);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private void configureWindow() {
        if (getActionBar() != null) {
            getActionBar().hide();
        }
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(this.palette.windowBackground));
        if (Build.VERSION.SDK_INT >= 30) {
            int i = 0;
            window.setDecorFitsSystemWindows(false);
            WindowInsetsController insetsController = window.getInsetsController();
            if (insetsController != null) {
                if (!((getResources().getConfiguration().uiMode & 48) == 32)) {
                    i = 8;
                }
                insetsController.setSystemBarsAppearance(i, 8);
            }
        }
        window.setStatusBarColor(this.palette.windowBackground);
        window.setNavigationBarColor(this.palette.windowBackground);
    }

    private int resolveActivityTheme() {
        try {
            int identifier = getResources().getIdentifier(Build.VERSION.SDK_INT >= 36 ? "style_0x7f150337" : "style_0x7f150336", "style", getPackageName());
            if (identifier == 0) {
                identifier = getResources().getIdentifier("style_0x7f150336", "style", getPackageName());
            }
            if (identifier == 0) {
                identifier = getResources().getIdentifier("style_0x7f150337", "style", getPackageName());
            }
            if (identifier != 0) {
                return identifier;
            }
        } catch (Throwable th) {
        }
        try {
            ActivityInfo activityInfo = getPackageManager().getActivityInfo(new ComponentName(this, GBOARD_SETTINGS_ACTIVITY_CLASS), 0);
            if (activityInfo.theme != 0) {
                return activityInfo.theme;
            }
        } catch (Throwable th2) {
        }
        try {
            ActivityInfo activityInfo2 = getPackageManager().getActivityInfo(getComponentName(), 0);
            if (activityInfo2.theme != 0) {
                return activityInfo2.theme;
            }
        } catch (Throwable th3) {
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return R.style.Theme.DeviceDefault.DayNight;
        }
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            return R.style.Theme.DeviceDefault.NoActionBar;
        }
        return R.style.Theme.DeviceDefault.Light.NoActionBar;
    }

    private View buildContentView() {
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setBackgroundColor(this.palette.windowBackground);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(linearLayout);
        linearLayout.addView(buildToolbar());
        this.contentScrollView = new ScrollView(this);
        this.contentScrollView.setClipToPadding(false);
        this.contentScrollView.setFillViewport(true);
        this.contentScrollView.setOverScrollMode(1);
        this.contentScrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.contentColumn = new LinearLayout(this);
        this.contentColumn.setOrientation(1);
        this.contentColumn.setGravity(8388611);
        this.contentColumn.setTextAlignment(5);
        this.contentColumn.setPadding(0, 0, 0, m9154dp(16));
        this.contentColumn.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.contentColumn.addView(buildHeaderCard());
        this.contentColumn.addView(buildPanelCard());
        this.contentScrollView.addView(this.contentColumn);
        linearLayout.addView(this.contentScrollView);
        this.screenActionContainer = new LinearLayout(this);
        this.screenActionContainer.setOrientation(1);
        this.screenActionContainer.setPadding(m9154dp(16), m9154dp(8), m9154dp(16), m9154dp(16));
        this.screenActionContainer.setVisibility(8);
        linearLayout.addView(this.screenActionContainer, new LinearLayout.LayoutParams(-1, -2));
        this.footerVersionView = new TextView(this);
        this.footerVersionView.setText("PixelBoard " + resolvePatchVersion());
        this.footerVersionView.setTextSize(2, 13.0f);
        this.footerVersionView.setTextColor(this.palette.textSecondary);
        this.footerVersionView.setGravity(17);
        this.footerVersionView.setPadding(0, m9154dp(12), 0, m9154dp(24));
        linearLayout.addView(this.footerVersionView, new LinearLayout.LayoutParams(-1, -2));
        this.keyboardPreviewController = new GboardKeyboardPreviewController(this, new Supplier() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda13
            @Override // java.util.function.Supplier
            public final Object get() {
                List targetSettingsPackages;
                targetSettingsPackages = GboardPatchesSettingsActivity.this.targetSettingsPackages();
                return targetSettingsPackages;
            }
        }, new GboardPatchesSettingsActivity$$ExternalSyntheticLambda14(this), new GboardPatchesSettingsActivity$$ExternalSyntheticLambda15(this), this.palette.accent, this.palette.windowBackground);
        this.keyboardPreviewController.attachTo(frameLayout);
        return frameLayout;
    }

    private String resolvePatchVersion() {
        try {
            if (!BuildConfig.PATCH_VERSION.trim().isEmpty()) {
                return BuildConfig.PATCH_VERSION.trim();
            }
        } catch (Throwable th) {
        }
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            if (packageInfo != null && packageInfo.versionName != null) {
                return packageInfo.versionName;
            }
            return "1.3.4";
        } catch (Throwable th2) {
            return "1.3.4";
        }
    }

    private View buildToolbar() {
        this.toolbarView = new FrameLayout(this);
        this.toolbarView.setBackgroundColor(this.palette.windowBackground);
        this.toolbarView.setLayoutParams(new LinearLayout.LayoutParams(-1, m9154dp(TOOLBAR_HEIGHT_DP)));
        View buildBackButton = buildBackButton();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(m9154dp(48), m9154dp(48), 8388627);
        layoutParams.leftMargin = m9154dp(4);
        layoutParams.setMarginStart(m9154dp(4));
        this.toolbarTitleView = new TextView(this);
        this.toolbarTitleView.setTextColor(this.palette.textPrimary);
        this.toolbarTitleView.setTextSize(2, 20.0f);
        this.toolbarTitleView.setTypeface(Typeface.create("sans-serif-medium", 0));
        this.toolbarTitleView.setSingleLine(true);
        this.toolbarTitleView.setEllipsize(TextUtils.TruncateAt.END);
        this.toolbarTitleView.setGravity(8388627);
        this.toolbarTitleView.setTextAlignment(5);
        if (Build.VERSION.SDK_INT >= 28) {
            this.toolbarTitleView.setAccessibilityHeading(true);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 8388627);
        layoutParams2.leftMargin = m9154dp(TOOLBAR_HEIGHT_DP);
        layoutParams2.rightMargin = m9154dp(TOOLBAR_HEIGHT_DP);
        layoutParams2.setMarginStart(m9154dp(TOOLBAR_HEIGHT_DP));
        layoutParams2.setMarginEnd(m9154dp(TOOLBAR_HEIGHT_DP));
        this.toolbarTitleView.setLayoutParams(layoutParams2);
        View buildRestartButton = buildRestartButton();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(m9154dp(48), m9154dp(48), 8388629);
        layoutParams3.rightMargin = m9154dp(4);
        layoutParams3.setMarginEnd(m9154dp(4));
        this.toolbarView.addView(this.toolbarTitleView);
        this.toolbarView.addView(buildBackButton, layoutParams);
        this.toolbarView.addView(buildRestartButton, layoutParams3);
        return this.toolbarView;
    }

    private View buildRestartButton() {
        String text = text(C0070R.string.gboard_patches_restart_action);
        this.restartButton = new View(this) { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity.2
            private final Paint paint = new Paint(1);
            private final Path path = new Path();

            {
                this.paint.setStyle(Paint.Style.STROKE);
                this.paint.setStrokeCap(Paint.Cap.ROUND);
                this.paint.setStrokeJoin(Paint.Join.ROUND);
                this.paint.setStrokeWidth(getResources().getDisplayMetrics().density * 1.8f);
            }

            @Override // android.view.View
            protected void onDraw(Canvas canvas) {
                super.onDraw(canvas);
                float f = getResources().getDisplayMetrics().density * 24.0f;
                float width = (getWidth() - f) / 2.0f;
                float height = (getHeight() - f) / 2.0f;
                float f2 = f / 24.0f;
                this.paint.setColor(GboardPatchesSettingsActivity.this.palette.accent);
                this.path.reset();
                this.path.moveTo((4.48f * f2) + width, (14.5f * f2) + height);
                float f3 = height + (20.0f * f2);
                float f4 = width + (12.25f * f2);
                this.path.cubicTo(width + (5.6f * f2), height + (17.7f * f2), width + (8.65f * f2), f3, f4, f3);
                float f5 = width + (16.8f * f2);
                float f6 = width + (20.5f * f2);
                this.path.cubicTo(f5, f3, f6, height + (16.3f * f2), f6, (11.75f * f2) + height);
                float f7 = height + (3.5f * f2);
                this.path.cubicTo(f6, height + (7.2f * f2), f5, f7, f4, f7);
                float f8 = width + (8.55f * f2);
                float f9 = width + (5.55f * f2);
                float f10 = height + (5.95f * f2);
                float f11 = 4.5f * f2;
                float f12 = width + f11;
                float f13 = f2 * 9.5f;
                float f14 = height + f13;
                this.path.cubicTo(f8, f7, f9, f10, f12, f14);
                canvas.drawPath(this.path, this.paint);
                this.path.reset();
                this.path.moveTo(f12, height + f11);
                this.path.lineTo(f12, f14);
                this.path.lineTo(width + f13, f14);
                canvas.drawPath(this.path, this.paint);
            }

            @Override // android.view.View
            public CharSequence getAccessibilityClassName() {
                return Button.class.getName();
            }
        };
        this.restartButton.setContentDescription(text);
        this.restartButton.setLayoutParams(new LinearLayout.LayoutParams(m9154dp(48), m9154dp(48)));
        this.restartButton.setBackground(buildRippleDrawable(m9154dp(24)));
        this.restartButton.setTooltipText(text);
        this.restartButton.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda76
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$buildRestartButton$1(view);
            }
        });
        return this.restartButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$buildRestartButton$0(View view) {
        showSafeToast(C0070R.string.gboard_patches_restart_action);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildRestartButton$1(View view) {
        requestGboardRestart();
    }

    private void scheduleRestartCrashRecoveryGuardRestore() {
        try {
            final Context applicationContext = getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this;
            }
            if (!this.screenRefreshHandler.postDelayed(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda65
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$scheduleRestartCrashRecoveryGuardRestore$0(applicationContext);
                }
            }, RESTART_CRASH_RECOVERY_RESTORE_DELAY_MS)) {
                Log.w(TAG, "Failed to schedule Gboard crash recovery cleanup restoration");
            }
        } catch (Throwable th) {
            try {
                Log.w(TAG, "Failed to defer Gboard crash recovery cleanup restoration", th);
            } catch (Throwable th2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: restoreRestartCrashRecoveryGuard, reason: merged with bridge method [inline-methods] */
    public void lambda$scheduleRestartCrashRecoveryGuardRestore$0(Context context) {
        try {
            if (!GboardRestartCrashRecoveryGuard.restoreIfPending(context)) {
                Log.w(TAG, "Failed to restore Gboard crash recovery cleanup setting");
            }
        } catch (Throwable th) {
            try {
                Log.w(TAG, "Failed to run Gboard crash recovery cleanup restoration", th);
            } catch (Throwable th2) {
            }
        }
    }

    private void requestGboardRestart() {
        try {
            GboardPatchesSettingsOrchestrator.State<GboardPatchesSettingsContract.Feature> snapshot = this.settingsOrchestrator.snapshot();
            final ArrayList<String> capture = GboardPatchesNavigationPath.capture(snapshot.getBackStack(), snapshot.getCurrent());
            final Context applicationContext = getApplicationContext();
            if (applicationContext == null) {
                applicationContext = this;
            }
            if (!GboardRestartCrashRecoveryGuard.prepare(applicationContext)) {
                handleRestartFailure("Failed to prepare safe Gboard restart", null);
                return;
            }
            setRestartButtonPending(true);
            if (!this.screenRefreshHandler.postDelayed(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda69
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$requestGboardRestart$0(applicationContext, capture);
                }
            }, RESTART_DELAY_MS)) {
                handleRestartFailure("Failed to schedule Gboard restart", null);
            }
        } catch (Throwable th) {
            handleRestartFailure("Failed to request Gboard restart", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: coldRestartGboard, reason: merged with bridge method [inline-methods] */
    public void lambda$requestGboardRestart$0(Context context, ArrayList<String> arrayList) {
        try {
            Intent makeRestartActivityTask = Intent.makeRestartActivityTask(new ComponentName(context, (Class<?>) GboardPatchesSettingsActivity.class));
            makeRestartActivityTask.putStringArrayListExtra(EXTRA_NAVIGATION_PATH, arrayList);
            makeRestartActivityTask.setPackage(context.getPackageName());
            context.startActivity(makeRestartActivityTask);
            System.exit(0);
        } catch (Throwable th) {
            handleRestartFailure("Failed to cold restart Gboard", th);
        }
    }

    private void setRestartButtonPending(boolean z) {
        if (!z) {
            try {
                stopRestartButtonAnimation();
            } catch (Throwable th) {
                try {
                    Log.w(TAG, "Failed to update Gboard restart action", th);
                    return;
                } catch (Throwable th2) {
                    return;
                }
            }
        }
        if (this.restartButton == null) {
            return;
        }
        this.restartButton.setEnabled(!z);
        this.restartButton.setAlpha(1.0f);
        String text = z ? text(C0070R.string.gboard_patches_restarting) : null;
        if (Build.VERSION.SDK_INT >= 30) {
            this.restartButton.setStateDescription(text);
        } else if (z) {
            this.restartButton.announceForAccessibility(text);
        }
        if (z) {
            startRestartButtonAnimation();
        }
    }

    private void startRestartButtonAnimation() {
        stopRestartButtonAnimation();
        if (this.restartButton == null) {
            return;
        }
        this.restartButtonAnimator = ObjectAnimator.ofFloat(this.restartButton, (Property<View, Float>) View.ROTATION, 0.0f, -360.0f);
        this.restartButtonAnimator.setDuration(RESTART_ICON_ROTATION_DURATION_MS);
        this.restartButtonAnimator.setInterpolator(new LinearInterpolator());
        this.restartButtonAnimator.setRepeatCount(-1);
        this.restartButtonAnimator.start();
    }

    private void stopRestartButtonAnimation() {
        if (this.restartButtonAnimator != null) {
            this.restartButtonAnimator.cancel();
            this.restartButtonAnimator = null;
        }
        if (this.restartButton != null) {
            this.restartButton.setRotation(0.0f);
        }
    }

    private void handleRestartFailure(String str, Throwable th) {
        try {
            if (!GboardRestartCrashRecoveryGuard.restoreIfPending(this)) {
                Log.w(TAG, "Failed to roll back Gboard restart guard");
            }
        } catch (Throwable th2) {
        }
        try {
            Log.w(TAG, str, th);
        } catch (Throwable th3) {
        }
        setRestartButtonPending(false);
        try {
            showRestartFailure();
        } catch (Throwable th4) {
            try {
                Log.w(TAG, "Failed to show Gboard restart error", th4);
            } catch (Throwable th5) {
            }
        }
    }

    private void showRestartFailure() {
        Toast.makeText(this, text(C0070R.string.gboard_patches_restart_failed), 1).show();
    }

    private View buildBackButton() {
        View view = new View(this) { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity.3
            private final Paint bgPaint = new Paint(1);
            private final Paint paint = new Paint(1);
            private final Path path = new Path();

            {
                this.bgPaint.setStyle(Paint.Style.FILL);
                this.paint.setStyle(Paint.Style.STROKE);
                this.paint.setStrokeCap(Paint.Cap.ROUND);
                this.paint.setStrokeJoin(Paint.Join.ROUND);
                this.paint.setStrokeWidth(getResources().getDisplayMetrics().density * 2.15f);
            }

            @Override // android.view.View
            protected void onDraw(Canvas canvas) {
                float f = getResources().getDisplayMetrics().density;
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                this.bgPaint.setColor(GboardPatchesSettingsActivity.this.palette.backButtonBackground);
                canvas.drawCircle(width, height, 20.0f * f, this.bgPaint);
                super.onDraw(canvas);
                float f2 = f * 24.0f;
                float width2 = (getWidth() - f2) / 2.0f;
                float height2 = (getHeight() - f2) / 2.0f;
                float f3 = f2 / 24.0f;
                this.paint.setColor(GboardPatchesSettingsActivity.this.palette.textPrimary);
                this.path.reset();
                float f4 = (12.0f * f3) + height2;
                this.path.moveTo((19.5f * f3) + width2, f4);
                float f5 = (7.8f * f3) + width2;
                this.path.lineTo(f5, f4);
                float f6 = width2 + (12.9f * f3);
                this.path.moveTo(f6, (7.0f * f3) + height2);
                this.path.lineTo(f5, f4);
                this.path.lineTo(f6, height2 + (f3 * 17.0f));
                boolean z = getResources().getConfiguration().getLayoutDirection() == 1;
                if (z) {
                    canvas.save();
                    canvas.scale(-1.0f, 1.0f, width, height);
                }
                canvas.drawPath(this.path, this.paint);
                if (z) {
                    canvas.restore();
                }
            }

            @Override // android.view.View
            public CharSequence getAccessibilityClassName() {
                return Button.class.getName();
            }
        };
        view.setContentDescription(text(C0070R.string.gboard_patches_navigate_up));
        view.setLayoutParams(new LinearLayout.LayoutParams(m9154dp(48), m9154dp(48)));
        view.setBackground(buildRippleDrawable(m9154dp(20)));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GboardPatchesSettingsActivity.this.lambda$buildBackButton$0(view2);
            }
        });
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildBackButton$0(View view) {
        goBackOrFinish();
    }

    private View buildHeaderCard() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(8388611);
        linearLayout.setTextAlignment(5);
        linearLayout.setBackground(buildCardDrawable(this.palette.surfaceAlt, this.palette.surfaceStroke, m9154dp(24)));
        linearLayout.setPadding(m9154dp(20), m9154dp(20), m9154dp(20), m9154dp(20));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setVisibility(8);
        this.headerBadgeView = new TextView(this);
        this.headerBadgeView.setAllCaps(true);
        this.headerBadgeView.setTextColor(this.palette.accent);
        this.headerBadgeView.setTypeface(Typeface.DEFAULT_BOLD);
        this.headerBadgeView.setTextSize(2, 12.0f);
        this.headerBadgeView.setGravity(8388611);
        this.headerBadgeView.setTextAlignment(5);
        this.headerTitleView = new TextView(this);
        this.headerTitleView.setTextColor(this.palette.textPrimary);
        this.headerTitleView.setTypeface(Typeface.DEFAULT_BOLD);
        this.headerTitleView.setTextSize(2, 24.0f);
        this.headerTitleView.setGravity(8388611);
        this.headerTitleView.setTextAlignment(5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m9154dp(8);
        this.headerTitleView.setLayoutParams(layoutParams);
        this.headerSummaryView = new TextView(this);
        this.headerSummaryView.setTextColor(this.palette.textSecondary);
        this.headerSummaryView.setTextSize(2, 14.0f);
        this.headerSummaryView.setLineSpacing(0.0f, 1.1f);
        this.headerSummaryView.setGravity(8388611);
        this.headerSummaryView.setTextAlignment(5);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = m9154dp(6);
        this.headerSummaryView.setLayoutParams(layoutParams2);
        linearLayout.addView(this.headerBadgeView);
        linearLayout.addView(this.headerTitleView);
        linearLayout.addView(this.headerSummaryView);
        return linearLayout;
    }

    private View buildPanelCard() {
        this.panelContainer = new LinearLayout(this);
        this.panelContainer.setOrientation(1);
        this.panelContainer.setBackground(null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = 0;
        this.panelContainer.setLayoutParams(layoutParams);
        this.panelContainer.setPadding(0, 0, 0, 0);
        return this.panelContainer;
    }

    private void goBackOrFinish() {
        if (navigateBack()) {
            finish();
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openExternalUrl(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(67108864);
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
        } catch (Throwable th) {
            Log.w(TAG, "Failed to open external URL: " + str, th);
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openSpeechRecognitionAndSynthesisStoreListing() {
        if (openGooglePlayListing("com.google.android.tts", SPEECH_SERVICES_PLAY_STORE_URL)) {
            return;
        }
        showSafeToast(C0070R.string.gboard_patches_advanced_voice_speech_services_open_failed);
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Host
    public void openLiveTranscribeLanguageManager() {
        Intent intent;
        try {
            intent = getPackageManager().getLaunchIntentForPackage(LIVE_TRANSCRIBE_PACKAGE_NAME);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to resolve Live Transcribe launcher", th);
            intent = null;
        }
        if (tryStartActivity(intent) || openGooglePlayListing(LIVE_TRANSCRIBE_PACKAGE_NAME, LIVE_TRANSCRIBE_PLAY_STORE_URL)) {
            return;
        }
        showSafeToast(C0070R.string.gboard_patches_advanced_voice_live_transcribe_open_failed);
    }

    private void showSafeToast(int i) {
        try {
            Toast.makeText(this, GboardSettingsText.get(this, i), 0).show();
        } catch (Throwable th) {
            try {
                Log.w(TAG, "Failed to show navigation error message", th);
            } catch (Throwable th2) {
            }
        }
    }

    private boolean openGooglePlayListing(String str, String str2) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
        intent.setPackage(PLAY_STORE_PACKAGE_NAME);
        if (tryStartActivity(intent)) {
            return true;
        }
        return tryStartActivity(new Intent("android.intent.action.VIEW", Uri.parse(str2)));
    }

    private boolean tryStartActivity(Intent intent) {
        if (intent == null) {
            return false;
        }
        try {
            startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            e = e;
            Log.w(TAG, "Activity navigation attempt failed: " + String.valueOf(intent), e);
            return false;
        } catch (SecurityException e2) {
            e = e2;
            Log.w(TAG, "Activity navigation attempt failed: " + String.valueOf(intent), e);
            return false;
        } catch (Throwable th) {
            Log.w(TAG, "Unexpected activity navigation failure: " + String.valueOf(intent), th);
            return false;
        }
    }

    private void refreshOfflineSpeechLanguagesForCurrentFeature() {
        GboardPatchesSettingsContract.Feature current = this.settingsOrchestrator.snapshot().getCurrent();
        if (current != null && current.requiresOfflineSpeechLanguages()) {
            queryOfflineSpeechLanguages();
            return;
        }
        this.offlineSpeechLanguageQueryGeneration++;
        cancelOfflineSpeechLanguageQueryTimeout();
        destroyOfflineSpeechRecognizer();
    }

    private void queryOfflineSpeechLanguages() {
        this.offlineSpeechLanguageQueryGeneration++;
        cancelOfflineSpeechLanguageQueryTimeout();
        destroyOfflineSpeechRecognizer();
        this.offlineSpeechLanguages = GboardPatchesSettingsContract.OfflineSpeechLanguages.loading();
        if (Build.VERSION.SDK_INT < 33) {
            this.offlineSpeechLanguages = GboardPatchesSettingsContract.OfflineSpeechLanguages.unsupported();
            renderCurrentScreenSafely();
            return;
        }
        final ComponentName componentName = new ComponentName("com.google.android.tts", SPEECH_SERVICES_RECOGNITION_SERVICE_CLASS_NAME);
        if (!isRecognitionServiceAvailable(componentName)) {
            this.offlineSpeechLanguages = GboardPatchesSettingsContract.OfflineSpeechLanguages.unavailable();
            renderCurrentScreenSafely();
            return;
        }
        final int i = this.offlineSpeechLanguageQueryGeneration;
        try {
            this.offlineSpeechRecognizer = SpeechRecognizer.createSpeechRecognizer(this, componentName);
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.PREFER_OFFLINE", true);
            this.offlineSpeechLanguageQueryTimeoutRunnable = new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda67
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$queryOfflineSpeechLanguages$0(i);
                }
            };
            this.screenRefreshHandler.postDelayed(this.offlineSpeechLanguageQueryTimeoutRunnable, OFFLINE_SPEECH_LANGUAGE_QUERY_TIMEOUT_MS);
            this.offlineSpeechRecognizer.checkRecognitionSupport(intent, getMainExecutor(), new RecognitionSupportCallback(this) { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity.4
                final /* synthetic */ GboardPatchesSettingsActivity this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.speech.RecognitionSupportCallback
                public void onSupportResult(RecognitionSupport recognitionSupport) {
                    List<String> installedOnDeviceLanguages;
                    if (i != this.this$0.offlineSpeechLanguageQueryGeneration) {
                        return;
                    }
                    if (recognitionSupport == null) {
                        installedOnDeviceLanguages = Collections.emptyList();
                    } else {
                        installedOnDeviceLanguages = recognitionSupport.getInstalledOnDeviceLanguages();
                    }
                    Log.i(GboardPatchesSettingsActivity.TAG, "Speech Services installed offline languages from " + componentName.flattenToShortString() + ": " + String.valueOf(installedOnDeviceLanguages));
                    this.this$0.completeOfflineSpeechLanguageQuery(i, GboardPatchesSettingsContract.OfflineSpeechLanguages.available(installedOnDeviceLanguages));
                }

                @Override // android.speech.RecognitionSupportCallback
                public void onError(int i2) {
                    if (i != this.this$0.offlineSpeechLanguageQueryGeneration) {
                        return;
                    }
                    Log.w(GboardPatchesSettingsActivity.TAG, "Speech Services recognition support callback reported error " + i2 + "; waiting for timeout or a later support result");
                }
            });
        } catch (Throwable th) {
            Log.w(TAG, "Failed to query installed on-device speech languages", th);
            completeOfflineSpeechLanguageQuery(i, GboardPatchesSettingsContract.OfflineSpeechLanguages.error());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$queryOfflineSpeechLanguages$0(int i) {
        if (i != this.offlineSpeechLanguageQueryGeneration) {
            return;
        }
        Log.w(TAG, "Speech Services recognition support query timed out");
        completeOfflineSpeechLanguageQuery(i, GboardPatchesSettingsContract.OfflineSpeechLanguages.error());
    }

    private boolean isRecognitionServiceAvailable(ComponentName componentName) {
        try {
            ServiceInfo serviceInfo = getPackageManager().getServiceInfo(componentName, 0);
            if (!serviceInfo.enabled || serviceInfo.applicationInfo == null) {
                return false;
            }
            return serviceInfo.applicationInfo.enabled;
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "Speech Services recognition service is unavailable: " + componentName.flattenToShortString());
            return false;
        } catch (Throwable th) {
            Log.w(TAG, "Failed to inspect Speech Services recognition service: " + componentName.flattenToShortString(), th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeOfflineSpeechLanguageQuery(int i, GboardPatchesSettingsContract.OfflineSpeechLanguages offlineSpeechLanguages) {
        if (i != this.offlineSpeechLanguageQueryGeneration) {
            return;
        }
        this.offlineSpeechLanguageQueryGeneration++;
        cancelOfflineSpeechLanguageQueryTimeout();
        this.offlineSpeechLanguages = offlineSpeechLanguages;
        destroyOfflineSpeechRecognizer();
        renderCurrentScreenSafely();
    }

    private void cancelOfflineSpeechLanguageQuery() {
        this.offlineSpeechLanguageQueryGeneration++;
        cancelOfflineSpeechLanguageQueryTimeout();
        destroyOfflineSpeechRecognizer();
    }

    private void cancelOfflineSpeechLanguageQueryTimeout() {
        if (this.offlineSpeechLanguageQueryTimeoutRunnable == null) {
            return;
        }
        this.screenRefreshHandler.removeCallbacks(this.offlineSpeechLanguageQueryTimeoutRunnable);
        this.offlineSpeechLanguageQueryTimeoutRunnable = null;
    }

    private void destroyOfflineSpeechRecognizer() {
        if (this.offlineSpeechRecognizer == null) {
            return;
        }
        try {
            this.offlineSpeechRecognizer.destroy();
        } finally {
            try {
            } finally {
            }
        }
    }

    private boolean navigateToRootIfNeeded() {
        return !navigateBack();
    }

    private boolean navigateBack() {
        if (this.standaloneFeatureMode) {
            return true;
        }
        GboardPatchesSettingsOrchestrator.State<GboardPatchesSettingsContract.Feature> snapshot = this.settingsOrchestrator.snapshot();
        if (snapshot.getCurrent() != null) {
            requestScrollPositionOnNextScreenApply(this.scrollState.leaveFeature(snapshot.getBackStack().isEmpty()));
        }
        return applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.back()));
    }

    private void registerBackCallback() {
        if (Build.VERSION.SDK_INT < 33) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.window.OnBackInvokedCallback");
            Class<?> cls2 = Class.forName("android.window.OnBackInvokedDispatcher");
            Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda1
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Object lambda$registerBackCallback$0;
                    lambda$registerBackCallback$0 = GboardPatchesSettingsActivity.this.lambda$registerBackCallback$0(obj, method, objArr);
                    return lambda$registerBackCallback$0;
                }
            });
            Object invoke = Activity.class.getMethod("getOnBackInvokedDispatcher", new Class[0]).invoke(this, new Object[0]);
            if (invoke != null) {
                cls2.getMethod("registerOnBackInvokedCallback", Integer.TYPE, cls).invoke(invoke, Integer.valueOf(cls2.getField("PRIORITY_DEFAULT").getInt(null)), newProxyInstance);
                this.backInvokedCallback = newProxyInstance;
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to register platform back callback", th);
            this.backInvokedCallback = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$registerBackCallback$0(Object obj, Method method, Object[] objArr) throws Throwable {
        Object obj2 = null;
        if (method.getDeclaringClass() == Object.class) {
            if ("hashCode".equals(method.getName())) {
                return Integer.valueOf(System.identityHashCode(obj));
            }
            if ("equals".equals(method.getName())) {
                if (objArr != null && objArr.length > 0) {
                    obj2 = objArr[0];
                }
                return Boolean.valueOf(obj == obj2);
            }
            if ("toString".equals(method.getName())) {
                return "GboardPatchesOnBackInvokedCallbackProxy";
            }
        }
        if ("onBackInvoked".equals(method.getName()) && !navigateToRootIfNeeded()) {
            finish();
        }
        return null;
    }

    private void unregisterBackCallback() {
        if (Build.VERSION.SDK_INT < 33 || this.backInvokedCallback == null) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.window.OnBackInvokedCallback");
            Class<?> cls2 = Class.forName("android.window.OnBackInvokedDispatcher");
            Object invoke = Activity.class.getMethod("getOnBackInvokedDispatcher", new Class[0]).invoke(this, new Object[0]);
            if (invoke != null) {
                cls2.getMethod("unregisterOnBackInvokedCallback", cls).invoke(invoke, this.backInvokedCallback);
            }
        } catch (Throwable th) {
            Log.w(TAG, "Failed to unregister platform back callback", th);
        }
        this.backInvokedCallback = null;
    }

    private void installWindowInsetsHandling(View view) {
        view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                WindowInsets lambda$installWindowInsetsHandling$0;
                lambda$installWindowInsetsHandling$0 = GboardPatchesSettingsActivity.this.lambda$installWindowInsetsHandling$0(view2, windowInsets);
                return lambda$installWindowInsetsHandling$0;
            }
        });
        view.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsets lambda$installWindowInsetsHandling$0(View view, WindowInsets windowInsets) {
        int contentBottomPadding;
        try {
            updateToolbarInsets(resolveTopInset(windowInsets));
            int resolveBottomInset = resolveBottomInset(windowInsets);
            if (this.contentScrollView != null) {
                if (this.keyboardPreviewController == null) {
                    contentBottomPadding = resolveBottomInset;
                } else {
                    contentBottomPadding = this.keyboardPreviewController.contentBottomPadding(resolveBottomInset);
                }
                this.contentScrollView.setPadding(0, 0, 0, contentBottomPadding);
            }
            if (this.screenActionContainer != null) {
                this.screenActionContainer.setPadding(m9154dp(16), m9154dp(8), m9154dp(16), m9154dp(16) + resolveBottomInset);
            }
            if (this.footerVersionView != null) {
                this.footerVersionView.setPadding(0, m9154dp(12), 0, m9154dp(24) + resolveBottomInset);
            }
            if (this.keyboardPreviewController != null) {
                this.keyboardPreviewController.updateSafeAreaInsets(resolveRightInset(windowInsets), resolveBottomInset);
            }
        } catch (Throwable th) {
            try {
                Log.w(TAG, "Failed to apply patches settings insets", th);
            } catch (Throwable th2) {
            }
        }
        return windowInsets;
    }

    private void scheduleDeferredRender() {
        if (this.settingsOrchestrator.snapshot().isFatal()) {
            return;
        }
        View decorView = this.panelContainer != null ? this.panelContainer : getWindow().getDecorView();
        if (decorView == null) {
            initializeFeaturesAndRenderSafely();
        } else {
            decorView.removeCallbacks(this.deferredRenderRunnable);
            decorView.post(this.deferredRenderRunnable);
        }
    }

    private void cancelDeferredRender() {
        View decorView = this.panelContainer != null ? this.panelContainer : getWindow().getDecorView();
        if (decorView != null) {
            decorView.removeCallbacks(this.deferredRenderRunnable);
        }
    }

    private void postToDecorView(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        View decorView = this.panelContainer != null ? this.panelContainer : getWindow().getDecorView();
        if (decorView == null) {
            runnable.run();
        } else {
            decorView.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initializeFeaturesAndRenderSafely() {
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.requestRender()));
    }

    private boolean applyOrchestration(GboardPatchesSettingsOrchestrator.Transition<GboardPatchesSettingsContract.Feature, GboardPatchesSettingsContract.Intent> transition) {
        boolean z = false;
        for (GboardPatchesSettingsOrchestrator.Effect<GboardPatchesSettingsContract.Feature, GboardPatchesSettingsContract.Intent> effect : transition.getEffects()) {
            switch (effect.getKind()) {
                case REQUEST_RENDER:
                    enqueueScreenBuild(effect.getGeneration());
                    break;
                case REFRESH_DEPENDENCIES:
                    refreshOfflineSpeechLanguagesForCurrentFeature();
                    break;
                case SCROLL_TO_TOP:
                    if (this.requestedScrollYOnNextScreenApply == -1) {
                        requestScrollPositionOnNextScreenApply(0);
                        break;
                    } else {
                        break;
                    }
                case SCHEDULE_REFRESH:
                    scheduleScreenRefresh(effect.getDelayMs());
                    break;
                case CANCEL_REFRESH:
                    cancelScheduledScreenRefresh();
                    break;
                case CANCEL_PENDING_RENDER:
                    cancelDeferredRender();
                    break;
                case EXECUTE_INTENT:
                    GboardPatchesSettingsContract.Intent payload = effect.getPayload();
                    if (payload != null) {
                        payload.apply(this);
                        break;
                    } else {
                        break;
                    }
                case EXIT:
                    z = true;
                    break;
            }
        }
        syncVisibleFeatureLifecycle();
        return z;
    }

    private void syncVisibleFeatureLifecycle() {
        GboardPatchesSettingsContract.Feature feature;
        if (this.featureLifecycleEnabled) {
            feature = this.settingsOrchestrator.snapshot().getCurrent();
        } else {
            feature = null;
        }
        if (feature == this.lifecycleVisibleFeature) {
            return;
        }
        GboardPatchesSettingsContract.Feature feature2 = this.lifecycleVisibleFeature;
        this.lifecycleVisibleFeature = feature;
        if (feature2 != null) {
            try {
                feature2.onHidden(this);
            } catch (Throwable th) {
                Log.w(TAG, "Failed to hide settings feature", th);
            }
        }
        if (feature != null) {
            try {
                feature.onVisible(this);
            } catch (Throwable th2) {
                Log.w(TAG, "Failed to show settings feature", th2);
            }
        }
    }

    private void enqueueScreenBuild(final int i) {
        try {
            this.screenBuildExecutor.execute(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda72
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$enqueueScreenBuild$0(i);
                }
            });
        } catch (RejectedExecutionException e) {
        }
    }

    private static boolean containsEffect(GboardPatchesSettingsOrchestrator.Transition<?, ?> transition, GboardPatchesSettingsOrchestrator.EffectKind effectKind) {
        Iterator<GboardPatchesSettingsOrchestrator.Effect<?, ?>> it = transition.getEffects().iterator();
        while (it.hasNext()) {
            if (it.next().getKind() == effectKind) {
                return true;
            }
        }
        return false;
    }

    private void ensureFeaturesInitialized() {
        if (this.featuresInitialized) {
            return;
        }
        synchronized (this.screenBuildLock) {
            if (this.featuresInitialized) {
                return;
            }
            try {
                this.features = GboardPatchesSettingsFeatureRegistry.features(this);
                this.featuresInitialized = true;
            } catch (Throwable th) {
                throw new IllegalStateException("Failed to resolve patches settings features", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: buildAndApplyCurrentScreen, reason: merged with bridge method [inline-methods] */
    public void lambda$enqueueScreenBuild$0(final int i) {
        final GboardPatchesSettingsContract.Feature feature;
        Throwable th;
        final GboardPatchesSettingsContract.Screen buildFeatureErrorScreen;
        if (this.settingsOrchestrator.snapshot().isFatal()) {
            return;
        }
        GboardPatchesSettingsContract.Feature current = this.settingsOrchestrator.snapshot().getCurrent();
        try {
            try {
                ensureFeaturesInitialized();
            } catch (IllegalStateException e) {
                runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda56
                    @Override // java.lang.Runnable
                    public final void run() {
                        GboardPatchesSettingsActivity.this.lambda$buildAndApplyCurrentScreen$0(i, e);
                    }
                });
                return;
            }
        } catch (Throwable th2) {
            feature = current;
            th = th2;
        }
        if (openInitialFeatureFromIntentIfNeeded()) {
            return;
        }
        feature = this.settingsOrchestrator.snapshot().getCurrent();
        try {
            if (feature == null) {
                buildFeatureErrorScreen = buildRootScreen();
            } else {
                buildFeatureErrorScreen = feature.buildScreen(this);
            }
        } catch (Throwable th3) {
            th = th3;
            Log.w(TAG, "Failed to render settings screen", th);
            buildFeatureErrorScreen = buildFeatureErrorScreen(this.settingsOrchestrator.snapshot().getCurrent());
            runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda57
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$buildAndApplyCurrentScreen$1(i, buildFeatureErrorScreen, feature);
                }
            });
        }
        runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda57
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$buildAndApplyCurrentScreen$1(i, buildFeatureErrorScreen, feature);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildAndApplyCurrentScreen$0(int i, IllegalStateException illegalStateException) {
        if (!isLatestScreenBuild(i) || this.settingsOrchestrator.snapshot().isFatal() || isFinishing()) {
            return;
        }
        showFatalFallbackScreen(illegalStateException.getMessage(), illegalStateException.getCause() == null ? illegalStateException : illegalStateException.getCause());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildAndApplyCurrentScreen$1(int i, GboardPatchesSettingsContract.Screen screen, GboardPatchesSettingsContract.Feature feature) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        GboardPatchesSettingsOrchestrator.Transition<GboardPatchesSettingsContract.Feature, GboardPatchesSettingsContract.Intent> accept = this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.renderReady(i, screen.getRefreshIntervalMs()));
        if (!containsEffect(accept, GboardPatchesSettingsOrchestrator.EffectKind.APPLY_RENDER) || this.settingsOrchestrator.snapshot().isFatal()) {
            return;
        }
        try {
            applyScreen(screen);
            applyOrchestration(accept);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to apply settings screen", th);
            try {
                if (!containsEffect(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.renderFailed(i)), GboardPatchesSettingsOrchestrator.EffectKind.APPLY_RECOVERY)) {
                    return;
                }
                GboardPatchesSettingsContract.Screen buildFeatureErrorScreen = buildFeatureErrorScreen(feature);
                GboardPatchesSettingsOrchestrator.Transition<GboardPatchesSettingsContract.Feature, GboardPatchesSettingsContract.Intent> accept2 = this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.recoveryReady(i, buildFeatureErrorScreen.getRefreshIntervalMs()));
                if (!containsEffect(accept2, GboardPatchesSettingsOrchestrator.EffectKind.APPLY_RECOVERY)) {
                    return;
                }
                applyScreen(buildFeatureErrorScreen);
                applyOrchestration(accept2);
            } catch (Throwable th2) {
                Log.w(TAG, "Failed to apply feature error screen", th2);
                try {
                    th2.addSuppressed(th);
                } catch (Throwable th3) {
                }
                showFatalFallbackScreen("Failed to apply settings screen", th2);
            }
        }
    }

    private boolean isLatestScreenBuild(int i) {
        return i == this.settingsOrchestrator.snapshot().getRenderGeneration();
    }

    private void updateToolbarInsets(int i) {
        if (this.toolbarView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.toolbarView.getLayoutParams();
        int m9154dp = m9154dp(TOOLBAR_HEIGHT_DP) + i;
        if (layoutParams.height != m9154dp) {
            layoutParams.height = m9154dp;
            this.toolbarView.setLayoutParams(layoutParams);
        }
        this.toolbarView.setPadding(0, i, 0, 0);
    }

    private int resolveTopInset(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return windowInsets.getInsets(WindowInsets.Type.systemBars()).top;
        }
        return windowInsets.getSystemWindowInsetTop();
    }

    private int resolveBottomInset(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return windowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
        }
        return windowInsets.getSystemWindowInsetBottom();
    }

    private int resolveRightInset(WindowInsets windowInsets) {
        if (Build.VERSION.SDK_INT >= 30) {
            return windowInsets.getInsets(WindowInsets.Type.systemBars()).right;
        }
        return windowInsets.getSystemWindowInsetRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderCurrentScreenSafely() {
        initializeFeaturesAndRenderSafely();
    }

    private void applyScreen(GboardPatchesSettingsContract.Screen screen) {
        GboardPatchesSettingsOrchestrator.State<GboardPatchesSettingsContract.Feature> snapshot = this.settingsOrchestrator.snapshot();
        int size = snapshot.getBackStack().size() + (snapshot.getCurrent() == null ? 0 : 1);
        if (this.appliedScreenDepth >= 0) {
            this.accessibilityFocusKeyByDepth.put(Integer.valueOf(this.appliedScreenDepth), this.accessibilityFocusedRowKey);
        }
        this.rowViewsByAccessibilityKey.clear();
        this.toolbarTitleView.setText(screen.getToolbarTitle());
        if (this.restartButton != null) {
            this.restartButton.setVisibility(screen.isRestartActionVisible() ? 0 : 8);
        }
        this.headerBadgeView.setText(screen.getHeaderBadge());
        this.headerTitleView.setText(screen.getHeaderTitle());
        this.headerSummaryView.setText(screen.getHeaderSummary());
        this.headerSummaryView.setVisibility(TextUtils.isEmpty(screen.getHeaderSummary()) ? 8 : 0);
        applyPanelStyle(screen.getPanelStyle());
        stopRowIconAnimations();
        this.panelContainer.removeAllViews();
        Iterator<GboardPatchesSettingsContract.StatusBlock> it = screen.getStatusBlocks().iterator();
        while (it.hasNext()) {
            this.panelContainer.addView(createStatusBlockView(it.next()));
        }
        Iterator<GboardPatchesSettingsContract.Section> it2 = screen.getSections().iterator();
        while (it2.hasNext()) {
            this.panelContainer.addView(createSectionView(it2.next()));
        }
        this.screenActionContainer.removeAllViews();
        GboardPatchesSettingsContract.CommandRow primaryAction = screen.getPrimaryAction();
        if (primaryAction == null) {
            this.screenActionContainer.setVisibility(8);
        } else {
            this.screenActionContainer.addView(createSectionView(new GboardPatchesSettingsContract.Section(null, Collections.singletonList(primaryAction))));
            this.screenActionContainer.setVisibility(0);
        }
        int consumeRequestedScrollPositionOnNextScreenApply = consumeRequestedScrollPositionOnNextScreenApply();
        if (consumeRequestedScrollPositionOnNextScreenApply >= 0) {
            scrollContentToPositionAfterLayout(consumeRequestedScrollPositionOnNextScreenApply);
        }
        restoreAccessibilityFocus(size);
    }

    private void restoreAccessibilityFocus(final int i) {
        String str;
        int i2 = this.appliedScreenDepth;
        this.appliedScreenDepth = i;
        if (i > i2) {
            str = null;
        } else {
            str = this.accessibilityFocusKeyByDepth.get(Integer.valueOf(i));
        }
        this.accessibilityFocusKeyByDepth.keySet().removeIf(new Predicate() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda32
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return GboardPatchesSettingsActivity.lambda$restoreAccessibilityFocus$0(i, (Integer) obj);
            }
        });
        this.accessibilityFocusedRowKey = str;
        if (i2 < 0 || !isScreenReaderActive()) {
            return;
        }
        final View view = str != null ? this.rowViewsByAccessibilityKey.get(str) : null;
        if (view == null && i != i2) {
            view = this.toolbarTitleView;
        }
        if (view == null) {
            return;
        }
        postToDecorView(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                view.performAccessibilityAction(64, null);
            }
        });
    }

    static /* synthetic */ boolean lambda$restoreAccessibilityFocus$0(int i, Integer num) {
        return num.intValue() >= i;
    }

    private boolean isScreenReaderActive() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) getSystemService("accessibility");
        return accessibilityManager != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    private void trackAccessibilityFocus(View view, CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        final String charSequence2 = charSequence.toString();
        this.rowViewsByAccessibilityKey.put(charSequence2, view);
        view.setAccessibilityDelegate(new View.AccessibilityDelegate(this) { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity.5
            final /* synthetic */ GboardPatchesSettingsActivity this$0;

            {
                this.this$0 = this;
            }

            @Override // android.view.View.AccessibilityDelegate
            public boolean performAccessibilityAction(View view2, int i, Bundle bundle) {
                if (i == 64) {
                    this.this$0.accessibilityFocusedRowKey = charSequence2;
                }
                return super.performAccessibilityAction(view2, i, bundle);
            }
        });
    }

    private void applyPanelStyle(GboardPatchesSettingsContract.PanelStyle panelStyle) {
        if (this.panelContainer == null) {
            return;
        }
        this.panelContainer.setBackground(null);
        this.panelContainer.setPadding(0, 0, 0, 0);
    }

    private void openFeaturePath(GboardPatchesSettingsContract.Feature... featureArr) {
        if (featureArr == null || featureArr.length == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (GboardPatchesSettingsContract.Feature feature : featureArr) {
            if (feature != null) {
                arrayList.add(feature);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        this.scrollState.resetForDirectPath(arrayList.size() - 1);
        requestScrollPositionOnNextScreenApply(0);
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.replacePath(arrayList)));
    }

    private boolean openInitialFeatureFromIntentIfNeeded() {
        if (this.initialFeatureFromIntentHandled) {
            return false;
        }
        this.initialFeatureFromIntentHandled = true;
        Intent intent = getIntent();
        if (intent == null) {
            return false;
        }
        if (ACTION_UPDATES.equals(intent.getAction())) {
            this.standaloneFeatureMode = true;
            for (GboardPatchesSettingsContract.Feature feature : this.features) {
                if (feature instanceof PixelBoardUpdateFeature) {
                    final List singletonList = Collections.singletonList(feature);
                    runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda59
                        @Override // java.lang.Runnable
                        public final void run() {
                            GboardPatchesSettingsActivity.this.lambda$openInitialFeatureFromIntentIfNeeded$0(singletonList);
                        }
                    });
                    return true;
                }
            }
        } else {
            this.standaloneFeatureMode = false;
        }
        return restoreNavigationPathFromIntent(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$openInitialFeatureFromIntentIfNeeded$0(List list) {
        this.scrollState.resetForDirectPath(0);
        requestScrollPositionOnNextScreenApply(0);
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.replacePath(list)));
    }

    private boolean restoreNavigationPathFromIntent(Intent intent) {
        if (!intent.hasExtra(EXTRA_NAVIGATION_PATH)) {
            return false;
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra(EXTRA_NAVIGATION_PATH);
        intent.removeExtra(EXTRA_NAVIGATION_PATH);
        final List<GboardPatchesSettingsContract.Feature> resolve = GboardPatchesNavigationPath.resolve(this, this.features, stringArrayListExtra);
        if (stringArrayListExtra == null || stringArrayListExtra.isEmpty() || resolve.size() != stringArrayListExtra.size()) {
            return false;
        }
        runOnUiThread(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda39
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$restoreNavigationPathFromIntent$0(resolve);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restoreNavigationPathFromIntent$0(List list) {
        this.scrollState.resetForDirectPath(list.size() - 1);
        requestScrollPositionOnNextScreenApply(0);
        applyOrchestration(this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.replacePath(list)));
    }

    private int currentScrollY() {
        if (this.contentScrollView == null) {
            return 0;
        }
        return this.contentScrollView.getScrollY();
    }

    private void requestScrollPositionOnNextScreenApply(int i) {
        this.requestedScrollYOnNextScreenApply = Math.max(0, i);
    }

    private int consumeRequestedScrollPositionOnNextScreenApply() {
        int i = this.requestedScrollYOnNextScreenApply;
        this.requestedScrollYOnNextScreenApply = -1;
        return i;
    }

    private void scrollContentToPositionAfterLayout(int i) {
        if (this.contentScrollView == null) {
            return;
        }
        final int max = Math.max(0, i);
        this.contentScrollView.scrollTo(0, max);
        this.contentScrollView.post(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda52
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$scrollContentToPositionAfterLayout$0(max);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollContentToPositionAfterLayout$0(int i) {
        if (this.contentScrollView == null) {
            return;
        }
        this.contentScrollView.scrollTo(0, i);
    }

    private void scheduleScreenRefresh(long j) {
        cancelScheduledScreenRefresh();
        if (j <= 0) {
            return;
        }
        this.screenRefreshHandler.postDelayed(this.screenRefreshRunnable, j);
    }

    private void cancelScheduledScreenRefresh() {
        this.screenRefreshHandler.removeCallbacks(this.screenRefreshRunnable);
    }

    private void showFatalFallbackScreen(String str, Throwable th) {
        this.settingsOrchestrator.accept(GboardPatchesSettingsOrchestrator.Event.fatal());
        cancelScheduledScreenRefresh();
        setRestartButtonPending(false);
        stopRowIconAnimations();
        Log.e(TAG, str, th);
        detachKeyboardPreviewSafely();
        if (this.palette == null) {
            this.palette = Palette.forConfiguration(getResources().getConfiguration());
        }
        this.toolbarView = null;
        this.toolbarTitleView = null;
        this.restartButton = null;
        this.headerBadgeView = null;
        this.headerTitleView = null;
        this.headerSummaryView = null;
        this.panelContainer = null;
        this.contentScrollView = null;
        this.contentColumn = null;
        this.screenActionContainer = null;
        setContentView(buildFatalFallbackView());
    }

    private View buildFatalFallbackView() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setBackgroundColor(this.palette.windowBackground);
        int m9154dp = m9154dp(24);
        linearLayout.setPadding(m9154dp, m9154dp, m9154dp, m9154dp);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        TextView textView = new TextView(this);
        textView.setText(text(C0070R.string.gboard_patches_fatal_fallback_title));
        textView.setTextColor(this.palette.textPrimary);
        textView.setTextSize(2, 22.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(1);
        TextView textView2 = new TextView(this);
        textView2.setText(text(C0070R.string.gboard_patches_fatal_fallback_summary));
        textView2.setTextColor(this.palette.textSecondary);
        textView2.setTextSize(2, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(0.0f, 1.15f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m9154dp(12);
        linearLayout.addView(textView);
        linearLayout.addView(textView2, layoutParams);
        return linearLayout;
    }

    private void detachKeyboardPreviewSafely() {
        GboardKeyboardPreviewController gboardKeyboardPreviewController = this.keyboardPreviewController;
        this.keyboardPreviewController = null;
        if (gboardKeyboardPreviewController == null) {
            return;
        }
        try {
            gboardKeyboardPreviewController.detach();
        } catch (Throwable th) {
            try {
                Log.w(TAG, "Failed to detach keyboard preview", th);
            } catch (Throwable th2) {
            }
        }
    }

    private GboardPatchesSettingsContract.Screen buildRootScreen() {
        final SharedPreferences preferences = GboardAiWritingToolsSettings.preferences(this);
        final SharedPreferences preferences2 = GboardAdvancedVoiceSettings.preferences(this);
        final SharedPreferences preferences3 = GboardPatchesSettings.preferences(this);
        if (preferences != null) {
            GboardAiWritingToolsSettings.ensureDefaults(preferences);
            if (!preferences.getBoolean("pref_defaults_migrated_v4", false)) {
                preferences.edit().putBoolean(GboardAiWritingToolsSettings.PREF_KEY_ENABLED, true).putBoolean(GboardAiWritingToolsSettings.PREF_KEY_ALL_KEYBOARDS, true).putBoolean("pref_defaults_migrated_v4", true).apply();
            }
        }
        if (preferences2 != null && !preferences2.getBoolean("pref_defaults_migrated_v4", false)) {
            preferences2.edit().putBoolean(GboardAdvancedVoiceSettings.PREF_KEY_ENABLED, true).putBoolean("pref_defaults_migrated_v4", true).apply();
        }
        if (preferences3 != null) {
            GboardRoundedKeysSettings.ensureDefaults(this, preferences3);
            GboardGoogleSansSettings.ensureDefaults(this, preferences3);
            GboardUndoSettings.ensureDefaults(this, preferences3);
        }
        boolean z = preferences == null || GboardAiWritingToolsSettings.readEnabled(preferences);
        boolean z2 = preferences == null || GboardAiWritingToolsSettings.readAllKeyboardsEnabled(preferences);
        boolean z3 = preferences2 == null || GboardAdvancedVoiceSettings.readEnabled(preferences2);
        boolean z4 = preferences3 == null || GboardRoundedKeysSettings.readEnabled(preferences3);
        boolean z5 = preferences3 != null && GboardEmojiSettings.readFrequentEmojisEnabled(preferences3);
        ArrayList arrayList = new ArrayList();
        boolean z6 = z;
        arrayList.add(new GboardPatchesSettingsContract.ToggleRow(GboardSettingsText.get(this, C0070R.string.gboard_patches_ai_writing_tools_enabled_title), GboardSettingsText.get(this, C0070R.string.gboard_patches_ai_writing_tools_enabled_summary), true, z6, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda3
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
            public final void accept(boolean z7) {
                GboardPatchesSettingsActivity.this.lambda$buildRootScreen$0(preferences, z7);
            }
        }));
        arrayList.add(new GboardPatchesSettingsContract.ToggleRow(GboardSettingsText.get(this, C0070R.string.gboard_patches_ai_writing_tools_all_keyboards_title), GboardSettingsText.get(this, C0070R.string.gboard_patches_ai_writing_tools_all_keyboards_summary), z6, z2, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda4
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
            public final void accept(boolean z7) {
                GboardPatchesSettingsActivity.lambda$buildRootScreen$1(preferences, z7);
            }
        }));
        arrayList.add(new GboardPatchesSettingsContract.ToggleRow(GboardSettingsText.get(this, C0070R.string.gboard_patches_advanced_voice_enabled_title), GboardSettingsText.get(this, C0070R.string.gboard_patches_advanced_voice_enabled_summary), true, z3, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda5
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
            public final void accept(boolean z7) {
                GboardPatchesSettingsActivity.lambda$buildRootScreen$2(preferences2, z7);
            }
        }));
        arrayList.add(new GboardPatchesSettingsContract.ToggleRow(GboardSettingsText.get(this, C0070R.string.gboard_patches_rounded_keys_enabled_title), GboardSettingsText.get(this, C0070R.string.gboard_patches_rounded_keys_enabled_summary), true, z4, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda6
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
            public final void accept(boolean z7) {
                GboardPatchesSettingsActivity.this.lambda$buildRootScreen$3(preferences3, this, z7);
            }
        }));
        arrayList.add(new GboardPatchesSettingsContract.ToggleRow(GboardSettingsText.get(this, C0070R.string.gboard_patches_frequently_used_emojis_title), GboardSettingsText.get(this, C0070R.string.gboard_patches_frequently_used_emojis_summary), true, z5, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda7
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
            public final void accept(boolean z7) {
                GboardPatchesSettingsActivity.this.lambda$buildRootScreen$4(preferences3, z7);
            }
        }));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new GboardPatchesSettingsContract.Section(GboardSettingsText.get(this, C0070R.string.gboard_patches_section_features), arrayList));
        return new GboardPatchesSettingsContract.Screen(GboardSettingsText.get(this, C0070R.string.gboard_patches_activity_title), null, null, null, Collections.emptyList(), arrayList2, GboardPatchesSettingsContract.RefreshPolicy.none(), GboardPatchesSettingsContract.PanelStyle.FLAT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildRootScreen$0(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences != null) {
            GboardAiWritingToolsSettings.writeEnabled(sharedPreferences, z);
            renderCurrentScreenSafely();
        }
    }

    static /* synthetic */ void lambda$buildRootScreen$1(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences != null) {
            GboardAiWritingToolsSettings.writeAllKeyboardsEnabled(sharedPreferences, z);
        }
    }

    static /* synthetic */ void lambda$buildRootScreen$2(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences != null) {
            GboardAdvancedVoiceSettings.writeEnabled(sharedPreferences, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildRootScreen$3(SharedPreferences sharedPreferences, Context context, boolean z) {
        if (sharedPreferences != null) {
            GboardRoundedKeysSettings.writeEnabled(sharedPreferences, z);
            GboardRoundedKeysSettings.applyToGboardPreferences(context, z);
            renderCurrentScreenSafely();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildRootScreen$4(SharedPreferences sharedPreferences, boolean z) {
        if (sharedPreferences != null) {
            GboardEmojiSettings.writeFrequentEmojisEnabled(sharedPreferences, z);
            renderCurrentScreenSafely();
        }
    }

    static GboardPatchesSettingsContract.Screen createRootScreen(final GboardPatchesSettingsContract.FeatureHost featureHost, List<? extends GboardPatchesSettingsContract.Feature> list, String str, String str2, Runnable runnable, Runnable runnable2) {
        ArrayList arrayList = new ArrayList();
        Context context = featureHost == null ? null : featureHost.getContext();
        for (final GboardPatchesSettingsContract.Feature feature : list) {
            arrayList.add(new GboardPatchesSettingsContract.NavigationRow(feature.getEntryTitle(), feature.getEntrySummary(), true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda73
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsContract.Feature.this.openRootEntry(featureHost);
                }
            }));
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new GboardPatchesSettingsContract.SelectorRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_language_title), GboardSettingsText.get(context, C0070R.string.gboard_patches_language_summary), currentLanguageLabel(context), true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda74
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.showLanguageDialog(GboardPatchesSettingsContract.FeatureHost.this);
            }
        }));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(new GboardPatchesSettingsContract.CommandRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_about_author_title), str, true, runnable));
        arrayList3.add(new GboardPatchesSettingsContract.CommandRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_about_patch_version_title), str2, true, runnable2));
        return new GboardPatchesSettingsContract.Screen(GboardSettingsText.get(context, C0070R.string.gboard_patches_activity_title), GboardSettingsText.get(context, C0070R.string.gboard_patches_header_badge), GboardSettingsText.get(context, C0070R.string.gboard_patches_header_title), GboardSettingsText.get(context, C0070R.string.gboard_patches_header_summary), (List<GboardPatchesSettingsContract.StatusBlock>) Collections.emptyList(), (List<GboardPatchesSettingsContract.Section>) Arrays.asList(new GboardPatchesSettingsContract.Section(GboardSettingsText.get(context, C0070R.string.gboard_patches_section_features), arrayList), new GboardPatchesSettingsContract.Section(GboardSettingsText.get(context, C0070R.string.gboard_patches_section_about), arrayList3), new GboardPatchesSettingsContract.Section(GboardSettingsText.get(context, C0070R.string.gboard_patches_section_preferences), arrayList2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showLanguageDialog(final GboardPatchesSettingsContract.FeatureHost featureHost) {
        String readLanguagePreference;
        if (featureHost == null) {
            return;
        }
        final Context context = featureHost.getContext();
        String str = GboardSettingsText.get(context, C0070R.string.gboard_patches_language_title);
        String[] strArr = {GboardSettingsText.get(context, C0070R.string.gboard_patches_language_system_label), GboardSettingsText.get(context, C0070R.string.gboard_patches_language_english_label)};
        String[] strArr2 = {"system", GboardSettingsLocaleManager.LANGUAGE_ENGLISH};
        if (context == null) {
            readLanguagePreference = "system";
        } else {
            readLanguagePreference = GboardSettingsLocaleManager.readLanguagePreference(GboardPatchesSettings.preferences(context));
        }
        GboardPatchesSettingsContract.showChoiceDialog(featureHost, str, strArr, strArr2, readLanguagePreference, BuildConfig.VERSION_NAME, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.lambda$showLanguageDialog$0();
            }
        }, new GboardPatchesSettingsContract.StringValueConsumer() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda24
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.StringValueConsumer
            public final void accept(String str2) {
                GboardPatchesSettingsActivity.lambda$showLanguageDialog$1(context, featureHost, str2);
            }
        });
    }

    static /* synthetic */ void lambda$showLanguageDialog$0() {
    }

    static /* synthetic */ void lambda$showLanguageDialog$1(Context context, GboardPatchesSettingsContract.FeatureHost featureHost, String str) {
        if (context == null) {
            return;
        }
        GboardSettingsLocaleManager.writeLanguagePreference(context, str);
        if (context instanceof Activity) {
            ((Activity) context).recreate();
        } else {
            GboardPatchesSettingsContract.refresh(featureHost);
        }
    }

    private static String currentLanguageLabel(Context context) {
        SharedPreferences preferences;
        if (context == null) {
            preferences = null;
        } else {
            preferences = GboardPatchesSettings.preferences(context);
        }
        if (GboardSettingsLocaleManager.LANGUAGE_ENGLISH.equals(GboardSettingsLocaleManager.readLanguagePreference(preferences))) {
            return GboardSettingsText.get(context, C0070R.string.gboard_patches_language_english_label);
        }
        return GboardSettingsText.format(context, C0070R.string.gboard_patches_language_system_value, GboardSettingsText.get(context, C0070R.string.gboard_patches_language_english_label));
    }

    private GboardPatchesSettingsContract.Screen buildFeatureErrorScreen(GboardPatchesSettingsContract.Feature feature) {
        String str;
        if (feature != null) {
            str = feature.getEntryTitle();
        } else {
            str = TOOLBAR_TITLE_PATCHES;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GboardPatchesSettingsContract.StatusBlock(text(C0070R.string.gboard_patches_error_row_title), text(C0070R.string.gboard_patches_error_row_summary), GboardPatchesSettingsContract.StatusTone.WARNING));
        return new GboardPatchesSettingsContract.Screen(str, text(C0070R.string.gboard_patches_header_badge), text(C0070R.string.gboard_patches_error_header_title), text(C0070R.string.gboard_patches_error_header_summary), arrayList, (List<GboardPatchesSettingsContract.Section>) Collections.emptyList());
    }

    private View createRowView(GboardPatchesSettingsContract.Row row) {
        View createRowContentView = createRowContentView(row);
        final GboardPatchesSettingsContract.PreviewSpec previewSpec = row.getPreviewSpec();
        if (previewSpec != null && (createRowContentView instanceof AccessibleRow)) {
            ((AccessibleRow) createRowContentView).setPreviewAction(text(C0070R.string.gboard_patches_preview_label), new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda31
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$createRowView$0(previewSpec);
                }
            });
        }
        return createRowContentView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createRowView$0(final GboardPatchesSettingsContract.PreviewSpec previewSpec) {
        runSafely("show row preview", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$createRowView$1(previewSpec);
            }
        });
    }

    private View createRowContentView(GboardPatchesSettingsContract.Row row) {
        if (row instanceof GboardPatchesSettingsContract.ToggleRow) {
            return createToggleRow((GboardPatchesSettingsContract.ToggleRow) row);
        }
        if (row instanceof GboardPatchesSettingsContract.NavigationRow) {
            return createNavigationRow((GboardPatchesSettingsContract.NavigationRow) row);
        }
        if (row instanceof GboardPatchesSettingsContract.SelectorRow) {
            return createSelectorRow((GboardPatchesSettingsContract.SelectorRow) row);
        }
        if (row instanceof GboardPatchesSettingsContract.RadioRow) {
            return createRadioRow((GboardPatchesSettingsContract.RadioRow) row);
        }
        if (row instanceof GboardPatchesSettingsContract.DetailRow) {
            return createDetailRow((GboardPatchesSettingsContract.DetailRow) row);
        }
        if (row instanceof GboardPatchesSettingsContract.DangerRow) {
            return createDangerRow((GboardPatchesSettingsContract.DangerRow) row);
        }
        if (row instanceof GboardPatchesSettingsContract.CommandRow) {
            return createCommandRow((GboardPatchesSettingsContract.CommandRow) row);
        }
        if (row instanceof GboardPatchesSettingsContract.SwitchRow) {
            GboardPatchesSettingsContract.SwitchRow switchRow = (GboardPatchesSettingsContract.SwitchRow) row;
            return createToggleRow(new GboardPatchesSettingsContract.ToggleRow(switchRow.getTitle(), switchRow.getSummary(), switchRow.isEnabled(), switchRow.isChecked(), switchRow.getToggleAction(), switchRow.getPreviewSpec()));
        }
        if (row instanceof GboardPatchesSettingsContract.ActionRow) {
            GboardPatchesSettingsContract.ActionRow actionRow = (GboardPatchesSettingsContract.ActionRow) row;
            if (actionRow.shouldShowChevron()) {
                return createNavigationRow(new GboardPatchesSettingsContract.NavigationRow(actionRow.getTitle(), actionRow.getSummary(), (String) null, actionRow.isEnabled(), actionRow.getAction(), actionRow.getPreviewSpec()));
            }
            return createCommandRow(new GboardPatchesSettingsContract.CommandRow(actionRow.getTitle(), actionRow.getSummary(), actionRow.isEnabled(), actionRow.getAction(), actionRow.getPreviewSpec()));
        }
        if (row instanceof GboardPatchesSettingsContract.InfoRow) {
            GboardPatchesSettingsContract.InfoRow infoRow = (GboardPatchesSettingsContract.InfoRow) row;
            return createDetailRow(new GboardPatchesSettingsContract.DetailRow(infoRow.getTitle(), infoRow.getSummary(), infoRow.isEnabled(), isLikelyMonospace(infoRow.getSummary())));
        }
        throw new IllegalArgumentException("Unsupported row type: " + row.getClass().getName());
    }

    private View createToggleRow(final GboardPatchesSettingsContract.ToggleRow toggleRow) {
        final AccessibleRow buildBaseRow = buildBaseRow();
        LinearLayout buildRowTextColumn = buildRowTextColumn(true);
        TextView buildRowTitle = buildRowTitle(toggleRow.getTitle());
        TextView buildRowSummary = buildRowSummary(toggleRow.getSummary(), false);
        if (toggleRow.getBadge() != null && !toggleRow.getBadge().isEmpty()) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(8388627);
            linearLayout.setTextAlignment(5);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            buildRowTitle.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(buildRowTitle);
            TextView buildBetaBadge = buildBetaBadge(toggleRow.getBadge());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = m9154dp(8);
            layoutParams.setMarginStart(m9154dp(8));
            linearLayout.addView(buildBetaBadge, layoutParams);
            buildRowTextColumn.addView(linearLayout);
        } else {
            buildRowTextColumn.addView(buildRowTitle);
        }
        buildRowTextColumn.addView(buildRowSummary);
        LinearLayout buildToggleSupportLine = buildToggleSupportLine(toggleRow);
        if (buildToggleSupportLine != null) {
            buildRowTextColumn.addView(buildToggleSupportLine);
        }
        final Switch r5 = new Switch(this);
        r5.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        r5.setShowText(false);
        applySwitchTint(r5);
        r5.setChecked(toggleRow.isChecked());
        r5.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda44
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                GboardPatchesSettingsActivity.this.lambda$createToggleRow$0(toggleRow, compoundButton, z);
            }
        });
        buildBaseRow.addView(buildRowTextColumn);
        buildBaseRow.addView(r5);
        buildBaseRow.describeAs(r5, Switch.class);
        bindSwitchRowState(buildBaseRow, buildRowTitle, buildRowSummary, buildToggleSupportLine, r5, toggleRow.isEnabled());
        buildBaseRow.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$createToggleRow$2(buildBaseRow, r5, view);
            }
        });
        return buildBaseRow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createToggleRow$0(final GboardPatchesSettingsContract.ToggleRow toggleRow, CompoundButton compoundButton, final boolean z) {
        try {
            this.backgroundStateExecutor.execute(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda68
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsActivity.this.lambda$createToggleRow$1(toggleRow, z);
                }
            });
        } catch (RejectedExecutionException e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createToggleRow$1(GboardPatchesSettingsContract.ToggleRow toggleRow, boolean z) {
        try {
            toggleRow.getToggleAction().accept(z);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to toggle switch row", th);
        }
        postToDecorView(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda70
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.renderCurrentScreenSafely();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createToggleRow$2(AccessibleRow accessibleRow, final Switch r2, View view) {
        if (accessibleRow.isEnabled()) {
            Objects.requireNonNull(r2);
            runSafely("toggle switch row", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda61
                @Override // java.lang.Runnable
                public final void run() {
                    r2.toggle();
                }
            });
        }
    }

    private View createNavigationRow(final GboardPatchesSettingsContract.NavigationRow navigationRow) {
        TextView textView;
        final AccessibleRow buildBaseRow = buildBaseRow();
        LinearLayout buildRowTextColumn = buildRowTextColumn(true);
        TextView buildRowTitle = buildRowTitle(navigationRow.getTitle());
        TextView buildRowSummary = buildRowSummary(navigationRow.getSummary(), false);
        buildRowTextColumn.addView(buildRowTitle);
        buildRowTextColumn.addView(buildRowSummary);
        buildBaseRow.addView(buildRowTextColumn);
        if (navigationRow.getTrailingText() != null && !navigationRow.getTrailingText().isEmpty()) {
            buildBaseRow.addView(buildTrailingValue(navigationRow.getTrailingText()), trailingLayoutParams(m9154dp(10)));
        }
        View buildPreviewButton = buildPreviewButton(navigationRow);
        if (buildPreviewButton != null) {
            buildBaseRow.addView(buildPreviewButton, trailingLayoutParams(m9154dp(10)));
        }
        if (!navigationRow.shouldShowChevron()) {
            textView = null;
        } else {
            TextView buildChevronView = buildChevronView();
            buildBaseRow.addView(buildChevronView);
            textView = buildChevronView;
        }
        bindActionRowState(buildBaseRow, buildRowTitle, buildRowSummary, textView, navigationRow.isEnabled());
        buildBaseRow.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda53
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$createNavigationRow$0(buildBaseRow, navigationRow, view);
            }
        });
        return buildBaseRow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createNavigationRow$0(LinearLayout linearLayout, GboardPatchesSettingsContract.NavigationRow navigationRow, View view) {
        if (linearLayout.isEnabled()) {
            runSafely("handle navigation row", navigationRow.getAction());
        }
    }

    private View createSelectorRow(final GboardPatchesSettingsContract.SelectorRow selectorRow) {
        final AccessibleRow buildBaseRow = buildBaseRow();
        LinearLayout buildRowTextColumn = buildRowTextColumn(true);
        TextView buildRowTitle = buildRowTitle(selectorRow.getTitle());
        TextView buildRowSummary = buildRowSummary(selectorRow.getSummary(), false);
        buildRowTextColumn.addView(buildRowTitle);
        buildRowTextColumn.addView(buildRowSummary);
        LinearLayout buildSelectorSupportLine = buildSelectorSupportLine(selectorRow);
        if (buildSelectorSupportLine != null) {
            buildRowTextColumn.addView(buildSelectorSupportLine);
        }
        buildBaseRow.addView(buildRowTextColumn);
        TextView buildChevronView = buildChevronView();
        buildBaseRow.addView(buildChevronView);
        bindSelectorRowState(buildBaseRow, buildRowTitle, buildRowSummary, buildSelectorSupportLine, buildChevronView, selectorRow.isEnabled());
        buildBaseRow.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$createSelectorRow$0(buildBaseRow, selectorRow, view);
            }
        });
        return buildBaseRow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createSelectorRow$0(LinearLayout linearLayout, GboardPatchesSettingsContract.SelectorRow selectorRow, View view) {
        if (linearLayout.isEnabled()) {
            runSafely("handle selector row", selectorRow.getAction());
        }
    }

    private View createRadioRow(final GboardPatchesSettingsContract.RadioRow radioRow) {
        final AccessibleRow buildBaseRow = buildBaseRow();
        if (radioRow.getIconDrawable() != null) {
            ImageView imageView = new ImageView(this);
            imageView.setImageDrawable(radioRow.getIconDrawable());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(m9154dp(24), m9154dp(24));
            layoutParams.rightMargin = m9154dp(16);
            layoutParams.setMarginEnd(m9154dp(16));
            layoutParams.gravity = 16;
            buildBaseRow.addView(imageView, layoutParams);
        }
        LinearLayout buildRowTextColumn = buildRowTextColumn(true);
        TextView buildRowTitle = buildRowTitle(radioRow.getTitle());
        buildRowTitle.setTypeface(Typeface.create("sans-serif-medium", 0));
        TextView buildRowSummary = buildRowSummary(radioRow.getSummary(), false);
        buildRowTextColumn.addView(buildRowTitle);
        buildRowTextColumn.addView(buildRowSummary);
        buildBaseRow.addView(buildRowTextColumn);
        TextView buildChevronView = buildChevronView();
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        layoutParams2.rightMargin = m9154dp(12);
        layoutParams2.setMarginEnd(m9154dp(12));
        buildBaseRow.addView(buildChevronView, layoutParams2);
        View view = new View(this);
        view.setBackgroundColor(blendAlpha(this.palette.textSecondary, 0.25f));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(m9154dp(1), m9154dp(28));
        layoutParams3.gravity = 16;
        layoutParams3.rightMargin = m9154dp(16);
        layoutParams3.setMarginEnd(m9154dp(16));
        buildBaseRow.addView(view, layoutParams3);
        RadioButton radioButton = new RadioButton(this);
        radioButton.setClickable(false);
        radioButton.setFocusable(false);
        radioButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{this.palette.accent, blendAlpha(this.palette.textSecondary, 0.5f)}));
        radioButton.setChecked(radioRow.isChecked());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        buildBaseRow.addView(radioButton, layoutParams4);
        buildBaseRow.describeAs(radioButton, RadioButton.class);
        buildBaseRow.setEnabled(radioRow.isEnabled());
        buildBaseRow.setClickable(radioRow.isEnabled());
        buildRowTitle.setTextColor(radioRow.isEnabled() ? this.palette.textPrimary : this.palette.textDisabled);
        buildRowSummary.setTextColor(radioRow.isEnabled() ? this.palette.textSecondary : this.palette.textDisabled);
        buildChevronView.setAlpha(radioRow.isEnabled() ? 1.0f : 0.4f);
        view.setAlpha(radioRow.isEnabled() ? 1.0f : 0.4f);
        radioButton.setEnabled(radioRow.isEnabled());
        buildBaseRow.setAlpha(radioRow.isEnabled() ? 1.0f : 0.6f);
        buildBaseRow.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda58
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GboardPatchesSettingsActivity.this.lambda$createRadioRow$0(buildBaseRow, radioRow, view2);
            }
        });
        return buildBaseRow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createRadioRow$0(AccessibleRow accessibleRow, GboardPatchesSettingsContract.RadioRow radioRow, View view) {
        if (accessibleRow.isEnabled() && radioRow.getSelectAction() != null) {
            runSafely("select radio row", radioRow.getSelectAction());
        }
    }

    private View createDetailRow(GboardPatchesSettingsContract.DetailRow detailRow) {
        LinearLayout buildDetailRowContainer = buildDetailRowContainer();
        TextView buildRowTitle = buildRowTitle(detailRow.getTitle());
        TextView buildRowSummary = buildRowSummary(detailRow.getSummary(), detailRow.isMonospace());
        buildDetailRowContainer.addView(buildRowTitle);
        buildDetailRowContainer.addView(buildRowSummary);
        buildRowTitle.setTextColor(detailRow.isEnabled() ? this.palette.textPrimary : this.palette.textDisabled);
        buildRowSummary.setTextColor(detailRow.isEnabled() ? this.palette.textSecondary : this.palette.textDisabled);
        buildDetailRowContainer.setAlpha(detailRow.isEnabled() ? 1.0f : 0.92f);
        return buildDetailRowContainer;
    }

    private View createCommandRow(final GboardPatchesSettingsContract.CommandRow commandRow) {
        final ImageView imageView;
        final AccessibleRow buildBaseRow = buildBaseRow();
        Drawable iconDrawable = commandRow.getIconDrawable();
        if (iconDrawable == null && (commandRow instanceof GboardPatchesSettingsContract.PrimaryCommandRow)) {
            iconDrawable = createSyncIcon(this.palette.accent);
        }
        if (iconDrawable == null) {
            imageView = null;
        } else {
            ImageView imageView2 = new ImageView(this);
            imageView2.setImageDrawable(iconDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(m9154dp(24), m9154dp(24));
            layoutParams.rightMargin = m9154dp(16);
            layoutParams.setMarginEnd(m9154dp(16));
            layoutParams.gravity = 16;
            buildBaseRow.addView(imageView2, layoutParams);
            if (commandRow.isAnimating()) {
                startRowIconAnimation(imageView2);
            }
            imageView = imageView2;
        }
        LinearLayout buildRowTextColumn = buildRowTextColumn(true);
        TextView buildRowTitle = buildRowTitle(commandRow.getTitle());
        TextView buildRowSummary = buildRowSummary(commandRow.getSummary(), false);
        buildRowTextColumn.addView(buildRowTitle);
        buildRowTextColumn.addView(buildRowSummary);
        buildBaseRow.addView(buildRowTextColumn);
        View buildPreviewButton = buildPreviewButton(commandRow);
        if (buildPreviewButton != null) {
            buildBaseRow.addView(buildPreviewButton, trailingLayoutParams(m9154dp(10)));
        }
        bindActionRowState(buildBaseRow, buildRowTitle, buildRowSummary, null, commandRow.isEnabled());
        if (commandRow.isAnimating()) {
            buildBaseRow.setAlpha(1.0f);
        }
        if ((commandRow instanceof GboardPatchesSettingsContract.PrimaryCommandRow) && (commandRow.isEnabled() || commandRow.isAnimating())) {
            buildRowTitle.setTextColor(this.palette.accent);
            buildRowTitle.setTypeface(Typeface.create("sans-serif-medium", 0));
        }
        buildBaseRow.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda71
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$createCommandRow$0(buildBaseRow, imageView, commandRow, view);
            }
        });
        return buildBaseRow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createCommandRow$0(AccessibleRow accessibleRow, ImageView imageView, GboardPatchesSettingsContract.CommandRow commandRow, View view) {
        if (accessibleRow.isEnabled()) {
            if (imageView != null) {
                startRowIconAnimation(imageView);
            }
            runSafely("handle command row", commandRow.getAction());
        }
    }

    private void startRowIconAnimation(View view) {
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimator = this.rowIconAnimators.get(view);
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return;
        }
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(1000L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setRepeatCount(-1);
        ofFloat.start();
        this.rowIconAnimators.put(view, ofFloat);
    }

    private void stopRowIconAnimations() {
        for (Map.Entry<View, ObjectAnimator> entry : this.rowIconAnimators.entrySet()) {
            ObjectAnimator value = entry.getValue();
            if (value != null) {
                value.cancel();
            }
            View key = entry.getKey();
            if (key != null) {
                key.setRotation(0.0f);
            }
        }
        this.rowIconAnimators.clear();
    }

    private Drawable createSyncIcon(final int i) {
        return new Drawable(this) { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity.6
            private final Paint paint = new Paint(1);
            private final Path path = new Path();
            final /* synthetic */ GboardPatchesSettingsActivity this$0;

            {
                this.this$0 = this;
                this.paint.setStyle(Paint.Style.FILL);
                this.paint.setColor(i);
            }

            @Override // android.graphics.drawable.Drawable
            public void draw(Canvas canvas) {
                Rect bounds = getBounds();
                int width = bounds.width() > 0 ? bounds.width() : this.this$0.m9154dp(24);
                int height = bounds.height() > 0 ? bounds.height() : this.this$0.m9154dp(24);
                canvas.save();
                canvas.translate(bounds.left, bounds.top);
                float min = Math.min(width, height) / 24.0f;
                this.path.reset();
                float f = 17.65f * min;
                this.path.moveTo(f, 6.35f * min);
                float f2 = min * 4.0f;
                float f3 = min * 12.0f;
                this.path.cubicTo(min * 16.2f, min * 4.9f, min * 14.21f, f2, f3, f2);
                float f4 = min * 7.58f;
                float f5 = min * 4.01f;
                this.path.cubicTo(f4, f2, f5, f4, f5, f3);
                float f6 = min * 20.0f;
                this.path.cubicTo(f5, min * 16.42f, f4, f6, f3, f6);
                float f7 = min * 14.0f;
                this.path.cubicTo(min * 15.73f, f6, min * 18.84f, min * 17.45f, min * 19.73f, f7);
                this.path.lineTo(f, f7);
                float f8 = min * 18.0f;
                this.path.cubicTo(min * 16.83f, min * 16.33f, min * 14.61f, f8, f3, f8);
                float f9 = min * 8.69f;
                float f10 = min * 6.0f;
                this.path.cubicTo(f9, f8, f10, 15.31f * min, f10, f3);
                this.path.cubicTo(f10, f9, f9, f10, f3, f10);
                this.path.cubicTo(min * 13.66f, f10, min * 15.14f, min * 6.69f, min * 16.22f, min * 7.78f);
                float f11 = 13.0f * min;
                float f12 = min * 11.0f;
                this.path.lineTo(f11, f12);
                this.path.lineTo(f6, f12);
                this.path.lineTo(f6, f2);
                this.path.close();
                canvas.drawPath(this.path, this.paint);
                canvas.restore();
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicWidth() {
                return this.this$0.m9154dp(24);
            }

            @Override // android.graphics.drawable.Drawable
            public int getIntrinsicHeight() {
                return this.this$0.m9154dp(24);
            }

            @Override // android.graphics.drawable.Drawable
            public void setAlpha(int i2) {
                this.paint.setAlpha(i2);
            }

            @Override // android.graphics.drawable.Drawable
            public void setColorFilter(ColorFilter colorFilter) {
                this.paint.setColorFilter(colorFilter);
            }

            @Override // android.graphics.drawable.Drawable
            public int getOpacity() {
                return -3;
            }
        };
    }

    private View createDangerRow(final GboardPatchesSettingsContract.DangerRow dangerRow) {
        final View createCommandRow = createCommandRow(dangerRow);
        createCommandRow.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda43
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$createDangerRow$0(createCommandRow, dangerRow, view);
            }
        });
        return createCommandRow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createDangerRow$0(View view, GboardPatchesSettingsContract.DangerRow dangerRow, View view2) {
        if (view.isEnabled()) {
            showConfirmDialog(dangerRow.getConfirmTitle(), dangerRow.getConfirmMessage(), dangerRow.getAction());
        }
    }

    private View createStatusBlockView(GboardPatchesSettingsContract.StatusBlock statusBlock) {
        LinearLayout buildSectionContainer = buildSectionContainer(false);
        buildSectionContainer.setBackground(buildCardDrawable(toneBackground(statusBlock.getTone()), this.palette.surfaceStroke, m9154dp(20)));
        TextView buildSectionTitle = buildSectionTitle(statusBlock.getTitle());
        if (statusBlock.getTone() == GboardPatchesSettingsContract.StatusTone.WARNING) {
            buildSectionTitle.setContentDescription(text(C0070R.string.gboard_patches_warning_label) + ": " + statusBlock.getTitle());
        }
        buildSectionContainer.addView(buildSectionTitle);
        buildSectionContainer.addView(buildSectionSummary(statusBlock.getSummary(), false));
        return buildSectionContainer;
    }

    private View createChangelogSectionView(GboardPatchesSettingsContract.Section section) {
        char c;
        char c2;
        int indexOf;
        LinearLayout buildSectionContainer = buildSectionContainer(false);
        List<GboardPatchesSettingsContract.Row> items = section.getItems();
        if (items != null && !items.isEmpty()) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(8388611);
            linearLayout.setTextAlignment(5);
            linearLayout.setBackground(buildCardDrawable(this.palette.surfaceAlt, 0, m9154dp(24)));
            linearLayout.setClipToOutline(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.leftMargin = m9154dp(16);
            layoutParams.rightMargin = m9154dp(16);
            layoutParams.setMarginStart(m9154dp(16));
            layoutParams.setMarginEnd(m9154dp(16));
            layoutParams.topMargin = m9154dp(4);
            layoutParams.bottomMargin = m9154dp(12);
            linearLayout.setLayoutParams(layoutParams);
            int i = 20;
            linearLayout.setPadding(m9154dp(20), m9154dp(20), m9154dp(20), m9154dp(20));
            TextView textView = new TextView(this);
            textView.setText("WHAT'S NEW");
            textView.setTextColor(this.palette.accent);
            textView.setTextSize(2, 12.0f);
            textView.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView.setGravity(8388611);
            textView.setTextAlignment(5);
            linearLayout.addView(textView, new LinearLayout.LayoutParams(-1, -2));
            TextView textView2 = new TextView(this);
            String title = section.getTitle();
            if (title == null || title.isEmpty()) {
                title = "PixelBoard v1.3.4";
            }
            textView2.setText(title);
            textView2.setTextColor(this.palette.textPrimary);
            textView2.setTextSize(2, 20.0f);
            textView2.setTypeface(Typeface.create("sans-serif-medium", 1));
            textView2.setGravity(8388611);
            textView2.setTextAlignment(5);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            boolean z = true;
            layoutParams2.topMargin = m9154dp(4);
            linearLayout.addView(textView2, layoutParams2);
            String description = section.getDescription();
            if (description == null || description.isEmpty()) {
                description = "Highlights and key improvements in this release";
            }
            TextView textView3 = new TextView(this);
            textView3.setText(description);
            textView3.setTextColor(this.palette.textSecondary);
            float f = 14.0f;
            textView3.setTextSize(2, 14.0f);
            textView3.setLineSpacing(m9154dp(2), 1.15f);
            textView3.setGravity(8388611);
            textView3.setTextAlignment(5);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.topMargin = m9154dp(3);
            linearLayout.addView(textView3, layoutParams3);
            View view = new View(this);
            view.setBackgroundColor(this.palette.windowBackground);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, m9153dp(1.5f));
            layoutParams4.topMargin = m9154dp(16);
            layoutParams4.bottomMargin = m9154dp(16);
            linearLayout.addView(view, layoutParams4);
            int i2 = 0;
            while (i2 < items.size()) {
                GboardPatchesSettingsContract.Row row = items.get(i2);
                boolean z2 = i2 == items.size() + (-1) ? z : false;
                if (row instanceof GboardPatchesSettingsContract.CommandRow) {
                    final GboardPatchesSettingsContract.CommandRow commandRow = (GboardPatchesSettingsContract.CommandRow) row;
                    LinearLayout linearLayout2 = new LinearLayout(this);
                    linearLayout2.setOrientation(0);
                    linearLayout2.setGravity(17);
                    linearLayout2.setBackground(buildInteractiveButtonDrawable(blendAlpha(this.palette.accent, 0.12f), 0, m9154dp(i)));
                    linearLayout2.setPadding(m9154dp(18), m9154dp(12), m9154dp(18), m9154dp(12));
                    boolean z3 = z;
                    linearLayout2.setClickable(z3);
                    linearLayout2.setFocusable(z3);
                    linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda30
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            GboardPatchesSettingsActivity.lambda$createChangelogSectionView$0(GboardPatchesSettingsContract.CommandRow.this, view2);
                        }
                    });
                    TextView textView4 = new TextView(this);
                    textView4.setText(commandRow.getTitle());
                    textView4.setTextColor(this.palette.accent);
                    textView4.setTextSize(2, f);
                    textView4.setTypeface(Typeface.create("sans-serif-medium", 1));
                    linearLayout2.addView(textView4);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams5.topMargin = m9154dp(6);
                    linearLayout.addView(linearLayout2, layoutParams5);
                    c = 16;
                    c2 = 3;
                } else {
                    LinearLayout linearLayout3 = new LinearLayout(this);
                    linearLayout3.setOrientation(1);
                    linearLayout3.setGravity(8388611);
                    linearLayout3.setTextAlignment(5);
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
                    c = 16;
                    layoutParams6.bottomMargin = z2 ? 0 : m9154dp(16);
                    linearLayout3.setLayoutParams(layoutParams6);
                    String charSequence = row.getTitle() != null ? row.getTitle().toString() : BuildConfig.VERSION_NAME;
                    if (charSequence.startsWith("[") && (indexOf = charSequence.indexOf(93)) > 0) {
                        charSequence = charSequence.substring(indexOf + 1).trim();
                    }
                    TextView textView5 = new TextView(this);
                    textView5.setText(charSequence);
                    textView5.setTextColor(this.palette.textPrimary);
                    textView5.setTextSize(2, 16.0f);
                    textView5.setTypeface(Typeface.create("sans-serif-medium", 1));
                    textView5.setGravity(8388611);
                    textView5.setTextAlignment(5);
                    linearLayout3.addView(textView5, new LinearLayout.LayoutParams(-1, -2));
                    String summary = row.getSummary();
                    if (summary == null || summary.isEmpty()) {
                        c2 = 3;
                    } else {
                        TextView textView6 = new TextView(this);
                        textView6.setText(summary);
                        textView6.setTextColor(this.palette.textSecondary);
                        textView6.setTextSize(2, f);
                        textView6.setLineSpacing(m9154dp(2), 1.15f);
                        c2 = 3;
                        textView6.setGravity(8388611);
                        textView6.setTextAlignment(5);
                        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams7.topMargin = m9154dp(4);
                        linearLayout3.addView(textView6, layoutParams7);
                    }
                    linearLayout.addView(linearLayout3);
                }
                i2++;
                f = 14.0f;
                i = 20;
                z = true;
            }
            buildSectionContainer.addView(linearLayout);
            return buildSectionContainer;
        }
        return buildSectionContainer;
    }

    static /* synthetic */ void lambda$createChangelogSectionView$0(GboardPatchesSettingsContract.CommandRow commandRow, View view) {
        if (commandRow.getAction() != null) {
            commandRow.getAction().run();
        }
    }

    private View createSectionView(GboardPatchesSettingsContract.Section section) {
        if (section.getStyle() == GboardPatchesSettingsContract.SectionStyle.CHANGELOG) {
            return createChangelogSectionView(section);
        }
        boolean z = true;
        LinearLayout buildSectionContainer = buildSectionContainer(section.getStyle() == GboardPatchesSettingsContract.SectionStyle.ADVANCED);
        if (section.getTitle() != null && !section.getTitle().isEmpty()) {
            buildSectionContainer.addView(buildSectionTitle(section.getTitle()));
        }
        if (section.getDescription() != null && !section.getDescription().isEmpty()) {
            buildSectionContainer.addView(buildSectionSummary(section.getDescription(), false));
        }
        List<GboardPatchesSettingsContract.Row> items = section.getItems();
        if (items != null && !items.isEmpty()) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(8388611);
            linearLayout.setTextAlignment(5);
            linearLayout.setBackground(buildCardDrawable(this.palette.surfaceAlt, 0, m9154dp(24)));
            linearLayout.setClipToOutline(true);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.leftMargin = m9154dp(16);
            layoutParams.rightMargin = m9154dp(16);
            layoutParams.setMarginStart(m9154dp(16));
            layoutParams.setMarginEnd(m9154dp(16));
            layoutParams.topMargin = m9154dp(4);
            layoutParams.bottomMargin = m9154dp(12);
            linearLayout.setLayoutParams(layoutParams);
            for (GboardPatchesSettingsContract.Row row : items) {
                if (!z) {
                    View view = new View(this);
                    view.setBackgroundColor(this.palette.windowBackground);
                    linearLayout.addView(view, new LinearLayout.LayoutParams(-1, m9153dp(1.5f)));
                }
                View createRowView = createRowView(row);
                trackAccessibilityFocus(createRowView, row.getTitle());
                linearLayout.addView(createRowView);
                z = false;
            }
            buildSectionContainer.addView(linearLayout);
        }
        return buildSectionContainer;
    }

    private void bindSwitchRowState(LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, Switch r6, boolean z) {
        linearLayout.setEnabled(z);
        linearLayout.setClickable(z);
        r6.setEnabled(z);
        Palette palette = this.palette;
        textView.setTextColor(z ? palette.textPrimary : palette.textDisabled);
        Palette palette2 = this.palette;
        textView2.setTextColor(z ? palette2.textSecondary : palette2.textDisabled);
        if (linearLayout2 != null) {
            for (int i = 0; i < linearLayout2.getChildCount(); i++) {
                View childAt = linearLayout2.getChildAt(i);
                childAt.setEnabled(z);
                childAt.setAlpha(z ? 1.0f : 0.9f);
            }
        }
        linearLayout.setAlpha(z ? 1.0f : 0.92f);
    }

    private void applySwitchTint(Switch r2) {
        r2.setThumbTintList(null);
        r2.setTrackTintList(null);
        r2.setTrackDrawable(new Material3SwitchTrackDrawable());
        r2.setThumbDrawable(new Material3SwitchThumbDrawable());
        r2.setSwitchMinWidth(m9154dp(52));
        r2.setThumbTextPadding(0);
        r2.setShowText(false);
    }

    private final class Material3SwitchTrackDrawable extends Drawable {
        private final Paint fillPaint = new Paint(1);
        private final Paint strokePaint = new Paint(1);
        private boolean isChecked = false;
        private boolean isEnabled = true;

        Material3SwitchTrackDrawable() {
            this.fillPaint.setStyle(Paint.Style.FILL);
            this.strokePaint.setStyle(Paint.Style.STROKE);
            this.strokePaint.setStrokeWidth(GboardPatchesSettingsActivity.this.m9154dp(2));
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        protected boolean onStateChange(int[] iArr) {
            boolean z = false;
            boolean z2 = false;
            for (int i : iArr) {
                if (i == 16842912) {
                    z = true;
                }
                if (i == 16842910) {
                    z2 = true;
                }
            }
            if (this.isChecked == z && this.isEnabled == z2) {
                return false;
            }
            this.isChecked = z;
            this.isEnabled = z2;
            invalidateSelf();
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            float height = bounds.height() / 2.0f;
            if (this.isChecked) {
                this.fillPaint.setColor(this.isEnabled ? GboardPatchesSettingsActivity.this.palette.accent : GboardPatchesSettingsActivity.blendAlpha(GboardPatchesSettingsActivity.this.palette.accent, 0.38f));
                canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, height, height, this.fillPaint);
            } else {
                this.fillPaint.setColor(this.isEnabled ? GboardPatchesSettingsActivity.this.palette.switchTrackUnchecked : GboardPatchesSettingsActivity.blendAlpha(GboardPatchesSettingsActivity.this.palette.switchTrackUnchecked, 0.38f));
                canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, height, height, this.fillPaint);
            }
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return GboardPatchesSettingsActivity.this.m9154dp(52);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return GboardPatchesSettingsActivity.this.m9154dp(32);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.fillPaint.setAlpha(i);
            this.strokePaint.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.fillPaint.setColorFilter(colorFilter);
            this.strokePaint.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }

    private final class Material3SwitchThumbDrawable extends Drawable {
        private final Paint thumbPaint = new Paint(1);
        private final Paint checkPaint = new Paint(1);
        private final Path checkPath = new Path();
        private boolean isChecked = false;
        private boolean isEnabled = true;

        Material3SwitchThumbDrawable() {
            this.thumbPaint.setStyle(Paint.Style.FILL);
            this.checkPaint.setStyle(Paint.Style.STROKE);
            this.checkPaint.setStrokeCap(Paint.Cap.ROUND);
            this.checkPaint.setStrokeJoin(Paint.Join.ROUND);
            this.checkPaint.setStrokeWidth(GboardPatchesSettingsActivity.this.m9153dp(2.2f));
        }

        @Override // android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        protected boolean onStateChange(int[] iArr) {
            boolean z = false;
            boolean z2 = false;
            for (int i : iArr) {
                if (i == 16842912) {
                    z = true;
                }
                if (i == 16842910) {
                    z2 = true;
                }
            }
            if (this.isChecked == z && this.isEnabled == z2) {
                return false;
            }
            this.isChecked = z;
            this.isEnabled = z2;
            invalidateSelf();
            return true;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            float exactCenterX = bounds.exactCenterX();
            float exactCenterY = bounds.exactCenterY();
            float f = GboardPatchesSettingsActivity.this.getResources().getDisplayMetrics().density;
            if (this.isChecked) {
                this.thumbPaint.setColor(this.isEnabled ? GboardPatchesSettingsActivity.this.palette.onPrimary : GboardPatchesSettingsActivity.blendAlpha(GboardPatchesSettingsActivity.this.palette.onPrimary, 0.6f));
                canvas.drawCircle(exactCenterX, exactCenterY, 12.0f * f, this.thumbPaint);
                this.checkPaint.setColor(this.isEnabled ? GboardPatchesSettingsActivity.this.palette.accent : GboardPatchesSettingsActivity.blendAlpha(GboardPatchesSettingsActivity.this.palette.accent, 0.6f));
                this.checkPath.reset();
                this.checkPath.moveTo(exactCenterX - (4.2f * f), exactCenterY - (0.2f * f));
                this.checkPath.lineTo(exactCenterX - (1.2f * f), (3.0f * f) + exactCenterY);
                this.checkPath.lineTo(exactCenterX + (4.5f * f), exactCenterY - (f * 3.2f));
                canvas.drawPath(this.checkPath, this.checkPaint);
                return;
            }
            this.thumbPaint.setColor(this.isEnabled ? GboardPatchesSettingsActivity.this.palette.switchThumbUnchecked : GboardPatchesSettingsActivity.blendAlpha(GboardPatchesSettingsActivity.this.palette.switchThumbUnchecked, 0.38f));
            canvas.drawCircle(exactCenterX, exactCenterY, f * 8.0f, this.thumbPaint);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return GboardPatchesSettingsActivity.this.m9154dp(32);
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return GboardPatchesSettingsActivity.this.m9154dp(32);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            this.thumbPaint.setAlpha(i);
            this.checkPaint.setAlpha(i);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.thumbPaint.setColorFilter(colorFilter);
            this.checkPaint.setColorFilter(colorFilter);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }
    }

    private void runSafely(String str, Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            Log.w(TAG, "Failed to " + str, th);
            renderCurrentScreenSafely();
        }
    }

    private void bindActionRowState(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, boolean z) {
        linearLayout.setEnabled(z);
        linearLayout.setClickable(z);
        Palette palette = this.palette;
        textView.setTextColor(z ? palette.textPrimary : palette.textDisabled);
        Palette palette2 = this.palette;
        textView2.setTextColor(z ? palette2.textSecondary : palette2.textDisabled);
        if (textView3 != null) {
            Palette palette3 = this.palette;
            textView3.setTextColor(z ? palette3.textSecondary : palette3.textDisabled);
        }
        linearLayout.setAlpha(z ? 1.0f : 0.92f);
    }

    private void bindSelectorRowState(LinearLayout linearLayout, TextView textView, TextView textView2, LinearLayout linearLayout2, TextView textView3, boolean z) {
        bindActionRowState(linearLayout, textView, textView2, textView3, z);
        if (linearLayout2 != null) {
            for (int i = 0; i < linearLayout2.getChildCount(); i++) {
                View childAt = linearLayout2.getChildAt(i);
                childAt.setEnabled(z);
                childAt.setAlpha(z ? 1.0f : 0.9f);
            }
        }
    }

    private AccessibleRow buildBaseRow() {
        AccessibleRow accessibleRow = new AccessibleRow(this);
        accessibleRow.setOrientation(0);
        accessibleRow.setGravity(16);
        accessibleRow.setMinimumHeight(m9154dp(64));
        accessibleRow.setPadding(m9154dp(16), m9154dp(16), m9154dp(16), m9154dp(16));
        accessibleRow.setBackground(buildRippleDrawable(0));
        accessibleRow.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return accessibleRow;
    }

    private LinearLayout buildDetailRowContainer() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(8388611);
        linearLayout.setTextAlignment(5);
        linearLayout.setPadding(m9154dp(16), m9154dp(16), m9154dp(16), m9154dp(16));
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        return linearLayout;
    }

    private LinearLayout buildSectionContainer(boolean z) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(8388611);
        linearLayout.setTextAlignment(5);
        linearLayout.setBackground(null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = 0;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setPadding(0, 0, 0, 0);
        return linearLayout;
    }

    private LinearLayout buildRowTextColumn(boolean z) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(8388627);
        linearLayout.setTextAlignment(5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
        layoutParams.gravity = 16;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setPaddingRelative(0, 0, z ? m9154dp(16) : 0, 0);
        return linearLayout;
    }

    private TextView buildRowTitle(CharSequence charSequence) {
        TextView textView = new TextView(this);
        textView.setTextColor(this.palette.textPrimary);
        textView.setTextSize(2, 16.0f);
        textView.setTypeface(Typeface.create("sans-serif", 0));
        textView.setLineSpacing(0.0f, 1.15f);
        textView.setGravity(8388627);
        textView.setTextAlignment(5);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        textView.setText(charSequence);
        return textView;
    }

    private TextView buildRowSummary(String str, boolean z) {
        TextView textView = new TextView(this);
        textView.setTextColor(this.palette.textSecondary);
        textView.setTextSize(2, 14.0f);
        textView.setLineSpacing(m9154dp(2), 1.15f);
        textView.setGravity(8388611);
        textView.setTextAlignment(5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m9154dp(4);
        textView.setLayoutParams(layoutParams);
        textView.setText(str);
        textView.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        if (z || isLikelyMonospace(str)) {
            textView.setTypeface(Typeface.MONOSPACE);
            textView.setTextSize(2, 12.0f);
            textView.setLineSpacing(0.0f, 1.0f);
        }
        return textView;
    }

    private TextView buildSectionTitle(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(this.palette.accent);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setAllCaps(false);
        textView.setGravity(8388611);
        textView.setTextAlignment(5);
        textView.setPaddingRelative(m9154dp(20), m9154dp(16), m9154dp(20), m9154dp(6));
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setAccessibilityHeading(true);
        }
        return textView;
    }

    private TextView buildSectionSummary(String str, boolean z) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(this.palette.textSecondary);
        textView.setTextSize(2, 13.0f);
        textView.setGravity(8388611);
        textView.setTextAlignment(5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = m9154dp(20);
        layoutParams.rightMargin = m9154dp(20);
        layoutParams.setMarginStart(m9154dp(20));
        layoutParams.setMarginEnd(m9154dp(20));
        layoutParams.topMargin = m9154dp(4);
        layoutParams.bottomMargin = m9154dp(8);
        textView.setLayoutParams(layoutParams);
        textView.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        if (z || isLikelyMonospace(str)) {
            textView.setTypeface(Typeface.MONOSPACE);
            textView.setTextSize(2, 12.0f);
        }
        return textView;
    }

    private TextView buildTrailingValue(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(this.palette.accent);
        textView.setTextSize(2, 13.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(16);
        return textView;
    }

    private LinearLayout buildSelectorSupportLine(GboardPatchesSettingsContract.SelectorRow selectorRow) {
        boolean z = (selectorRow.getCurrentValue() == null || selectorRow.getCurrentValue().isEmpty()) ? false : true;
        View buildPreviewButton = buildPreviewButton(selectorRow);
        if (!z && buildPreviewButton == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(8388627);
        linearLayout.setTextAlignment(5);
        linearLayout.setBaselineAligned(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m9154dp(4);
        linearLayout.setLayoutParams(layoutParams);
        if (z) {
            TextView buildCurrentValueChip = buildCurrentValueChip(selectorRow.getCurrentValue());
            buildCurrentValueChip.setContentDescription(text(C0070R.string.gboard_patches_current_value_label) + ": " + selectorRow.getCurrentValue());
            linearLayout.addView(buildCurrentValueChip, supportChipLayoutParams(0));
        }
        if (buildPreviewButton != null) {
            linearLayout.addView(buildPreviewButton, supportChipLayoutParams(z ? m9154dp(8) : 0));
        }
        return linearLayout;
    }

    private LinearLayout buildToggleSupportLine(GboardPatchesSettingsContract.ToggleRow toggleRow) {
        View buildPreviewButton = buildPreviewButton(toggleRow);
        if (buildPreviewButton == null) {
            return null;
        }
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(8388627);
        linearLayout.setTextAlignment(5);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = m9154dp(10);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.addView(buildPreviewButton);
        return linearLayout;
    }

    private TextView buildSupportLineLabel(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(this.palette.textSecondary);
        textView.setTextSize(2, 11.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setAllCaps(true);
        textView.setGravity(8388611);
        textView.setTextAlignment(5);
        return textView;
    }

    private TextView buildCurrentValueChip(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(this.palette.accent);
        textView.setTextSize(2, 13.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(8388627);
        textView.setTextAlignment(5);
        textView.setPadding(0, 0, 0, 0);
        return textView;
    }

    private TextView buildBetaBadge(String str) {
        TextView textView = new TextView(this);
        textView.setText(str);
        textView.setTextColor(this.palette.accent);
        textView.setTextSize(2, 10.0f);
        textView.setTypeface(Typeface.create("sans-serif-medium", 1));
        textView.setAllCaps(true);
        textView.setPadding(m9154dp(6), m9154dp(2), m9154dp(6), m9154dp(2));
        textView.setGravity(17);
        textView.setBackground(buildCardDrawable(this.palette.infoContainer, this.palette.surfaceStroke, m9154dp(4)));
        return textView;
    }

    private TextView buildChevronView() {
        TextView textView = new TextView(this);
        if (getResources().getConfiguration().getLayoutDirection() == 1) {
            textView.setText("‹");
        } else {
            textView.setText("›");
        }
        textView.setImportantForAccessibility(2);
        textView.setTextColor(this.palette.textSecondary);
        textView.setTextSize(2, 22.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setGravity(16);
        return textView;
    }

    private View buildPreviewButton(GboardPatchesSettingsContract.Row row) {
        final GboardPatchesSettingsContract.PreviewSpec previewSpec = row.getPreviewSpec();
        if (previewSpec == null) {
            return null;
        }
        TextView textView = new TextView(this);
        textView.setText(text(C0070R.string.gboard_patches_preview_label));
        textView.setTextColor(this.palette.accent);
        textView.setTextSize(2, 12.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setPadding(m9154dp(10), m9154dp(6), m9154dp(10), m9154dp(6));
        textView.setBackground(buildChipDrawable(this.palette.infoContainer, this.palette.surfaceStroke));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda55
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GboardPatchesSettingsActivity.this.lambda$buildPreviewButton$0(previewSpec, view);
            }
        });
        textView.setImportantForAccessibility(2);
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildPreviewButton$0(final GboardPatchesSettingsContract.PreviewSpec previewSpec, View view) {
        runSafely("show row preview", new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                GboardPatchesSettingsActivity.this.lambda$buildPreviewButton$1(previewSpec);
            }
        });
    }

    private LinearLayout.LayoutParams trailingLayoutParams(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = i;
        layoutParams.setMarginEnd(i);
        return layoutParams;
    }

    private LinearLayout.LayoutParams supportChipLayoutParams(int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        return layoutParams;
    }

    private boolean isLikelyMonospace(String str) {
        return str != null && str.contains("\n") && (str.contains("|--") || str.contains("`--") || str.contains("├─") || str.contains("└─") || str.contains("\n  |") || str.startsWith("[PC]") || str.startsWith("[This device]") || str.startsWith("http://") || str.startsWith("https://"));
    }

    private int toneBackground(GboardPatchesSettingsContract.StatusTone statusTone) {
        if (statusTone == GboardPatchesSettingsContract.StatusTone.WARNING) {
            return this.palette.warningContainer;
        }
        if (statusTone == GboardPatchesSettingsContract.StatusTone.INFO) {
            return this.palette.infoContainer;
        }
        return this.palette.surfaceAlt;
    }

    private Drawable buildChipDrawable(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(m9154dp(999));
        gradientDrawable.setStroke(m9154dp(1), i2);
        return gradientDrawable;
    }

    private void showConfirmDialog(String str, String str2, final Runnable runnable) {
        AlertDialog create = new AlertDialog.Builder(this).setTitle(str).setMessage(str2).setPositiveButton(text(C0070R.string.gboard_patches_confirm_action), new DialogInterface.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda20
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                GboardPatchesSettingsActivity.this.lambda$showConfirmDialog$0(runnable, dialogInterface, i);
            }
        }).setNegativeButton(text(C0070R.string.gboard_patches_dialog_cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity$$ExternalSyntheticLambda21
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                GboardPatchesSettingsActivity.this.lambda$showConfirmDialog$1(dialogInterface);
            }
        });
        try {
            create.show();
            onManagedDialogShown();
            tintDialogButtons(create);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to show confirmation dialog", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfirmDialog$0(Runnable runnable, DialogInterface dialogInterface, int i) {
        runSafely("confirm settings action", runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showConfirmDialog$1(DialogInterface dialogInterface) {
        onManagedDialogDismissed();
    }

    private void tintDialogButtons(AlertDialog alertDialog) {
        TextView textView;
        if (alertDialog == null) {
            return;
        }
        if (alertDialog.getWindow() != null) {
            alertDialog.getWindow().setBackgroundDrawable(buildCardDrawable(this.palette.surfaceAlt, this.palette.surfaceStroke, m9154dp(28)));
        }
        if (alertDialog.getListView() != null) {
            ListView listView = alertDialog.getListView();
            listView.setDivider(null);
            listView.setSelector(buildRippleDrawable(m9154dp(16)));
            listView.setOverScrollMode(2);
            final ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[]{-16842912}}, new int[]{this.palette.accent, blendAlpha(this.palette.textSecondary, 0.6f)});
            listView.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener(this) { // from class: com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity.7
                final /* synthetic */ GboardPatchesSettingsActivity this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public void onChildViewAdded(View view, View view2) {
                    if (view2 instanceof CheckedTextView) {
                        CheckedTextView checkedTextView = (CheckedTextView) view2;
                        checkedTextView.setTextColor(this.this$0.palette.textPrimary);
                        checkedTextView.setCheckMarkTintList(colorStateList);
                    }
                }

                @Override // android.view.ViewGroup.OnHierarchyChangeListener
                public void onChildViewRemoved(View view, View view2) {
                }
            });
            for (int i = 0; i < listView.getChildCount(); i++) {
                View childAt = listView.getChildAt(i);
                if (childAt instanceof CheckedTextView) {
                    CheckedTextView checkedTextView = (CheckedTextView) childAt;
                    checkedTextView.setTextColor(this.palette.textPrimary);
                    checkedTextView.setCheckMarkTintList(colorStateList);
                }
            }
        }
        try {
            int identifier = getResources().getIdentifier("alertTitle", "id", "android");
            if (identifier != 0 && (textView = (TextView) alertDialog.findViewById(identifier)) != null) {
                textView.setTextColor(this.palette.textPrimary);
            }
            TextView textView2 = (TextView) alertDialog.findViewById(R.id.message);
            if (textView2 != null) {
                textView2.setTextColor(this.palette.textSecondary);
            }
        } catch (Throwable th) {
        }
        Button button = alertDialog.getButton(-1);
        if (button != null) {
            button.setTextColor(this.palette.accent);
        }
        Button button2 = alertDialog.getButton(-2);
        if (button2 != null) {
            button2.setTextColor(this.palette.accent);
        }
        Button button3 = alertDialog.getButton(-3);
        if (button3 != null) {
            button3.setTextColor(this.palette.accent);
        }
    }

    private int parsePositiveInteger(String str) {
        if (str == null) {
            return -1;
        }
        try {
            int parseInt = Integer.parseInt(str.trim());
            if (parseInt > 0) {
                return parseInt;
            }
            return -1;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private int resolveCheckedIndex(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            if (strArr[i].equals(str)) {
                return i;
            }
        }
        return -1;
    }

    private Drawable buildCardDrawable(int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(i3);
        if (i2 != 0) {
            gradientDrawable.setStroke(m9154dp(1), i2);
        }
        return gradientDrawable;
    }

    private Drawable buildRippleDrawable(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(i);
        return new RippleDrawable(ColorStateList.valueOf(this.palette.pressedOverlay), null, gradientDrawable);
    }

    private Drawable buildInteractiveButtonDrawable(int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        float f = i3;
        gradientDrawable.setCornerRadius(f);
        if (i2 != 0) {
            gradientDrawable.setStroke(m9154dp(1), i2);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(f);
        return new RippleDrawable(ColorStateList.valueOf(this.palette.pressedOverlay), gradientDrawable, gradientDrawable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int blendAlpha(int i, float f) {
        return Color.argb(Math.round(Color.alpha(i) * f), Color.red(i), Color.green(i), Color.blue(i));
    }

    private String text(int i) {
        return GboardSettingsText.get(this, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dp */
    public int m9154dp(int i) {
        return Math.round(i * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dp */
    public int m9153dp(float f) {
        return Math.round(f * getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class AccessibleRow extends LinearLayout {
        private static final int ACTION_PREVIEW = 1346502657;
        private CharSequence accessibilityClassName;
        private Runnable previewAction;
        private CharSequence previewLabel;
        private CompoundButton stateControl;

        AccessibleRow(Context context) {
            super(context);
        }

        void describeAs(CompoundButton compoundButton, Class<?> cls) {
            this.stateControl = compoundButton;
            this.accessibilityClassName = cls.getName();
            compoundButton.setImportantForAccessibility(2);
        }

        void setPreviewAction(CharSequence charSequence, Runnable runnable) {
            this.previewLabel = charSequence;
            this.previewAction = runnable;
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            if (this.accessibilityClassName != null) {
                return this.accessibilityClassName;
            }
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            if (this.stateControl != null) {
                accessibilityNodeInfo.setCheckable(true);
                accessibilityNodeInfo.setChecked(this.stateControl.isChecked());
            }
            if (this.previewAction != null && isEnabled()) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(ACTION_PREVIEW, this.previewLabel));
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            if (this.stateControl != null) {
                accessibilityEvent.setChecked(this.stateControl.isChecked());
            }
        }

        @Override // android.view.View
        public boolean performAccessibilityAction(int i, Bundle bundle) {
            if (i == ACTION_PREVIEW && this.previewAction != null && isEnabled()) {
                this.previewAction.run();
                return true;
            }
            return super.performAccessibilityAction(i, bundle);
        }
    }

    private static final class PendingTextDocumentWrite {
        final Runnable completionAction;
        final String text;

        PendingTextDocumentWrite(String str, Runnable runnable) {
            this.text = str;
            this.completionAction = runnable;
        }
    }

    private static final class PendingBinaryDocumentWrite {
        final Runnable completionAction;
        final byte[] data;

        PendingBinaryDocumentWrite(byte[] bArr, Runnable runnable) {
            this.data = bArr;
            this.completionAction = runnable;
        }
    }

    private static final class Palette {
        final int accent;
        final int advancedContainer;
        final int backButtonBackground;
        final int infoContainer;
        final int onPrimary;
        final int pressedOverlay;
        final int surface;
        final int surfaceAlt;
        final int surfaceStroke;
        final int switchThumbUnchecked;
        final int switchTrackUnchecked;
        final int textDisabled;
        final int textPrimary;
        final int textSecondary;
        final int warningContainer;
        final int windowBackground;

        Palette(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            this.windowBackground = i;
            this.surface = i2;
            this.surfaceAlt = i3;
            this.surfaceStroke = i4;
            this.infoContainer = i5;
            this.warningContainer = i6;
            this.advancedContainer = i7;
            this.textPrimary = i8;
            this.textSecondary = i9;
            this.textDisabled = i10;
            this.accent = i11;
            this.pressedOverlay = i12;
            this.onPrimary = i13;
            this.switchTrackUnchecked = i14;
            this.switchThumbUnchecked = i15;
            this.backButtonBackground = i16;
        }

        Palette(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i11, i3, i9, i3);
        }

        static Palette forConfiguration(Configuration configuration) {
            return forContext(null, configuration);
        }

        static Palette forContext(Context context, Configuration configuration) {
            boolean z;
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int resolveSystemColor;
            int i7;
            int i8;
            int i9;
            int i10;
            int i11;
            int parseColor;
            int i12;
            int blendAlpha;
            boolean z2 = (configuration.uiMode & 48) == 32;
            if (context == null || Build.VERSION.SDK_INT < 31) {
                z = z2;
            } else {
                try {
                    if (z2) {
                        try {
                            int resolveSystemColor2 = resolveSystemColor(context, "system_surface_container_dark", resolveThemeColor(context, R.attr.colorBackground, resolveSystemColor(context, "system_accent1_900", context.getColor(R.color.system_neutral1_900))));
                            int resolveSystemColor3 = resolveSystemColor(context, "system_surface_bright_dark", resolveSystemColor(context, "system_surface_container_dark", resolveSystemColor(context, "system_accent1_800", context.getColor(R.color.system_neutral1_800))));
                            int resolveSystemColor4 = resolveSystemColor(context, "system_primary_dark", resolveThemeColor(context, R.attr.colorAccent, resolveThemeColor(context, R.attr.colorPrimary, context.getColor(R.color.system_accent1_200))));
                            int resolveThemeColor = resolveThemeColor(context, R.attr.textColorPrimary, resolveSystemColor(context, "system_on_surface_dark", context.getColor(R.color.system_neutral1_100)));
                            int resolveThemeColor2 = resolveThemeColor(context, R.attr.textColorSecondary, resolveSystemColor(context, "system_on_surface_variant_dark", context.getColor(R.color.system_neutral2_200)));
                            int blendAlpha2 = GboardPatchesSettingsActivity.blendAlpha(resolveThemeColor2, 0.45f);
                            z = z2;
                            int resolveSystemColor5 = resolveSystemColor(context, "system_on_primary_dark", resolveAttrByName(context, "materialColorOnPrimary", Color.parseColor("#002D64")));
                            int resolveSystemColor6 = resolveSystemColor(context, "system_surface_container_highest_dark", resolveSystemColor(context, "system_neutral2_800", Color.parseColor("#122256")));
                            int resolveSystemColor7 = resolveSystemColor(context, "system_outline_dark", resolveSystemColor(context, "system_neutral2_700", Color.parseColor("#6A749D")));
                            int resolveSystemColor8 = resolveSystemColor(context, "system_surface_container_highest_dark", resolveSystemColor(context, "system_accent1_800", Color.parseColor("#122256")));
                            i = resolveSystemColor3;
                            i2 = i;
                            i3 = i2;
                            i4 = resolveSystemColor5;
                            i5 = resolveSystemColor6;
                            i6 = resolveSystemColor7;
                            resolveSystemColor = resolveSystemColor(context, "system_accent1_800", context.getColor(R.color.system_accent1_800));
                            i7 = resolveSystemColor2;
                            i8 = resolveSystemColor4;
                            i9 = resolveThemeColor2;
                            i10 = resolveSystemColor8;
                            i11 = resolveThemeColor;
                            parseColor = Color.parseColor("#3F2D16");
                            i12 = blendAlpha2;
                            blendAlpha = GboardPatchesSettingsActivity.blendAlpha(resolveSystemColor4, 0.15f);
                        } catch (Throwable th) {
                            z = z2;
                        }
                    } else {
                        z = z2;
                        int resolveSystemColor9 = resolveSystemColor(context, "system_surface_container_light", resolveThemeColor(context, R.attr.colorBackground, context.getColor(R.color.system_neutral1_50)));
                        int resolveSystemColor10 = resolveSystemColor(context, "system_surface_bright_light", resolveSystemColor(context, "system_surface_container_lowest_light", -1));
                        int resolveSystemColor11 = resolveSystemColor(context, "system_primary_light", resolveThemeColor(context, R.attr.colorAccent, resolveThemeColor(context, R.attr.colorPrimary, context.getColor(R.color.system_accent1_600))));
                        int resolveThemeColor3 = resolveThemeColor(context, R.attr.textColorPrimary, resolveSystemColor(context, "system_on_surface_light", context.getColor(R.color.system_neutral1_900)));
                        int resolveThemeColor4 = resolveThemeColor(context, R.attr.textColorSecondary, resolveSystemColor(context, "system_on_surface_variant_light", context.getColor(R.color.system_neutral2_700)));
                        int blendAlpha3 = GboardPatchesSettingsActivity.blendAlpha(resolveThemeColor4, 0.45f);
                        int resolveSystemColor12 = resolveSystemColor(context, "system_on_primary_light", resolveAttrByName(context, "materialColorOnPrimary", -1));
                        int resolveSystemColor13 = resolveSystemColor(context, "system_surface_container_highest_light", resolveSystemColor(context, "system_neutral2_200", Color.parseColor("#D5DBFF")));
                        int resolveSystemColor14 = resolveSystemColor(context, "system_outline_light", resolveSystemColor(context, "system_neutral2_500", Color.parseColor("#717B9B")));
                        int resolveSystemColor15 = resolveSystemColor(context, "system_surface_container_high_light", resolveSystemColor(context, "system_neutral1_100", Color.parseColor("#DCE1FF")));
                        i2 = resolveSystemColor10;
                        i5 = resolveSystemColor13;
                        i6 = resolveSystemColor14;
                        i4 = resolveSystemColor12;
                        i = -1;
                        i3 = -1;
                        resolveSystemColor = resolveSystemColor(context, "system_accent1_100", context.getColor(R.color.system_accent1_100));
                        i7 = resolveSystemColor9;
                        i8 = resolveSystemColor11;
                        i9 = resolveThemeColor4;
                        i10 = resolveSystemColor15;
                        i11 = resolveThemeColor3;
                        parseColor = Color.parseColor("#FEF3C7");
                        i12 = blendAlpha3;
                        blendAlpha = GboardPatchesSettingsActivity.blendAlpha(resolveSystemColor11, 0.15f);
                    }
                    return new Palette(i7, i, i2, 0, resolveSystemColor, parseColor, i3, i11, i9, i12, i8, blendAlpha, i4, i5, i6, i10);
                } catch (Throwable th2) {
                }
            }
            if (context != null) {
                try {
                    int resolveThemeColor5 = resolveThemeColor(context, R.attr.colorBackground, z ? Color.parseColor("#081642") : Color.parseColor("#FEF7FF"));
                    int resolveThemeColor6 = resolveThemeColor(context, R.attr.colorAccent, resolveThemeColor(context, R.attr.colorPrimary, z ? Color.parseColor("#83AEFF") : Color.parseColor("#0058B9")));
                    int resolveThemeColor7 = resolveThemeColor(context, R.attr.textColorPrimary, Color.parseColor(z ? "#E0E4FF" : "#1D1B20"));
                    int resolveThemeColor8 = resolveThemeColor(context, R.attr.textColorSecondary, z ? Color.parseColor("#A0A9D5") : Color.parseColor("#505A81"));
                    return new Palette(resolveThemeColor5, z ? resolveThemeColor5 : -1, z ? Color.parseColor("#172860") : -1, 0, z ? Color.parseColor("#1B2F59") : Color.parseColor("#D9E2FF"), z ? Color.parseColor("#3F2D16") : Color.parseColor("#FEF3C7"), z ? Color.parseColor("#172860") : -1, resolveThemeColor7, resolveThemeColor8, GboardPatchesSettingsActivity.blendAlpha(resolveThemeColor8, 0.45f), resolveThemeColor6, GboardPatchesSettingsActivity.blendAlpha(resolveThemeColor6, 0.15f), z ? Color.parseColor("#002D64") : -1, z ? Color.parseColor("#122256") : Color.parseColor("#D5DBFF"), z ? Color.parseColor("#6A749D") : Color.parseColor("#717B9B"), z ? Color.parseColor("#122256") : Color.parseColor("#DCE1FF"));
                } catch (Throwable th3) {
                }
            }
            if (z) {
                return new Palette(Color.parseColor("#081642"), Color.parseColor("#081642"), Color.parseColor("#172860"), 0, Color.parseColor("#1B2F59"), Color.parseColor("#3F2D16"), Color.parseColor("#172860"), Color.parseColor("#E0E4FF"), Color.parseColor("#A0A9D5"), Color.parseColor("#546190"), Color.parseColor("#83AEFF"), Color.parseColor("#3383AEFF"), Color.parseColor("#002D64"), Color.parseColor("#122256"), Color.parseColor("#6A749D"), Color.parseColor("#122256"));
            }
            return new Palette(Color.parseColor("#E4E7FF"), -1, -1, 0, Color.parseColor("#D9E2FF"), Color.parseColor("#FEF3C7"), -1, Color.parseColor("#232D51"), Color.parseColor("#505A81"), Color.parseColor("#717B9B"), Color.parseColor("#0058B9"), Color.parseColor("#1F0058B9"), -1, Color.parseColor("#D5DBFF"), Color.parseColor("#717B9B"), Color.parseColor("#DCE1FF"));
        }

        private static int resolveSystemColor(Context context, String str, int i) {
            if (context == null) {
                return i;
            }
            try {
                int identifier = context.getResources().getIdentifier(str, "color", "android");
                if (identifier != 0) {
                    return context.getColor(identifier);
                }
            } catch (Throwable th) {
            }
            return i;
        }

        private static int resolveAttrByName(Context context, String str, int i) {
            if (context != null) {
                try {
                    int identifier = context.getResources().getIdentifier(str, "attr", context.getPackageName());
                    if (identifier == 0) {
                        identifier = context.getResources().getIdentifier(str, "attr", "android");
                    }
                    if (identifier != 0) {
                        return resolveThemeColor(context, identifier, i);
                    }
                } catch (Throwable th) {
                }
                return i;
            }
            return i;
        }

        private static int resolveThemeColor(Context context, int i, int i2) {
            if (context == null) {
                return i2;
            }
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(i, typedValue, true)) {
                if (typedValue.type >= 28 && typedValue.type <= 31) {
                    return typedValue.data;
                }
                if (typedValue.resourceId != 0) {
                    try {
                        return context.getColor(typedValue.resourceId);
                    } catch (Throwable th) {
                    }
                }
            }
            return i2;
        }
    }
}
