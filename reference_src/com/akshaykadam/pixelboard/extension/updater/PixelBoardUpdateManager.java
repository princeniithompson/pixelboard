package com.akshaykadam.pixelboard.extension.updater;

public final class PixelBoardUpdateManager {
    private static final ExecutorService EXECUTOR = null;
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
    private static PixelBoardUpdateManager instance;
    private ReleaseInfo currentReleaseInfo;
    private PixelBoardUpdateManager$Status currentStatus;
    private BroadcastReceiver downloadReceiver;
    private Uri lastDownloadedApkUri;
    private String lastErrorMessage;

    public static void $r8$lambda$tX0kg40Y1x53Man-e-pO1qPmotU(PixelBoardUpdateManager p0, PixelBoardUpdateManager$UpdateCallback p1, ReleaseInfo p2) {
        p0.lambda$checkForUpdates$1(p1, p2);
        return;
    }

    public static void $r8$lambda$vUftFYBrD8yl3c08bdA71_MGmfw(PixelBoardUpdateManager p0, PixelBoardUpdateManager$UpdateCallback p1) {
        p0.lambda$checkForUpdates$2(p1);
        return;
    }

    public static void $r8$lambda$yxQPQ4Nuqcu-FfuJQ-8Tbat6Zrk(PixelBoardUpdateManager p0, Context p1, String p2, PixelBoardUpdateManager$UpdateCallback p3) {
        p0.lambda$checkForUpdates$0(p1, p2, p3);
        return;
    }

    static void -$$Nest$fputcurrentStatus(PixelBoardUpdateManager p0, PixelBoardUpdateManager$Status p1) {
        currentStatus = p1;
        return;
    }

    static void -$$Nest$fputdownloadReceiver(PixelBoardUpdateManager p0, BroadcastReceiver p1) {
        downloadReceiver = p1;
        return;
    }

    static void -$$Nest$fputlastDownloadedApkUri(PixelBoardUpdateManager p0, Uri p1) {
        lastDownloadedApkUri = p1;
        return;
    }

    static void -$$Nest$fputlastErrorMessage(PixelBoardUpdateManager p0, String p1) {
        lastErrorMessage = p1;
        return;
    }

    static void -$$Nest$smpostToMain(Runnable p0) {
        PixelBoardUpdateManager.postToMain(p0);
        return;
    }

    static <clinit>() {
        new PixelBoardUpdateManager$$ExternalSyntheticLambda3();
        Executors.newSingleThreadExecutor(new PixelBoardUpdateManager$$ExternalSyntheticLambda3(..));
        EXECUTOR = Executors.newSingleThreadExecutor(..);
        return;
    }

    private PixelBoardUpdateManager() {
        new Object();
        currentStatus = PixelBoardUpdateManager$Status.IDLE;
        lastErrorMessage = "";
        return;
    }

    public static PixelBoardUpdateManager getInstance() {
        if (if-nez(PixelBoardUpdateManager.instance)) goto L_17;
        if (if-nez(PixelBoardUpdateManager.instance)) goto L_12;
        new PixelBoardUpdateManager();
        instance = new PixelBoardUpdateManager(..);
      L_12:
        throw new PixelBoardUpdateManager(..);
      L_17:
        return PixelBoardUpdateManager.instance;
    }

    public static long getLastCheckTime(Context p0) {
        PixelBoardUpdateManager.preferences(p0);
        if (if-eqz(PixelBoardUpdateManager.preferences(..))) goto L_e;
        SharedPreferences.getLong("last_check_timestamp", 0L, v1);
      L_e:
        return SharedPreferences.getLong(..);
    }

    public static boolean isAutoCheckEnabled(Context p0) {
        PixelBoardUpdateManager.preferences(p0);
        if (if-eqz(PixelBoardUpdateManager.preferences(..))) goto L_11;
        SharedPreferences.getBoolean("auto_check_updates", 1);
        if (if-eqz(SharedPreferences.getBoolean(..))) goto L_10;
      L_10:
      L_11:
        return 0;
    }

