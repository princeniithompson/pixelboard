package com.akshaykadam.pixelboard.extension.updater;

public final class PixelBoardUpdateFeature {
    private static final long ONE_HOUR_MS = 3600000L;
    private final String entrySummary;
    private final String entryTitle;
    private final String headerBadge;
    private final String headerSummary;
    private final String headerTitle;

    public PixelBoardUpdateFeature(Context p0) {
        new Object();
        GboardSettingsText.get(p0, R$string.gboard_patches_update_title);
        entryTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_update_summary);
        entrySummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_header_badge);
        headerBadge = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_update_header_title);
        headerTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_update_header_summary);
        headerSummary = GboardSettingsText.get(..);
        return;
    }

    public static String formatRelativeTime(long p0) {
        if (if-gtz(0L)) goto L_9;
        return "Never";
      L_9:
        System.currentTimeMillis();
        if (if-gez(v2)) goto L_18;
        return "Just now";
      L_18:
        if (if-gez(v4)) goto L_3d;
        if (if-nez("Just now")) goto L_29;
      L_29:
      L_2b:
        new StringBuilder();
        new StringBuilder(..).append(System.currentTimeMillis(..), v1);
        StringBuilder.append(..).append(" minutes ago");
        StringBuilder.append(..).toString();
        return StringBuilder.toString(..);
      L_3d:
        if (if-gez(v4)) goto L_60;
        if (if-nez(86400000L)) goto L_4c;
      L_4c:
      L_4e:
        new StringBuilder();
        new StringBuilder(..).append(System.currentTimeMillis(..), v1);
        StringBuilder.append(..).append(" hours ago");
        StringBuilder.append(..).toString();
        return StringBuilder.toString(..);
      L_60:
        if (if-nez(StringBuilder.toString(..))) goto L_68;
      L_68:
      L_6a:
        new StringBuilder();
        new StringBuilder(..).append(System.currentTimeMillis(..), v1);
        StringBuilder.append(..).append(" days ago");
        StringBuilder.append(..).toString();
        return StringBuilder.toString(..);
    }

    private static String getDefaultChangelog() {
        return "* **Enhanced Clipboard Retention & 100-Item Limit**: Retain unpinned clips for 24 hours by default, store up to 100 recent clips, and pick your duration (1h, 24h, 7d, 30d, Never) with honest duration labels across 83 languages (#129)\n* **Support for Gboard v18.6.3 & v18.5.3**: Full dual-version compatibility with signature bypass, AI writing tools, and Rambler dictation\n* **Clean Symbol Key Labels**: Fixed \"?attr/\" on question mark key and \"\\?123\" on switch key with automated resource sanitization\n* **Advanced Settings & Updates Navigation**: Restored settings menus and polished Material You interface with start alignment for LTR & RTL\n* **AI Writing Tools & Dictation Stability**: Rephrase, proofread, and continuous voice typing with automatic punctuation and cursor tracking";
    }

    static void lambda$buildScreen$0(Context p0, PixelBoardUpdateManager p1, ReleaseInfo p2, GboardPatchesSettingsContract$FeatureHost p3) {
        if (if-eqz(v0)) goto L_f;
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda11(p3);
        p1.downloadAndInstall(p0, p2, new PixelBoardUpdateFeature$$ExternalSyntheticLambda11(..));
      L_f:
        p2.getApkDownloadUrl();
        PixelBoardUpdateManager.openReleasePage(p0, ReleaseInfo.getApkDownloadUrl(..));
      L_16:
        return;
    }

    static void lambda$buildScreen$1(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.refresh(p0);
        return;
    }

    static void lambda$buildScreen$10(Context p0, ReleaseInfo p1) {
        p1.getHtmlUrl();
        PixelBoardUpdateManager.openReleasePage(p0, ReleaseInfo.getHtmlUrl(..));
        return;
    }

    static void lambda$buildScreen$11(Context p0, GboardPatchesSettingsContract$FeatureHost p1, boolean p2) {
        PixelBoardUpdateManager.setAutoCheckEnabled(p0, p2);
        GboardPatchesSettingsContract.refresh(p1);
        return;
    }

    static void lambda$buildScreen$2(Context p0, ReleaseInfo p1) {
        p1.getHtmlUrl();
        PixelBoardUpdateManager.openReleasePage(p0, ReleaseInfo.getHtmlUrl(..));
        return;
    }

    static void lambda$buildScreen$3(Context p0, String p1) {
        PixelBoardUpdateManager.openReleasePage(p0, p1);
        return;
    }

    static void lambda$buildScreen$4(PixelBoardUpdateManager p0, Context p1, ReleaseInfo p2, GboardPatchesSettingsContract$FeatureHost p3) {
        p0.getLastDownloadedApkUri();
        if (if-eqz(PixelBoardUpdateManager.getLastDownloadedApkUri(..))) goto L_a;
        PixelBoardUpdateManager.promptInstallApk(p1, PixelBoardUpdateManager.getLastDownloadedApkUri(..));
      L_a:
        if (if-eqz(p2)) goto L_1a;
        if (if-eqz(PixelBoardUpdateManager.getLastDownloadedApkUri(..))) goto L_1a;
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda10(p3);
        p0.downloadAndInstall(p1, p2, new PixelBoardUpdateFeature$$ExternalSyntheticLambda10(..));
      L_1a:
        return;
    }

    static void lambda$buildScreen$5(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.refresh(p0);
        return;
    }

    static void lambda$buildScreen$6(Context p0, String p1) {
        PixelBoardUpdateManager.openReleasePage(p0, p1);
        return;
    }

    static void lambda$buildScreen$7(PixelBoardUpdateManager p0, Context p1, String p2, GboardPatchesSettingsContract$FeatureHost p3) {
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda9(p3);
        p0.checkForUpdates(p1, p2, new PixelBoardUpdateFeature$$ExternalSyntheticLambda9(..));
        return;
    }

    static void lambda$buildScreen$8(GboardPatchesSettingsContract$FeatureHost p0, PixelBoardUpdateManager$Status p1, ReleaseInfo p2, String p3) {
        GboardPatchesSettingsContract.refresh(p0);
        return;
    }

    static void lambda$buildScreen$9(Context p0) {
        PixelBoardUpdateManager.openReleasePage(p0, "https://github.com/Akshayykadam/PixelBoard/releases");
        return;
    }

    static void lambda$onVisible$0(GboardPatchesSettingsContract$FeatureHost p0, PixelBoardUpdateManager$Status p1, ReleaseInfo p2, String p3) {
        GboardPatchesSettingsContract.refresh(p0);
        return;
    }

    public static String resolveInstalledVersion(Context p0) {
        "1.3.6".trim();
        String.trim(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_11;
        "1.3.6".trim();
        return String.trim(..);
      L_11:
      L_13:
        if (if-eqz(String.trim(..))) goto L_2d;
        String.trim(..).getPackageManager();
        String.trim(..).getPackageName();
        Context.getPackageManager(..).getPackageInfo(Context.getPackageName(..), 0);
        if (if-eqz(PackageManager.getPackageInfo(..))) goto L_2b;
        if (if-eqz(versionName)) goto L_2b;
        return versionName;
      L_2b:
      L_2d:
        return "1.3.4";
    }

    public GboardPatchesSettingsContract$Screen buildScreen(GboardPatchesSettingsContract$FeatureHost p0) {
        p0.getContext();
        PixelBoardUpdateFeature.resolveInstalledVersion(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        PixelBoardUpdateManager.getInstance();
        PixelBoardUpdateManager.getCurrentReleaseInfo();
        if (if-nez(PixelBoardUpdateManager.getCurrentReleaseInfo(..))) goto L_18;
        PixelBoardUpdateManager.getCachedReleaseInfo(GboardPatchesSettingsContract$FeatureHost.getContext(..));
      L_18:
        PixelBoardUpdateManager.getCurrentStatus();
        new ArrayList();
        new ArrayList();
        PixelBoardUpdateManager$Status.ordinal();
        PixelBoardUpdateManager.getLastErrorMessage();
        String.isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_46;
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_status_error_summary);
      L_46:
        PixelBoardUpdateManager.getLastErrorMessage();
        new StringBuilder();
        new StringBuilder(..).append(PixelBoardUpdateManager.getLastErrorMessage(..));
        StringBuilder.append(..).append("\nYou can still download releases directly via browser.");
        StringBuilder.append(..).toString();
      L_5d:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_status_error_title);
        new GboardPatchesSettingsContract$StatusBlock(GboardSettingsText.get(..), StringBuilder.toString(..), GboardPatchesSettingsContract$StatusTone.WARNING);
        new ArrayList(..).add(new GboardPatchesSettingsContract$StatusBlock(..));
        if (if-eqz(PixelBoardUpdateManager.getCachedReleaseInfo(..))) goto L_88;
        ReleaseInfo.getVersion();
        new StringBuilder();
        new StringBuilder(..).append("Update Available: v");
        StringBuilder.append(..).append(ReleaseInfo.getVersion(..));
        StringBuilder.append(..).toString();
      L_88:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_status_available_title);
      L_8e:
        if (if-eqz(PixelBoardUpdateManager.getCachedReleaseInfo(..))) goto L_c3;
        ReleaseInfo.getVersion();
        ReleaseInfo.getFormattedFileSize();
        ReleaseInfo.getFormattedDate();
        new StringBuilder();
        new StringBuilder(..).append("PixelBoard v");
        StringBuilder.append(..).append(ReleaseInfo.getVersion(..));
        StringBuilder.append(..).append(" is ready for download (");
        StringBuilder.append(..).append(ReleaseInfo.getFormattedFileSize(..));
        StringBuilder.append(..).append(").\nPublished: ");
        StringBuilder.append(..).append(ReleaseInfo.getFormattedDate(..));
        StringBuilder.append(..).toString();
      L_c3:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_status_available_summary);
      L_c9:
        new GboardPatchesSettingsContract$StatusBlock(GboardSettingsText.get(..), GboardSettingsText.get(..), GboardPatchesSettingsContract$StatusTone.INFO);
        new ArrayList(..).add(new GboardPatchesSettingsContract$StatusBlock(..));
      L_d4:
        new ArrayList();
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.UPDATE_AVAILABLE)) goto L_143;
        if (if-eqz(PixelBoardUpdateManager.getCachedReleaseInfo(..))) goto L_143;
        ReleaseInfo.hasApkAsset();
        if (if-eqz(ReleaseInfo.hasApkAsset(..))) goto L_113;
        ReleaseInfo.getApkFileName();
        ReleaseInfo.getFormattedFileSize();
        new StringBuilder();
        new StringBuilder(..).append("Download ");
        StringBuilder.append(..).append(ReleaseInfo.getApkFileName(..));
        StringBuilder.append(..).append(" (");
        StringBuilder.append(..).append(ReleaseInfo.getFormattedFileSize(..));
        StringBuilder.append(..).append(") directly from Git");
        StringBuilder.append(..).toString();
      L_113:
      L_115:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_download);
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda0(GboardPatchesSettingsContract$FeatureHost.getContext(..), PixelBoardUpdateManager.getInstance(..), PixelBoardUpdateManager.getCachedReleaseInfo(..), p0);
        new GboardPatchesSettingsContract$PrimaryCommandRow(GboardSettingsText.get(..), "Open release page on GitHub", 1, new PixelBoardUpdateFeature$$ExternalSyntheticLambda0(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$PrimaryCommandRow(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_github);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_github_summary);
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda1(GboardPatchesSettingsContract$FeatureHost.getContext(..), PixelBoardUpdateManager.getCachedReleaseInfo(..));
        new GboardPatchesSettingsContract$NavigationRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, new PixelBoardUpdateFeature$$ExternalSyntheticLambda1(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$NavigationRow(..));
      L_143:
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.DOWNLOADING)) goto L_17e;
        new GboardPatchesSettingsContract$PrimaryCommandRow("Downloading Update…", "Download is in progress. Check notification panel for status.", 0, 0, 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$PrimaryCommandRow(..));
        if (if-eqz(PixelBoardUpdateManager.getCachedReleaseInfo(..))) goto L_163;
        ReleaseInfo.getHtmlUrl();
      L_163:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_github);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_github_summary);
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda2(GboardPatchesSettingsContract$FeatureHost.getContext(..), ReleaseInfo.getHtmlUrl(..));
        new GboardPatchesSettingsContract$NavigationRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, new PixelBoardUpdateFeature$$ExternalSyntheticLambda2(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$NavigationRow(..));
      L_17e:
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.DOWNLOAD_COMPLETED)) goto L_1b4;
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda3(new GboardPatchesSettingsContract$NavigationRow(..), GboardPatchesSettingsContract$FeatureHost.getContext(..), PixelBoardUpdateManager.getCachedReleaseInfo(..), p0);
        new GboardPatchesSettingsContract$PrimaryCommandRow("Install Update", "Update package is downloaded. Tap to begin installation.", 1, new PixelBoardUpdateFeature$$ExternalSyntheticLambda3(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$PrimaryCommandRow(..));
        if (if-eqz(PixelBoardUpdateManager.getCachedReleaseInfo(..))) goto L_199;
        ReleaseInfo.getHtmlUrl();
      L_199:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_github);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_github_summary);
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda4(GboardPatchesSettingsContract$FeatureHost.getContext(..), ReleaseInfo.getHtmlUrl(..));
        new GboardPatchesSettingsContract$NavigationRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, new PixelBoardUpdateFeature$$ExternalSyntheticLambda4(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$NavigationRow(..));
      L_1b4:
        PixelBoardUpdateManager.getLastCheckTime(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.CHECKING)) goto L_1c1;
      L_1c1:
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.UP_TO_DATE)) goto L_1e8;
        if (if-lez(PixelBoardUpdateManager$Status.UP_TO_DATE)) goto L_1d0;
        PixelBoardUpdateFeature.formatRelativeTime("Connecting to GitHub Releases repository…", ReleaseInfo.getHtmlUrl(..));
      L_1d0:
      L_1d2:
        new StringBuilder();
        new StringBuilder(..).append("You're up to date • Checked ");
        StringBuilder.append(..).append("just now");
        StringBuilder.append(..).toString();
      L_1e8:
        if (if-lez("You're up to date • Checked ")) goto L_206;
        PixelBoardUpdateFeature.formatRelativeTime(StringBuilder.toString(..), StringBuilder.append(..));
        new StringBuilder();
        new StringBuilder(..).append("Last checked: ");
        StringBuilder.append(..).append(PixelBoardUpdateFeature.formatRelativeTime(..));
        StringBuilder.append(..).toString();
      L_206:
      L_20a:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_check_now);
        if (if-eq(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.CHECKING)) goto L_219;
      L_219:
      L_21b:
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda5(new GboardPatchesSettingsContract$NavigationRow(..), GboardPatchesSettingsContract$FeatureHost.getContext(..), PixelBoardUpdateFeature.resolveInstalledVersion(..), p0);
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.CHECKING)) goto L_227;
      L_227:
      L_229:
        new GboardPatchesSettingsContract$PrimaryCommandRow(GboardSettingsText.get(..), "Check for newer versions and changelogs", 0, new PixelBoardUpdateFeature$$ExternalSyntheticLambda5(..), 0);
        new ArrayList(..).add(new GboardPatchesSettingsContract$PrimaryCommandRow(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_all_releases);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_action_view_all_releases_summary);
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda6(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        new GboardPatchesSettingsContract$NavigationRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, new PixelBoardUpdateFeature$$ExternalSyntheticLambda6(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$NavigationRow(..));
      L_24c:
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_section_actions);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$Section(..));
        if (if-eqz(PixelBoardUpdateManager.getCachedReleaseInfo(..))) goto L_263;
        ReleaseInfo.isNewerThan(PixelBoardUpdateFeature.resolveInstalledVersion(..));
        if (if-eqz(ReleaseInfo.isNewerThan(..))) goto L_263;
      L_263:
        if (if-eqz(PixelBoardUpdateManager.getCachedReleaseInfo(..))) goto L_275;
        ReleaseInfo.getVersion();
        ReleaseInfo.getVersion(..).equals(PixelBoardUpdateFeature.resolveInstalledVersion(..));
        if (if-eqz(String.equals(..))) goto L_275;
      L_270:
      L_275:
        new StringBuilder();
        new StringBuilder(..).append("PixelBoard v");
        StringBuilder.append(..).append(PixelBoardUpdateFeature.resolveInstalledVersion(..));
        StringBuilder.append(..).toString();
        PixelBoardUpdateFeature.getDefaultChangelog();
        new ReleaseInfo(PixelBoardUpdateFeature.resolveInstalledVersion(..), StringBuilder.toString(..), PixelBoardUpdateFeature.getDefaultChangelog(..), "", "https://github.com/Akshayykadam/PixelBoard/releases", "", "", 0L, new PixelBoardUpdateFeature$$ExternalSyntheticLambda4(..));
      L_2a6:
        new ReleaseInfo(..).getParsedHighlights();
        new ArrayList();
        ReleaseInfo.getParsedHighlights(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_2e0;
        ReleaseInfo.getParsedHighlights(..).iterator();
      L_2bc:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_2df;
        List.iterator(..).next();
        if (if-lt(0, 7)) goto L_2cc;
      L_2cc:
        Iterator.next(..).getTitle();
        Iterator.next(..).getDescription();
        new GboardPatchesSettingsContract$DetailRow(ReleaseInfo$Highlight.getTitle(..), ReleaseInfo$Highlight.getDescription(..), 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
      L_2df:
      L_2e0:
        new ReleaseInfo(..).getTitle();
        ReleaseInfo.getTitle(..).isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_307;
        new ReleaseInfo(..).getTitle();
        new ReleaseInfo(..).getChangelog();
        ReleaseInfo.getChangelog(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_2fd;
      L_2fd:
        new ReleaseInfo(..).getChangelog();
      L_301:
        new GboardPatchesSettingsContract$DetailRow(ReleaseInfo.getTitle(..), ReleaseInfo.getChangelog(..), 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
      L_307:
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda7(GboardPatchesSettingsContract$FeatureHost.getContext(..), new ReleaseInfo(..));
        new GboardPatchesSettingsContract$CommandRow("View full changelog on GitHub", "Open GitHub release page", 1, new PixelBoardUpdateFeature$$ExternalSyntheticLambda7(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$CommandRow(..));
        new ArrayList(..).isEmpty();
        if (if-nez(List.isEmpty(..))) goto L_347;
        new ReleaseInfo(..).getVersion();
        new StringBuilder();
        new StringBuilder(..).append("PixelBoard v");
        StringBuilder.append(..).append(ReleaseInfo.getVersion(..));
        StringBuilder.append(..).toString();
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.UPDATE_AVAILABLE)) goto L_33b;
      L_33b:
      L_33d:
        new GboardPatchesSettingsContract$Section(StringBuilder.toString(..), "Highlights and key improvements in this release", GboardPatchesSettingsContract$SectionStyle.CHANGELOG, new ArrayList(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$Section(..));
      L_347:
        new ArrayList();
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_pref_autocheck_title);
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_pref_autocheck_summary);
        PixelBoardUpdateManager.isAutoCheckEnabled(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda8(GboardPatchesSettingsContract$FeatureHost.getContext(..), p0);
        new GboardPatchesSettingsContract$ToggleRow(GboardSettingsText.get(..), GboardSettingsText.get(..), 1, PixelBoardUpdateManager.isAutoCheckEnabled(..), new PixelBoardUpdateFeature$$ExternalSyntheticLambda8(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_section_preferences);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$Section(..));
        new ArrayList();
        new StringBuilder();
        new StringBuilder(..).append("v");
        StringBuilder.append(..).append(PixelBoardUpdateFeature.resolveInstalledVersion(..));
        StringBuilder.append(..).toString();
        new GboardPatchesSettingsContract$DetailRow("Installed Version", StringBuilder.toString(..), 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
        if (if-eqz(GboardPatchesSettingsContract$FeatureHost.getContext(..))) goto L_3da;
        Context.getPackageManager();
        Context.getPackageName();
        Context.getPackageManager(..).getPackageInfo(Context.getPackageName(..), 0);
        if (if-eqz(PackageManager.getPackageInfo(..))) goto L_3d8;
        if (if-eqz(versionName)) goto L_3d8;
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_3d8;
        String.split("-");
        new StringBuilder();
        new StringBuilder(..).append("v");
        StringBuilder.append(..).append(String.split(..));
        StringBuilder.append(..).toString();
      L_3d8:
      L_3da:
        new GboardPatchesSettingsContract$DetailRow("Base Gboard", StringBuilder.toString(..), 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
        if (if-eqz(GboardPatchesSettingsContract$FeatureHost.getContext(..))) goto L_3ed;
        Context.getPackageName();
      L_3ed:
      L_3ef:
        new GboardPatchesSettingsContract$DetailRow("Package Name", "com.akshaykadam.pixelboard", 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
        new GboardPatchesSettingsContract$DetailRow("Author", "Akshay Kadam (@Akshayykadam)", 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_update_section_info);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$Section(..));
        GboardPatchesSettingsContract$RefreshPolicy.none();
        new GboardPatchesSettingsContract$Screen(entryTitle, headerBadge, headerTitle, headerSummary, "PixelBoard v", new ArrayList(..), GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT, 0, 0);
        return new GboardPatchesSettingsContract$Screen(..);
    }

    public String getEntrySummary() {
        PixelBoardUpdateManager.getInstance();
        PixelBoardUpdateManager.getCurrentReleaseInfo();
        PixelBoardUpdateManager.getCurrentStatus();
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.UPDATE_AVAILABLE)) goto L_55;
        if (if-eqz(PixelBoardUpdateManager.getCurrentReleaseInfo(..))) goto L_55;
        ReleaseInfo.getFormattedFileSize();
        ReleaseInfo.getVersion();
        ReleaseInfo.getFormattedFileSize(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_24;
      L_24:
        new StringBuilder();
        new StringBuilder(..).append(" (");
        StringBuilder.append(..).append("");
        StringBuilder.append(..).append(")");
        StringBuilder.append(..).toString();
      L_3d:
        new StringBuilder();
        new StringBuilder(..).append("Update available: v");
        StringBuilder.append(..).append(ReleaseInfo.getVersion(..));
        StringBuilder.append(..).append(StringBuilder.toString(..));
        StringBuilder.append(..).toString();
        return StringBuilder.toString(..);
      L_55:
        if (if-ne(StringBuilder.toString(..), PixelBoardUpdateManager$Status.UP_TO_DATE)) goto L_79;
        if (if-eqz(StringBuilder.append(..))) goto L_79;
        StringBuilder.append(..).getVersion();
        new StringBuilder();
        new StringBuilder(..).append("v");
        StringBuilder.append(..).append(ReleaseInfo.getVersion(..));
        StringBuilder.append(..).append(" • Up to date");
        StringBuilder.append(..).toString();
        return StringBuilder.toString(..);
      L_79:
        return entrySummary;
    }

    public String getEntryTitle() {
        return entryTitle;
    }

    public boolean isAvailable(Context p0) {
        return 1;
    }

    public void onVisible(GboardPatchesSettingsContract$FeatureHost p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        p0.getContext();
        PixelBoardUpdateManager.getInstance();
        PixelBoardUpdateManager.isAutoCheckEnabled(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        if (if-eqz(PixelBoardUpdateManager.isAutoCheckEnabled(..))) goto L_35;
        PixelBoardUpdateManager.getCurrentStatus();
        if (if-ne(PixelBoardUpdateManager.getCurrentStatus(..), PixelBoardUpdateManager$Status.IDLE)) goto L_35;
        PixelBoardUpdateManager.getLastCheckTime(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        System.currentTimeMillis();
        if (if-lez(3600000L)) goto L_35;
        PixelBoardUpdateFeature.resolveInstalledVersion(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        new PixelBoardUpdateFeature$$ExternalSyntheticLambda12(p0);
        PixelBoardUpdateManager.checkForUpdates(GboardPatchesSettingsContract$FeatureHost.getContext(..), PixelBoardUpdateFeature.resolveInstalledVersion(..), new PixelBoardUpdateFeature$$ExternalSyntheticLambda12(..));
      L_35:
        return;
    }

}
