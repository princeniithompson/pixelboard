package com.akshaykadam.pixelboard.extension.advancedvoice;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.advancedvoice.GboardDictationPayloadDetector;
import com.akshaykadam.pixelboard.extension.advancedvoice.GboardSpeechServicesDetector;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesFeatureAvailability;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import com.akshaykadam.pixelboard.extension.settings.GboardSettingsText;
import com.google.android.libraries.inputmethod.staticflag.AllFlags;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class GboardAdvancedVoiceSettingsFeature implements GboardPatchesSettingsContract.Feature {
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

    public GboardAdvancedVoiceSettingsFeature(Context context) {
        this.entryTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_title);
        this.entrySummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_summary);
        this.headerBadge = GboardSettingsText.get(context, C0070R.string.gboard_patches_header_badge);
        this.headerSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_header_summary);
        this.errorTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_error_title);
        this.errorSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_error_summary);
        this.enabledTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_enabled_title);
        this.enabledSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_enabled_summary);
        this.sectionBehavior = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_section_behavior);
        this.sectionInformation = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_section_information);
        this.sectionOfflineSpeechModel = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_section_offline_speech_model);
        this.sectionSupportedLanguages = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_section_supported_languages);
        this.supportedLanguagesTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_supported_languages_title);
        this.supportedLanguagesSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_supported_languages_summary);
        this.githubStarTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_github_star_title);
        this.githubStarSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_github_star_summary);
        this.speechServicesPresentTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_speech_services_present_title);
        this.speechServicesAbsentTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_speech_services_absent_title);
        this.speechServicesUnknownTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_speech_services_unknown_title);
        this.speechServicesStatusSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_speech_services_status_summary);
        this.downloadedLanguagesTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_downloaded_languages_title);
        this.downloadedLanguagesLoadingSummary = GboardSettingsText.get(context, C0070R.string.f14494x96203b68);
        this.downloadedLanguagesEmptySummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_downloaded_languages_empty_summary);
        this.downloadedLanguagesUnsupportedSummary = GboardSettingsText.get(context, C0070R.string.f14496x4fc208e1);
        this.downloadedLanguagesUnavailableSummary = GboardSettingsText.get(context, C0070R.string.f14495x905373fc);
        this.downloadedLanguagesErrorSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_downloaded_languages_error_summary);
        this.downloadedLanguagesSeparator = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_downloaded_languages_separator);
        this.liveTranscribeManageTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_live_transcribe_manage_title);
        this.liveTranscribeManageSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_live_transcribe_manage_summary);
        this.payloadPresentTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_present_title);
        this.payloadPresentSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_present_summary);
        this.payloadPresentRequirementTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_present_requirement_title);
        this.payloadPresentRequirementSummary = GboardSettingsText.get(context, C0070R.string.f14497xccad13d4);
        this.payloadAbsentTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_absent_title);
        this.payloadAbsentSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_absent_summary);
        this.payloadAbsentRequirementTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_absent_requirement_title);
        this.payloadAbsentRequirementSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_absent_requirement_summary);
        this.payloadUnknownTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_unknown_title);
        this.payloadUnknownSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_unknown_summary);
        this.payloadUnknownRequirementTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_advanced_voice_payload_unknown_requirement_title);
        this.payloadUnknownRequirementSummary = GboardSettingsText.get(context, C0070R.string.f14498x6604e9e3);
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public String getEntryTitle() {
        return this.entryTitle;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public String getEntrySummary() {
        return this.entrySummary;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public boolean isAvailable(Context context) {
        return GboardPatchesFeatureAvailability.hasFeature(context, GboardPatchesFeatureAvailability.FEATURE_ADVANCED_VOICE_TYPING);
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public boolean requiresOfflineSpeechLanguages() {
        return true;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public GboardPatchesSettingsContract.Screen buildScreen(final GboardPatchesSettingsContract.FeatureHost featureHost) {
        Object status;
        if (featureHost != null) {
            try {
                if (featureHost.getContext() != null) {
                    final Context context = featureHost.getContext();
                    SharedPreferences preferences = GboardAdvancedVoiceSettings.preferences(context);
                    GboardAdvancedVoiceSettings.ensureDefaults(preferences);
                    boolean readEnabled = GboardAdvancedVoiceSettings.readEnabled(preferences);
                    GboardDictationPayloadDetector.Detection detect = GboardDictationPayloadDetector.detect(context, targetPackageNames(context));
                    GboardSpeechServicesDetector.Status detect2 = GboardSpeechServicesDetector.detect(context);
                    GboardPatchesSettingsContract.OfflineSpeechLanguages offlineSpeechLanguages = featureHost.getOfflineSpeechLanguages();
                    String valueOf = String.valueOf(detect.getStatus());
                    String packageName = detect.getPackageName();
                    String valueOf2 = String.valueOf(detect2);
                    if (offlineSpeechLanguages == null) {
                        status = "null";
                    } else {
                        status = offlineSpeechLanguages.getStatus();
                    }
                    Log.i(TAG, "Loaded Advanced Voice Typing enabled=" + readEnabled + ", payloadStatus=" + valueOf + ", payloadPackage=" + packageName + ", speechServicesStatus=" + valueOf2 + ", offlineSpeechLanguagesStatus=" + String.valueOf(status));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new GboardPatchesSettingsContract.ToggleRow(this.enabledTitle, this.enabledSummary, true, readEnabled, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.advancedvoice.GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda0
                        @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
                        public final void accept(boolean z) {
                            GboardAdvancedVoiceSettingsFeature.this.lambda$buildScreen$0(featureHost, context, z);
                        }
                    }));
                    ArrayList arrayList2 = new ArrayList();
                    PayloadGuidance buildPayloadGuidance = buildPayloadGuidance(detect);
                    arrayList2.add(new GboardPatchesSettingsContract.DetailRow(buildPayloadGuidance.statusTitle, buildPayloadGuidance.statusSummary, true));
                    arrayList2.add(new GboardPatchesSettingsContract.CommandRow(buildPayloadGuidance.commandTitle, buildPayloadGuidance.commandSummary, true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.advancedvoice.GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            GboardPatchesSettingsContract.openExternalUrl(GboardPatchesSettingsContract.FeatureHost.this, GboardAdvancedVoiceSettingsFeature.APKMIRROR_DOWNLOAD_URL);
                        }
                    }));
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new GboardPatchesSettingsContract.CommandRow(speechServicesStatusTitle(detect2), this.speechServicesStatusSummary, true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.advancedvoice.GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            GboardPatchesSettingsContract.openSpeechRecognitionAndSynthesisStoreListing(GboardPatchesSettingsContract.FeatureHost.this);
                        }
                    }));
                    arrayList3.add(new GboardPatchesSettingsContract.DetailRow(this.downloadedLanguagesTitle, downloadedLanguagesSummary(context, offlineSpeechLanguages), true));
                    arrayList3.add(new GboardPatchesSettingsContract.CommandRow(this.liveTranscribeManageTitle, this.liveTranscribeManageSummary, true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.advancedvoice.GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            GboardPatchesSettingsContract.openLiveTranscribeLanguageManager(GboardPatchesSettingsContract.FeatureHost.this);
                        }
                    }));
                    return new GboardPatchesSettingsContract.Screen(this.entryTitle, this.headerBadge, this.entryTitle, this.headerSummary, Collections.emptyList(), Arrays.asList(new GboardPatchesSettingsContract.Section(this.sectionBehavior, arrayList), new GboardPatchesSettingsContract.Section(this.sectionInformation, arrayList2), new GboardPatchesSettingsContract.Section(this.sectionOfflineSpeechModel, arrayList3), new GboardPatchesSettingsContract.Section(this.sectionSupportedLanguages, Collections.singletonList(new GboardPatchesSettingsContract.DetailRow(this.supportedLanguagesTitle, this.supportedLanguagesSummary, true))), new GboardPatchesSettingsContract.Section(null, Collections.singletonList(new GboardPatchesSettingsContract.CommandRow(this.githubStarTitle, this.githubStarSummary, true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.advancedvoice.GboardAdvancedVoiceSettingsFeature$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            GboardPatchesSettingsContract.openExternalUrl(GboardPatchesSettingsContract.FeatureHost.this, "https://github.com/Akshayykadam/PixelBoard");
                        }
                    })))), GboardPatchesSettingsContract.RefreshPolicy.none(), GboardPatchesSettingsContract.PanelStyle.FLAT);
                }
            } catch (Throwable th) {
                Log.w(TAG, "Failed to render Advanced Voice Typing settings screen", th);
                return buildErrorScreen();
            }
        }
        return buildErrorScreen();
    }

    private GboardPatchesSettingsContract.Screen buildErrorScreen() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GboardPatchesSettingsContract.StatusBlock(this.errorTitle, this.errorSummary, GboardPatchesSettingsContract.StatusTone.WARNING));
        return new GboardPatchesSettingsContract.Screen(this.entryTitle, this.headerBadge, this.entryTitle, this.headerSummary, arrayList, (List<GboardPatchesSettingsContract.Section>) Collections.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: saveEnabled, reason: merged with bridge method [inline-methods] */
    public void lambda$buildScreen$0(GboardPatchesSettingsContract.FeatureHost featureHost, Context context, boolean z) {
        try {
            GboardAdvancedVoiceSettings.writeEnabled(context, z);
            Log.i(TAG, "Saved Advanced Voice Typing enabled=" + z);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to save enhanced voice typing state", th);
        }
        refreshSafely(featureHost);
    }

    private void refreshSafely(GboardPatchesSettingsContract.FeatureHost featureHost) {
        try {
            GboardPatchesSettingsContract.refresh(featureHost);
        } catch (Throwable th) {
            Log.w(TAG, "Failed to refresh Advanced Voice Typing settings", th);
        }
    }

    private PayloadGuidance buildPayloadGuidance(GboardDictationPayloadDetector.Detection detection) {
        if (detection != null && detection.getStatus() == GboardDictationPayloadDetector.Status.PRESENT && detection.getPackageName() != null) {
            return new PayloadGuidance(this.payloadPresentTitle, String.format(this.payloadPresentSummary, detection.getPackageName()), this.payloadPresentRequirementTitle, this.payloadPresentRequirementSummary);
        }
        if (detection != null && detection.getStatus() == GboardDictationPayloadDetector.Status.ABSENT && detection.getPackageName() != null) {
            return new PayloadGuidance(this.payloadAbsentTitle, String.format(this.payloadAbsentSummary, detection.getPackageName()), this.payloadAbsentRequirementTitle, this.payloadAbsentRequirementSummary);
        }
        return new PayloadGuidance(this.payloadUnknownTitle, this.payloadUnknownSummary, this.payloadUnknownRequirementTitle, this.payloadUnknownRequirementSummary);
    }

    private String speechServicesStatusTitle(GboardSpeechServicesDetector.Status status) {
        if (status == GboardSpeechServicesDetector.Status.PRESENT) {
            return this.speechServicesPresentTitle;
        }
        if (status == GboardSpeechServicesDetector.Status.ABSENT) {
            return this.speechServicesAbsentTitle;
        }
        return this.speechServicesUnknownTitle;
    }

    private String downloadedLanguagesSummary(Context context, GboardPatchesSettingsContract.OfflineSpeechLanguages offlineSpeechLanguages) {
        if (offlineSpeechLanguages == null) {
            return this.downloadedLanguagesErrorSummary;
        }
        switch (offlineSpeechLanguages.getStatus()) {
            case LOADING:
                return this.downloadedLanguagesLoadingSummary;
            case UNSUPPORTED:
                return this.downloadedLanguagesUnsupportedSummary;
            case UNAVAILABLE:
                return this.downloadedLanguagesUnavailableSummary;
            case ERROR:
                return this.downloadedLanguagesErrorSummary;
            default:
                List<String> format = GboardOfflineSpeechLanguageFormatter.format(offlineSpeechLanguages.getLanguageTags(), displayLocale(context));
                if (format.isEmpty()) {
                    return this.downloadedLanguagesEmptySummary;
                }
                return String.join(this.downloadedLanguagesSeparator, format);
        }
    }

    private static Locale displayLocale(Context context) {
        if (context == null || context.getResources() == null || context.getResources().getConfiguration() == null) {
            return Locale.getDefault();
        }
        Configuration configuration = context.getResources().getConfiguration();
        if (!configuration.getLocales().isEmpty()) {
            return configuration.getLocales().get(0);
        }
        return Locale.getDefault();
    }

    private static List<String> targetPackageNames(Context context) {
        ArrayList arrayList = new ArrayList();
        addPackageName(arrayList, context == null ? null : context.getPackageName());
        addPackageName(arrayList, AllFlags.STATICMENDELPACKAGENAME);
        addPackageName(arrayList, "com.akshaykadam.pixelboard");
        return arrayList;
    }

    private static void addPackageName(List<String> list, String str) {
        if (str != null && !str.isEmpty() && !list.contains(str)) {
            list.add(str);
        }
    }

    private static final class PayloadGuidance {
        private final String commandSummary;
        private final String commandTitle;
        private final String statusSummary;
        private final String statusTitle;

        private PayloadGuidance(String str, String str2, String str3, String str4) {
            this.statusTitle = str;
            this.statusSummary = str2;
            this.commandTitle = str3;
            this.commandSummary = str4;
        }
    }
}