    private void lambda$checkForUpdates$0(Context p0, String p1, PixelBoardUpdateManager$UpdateCallback p2) {
        new URL("https://api.github.com/repos/Akshayykadam/PixelBoard/releases/latest");
        new URL(..).openConnection();
        URL.openConnection(..).setRequestMethod("GET");
        URL.openConnection(..).setRequestProperty("Accept", "application/vnd.github.v3+json");
        URL.openConnection(..).setRequestProperty("User-Agent", "PixelBoard-Android-App");
        URL.openConnection(..).setConnectTimeout(10000);
        URL.openConnection(..).setReadTimeout(15000);
        URL.openConnection(..).getResponseCode();
        if (if-ne(HttpURLConnection.getResponseCode(..), 200)) goto L_fa;
        URL.openConnection(..).getInputStream();
        new InputStreamReader(HttpURLConnection.getInputStream(..), StandardCharsets.UTF_8);
        new BufferedReader(new InputStreamReader(..));
        new StringBuilder();
      L_50:
        new BufferedReader(..).readLine();
        if (if-eqz(BufferedReader.readLine(..))) goto L_60;
        new StringBuilder(..).append(BufferedReader.readLine(..));
        StringBuilder.append(..).append(10);
      L_60:
        new BufferedReader(..).close();
        new StringBuilder(..).toString();
        new JSONObject(StringBuilder.toString(..));
        new JSONObject(..).optString("tag_name", "");
        new JSONObject(..).optString("name", "");
        new JSONObject(..).optString("body", "");
        new JSONObject(..).optString("published_at", "");
        new JSONObject(..).optString("html_url", "https://github.com/Akshayykadam/PixelBoard/releases");
        new JSONObject(..).optJSONArray("assets");
        if (if-eqz(JSONObject.optJSONArray(..))) goto L_cc;
      L_96:
        JSONObject.optJSONArray(..).length();
        if (if-ge(0, JSONArray.length(..))) goto L_c9;
        JSONObject.optJSONArray(..).optJSONObject(0);
        if (if-nez(JSONArray.optJSONObject(..))) goto L_a5;
      L_a5:
        JSONArray.optJSONObject(..).optString("name", "");
        JSONObject.optString(..).endsWith(".apk");
        if (if-eqz(String.endsWith(..))) goto L_c4;
        JSONArray.optJSONObject(..).optString("browser_download_url", "");
        JSONArray.optJSONObject(..).optLong("size", 0L, "https://github.com/Akshayykadam/PixelBoard/releases");
      L_c4:
      L_c6:
      L_c9:
      L_cc:
      L_ce:
      L_d1:
        new ReleaseInfo(JSONObject.optString(..), JSONObject.optString(..), JSONObject.optString(..), JSONObject.optString(..), JSONObject.optString(..), JSONObject.optString(..), JSONObject.optString(..), 0L, v16);
        currentReleaseInfo = new ReleaseInfo(..);
        PixelBoardUpdateManager.saveToCache(p0, new ReleaseInfo(..));
        new ReleaseInfo(..).isNewerThan(p1);
        if (if-eqz(ReleaseInfo.isNewerThan(..))) goto L_e8;
      L_e8:
      L_ea:
        currentStatus = PixelBoardUpdateManager$Status.UP_TO_DATE;
        new PixelBoardUpdateManager$$ExternalSyntheticLambda1(this, p2, new ReleaseInfo(..));
        PixelBoardUpdateManager.postToMain(new PixelBoardUpdateManager$$ExternalSyntheticLambda1(..));
        if (if-eqz(URL.openConnection(..))) goto L_141;
        URL.openConnection(..).disconnect();
      L_fa:
        new StringBuilder();
        new StringBuilder(..).append("GitHub API returned HTTP ");
        StringBuilder.append(..).append(JSONObject.optJSONArray(..));
        StringBuilder.append(..).toString();
        new IllegalStateException(StringBuilder.toString(..));
        throw new IllegalStateException(..);
      L_117:
        Log.w("PixelBoardUpdate", "Update check failed", new IllegalStateException(..));
        currentStatus = PixelBoardUpdateManager$Status.ERROR;
        new IllegalStateException(..).getMessage();
        if (if-eqz(Throwable.getMessage(..))) goto L_12d;
        new IllegalStateException(..).getMessage();
      L_12d:
      L_12f:
        lastErrorMessage = "Network error";
        new PixelBoardUpdateManager$$ExternalSyntheticLambda2(this, p2);
        PixelBoardUpdateManager.postToMain(new PixelBoardUpdateManager$$ExternalSyntheticLambda2(..));
        if (if-eqz(URL.openConnection(..))) goto L_141;
        URL.openConnection(..).disconnect();
      L_13e:
      L_141:
        return;
        if (if-eqz(URL.openConnection(..))) goto L_14b;
        URL.openConnection(..).disconnect();
      L_14b:
        throw new PixelBoardUpdateManager$$ExternalSyntheticLambda2(..);
    }

    private void lambda$checkForUpdates$1(PixelBoardUpdateManager$UpdateCallback p0, ReleaseInfo p1) {
        if (if-eqz(p0)) goto L_8;
        p0.onUpdateResult(currentStatus, p1, 0);
      L_8:
        return;
    }

