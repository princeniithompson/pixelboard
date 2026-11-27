package com.akshaykadam.pixelboard.extension.updater;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.akshaykadam.pixelboard.extension.BuildConfig;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.clipboard.GboardClipboardHistorySettings;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import com.akshaykadam.pixelboard.extension.settings.GboardSettingsText;
import com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager;
import com.akshaykadam.pixelboard.extension.updater.ReleaseInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class PixelBoardUpdateFeature implements GboardPatchesSettingsContract.Feature {
    private static final long ONE_HOUR_MS = 3600000;
    private final String entrySummary;
    private final String entryTitle;
    private final String headerBadge;
    private final String headerSummary;
    private final String headerTitle;

    public PixelBoardUpdateFeature(Context context) {
        this.entryTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_update_title);
        this.entrySummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_update_summary);
        this.headerBadge = GboardSettingsText.get(context, C0070R.string.gboard_patches_header_badge);
        this.headerTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_update_header_title);
        this.headerSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_update_header_summary);
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public String getEntryTitle() {
        return this.entryTitle;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public String getEntrySummary() {
        PixelBoardUpdateManager pixelBoardUpdateManager = PixelBoardUpdateManager.getInstance();
        ReleaseInfo currentReleaseInfo = pixelBoardUpdateManager.getCurrentReleaseInfo();
        PixelBoardUpdateManager.Status currentStatus = pixelBoardUpdateManager.getCurrentStatus();
        if (currentStatus == PixelBoardUpdateManager.Status.UPDATE_AVAILABLE && currentReleaseInfo != null) {
            String formattedFileSize = currentReleaseInfo.getFormattedFileSize();
            return "Update available: v" + currentReleaseInfo.getVersion() + (formattedFileSize.isEmpty() ? BuildConfig.VERSION_NAME : " (" + formattedFileSize + ")");
        }
        if (currentStatus != PixelBoardUpdateManager.Status.UP_TO_DATE || currentReleaseInfo == null) {
            return this.entrySummary;
        }
        return "v" + currentReleaseInfo.getVersion() + " • Up to date";
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public boolean isAvailable(Context context) {
        return true;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public void onVisible(final GboardPatchesSettingsContract.FeatureHost featureHost) {
        if (featureHost == null) {
            return;
        }
        Context context = featureHost.getContext();
        PixelBoardUpdateManager pixelBoardUpdateManager = PixelBoardUpdateManager.getInstance();
        if (PixelBoardUpdateManager.isAutoCheckEnabled(context) && pixelBoardUpdateManager.getCurrentStatus() == PixelBoardUpdateManager.Status.IDLE) {
            if (System.currentTimeMillis() - PixelBoardUpdateManager.getLastCheckTime(context) > 3600000) {
                pixelBoardUpdateManager.checkForUpdates(context, resolveInstalledVersion(context), new PixelBoardUpdateManager.UpdateCallback() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda12
                    @Override // com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager.UpdateCallback
                    public final void onUpdateResult(PixelBoardUpdateManager.Status status, ReleaseInfo releaseInfo, String str) {
                        GboardPatchesSettingsContract.refresh(GboardPatchesSettingsContract.FeatureHost.this);
                    }
                });
            }
        }
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public GboardPatchesSettingsContract.Screen buildScreen(final GboardPatchesSettingsContract.FeatureHost featureHost) {
        String str;
        ArrayList arrayList;
        boolean z;
        String str2;
        String str3;
        final Context context = featureHost.getContext();
        final String resolveInstalledVersion = resolveInstalledVersion(context);
        final PixelBoardUpdateManager pixelBoardUpdateManager = PixelBoardUpdateManager.getInstance();
        final ReleaseInfo currentReleaseInfo = pixelBoardUpdateManager.getCurrentReleaseInfo();
        if (currentReleaseInfo == null) {
            currentReleaseInfo = pixelBoardUpdateManager.getCachedReleaseInfo(context);
        }
        PixelBoardUpdateManager.Status currentStatus = pixelBoardUpdateManager.getCurrentStatus();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        switch (currentStatus) {
            case UPDATE_AVAILABLE:
                arrayList2.add(new GboardPatchesSettingsContract.StatusBlock(currentReleaseInfo != null ? "Update Available: v" + currentReleaseInfo.getVersion() : GboardSettingsText.get(context, C0070R.string.gboard_patches_update_status_available_title), currentReleaseInfo != null ? "PixelBoard v" + currentReleaseInfo.getVersion() + " is ready for download (" + currentReleaseInfo.getFormattedFileSize() + ").\nPublished: " + currentReleaseInfo.getFormattedDate() : GboardSettingsText.get(context, C0070R.string.gboard_patches_update_status_available_summary), GboardPatchesSettingsContract.StatusTone.INFO));
                break;
            case ERROR:
                arrayList2.add(new GboardPatchesSettingsContract.StatusBlock(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_status_error_title), pixelBoardUpdateManager.getLastErrorMessage().isEmpty() ? GboardSettingsText.get(context, C0070R.string.gboard_patches_update_status_error_summary) : pixelBoardUpdateManager.getLastErrorMessage() + "\nYou can still download releases directly via browser.", GboardPatchesSettingsContract.StatusTone.WARNING));
                break;
        }
        ArrayList arrayList4 = new ArrayList();
        if (currentStatus != PixelBoardUpdateManager.Status.UPDATE_AVAILABLE || currentReleaseInfo == null) {
            PixelBoardUpdateManager.Status status = PixelBoardUpdateManager.Status.DOWNLOADING;
            final String str4 = PixelBoardUpdateManager.GITHUB_REPO_RELEASES_WEB;
            if (currentStatus == status) {
                arrayList4.add(new GboardPatchesSettingsContract.PrimaryCommandRow((CharSequence) "Downloading Update…", "Download is in progress. Check notification panel for status.", false, (Runnable) null, true));
                if (currentReleaseInfo != null) {
                    str4 = currentReleaseInfo.getHtmlUrl();
                }
                arrayList4.add(new GboardPatchesSettingsContract.NavigationRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_github), GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_github_summary), true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        PixelBoardUpdateManager.openReleasePage(context, str4);
                    }
                }));
            } else if (currentStatus == PixelBoardUpdateManager.Status.DOWNLOAD_COMPLETED) {
                arrayList4.add(new GboardPatchesSettingsContract.PrimaryCommandRow("Install Update", "Update package is downloaded. Tap to begin installation.", true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        PixelBoardUpdateFeature.lambda$buildScreen$4(PixelBoardUpdateManager.this, context, currentReleaseInfo, featureHost);
                    }
                }));
                if (currentReleaseInfo != null) {
                    str4 = currentReleaseInfo.getHtmlUrl();
                }
                arrayList4.add(new GboardPatchesSettingsContract.NavigationRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_github), GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_github_summary), true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        PixelBoardUpdateManager.openReleasePage(context, str4);
                    }
                }));
            } else {
                long lastCheckTime = PixelBoardUpdateManager.getLastCheckTime(context);
                if (currentStatus == PixelBoardUpdateManager.Status.CHECKING) {
                    str = "Connecting to GitHub Releases repository…";
                } else if (currentStatus == PixelBoardUpdateManager.Status.UP_TO_DATE) {
                    str = "You're up to date • Checked " + (lastCheckTime > 0 ? formatRelativeTime(lastCheckTime) : "just now");
                } else {
                    str = lastCheckTime > 0 ? "Last checked: " + formatRelativeTime(lastCheckTime) : "Check for newer versions and changelogs";
                }
                arrayList4.add(new GboardPatchesSettingsContract.PrimaryCommandRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_check_now), str, currentStatus != PixelBoardUpdateManager.Status.CHECKING, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        PixelBoardUpdateManager.this.checkForUpdates(context, resolveInstalledVersion, new PixelBoardUpdateManager.UpdateCallback() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda9
                            @Override // com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateManager.UpdateCallback
                            public final void onUpdateResult(PixelBoardUpdateManager.Status status2, ReleaseInfo releaseInfo, String str5) {
                                GboardPatchesSettingsContract.refresh(GboardPatchesSettingsContract.FeatureHost.this);
                            }
                        });
                    }
                }, currentStatus == PixelBoardUpdateManager.Status.CHECKING));
                arrayList4.add(new GboardPatchesSettingsContract.NavigationRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_all_releases), GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_all_releases_summary), true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        PixelBoardUpdateManager.openReleasePage(context, PixelBoardUpdateManager.GITHUB_REPO_RELEASES_WEB);
                    }
                }));
            }
        } else {
            arrayList4.add(new GboardPatchesSettingsContract.PrimaryCommandRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_download), currentReleaseInfo.hasApkAsset() ? "Download " + currentReleaseInfo.getApkFileName() + " (" + currentReleaseInfo.getFormattedFileSize() + ") directly from Git" : "Open release page on GitHub", true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PixelBoardUpdateFeature.lambda$buildScreen$0(context, pixelBoardUpdateManager, currentReleaseInfo, featureHost);
                }
            }));
            arrayList4.add(new GboardPatchesSettingsContract.NavigationRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_github), GboardSettingsText.get(context, C0070R.string.gboard_patches_update_action_view_github_summary), true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PixelBoardUpdateManager.openReleasePage(context, currentReleaseInfo.getHtmlUrl());
                }
            }));
        }
        arrayList3.add(new GboardPatchesSettingsContract.Section(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_section_actions), arrayList4));
        if ((currentReleaseInfo == null || !currentReleaseInfo.isNewerThan(resolveInstalledVersion)) && (currentReleaseInfo == null || !currentReleaseInfo.getVersion().equals(resolveInstalledVersion))) {
            arrayList = arrayList2;
            z = true;
            str2 = "PixelBoard v";
            currentReleaseInfo = new ReleaseInfo(resolveInstalledVersion, "PixelBoard v" + resolveInstalledVersion, getDefaultChangelog(), BuildConfig.VERSION_NAME, PixelBoardUpdateManager.GITHUB_REPO_RELEASES_WEB, BuildConfig.VERSION_NAME, BuildConfig.VERSION_NAME, 0L);
        } else {
            z = true;
            arrayList = arrayList2;
            str2 = "PixelBoard v";
        }
        List<ReleaseInfo.Highlight> parsedHighlights = currentReleaseInfo.getParsedHighlights();
        ArrayList arrayList5 = new ArrayList();
        if (!parsedHighlights.isEmpty()) {
            int i = 0;
            for (ReleaseInfo.Highlight highlight : parsedHighlights) {
                if (i < 7) {
                    arrayList5.add(new GboardPatchesSettingsContract.DetailRow(highlight.getTitle(), highlight.getDescription(), z));
                    i++;
                }
            }
        } else if (!currentReleaseInfo.getTitle().isEmpty()) {
            arrayList5.add(new GboardPatchesSettingsContract.DetailRow(currentReleaseInfo.getTitle(), currentReleaseInfo.getChangelog().isEmpty() ? "See GitHub release notes for details." : currentReleaseInfo.getChangelog(), z));
        }
        arrayList5.add(new GboardPatchesSettingsContract.CommandRow("View full changelog on GitHub", "Open GitHub release page", z, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                PixelBoardUpdateManager.openReleasePage(context, currentReleaseInfo.getHtmlUrl());
            }
        }));
        if (!arrayList5.isEmpty()) {
            String str5 = str2 + currentReleaseInfo.getVersion();
            if (currentStatus == PixelBoardUpdateManager.Status.UPDATE_AVAILABLE) {
                str3 = "Highlights and improvements in the upcoming update";
            } else {
                str3 = "Highlights and key improvements in this release";
            }
            arrayList3.add(new GboardPatchesSettingsContract.Section(str5, str3, GboardPatchesSettingsContract.SectionStyle.CHANGELOG, arrayList5));
        }
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(new GboardPatchesSettingsContract.ToggleRow(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_pref_autocheck_title), GboardSettingsText.get(context, C0070R.string.gboard_patches_update_pref_autocheck_summary), true, PixelBoardUpdateManager.isAutoCheckEnabled(context), new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda8
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
            public final void accept(boolean z2) {
                PixelBoardUpdateFeature.lambda$buildScreen$11(context, featureHost, z2);
            }
        }));
        arrayList3.add(new GboardPatchesSettingsContract.Section(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_section_preferences), arrayList6));
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(new GboardPatchesSettingsContract.DetailRow("Installed Version", "v" + resolveInstalledVersion, z));
        String str6 = "v18.6.3 (Release)";
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null && packageInfo.versionName != null && !packageInfo.versionName.isEmpty()) {
                    str6 = "v" + packageInfo.versionName.split("-")[0];
                }
            } catch (Throwable th) {
            }
        }
        arrayList7.add(new GboardPatchesSettingsContract.DetailRow("Base Gboard", str6, z));
        arrayList7.add(new GboardPatchesSettingsContract.DetailRow("Package Name", context != null ? context.getPackageName() : "com.akshaykadam.pixelboard", z));
        arrayList7.add(new GboardPatchesSettingsContract.DetailRow("Author", "Akshay Kadam (@Akshayykadam)", z));
        arrayList3.add(new GboardPatchesSettingsContract.Section(GboardSettingsText.get(context, C0070R.string.gboard_patches_update_section_info), arrayList7));
        return new GboardPatchesSettingsContract.Screen(this.entryTitle, this.headerBadge, this.headerTitle, this.headerSummary, arrayList, arrayList3, GboardPatchesSettingsContract.RefreshPolicy.none(), GboardPatchesSettingsContract.PanelStyle.FLAT, null, false);
    }

    static /* synthetic */ void lambda$buildScreen$0(Context context, PixelBoardUpdateManager pixelBoardUpdateManager, ReleaseInfo releaseInfo, final GboardPatchesSettingsContract.FeatureHost featureHost) {
        if (context instanceof Activity) {
            pixelBoardUpdateManager.downloadAndInstall((Activity) context, releaseInfo, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsContract.refresh(GboardPatchesSettingsContract.FeatureHost.this);
                }
            });
        } else {
            PixelBoardUpdateManager.openReleasePage(context, releaseInfo.getApkDownloadUrl());
        }
    }

    static /* synthetic */ void lambda$buildScreen$4(PixelBoardUpdateManager pixelBoardUpdateManager, Context context, ReleaseInfo releaseInfo, final GboardPatchesSettingsContract.FeatureHost featureHost) {
        Uri lastDownloadedApkUri = pixelBoardUpdateManager.getLastDownloadedApkUri();
        if (lastDownloadedApkUri != null) {
            PixelBoardUpdateManager.promptInstallApk(context, lastDownloadedApkUri);
        } else if (releaseInfo != null && (context instanceof Activity)) {
            pixelBoardUpdateManager.downloadAndInstall((Activity) context, releaseInfo, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.updater.PixelBoardUpdateFeature$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsContract.refresh(GboardPatchesSettingsContract.FeatureHost.this);
                }
            });
        }
    }

    static /* synthetic */ void lambda$buildScreen$11(Context context, GboardPatchesSettingsContract.FeatureHost featureHost, boolean z) {
        PixelBoardUpdateManager.setAutoCheckEnabled(context, z);
        GboardPatchesSettingsContract.refresh(featureHost);
    }

    public static String resolveInstalledVersion(Context context) {
        try {
            if (!BuildConfig.PATCH_VERSION.trim().isEmpty()) {
                return BuildConfig.PATCH_VERSION.trim();
            }
        } catch (Throwable th) {
        }
        if (context != null) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null && packageInfo.versionName != null) {
                    return packageInfo.versionName;
                }
                return "1.3.4";
            } catch (PackageManager.NameNotFoundException e) {
                return "1.3.4";
            }
        }
        return "1.3.4";
    }

    public static String formatRelativeTime(long j) {
        if (j <= 0) {
            return "Never";
        }
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis < 60000) {
            return "Just now";
        }
        if (currentTimeMillis < 3600000) {
            long j2 = currentTimeMillis / 60000;
            return j2 + (j2 == 1 ? " minute ago" : " minutes ago");
        }
        if (currentTimeMillis < GboardClipboardHistorySettings.DURATION_MS_24_HOURS) {
            long j3 = currentTimeMillis / 3600000;
            return j3 + (j3 == 1 ? " hour ago" : " hours ago");
        }
        long j4 = currentTimeMillis / GboardClipboardHistorySettings.DURATION_MS_24_HOURS;
        return j4 + (j4 == 1 ? " day ago" : " days ago");
    }

    private static String getDefaultChangelog() {
        return "* **Enhanced Clipboard Retention & 100-Item Limit**: Retain unpinned clips for 24 hours by default, store up to 100 recent clips, and pick your duration (1h, 24h, 7d, 30d, Never) with honest duration labels across 83 languages (#129)\n* **Support for Gboard v18.6.3 & v18.5.3**: Full dual-version compatibility with signature bypass, AI writing tools, and Rambler dictation\n* **Clean Symbol Key Labels**: Fixed \"?attr/\" on question mark key and \"\\?123\" on switch key with automated resource sanitization\n* **Advanced Settings & Updates Navigation**: Restored settings menus and polished Material You interface with start alignment for LTR & RTL\n* **AI Writing Tools & Dictation Stability**: Rephrase, proofread, and continuous voice typing with automatic punctuation and cursor tracking";
    }
}
