package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardAdvancedVoiceSettingsFeature {
    private static final String ADVANCED_VOICE_GITHUB_URL = "https://github.com/Akshayykadam/PixelBoard";
    private static final String APKMIRROR_DOWNLOAD_URL = "https://www.apkmirror.com/apk/google-inc/gboard/gboard-the-google-keyboard-18-4-1-985164140-release/";
    private static final String TAG = "GboardPatches";
    private final String downloadedLanguagesEmptySummary;
    private final String downloadedLanguagesErrorSummary;
    private final String downloadedLanguagesLoadingSummary;
    private final String downloadedLanguagesSeparator;
    private final String downloadedLanguagesTitle;
    private final String downloadedLanguagesUnavailableSummary;
    private final String downloadedLanguagesUnsupportedSummary;
    private final String enabledSummary;
    private final String enabledTitle;
    private final String entrySummary;
    private final String entryTitle;
    private final String errorSummary;
    private final String errorTitle;
    private final String githubStarSummary;
    private final String githubStarTitle;
    private final String headerBadge;
    private final String headerSummary;
    private final String liveTranscribeManageSummary;
    private final String liveTranscribeManageTitle;
    private final String payloadAbsentRequirementSummary;
    private final String payloadAbsentRequirementTitle;
    private final String payloadAbsentSummary;
    private final String payloadAbsentTitle;
    private final String payloadPresentRequirementSummary;
    private final String payloadPresentRequirementTitle;
    private final String payloadPresentSummary;
    private final String payloadPresentTitle;
    private final String payloadUnknownRequirementSummary;
    private final String payloadUnknownRequirementTitle;
    private final String payloadUnknownSummary;
    private final String payloadUnknownTitle;
    private final String sectionBehavior;
    private final String sectionInformation;
    private final String sectionOfflineSpeechModel;
    private final String sectionSupportedLanguages;
    private final String speechServicesAbsentTitle;
    private final String speechServicesPresentTitle;
    private final String speechServicesStatusSummary;
    private final String speechServicesUnknownTitle;
    private final String supportedLanguagesSummary;
    private final String supportedLanguagesTitle;

    public static void $r8$lambda$ZqZLsnT9Z32CZE7Cl6xT5DsHex4(GboardAdvancedVoiceSettingsFeature p0, GboardPatchesSettingsContract$FeatureHost p1, Context p2, boolean p3) {
        p0.lambda$buildScreen$0(p1, p2, p3);
        return;
    }

    public GboardAdvancedVoiceSettingsFeature(Context p0) {
        new Object();
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_title);
        entryTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_summary);
        entrySummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_header_badge);
        headerBadge = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_header_summary);
        headerSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_error_title);
        errorTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_error_summary);
        errorSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_enabled_title);
        enabledTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_enabled_summary);
        enabledSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_section_behavior);
        sectionBehavior = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_section_information);
        sectionInformation = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_section_offline_speech_model);
        sectionOfflineSpeechModel = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_section_supported_languages);
        sectionSupportedLanguages = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_supported_languages_title);
        supportedLanguagesTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_supported_languages_summary);
        supportedLanguagesSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_github_star_title);
        githubStarTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_github_star_summary);
        githubStarSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_speech_services_present_title);
        speechServicesPresentTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_speech_services_absent_title);
        speechServicesAbsentTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_speech_services_unknown_title);
        speechServicesUnknownTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_speech_services_status_summary);
        speechServicesStatusSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_downloaded_languages_title);
        downloadedLanguagesTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_downloaded_languages_loading_summary);
        downloadedLanguagesLoadingSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_downloaded_languages_empty_summary);
        downloadedLanguagesEmptySummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_downloaded_languages_unsupported_summary);
        downloadedLanguagesUnsupportedSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_downloaded_languages_unavailable_summary);
        downloadedLanguagesUnavailableSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_downloaded_languages_error_summary);
        downloadedLanguagesErrorSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_downloaded_languages_separator);
        downloadedLanguagesSeparator = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_live_transcribe_manage_title);
        liveTranscribeManageTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_live_transcribe_manage_summary);
        liveTranscribeManageSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_present_title);
        payloadPresentTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_present_summary);
        payloadPresentSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_present_requirement_title);
        payloadPresentRequirementTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_present_requirement_summary);
        payloadPresentRequirementSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_absent_title);
        payloadAbsentTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_absent_summary);
        payloadAbsentSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_absent_requirement_title);
        payloadAbsentRequirementTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_absent_requirement_summary);
        payloadAbsentRequirementSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_unknown_title);
        payloadUnknownTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_unknown_summary);
        payloadUnknownSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_unknown_requirement_title);
        payloadUnknownRequirementTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_advanced_voice_payload_unknown_requirement_summary);
        payloadUnknownRequirementSummary = GboardSettingsText.get(..);
        return;
    }

    private static void addPackageName(List p0, String p1) {
        if (if-eqz(p1)) goto L_11;
        p1.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_11;
        p0.contains(p1);
        if (if-nez(List.contains(..))) goto L_11;
        p0.add(p1);
      L_11:
        return;
    }

    private GboardPatchesSettingsContract$Screen buildErrorScreen() {
        new ArrayList();
        new GboardPatchesSettingsContract$StatusBlock(errorTitle, errorSummary, GboardPatchesSettingsContract$StatusTone.WARNING);
        new ArrayList(..).add(new GboardPatchesSettingsContract$StatusBlock(..));
        Collections.emptyList();
        new GboardPatchesSettingsContract$Screen(entryTitle, headerBadge, entryTitle, headerSummary, new ArrayList(..), Collections.emptyList(..));
        return new GboardPatchesSettingsContract$Screen(..);
    }

    private GboardAdvancedVoiceSettingsFeature$PayloadGuidance buildPayloadGuidance(GboardDictationPayloadDetector$Detection p0) {
        if (if-eqz(p0)) goto L_2b;
        p0.getStatus();
        if (if-ne(GboardDictationPayloadDetector$Detection.getStatus(..), GboardDictationPayloadDetector$Status.PRESENT)) goto L_2b;
        p0.getPackageName();
        if (if-eqz(GboardDictationPayloadDetector$Detection.getPackageName(..))) goto L_2b;
        p0.getPackageName();
        String.format(payloadPresentSummary, v9);
        new GboardAdvancedVoiceSettingsFeature$PayloadGuidance(payloadPresentTitle, String.format(..), payloadPresentRequirementTitle, payloadPresentRequirementSummary, 0);
        return new GboardAdvancedVoiceSettingsFeature$PayloadGuidance(..);
      L_2b:
        if (if-eqz(v9)) goto L_56;
        GboardDictationPayloadDetector$Detection.getStatus();
        if (if-ne(GboardDictationPayloadDetector$Detection.getStatus(..), GboardDictationPayloadDetector$Status.ABSENT)) goto L_56;
        GboardDictationPayloadDetector$Detection.getPackageName();
        if (if-eqz(GboardDictationPayloadDetector$Detection.getPackageName(..))) goto L_56;
        GboardDictationPayloadDetector$Detection.getPackageName();
        String.format(payloadAbsentSummary, v9);
        new GboardAdvancedVoiceSettingsFeature$PayloadGuidance(payloadAbsentTitle, String.format(..), payloadAbsentRequirementTitle, payloadAbsentRequirementSummary, 0);
        return new GboardAdvancedVoiceSettingsFeature$PayloadGuidance(..);
      L_56:
        new GboardAdvancedVoiceSettingsFeature$PayloadGuidance(payloadUnknownTitle, payloadUnknownSummary, payloadUnknownRequirementTitle, payloadUnknownRequirementSummary, 0);
        return new GboardAdvancedVoiceSettingsFeature$PayloadGuidance(..);
    }

    private static Locale displayLocale(Context p0) {
        if (if-eqz(p0)) goto L_35;
        p0.getResources();
        if (if-eqz(Context.getResources(..))) goto L_35;
        p0.getResources();
        Context.getResources(..).getConfiguration();
        if (if-nez(Resources.getConfiguration(..))) goto L_13;
      L_13:
        p0.getResources();
        Context.getResources(..).getConfiguration();
        Resources.getConfiguration(..).getLocales();
        Configuration.getLocales(..).isEmpty();
        if (if-nez(LocaleList.isEmpty(..))) goto L_30;
        Resources.getConfiguration(..).getLocales();
        Configuration.getLocales(..).get(0);
        return LocaleList.get(..);
      L_30:
        Locale.getDefault();
        return Locale.getDefault(..);
      L_35:
        Locale.getDefault();
        return Locale.getDefault(..);
    }

    private String downloadedLanguagesSummary(Context p0, GboardPatchesSettingsContract$OfflineSpeechLanguages p1) {
        if (if-nez(p1)) goto L_5;
        return downloadedLanguagesErrorSummary;
      L_5:
        p1.getStatus();
        GboardPatchesSettingsContract$OfflineSpeechLanguages$Status.ordinal();
        p1.getLanguageTags();
        GboardAdvancedVoiceSettingsFeature.displayLocale(downloadedLanguagesErrorSummary);
        GboardOfflineSpeechLanguageFormatter.format(GboardPatchesSettingsContract$OfflineSpeechLanguages.getLanguageTags(..), GboardAdvancedVoiceSettingsFeature.displayLocale(..));
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_36;
        return downloadedLanguagesEmptySummary;
        return downloadedLanguagesErrorSummary;
        return downloadedLanguagesUnavailableSummary;
        return downloadedLanguagesUnsupportedSummary;
        return downloadedLanguagesLoadingSummary;
      L_36:
        String.join(downloadedLanguagesSeparator, downloadedLanguagesLoadingSummary);
        return String.join(..);
    }

    private void lambda$buildScreen$0(GboardPatchesSettingsContract$FeatureHost p0, Context p1, boolean p2) {
        GboardAdvancedVoiceSettingsFeature.saveEnabled(p0, p1, p2);
        return;
    }

    static void lambda$buildScreen$1(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.openExternalUrl(p0, "https://www.apkmirror.com/apk/google-inc/gboard/gboard-the-google-keyboard-18-4-1-985164140-release/");
        return;
    }

    static void lambda$buildScreen$2(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.openSpeechRecognitionAndSynthesisStoreListing(p0);
        return;
    }

    static void lambda$buildScreen$3(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.openLiveTranscribeLanguageManager(p0);
        return;
    }

    static void lambda$buildScreen$4(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.openExternalUrl(p0, "https://github.com/Akshayykadam/PixelBoard");
        return;
    }

    private void refreshSafely(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.refresh(p0);
        Log.w("GboardPatches", "Failed to refresh Advanced Voice Typing settings", p0);
      L_c:
        return;
    }

    private void saveEnabled(GboardPatchesSettingsContract$FeatureHost p0, Context p1, boolean p2) {
        GboardAdvancedVoiceSettings.writeEnabled(p1, p2);
        new StringBuilder();
        new StringBuilder(..).append("Saved Advanced Voice Typing enabled=");
        StringBuilder.append(..).append(p2);
        StringBuilder.append(..).toString();
        Log.i("GboardPatches", StringBuilder.toString(..));
        Log.w("GboardPatches", "Failed to save enhanced voice typing state", StringBuilder.toString(..));
      L_22:
        GboardAdvancedVoiceSettingsFeature.refreshSafely(p0);
        return;
    }

    private String speechServicesStatusTitle(GboardSpeechServicesDetector$Status p0) {
        if (if-ne(p0, GboardSpeechServicesDetector$Status.PRESENT)) goto L_7;
        return speechServicesPresentTitle;
      L_7:
        if (if-ne(speechServicesPresentTitle, GboardSpeechServicesDetector$Status.ABSENT)) goto L_e;
        return speechServicesAbsentTitle;
      L_e:
        return speechServicesUnknownTitle;
    }

    private static List targetPackageNames(Context p0) {
        new ArrayList();
        if (if-nez(p0)) goto L_9;
      L_9:
        0.getPackageName();
      L_d:
        GboardAdvancedVoiceSettingsFeature.addPackageName(new ArrayList(..), Context.getPackageName(..));
        GboardAdvancedVoiceSettingsFeature.addPackageName(new ArrayList(..), "com.google.android.inputmethod.latin");
        GboardAdvancedVoiceSettingsFeature.addPackageName(new ArrayList(..), "com.akshaykadam.pixelboard");
        return new ArrayList(..);
    }

    public GboardPatchesSettingsContract$Screen buildScreen(GboardPatchesSettingsContract$FeatureHost p0) {
        if (if-eqz(p0)) goto L_17f;
        p0.getContext();
        if (if-nez(GboardPatchesSettingsContract$FeatureHost.getContext(..))) goto L_10;
      L_10:
        p0.getContext();
        GboardAdvancedVoiceSettings.preferences(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        GboardAdvancedVoiceSettings.ensureDefaults(GboardAdvancedVoiceSettings.preferences(..));
        GboardAdvancedVoiceSettings.readEnabled(GboardAdvancedVoiceSettings.preferences(..));
        GboardAdvancedVoiceSettingsFeature.targetPackageNames(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        GboardDictationPayloadDetector.detect(GboardPatchesSettingsContract$FeatureHost.getContext(..), GboardAdvancedVoiceSettingsFeature.targetPackageNames(..));
        GboardSpeechServicesDetector.detect(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        p0.getOfflineSpeechLanguages();
        GboardDictationPayloadDetector$Detection.getStatus();
        String.valueOf(GboardDictationPayloadDetector$Detection.getStatus(..));
        GboardDictationPayloadDetector$Detection.getPackageName();
        String.valueOf(GboardSpeechServicesDetector.detect(..));
        if (if-nez(GboardPatchesSettingsContract$FeatureHost.getOfflineSpeechLanguages(..))) goto L_48;
      L_48:
        GboardPatchesSettingsContract$OfflineSpeechLanguages.getStatus();
      L_4c:
        String.valueOf(GboardPatchesSettingsContract$OfflineSpeechLanguages.getStatus(..));
        new StringBuilder();
        new StringBuilder(..).append("Loaded Advanced Voice Typing enabled=");
        StringBuilder.append(..).append(GboardAdvancedVoiceSettings.readEnabled(..));
        StringBuilder.append(..).append(", payloadStatus=");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).append(", payloadPackage=");
        StringBuilder.append(..).append(GboardDictationPayloadDetector$Detection.getPackageName(..));
        StringBuilder.append(..).append(", speechServicesStatus=");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).append(", offlineSpeechLanguagesStatus=");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).toString();
        Log.i("GboardPatches", StringBuilder.toString(..));
        new ArrayList();
        new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda0(this, p0, GboardPatchesSettingsContract$FeatureHost.getContext(..));
        new GboardPatchesSettingsContract$ToggleRow(enabledTitle, enabledSummary, 1, GboardAdvancedVoiceSettings.readEnabled(..), new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda0(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        new ArrayList();
        GboardAdvancedVoiceSettingsFeature.buildPayloadGuidance(GboardDictationPayloadDetector.detect(..));
        GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetstatusTitle(GboardAdvancedVoiceSettingsFeature.buildPayloadGuidance(..));
        GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetstatusSummary(GboardAdvancedVoiceSettingsFeature.buildPayloadGuidance(..));
        new GboardPatchesSettingsContract$DetailRow(GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetstatusTitle(..), GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetstatusSummary(..), 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
        GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetcommandTitle(GboardAdvancedVoiceSettingsFeature.buildPayloadGuidance(..));
        GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetcommandSummary(GboardAdvancedVoiceSettingsFeature.buildPayloadGuidance(..));
        new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda1(p0);
        new GboardPatchesSettingsContract$CommandRow(GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetcommandTitle(..), GboardAdvancedVoiceSettingsFeature$PayloadGuidance.-$$Nest$fgetcommandSummary(..), 1, new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda1(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$CommandRow(..));
        new ArrayList();
        GboardAdvancedVoiceSettingsFeature.speechServicesStatusTitle(GboardSpeechServicesDetector.detect(..));
        new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda2(p0);
        new GboardPatchesSettingsContract$CommandRow(GboardAdvancedVoiceSettingsFeature.speechServicesStatusTitle(..), speechServicesStatusSummary, 1, new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda2(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$CommandRow(..));
        GboardAdvancedVoiceSettingsFeature.downloadedLanguagesSummary(GboardPatchesSettingsContract$FeatureHost.getContext(..), GboardPatchesSettingsContract$FeatureHost.getOfflineSpeechLanguages(..));
        new GboardPatchesSettingsContract$DetailRow(downloadedLanguagesTitle, GboardAdvancedVoiceSettingsFeature.downloadedLanguagesSummary(..), 1);
        new ArrayList(..).add(new GboardPatchesSettingsContract$DetailRow(..));
        new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda3(p0);
        new GboardPatchesSettingsContract$CommandRow(liveTranscribeManageTitle, liveTranscribeManageSummary, 1, new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda3(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$CommandRow(..));
        new GboardPatchesSettingsContract$DetailRow(supportedLanguagesTitle, supportedLanguagesSummary, 1);
        Collections.singletonList(new GboardPatchesSettingsContract$DetailRow(..));
        new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda4(p0);
        new GboardPatchesSettingsContract$CommandRow(githubStarTitle, githubStarSummary, 1, new GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda4(..));
        Collections.singletonList(new GboardPatchesSettingsContract$CommandRow(..));
        Collections.emptyList();
        new GboardPatchesSettingsContract$Section(sectionBehavior, new ArrayList(..));
        new GboardPatchesSettingsContract$Section(sectionInformation, new ArrayList(..));
        new GboardPatchesSettingsContract$Section(sectionOfflineSpeechModel, new ArrayList(..));
        new GboardPatchesSettingsContract$Section(sectionSupportedLanguages, Collections.singletonList(..));
        new GboardPatchesSettingsContract$Section(0, Collections.singletonList(..));
        Arrays.asList(5);
        GboardPatchesSettingsContract$RefreshPolicy.none();
        new GboardPatchesSettingsContract$Screen(entryTitle, headerBadge, entryTitle, headerSummary, Collections.emptyList(..), Arrays.asList(..), GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT);
        return new GboardPatchesSettingsContract$Screen(..);
      L_17f:
        GboardAdvancedVoiceSettingsFeature.buildErrorScreen();
        return GboardAdvancedVoiceSettingsFeature.buildErrorScreen(..);
        Log.w("GboardPatches", "Failed to render Advanced Voice Typing settings screen", GboardAdvancedVoiceSettingsFeature.buildErrorScreen(..));
        GboardAdvancedVoiceSettingsFeature.buildErrorScreen();
        return GboardAdvancedVoiceSettingsFeature.buildErrorScreen(..);
    }

    public String getEntrySummary() {
        return entrySummary;
    }

    public String getEntryTitle() {
        return entryTitle;
    }

    public boolean isAvailable(Context p0) {
        GboardPatchesFeatureAvailability.hasFeature(p0, "com.akshaykadam.pixelboard.feature.advanced_voice_typing");
        return GboardPatchesFeatureAvailability.hasFeature(..);
    }

    public boolean requiresOfflineSpeechLanguages() {
        return 1;
    }

}