    private void lambda$checkForUpdates$2(PixelBoardUpdateManager$UpdateCallback p0) {
        if (if-eqz(p0)) goto L_b;
        p0.onUpdateResult(PixelBoardUpdateManager$Status.ERROR, currentReleaseInfo, lastErrorMessage);
      L_b:
        return;
    }

    static void lambda$promptInstallApk$0(Context p0, DialogInterface p1, int p2) {
        p0.getPackageName();
        new StringBuilder();
        new StringBuilder(..).append("package:");
        StringBuilder.append(..).append(Context.getPackageName(..));
        StringBuilder.append(..).toString();
        Uri.parse(StringBuilder.toString(..));
        new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse(..));
        new Intent(..).addFlags(0x10000000);
        p0.startActivity(new Intent(..));
        return;
    }

    static Thread lambda$static$0(Runnable p0) {
        new Thread(p0, "PixelBoardUpdateChecker");
        new Thread(..).setDaemon(1);
        return new Thread(..);
    }

    public static void openReleasePage(Context p0, String p1) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        if (if-eqz(p1)) goto L_c;
        p1.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_c;
      L_c:
      L_e:
        Uri.parse("https://github.com/Akshayykadam/PixelBoard/releases");
        new Intent("android.intent.action.VIEW", Uri.parse(..));
        new Intent(..).addFlags(0x10000000);
        p0.startActivity(new Intent(..));
        new StringBuilder();
        new StringBuilder(..).append("Failed to open release URL: ");
        StringBuilder.append(..).append("https://github.com/Akshayykadam/PixelBoard/releases");
        StringBuilder.append(..).toString();
        Log.w("PixelBoardUpdate", StringBuilder.toString(..), p0);
      L_3b:
        return;
    }

    private static void postToMain(Runnable p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        Looper.getMainLooper();
        if (if-eqz(Looper.getMainLooper(..))) goto L_12;
        new Handler(Looper.getMainLooper(..));
        new Handler(..).post(p0);
        return;
      L_12:
      L_14:
        p0.run();
        return;
    }

    public static SharedPreferences preferences(Context p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        0.getSharedPreferences("pixelboard_updates", 0);
        return Context.getSharedPreferences(..);
    }

    public static void promptInstallApk(Context p0, Uri p1) {
        if (if-eqz(p0)) goto L_83;
        if (if-nez(p1)) goto L_6;
      L_6:
        p0.getPackageManager();
        Context.getPackageManager(..).canRequestPackageInstalls();
        if (if-nez(PackageManager.canRequestPackageInstalls(..))) goto L_45;
        if (if-eqz(PackageManager.canRequestPackageInstalls(..))) goto L_45;
        p0.isFinishing();
        if (if-nez(Activity.isFinishing(..))) goto L_45;
        new AlertDialog$Builder(p0);
        new AlertDialog$Builder(..).setTitle("Install Permission Required");
        AlertDialog$Builder.setTitle(..).setMessage("To install downloaded updates directly, PixelBoard needs permission to install unknown apps. Please allow it in the next screen.");
        new PixelBoardUpdateManager$$ExternalSyntheticLambda0(p0);
        AlertDialog$Builder.setMessage(..).setPositiveButton("Settings", new PixelBoardUpdateManager$$ExternalSyntheticLambda0(..));
        AlertDialog$Builder.setNegativeButton("Cancel", 0);
        AlertDialog$Builder.show();
        return;
      L_45:
        new Intent("android.intent.action.VIEW");
        new Intent(..).setDataAndType("Cancel", "application/vnd.android.package-archive");
        new Intent(..).addFlags(268435457);
        Context.startActivity(new Intent(..));
        Log.w("PixelBoardUpdate", "Failed to trigger APK install intent", 268435457);
        268435457.getMessage();
        new StringBuilder();
        new StringBuilder(..).append("Could not open installer: ");
        StringBuilder.append(..).append(Throwable.getMessage(..));
        StringBuilder.append(..).toString();
        Toast.makeText(AlertDialog$Builder.setNegativeButton(..), StringBuilder.toString(..), 1);
        Toast.makeText(..).show();
      L_82:
        return;
      L_83:
        return;
    }

    private void registerDownloadReceiver(Context p0, long p1, Runnable p2) {
        if (if-eqz(downloadReceiver)) goto L_e;
        p0.unregisterReceiver(downloadReceiver);
      L_b:
        downloadReceiver = 0;
      L_e:
        new PixelBoardUpdateManager$1(this, p1, v4, p2, p0);
        downloadReceiver = new PixelBoardUpdateManager$1(..);
        if (if-lt(Build$VERSION.SDK_INT, 33)) goto L_2d;
        new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        p0.registerReceiver(downloadReceiver, new IntentFilter(..), 2);
      L_2d:
        new IntentFilter(2);
        p0.registerReceiver(downloadReceiver, new IntentFilter(..));
      L_37:
        return;
    }

    private void saveToCache(Context p0, ReleaseInfo p1) {
        PixelBoardUpdateManager.preferences(p0);
        if (if-eqz(PixelBoardUpdateManager.preferences(..))) goto L_6b;
        if (if-nez(p1)) goto L_9;
      L_9:
        SharedPreferences.edit();
        System.currentTimeMillis();
        SharedPreferences.edit(..).putLong("last_check_timestamp", System.currentTimeMillis(..), v1);
        p1.getVersion();
        SharedPreferences$Editor.putLong(..).putString("cached_version", ReleaseInfo.getVersion(..));
        p1.getTitle();
        SharedPreferences$Editor.putString("cached_title", ReleaseInfo.getTitle(..));
        p1.getChangelog();
        SharedPreferences$Editor.putString("cached_changelog", ReleaseInfo.getChangelog(..));
        p1.getHtmlUrl();
        SharedPreferences$Editor.putString("cached_html_url", ReleaseInfo.getHtmlUrl(..));
        p1.getApkDownloadUrl();
        SharedPreferences$Editor.putString("cached_apk_url", ReleaseInfo.getApkDownloadUrl(..));
        p1.getApkFileName();
        SharedPreferences$Editor.putString("cached_apk_name", ReleaseInfo.getApkFileName(..));
        p1.getApkSizeBytes();
        SharedPreferences$Editor.putLong("cached_apk_size", ReleaseInfo.getApkSizeBytes(..), "cached_apk_name");
        p1.getPublishedAt();
        SharedPreferences$Editor.putLong(..).putString("cached_published_at", ReleaseInfo.getPublishedAt(..));
        SharedPreferences$Editor.apply();
        return;
      L_6b:
        return;
    }

    public static void setAutoCheckEnabled(Context p0, boolean p1) {
        PixelBoardUpdateManager.preferences(p0);
        if (if-eqz(PixelBoardUpdateManager.preferences(..))) goto L_13;
        SharedPreferences.edit();
        SharedPreferences.edit(..).putBoolean("auto_check_updates", p1);
        SharedPreferences$Editor.apply();
      L_13:
        return;
    }

    public void checkForUpdates(Context p0, String p1, PixelBoardUpdateManager$UpdateCallback p2) {
        currentStatus = PixelBoardUpdateManager$Status.CHECKING;
        lastErrorMessage = "";
        if (if-eqz(p2)) goto L_12;
        p2.onUpdateResult(PixelBoardUpdateManager$Status.CHECKING, currentReleaseInfo, 0);
      L_12:
        new PixelBoardUpdateManager$$ExternalSyntheticLambda4(this, p0, p1, p2);
        PixelBoardUpdateManager.EXECUTOR.execute(new PixelBoardUpdateManager$$ExternalSyntheticLambda4(..));
        return;
    }

    public void downloadAndInstall(Activity p0, ReleaseInfo p1, Runnable p2) {
        if (if-eqz(p0)) goto L_df;
        if (if-nez(p1)) goto L_6;
      L_6:
        p1.hasApkAsset();
        if (if-nez(ReleaseInfo.hasApkAsset(..))) goto L_14;
        p1.getHtmlUrl();
        PixelBoardUpdateManager.openReleasePage(p0, ReleaseInfo.getHtmlUrl(..));
        return;
      L_14:
        p0.getSystemService("download");
        if (if-nez(Activity.getSystemService(..))) goto L_26;
        ReleaseInfo.getHtmlUrl(..).getApkDownloadUrl();
        PixelBoardUpdateManager.openReleasePage(p0, ReleaseInfo.getApkDownloadUrl(..));
        return;
      L_26:
        ReleaseInfo.getApkDownloadUrl(..).getApkDownloadUrl();
        Uri.parse(ReleaseInfo.getApkDownloadUrl(..));
        new DownloadManager$Request(Uri.parse(..));
        ReleaseInfo.getApkDownloadUrl(..).getVersion();
        new StringBuilder();
        new StringBuilder(..).append("PixelBoard ");
        StringBuilder.append(..).append(ReleaseInfo.getVersion(..));
        StringBuilder.append(..).toString();
        new DownloadManager$Request(..).setTitle(StringBuilder.toString(..));
        new DownloadManager$Request(..).setDescription("Downloading PixelBoard update...");
        new DownloadManager$Request(..).setNotificationVisibility(1);
        ReleaseInfo.getApkDownloadUrl(..).getApkFileName();
        new DownloadManager$Request(..).setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, ReleaseInfo.getApkFileName(..));
        new DownloadManager$Request(..).setMimeType("application/vnd.android.package-archive");
        Activity.getSystemService(..).enqueue(new DownloadManager$Request(..));
        PixelBoardUpdateManager.preferences(p0);
        if (if-eqz(PixelBoardUpdateManager.preferences(..))) goto L_7b;
        SharedPreferences.edit();
        SharedPreferences.edit(..).putLong("active_download_id", DownloadManager.enqueue(..), new DownloadManager$Request(..));
        SharedPreferences$Editor.putLong(..).apply();
      L_7b:
        currentStatus = PixelBoardUpdateManager$Status.DOWNLOADING;
        ReleaseInfo.getApkDownloadUrl(..).getVersion();
        new StringBuilder();
        new StringBuilder(..).append("Downloading PixelBoard v");
        StringBuilder.append(..).append(ReleaseInfo.getVersion(..));
        StringBuilder.append(..).append("...");
        StringBuilder.append(..).toString();
        Toast.makeText(p0, StringBuilder.toString(..), 0);
        Toast.makeText(..).show();
        if (if-eqz(p2)) goto L_a9;
        p2.run();
      L_a9:
        p0.getApplicationContext();
        PixelBoardUpdateManager.registerDownloadReceiver(Activity.getApplicationContext(..), DownloadManager.enqueue(..), new DownloadManager$Request(..), p2);
        Log.w("PixelBoardUpdate", "Failed to enqueue APK download", p2);
        p2.getMessage();
        new StringBuilder();
        new StringBuilder(..).append("Failed to start download: ");
        StringBuilder.append(..).append(Throwable.getMessage(..));
        StringBuilder.append(..).toString();
        Toast.makeText(p0, StringBuilder.toString(..), 1);
        Toast.makeText(..).show();
        ReleaseInfo.getApkDownloadUrl(..).getApkDownloadUrl();
        PixelBoardUpdateManager.openReleasePage(p0, ReleaseInfo.getApkDownloadUrl(..));
      L_de:
        return;
      L_df:
        return;
    }

    public ReleaseInfo getCachedReleaseInfo(Context p0) {
        if (if-eqz(currentReleaseInfo)) goto L_7;
        return currentReleaseInfo;
      L_7:
        PixelBoardUpdateManager.preferences(currentReleaseInfo);
        if (if-eqz(PixelBoardUpdateManager.preferences(..))) goto L_58;
        SharedPreferences.contains("cached_version");
        if (if-nez(SharedPreferences.contains(..))) goto L_17;
      L_17:
        SharedPreferences.getString("cached_version", "");
        SharedPreferences.getString(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_24;
        return 0;
      L_24:
        SharedPreferences.getString("cached_title", "");
        SharedPreferences.getString("cached_changelog", "");
        SharedPreferences.getString("cached_published_at", "");
        SharedPreferences.getString("cached_html_url", "");
        SharedPreferences.getString("cached_apk_url", "");
        SharedPreferences.getString("cached_apk_name", "");
        SharedPreferences.getLong("cached_apk_size", 0L, "");
        new ReleaseInfo(SharedPreferences.getString(..), SharedPreferences.getString(..), SharedPreferences.getString(..), SharedPreferences.getString(..), SharedPreferences.getString(..), SharedPreferences.getString(..), SharedPreferences.getString(..), SharedPreferences.getLong(..), v12);
        currentReleaseInfo = new ReleaseInfo(..);
        return new ReleaseInfo(..);
      L_58:
        return "cached_apk_size";
    }

    public ReleaseInfo getCurrentReleaseInfo() {
        return currentReleaseInfo;
    }

    public PixelBoardUpdateManager$Status getCurrentStatus() {
        return currentStatus;
    }

    public Uri getLastDownloadedApkUri() {
        return lastDownloadedApkUri;
    }

    public String getLastErrorMessage() {
        return lastErrorMessage;
    }

    void setCurrentStatusForTest(PixelBoardUpdateManager$Status p0) {
        currentStatus = p0;
        return;
    }

    public void setLastDownloadedApkUri(Uri p0) {
        lastDownloadedApkUri = p0;
        return;
    }

}
