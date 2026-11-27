package com.akshaykadam.pixelboard.extension.updater;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import com.akshaykadam.pixelboard.extension.BuildConfig;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PixelBoardUpdateManager {
    private static final ExecutorService EXECUTOR = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager$$ExternalSyntheticLambda3
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return PixelBoardUpdateManager.lambda$static$0(runnable);
        }
    });
    public static final String GITHUB_REPO_API = "https://api.github.com/repos/Akshayykadam/PixelBoard/releases/latest";
    public static final String GITHUB_REPO_RELEASES_WEB = "https://github.com/Akshayykadam/PixelBoard/releases";
    private static final String PREF_KEY_ACTIVE_DOWNLOAD_ID = "active_download_id";
    private static final String PREF_KEY_AUTO_CHECK = "auto_check_updates";
    private static final String PREF_KEY_CACHED_APK_NAME = "cached_apk_name";
    private static final String PREF_KEY_CACHED_APK_SIZE = "cached_apk_size";
    private static final String PREF_KEY_CACHED_APK_URL = "cached_apk_url";
    private static final String PREF_KEY_CACHED_CHANGELOG = "cached_changelog";
    private static final String PREF_KEY_CACHED_HTML_URL = "cached_html_url";
    private static final String PREF_KEY_CACHED_PUBLISHED_AT = "cached_published_at";
    private static final String PREF_KEY_CACHED_TITLE = "cached_title";
    private static final String PREF_KEY_CACHED_VERSION = "cached_version";
    private static final String PREF_KEY_LAST_CHECK_TIME = "last_check_timestamp";
    private static final String PREF_NAME = "pixelboard_updates";
    private static final String TAG = "PixelBoardUpdate";
    private static volatile PixelBoardUpdateManager instance;
    private ReleaseInfo currentReleaseInfo;
    private BroadcastReceiver downloadReceiver;
    private Uri lastDownloadedApkUri;
    private Status currentStatus = Status.IDLE;
    private String lastErrorMessage = BuildConfig.VERSION_NAME;

    public enum Status {
        IDLE,
        CHECKING,
        UPDATE_AVAILABLE,
        UP_TO_DATE,
        DOWNLOADING,
        DOWNLOAD_COMPLETED,
        ERROR
    }

    public interface UpdateCallback {
        void onUpdateResult(Status status, ReleaseInfo releaseInfo, String str);
    }

    static /* synthetic */ Thread lambda$static$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "PixelBoardUpdateChecker");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void postToMain(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        try {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                new Handler(mainLooper).post(runnable);
                return;
            }
        } catch (Throwable th) {
        }
        runnable.run();
    }

    private PixelBoardUpdateManager() {
    }

    public static PixelBoardUpdateManager getInstance() {
        if (instance == null) {
            synchronized (PixelBoardUpdateManager.class) {
                if (instance == null) {
                    instance = new PixelBoardUpdateManager();
                }
            }
        }
        return instance;
    }

    public Status getCurrentStatus() {
        return this.currentStatus;
    }

    void setCurrentStatusForTest(Status status) {
        this.currentStatus = status;
    }

    public ReleaseInfo getCurrentReleaseInfo() {
        return this.currentReleaseInfo;
    }

    public String getLastErrorMessage() {
        return this.lastErrorMessage;
    }

    public Uri getLastDownloadedApkUri() {
        return this.lastDownloadedApkUri;
    }

    public void setLastDownloadedApkUri(Uri uri) {
        this.lastDownloadedApkUri = uri;
    }

    public static SharedPreferences preferences(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(PREF_NAME, 0);
    }

    public static boolean isAutoCheckEnabled(Context context) {
        SharedPreferences preferences = preferences(context);
        return preferences == null || preferences.getBoolean(PREF_KEY_AUTO_CHECK, true);
    }

    public static void setAutoCheckEnabled(Context context, boolean z) {
        SharedPreferences preferences = preferences(context);
        if (preferences != null) {
            preferences.edit().putBoolean(PREF_KEY_AUTO_CHECK, z).apply();
        }
    }

    public static long getLastCheckTime(Context context) {
        SharedPreferences preferences = preferences(context);
        if (preferences != null) {
            return preferences.getLong(PREF_KEY_LAST_CHECK_TIME, 0L);
        }
        return 0L;
    }

    public ReleaseInfo getCachedReleaseInfo(Context context) {
        if (this.currentReleaseInfo != null) {
            return this.currentReleaseInfo;
        }
        SharedPreferences preferences = preferences(context);
        if (preferences == null || !preferences.contains(PREF_KEY_CACHED_VERSION)) {
            return null;
        }
        String string = preferences.getString(PREF_KEY_CACHED_VERSION, BuildConfig.VERSION_NAME);
        if (string.isEmpty()) {
            return null;
        }
        ReleaseInfo releaseInfo = new ReleaseInfo(string, preferences.getString(PREF_KEY_CACHED_TITLE, BuildConfig.VERSION_NAME), preferences.getString(PREF_KEY_CACHED_CHANGELOG, BuildConfig.VERSION_NAME), preferences.getString(PREF_KEY_CACHED_PUBLISHED_AT, BuildConfig.VERSION_NAME), preferences.getString(PREF_KEY_CACHED_HTML_URL, BuildConfig.VERSION_NAME), preferences.getString(PREF_KEY_CACHED_APK_URL, BuildConfig.VERSION_NAME), preferences.getString(PREF_KEY_CACHED_APK_NAME, BuildConfig.VERSION_NAME), preferences.getLong(PREF_KEY_CACHED_APK_SIZE, 0L));
        this.currentReleaseInfo = releaseInfo;
        return releaseInfo;
    }

    public void checkForUpdates(final Context context, final String str, final UpdateCallback updateCallback) {
        this.currentStatus = Status.CHECKING;
        this.lastErrorMessage = BuildConfig.VERSION_NAME;
        if (updateCallback != null) {
            updateCallback.onUpdateResult(Status.CHECKING, this.currentReleaseInfo, null);
        }
        EXECUTOR.execute(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                PixelBoardUpdateManager.this.lambda$checkForUpdates$0(context, str, updateCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkForUpdates$0(Context context, String str, final UpdateCallback updateCallback) {
        HttpURLConnection httpURLConnection;
        int responseCode;
        long j;
        String str2;
        String str3;
        long j2;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(GITHUB_REPO_API).openConnection();
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Accept", "application/vnd.github.v3+json");
                    httpURLConnection.setRequestProperty("User-Agent", "PixelBoard-Android-App");
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(15000);
                    responseCode = httpURLConnection.getResponseCode();
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection2 = httpURLConnection;
                    try {
                        Log.w(TAG, "Update check failed", th);
                        this.currentStatus = Status.ERROR;
                        this.lastErrorMessage = th.getMessage() != null ? th.getMessage() : "Network error";
                        postToMain(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                PixelBoardUpdateManager.this.lambda$checkForUpdates$2(updateCallback);
                            }
                        });
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return;
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            if (responseCode != 200) {
                throw new IllegalStateException("GitHub API returned HTTP " + responseCode);
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else {
                    sb.append(readLine).append('\n');
                }
            }
            bufferedReader.close();
            JSONObject jSONObject = new JSONObject(sb.toString());
            String optString = jSONObject.optString("tag_name", BuildConfig.VERSION_NAME);
            String optString2 = jSONObject.optString("name", BuildConfig.VERSION_NAME);
            String optString3 = jSONObject.optString("body", BuildConfig.VERSION_NAME);
            String optString4 = jSONObject.optString("published_at", BuildConfig.VERSION_NAME);
            String optString5 = jSONObject.optString("html_url", GITHUB_REPO_RELEASES_WEB);
            JSONArray optJSONArray = jSONObject.optJSONArray("assets");
            if (optJSONArray == null) {
                j = 0;
            } else {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        String optString6 = optJSONObject.optString("name", BuildConfig.VERSION_NAME);
                        if (optString6.endsWith(".apk")) {
                            String optString7 = optJSONObject.optString("browser_download_url", BuildConfig.VERSION_NAME);
                            long optLong = optJSONObject.optLong("size", 0L);
                            str2 = optString7;
                            str3 = optString6;
                            j2 = optLong;
                            break;
                        }
                    }
                }
                j = 0;
            }
            str2 = BuildConfig.VERSION_NAME;
            str3 = str2;
            j2 = j;
            final ReleaseInfo releaseInfo = new ReleaseInfo(optString, optString2, optString3, optString4, optString5, str2, str3, j2);
            this.currentReleaseInfo = releaseInfo;
            saveToCache(context, releaseInfo);
            this.currentStatus = releaseInfo.isNewerThan(str) ? Status.UPDATE_AVAILABLE : Status.UP_TO_DATE;
            postToMain(new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PixelBoardUpdateManager.this.lambda$checkForUpdates$1(updateCallback, releaseInfo);
                }
            });
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
        } catch (Throwable th3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkForUpdates$1(UpdateCallback updateCallback, ReleaseInfo releaseInfo) {
        if (updateCallback != null) {
            updateCallback.onUpdateResult(this.currentStatus, releaseInfo, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$checkForUpdates$2(UpdateCallback updateCallback) {
        if (updateCallback != null) {
            updateCallback.onUpdateResult(Status.ERROR, this.currentReleaseInfo, this.lastErrorMessage);
        }
    }

    private void saveToCache(Context context, ReleaseInfo releaseInfo) {
        SharedPreferences preferences = preferences(context);
        if (preferences == null || releaseInfo == null) {
            return;
        }
        preferences.edit().putLong(PREF_KEY_LAST_CHECK_TIME, System.currentTimeMillis()).putString(PREF_KEY_CACHED_VERSION, releaseInfo.getVersion()).putString(PREF_KEY_CACHED_TITLE, releaseInfo.getTitle()).putString(PREF_KEY_CACHED_CHANGELOG, releaseInfo.getChangelog()).putString(PREF_KEY_CACHED_HTML_URL, releaseInfo.getHtmlUrl()).putString(PREF_KEY_CACHED_APK_URL, releaseInfo.getApkDownloadUrl()).putString(PREF_KEY_CACHED_APK_NAME, releaseInfo.getApkFileName()).putLong(PREF_KEY_CACHED_APK_SIZE, releaseInfo.getApkSizeBytes()).putString(PREF_KEY_CACHED_PUBLISHED_AT, releaseInfo.getPublishedAt()).apply();
    }

    public void downloadAndInstall(Activity activity, ReleaseInfo releaseInfo, Runnable runnable) {
        if (activity == null || releaseInfo == null) {
            return;
        }
        if (!releaseInfo.hasApkAsset()) {
            openReleasePage(activity, releaseInfo.getHtmlUrl());
            return;
        }
        DownloadManager downloadManager = (DownloadManager) activity.getSystemService("download");
        if (downloadManager == null) {
            openReleasePage(activity, releaseInfo.getApkDownloadUrl());
            return;
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(releaseInfo.getApkDownloadUrl()));
            request.setTitle("PixelBoard " + releaseInfo.getVersion());
            request.setDescription("Downloading PixelBoard update...");
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, releaseInfo.getApkFileName());
            request.setMimeType("application/vnd.android.package-archive");
            long enqueue = downloadManager.enqueue(request);
            SharedPreferences preferences = preferences(activity);
            if (preferences != null) {
                preferences.edit().putLong(PREF_KEY_ACTIVE_DOWNLOAD_ID, enqueue).apply();
            }
            this.currentStatus = Status.DOWNLOADING;
            Toast.makeText(activity, "Downloading PixelBoard v" + releaseInfo.getVersion() + "...", 0).show();
            if (runnable != null) {
                runnable.run();
            }
            registerDownloadReceiver(activity.getApplicationContext(), enqueue, runnable);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to enqueue APK download", th);
            Toast.makeText(activity, "Failed to start download: " + th.getMessage(), 1).show();
            openReleasePage(activity, releaseInfo.getApkDownloadUrl());
        }
    }

    private void registerDownloadReceiver(final Context context, final long j, final Runnable runnable) {
        if (this.downloadReceiver != null) {
            try {
                context.unregisterReceiver(this.downloadReceiver);
            } catch (Throwable th) {
            }
            this.downloadReceiver = null;
        }
        this.downloadReceiver = new BroadcastReceiver(this) { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager.1
            final /* synthetic */ PixelBoardUpdateManager this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                DownloadManager downloadManager;
                if (intent == null || !"android.intent.action.DOWNLOAD_COMPLETE".equals(intent.getAction()) || intent.getLongExtra("extra_download_id", -1L) != j || (downloadManager = (DownloadManager) context2.getSystemService("download")) == null) {
                    return;
                }
                DownloadManager.Query query = new DownloadManager.Query();
                query.setFilterById(j);
                try {
                    Cursor query2 = downloadManager.query(query);
                    if (query2 != null) {
                        try {
                            if (query2.moveToFirst()) {
                                int i = query2.getInt(query2.getColumnIndex("status"));
                                if (i == 8) {
                                    Uri uriForDownloadedFile = downloadManager.getUriForDownloadedFile(j);
                                    this.this$0.currentStatus = Status.DOWNLOAD_COMPLETED;
                                    this.this$0.lastDownloadedApkUri = uriForDownloadedFile;
                                    if (runnable != null) {
                                        PixelBoardUpdateManager.postToMain(runnable);
                                    }
                                    if (uriForDownloadedFile != null) {
                                        PixelBoardUpdateManager.promptInstallApk(context2, uriForDownloadedFile);
                                    }
                                } else if (i == 16) {
                                    this.this$0.currentStatus = Status.ERROR;
                                    this.this$0.lastErrorMessage = "Download failed";
                                    if (runnable != null) {
                                        PixelBoardUpdateManager.postToMain(runnable);
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                    if (query2 != null) {
                        query2.close();
                    }
                } catch (Throwable th2) {
                    try {
                        Log.w(PixelBoardUpdateManager.TAG, "Failed to inspect completed download", th2);
                        try {
                            context.unregisterReceiver(this);
                        } catch (Throwable th3) {
                        }
                    } finally {
                        try {
                            context.unregisterReceiver(this);
                        } catch (Throwable th4) {
                        }
                        this.this$0.downloadReceiver = null;
                    }
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(this.downloadReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"), 2);
        } else {
            context.registerReceiver(this.downloadReceiver, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        }
    }

    public static void promptInstallApk(final Context context, Uri uri) {
        if (context == null || uri == null) {
            return;
        }
        if (!context.getPackageManager().canRequestPackageInstalls() && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            if (!activity.isFinishing()) {
                new AlertDialog.Builder(activity).setTitle("Install Permission Required").setMessage("To install downloaded updates directly, PixelBoard needs permission to install unknown apps. Please allow it in the next screen.").setPositiveButton("Settings", new DialogInterface.OnClickListener() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        PixelBoardUpdateManager.lambda$promptInstallApk$0(context, dialogInterface, i);
                    }
                }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
                return;
            }
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            intent.addFlags(268435457);
            context.startActivity(intent);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to trigger APK install intent", th);
            Toast.makeText(context, "Could not open installer: " + th.getMessage(), 1).show();
        }
    }

    static /* synthetic */ void lambda$promptInstallApk$0(Context context, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void openReleasePage(Context context, String str) {
        if (context == null) {
            return;
        }
        if (str == null || str.isEmpty()) {
            str = GITHUB_REPO_RELEASES_WEB;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to open release URL: " + str, th);
        }
    }
}
