package com.akshaykadam.pixelboard.extension.clipboard;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import com.akshaykadam.pixelboard.extension.settings.GboardSettingsText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class GboardClipboardHistorySettingsFeature implements GboardPatchesSettingsContract.Feature {
    private static final String TAG = "GboardPatches";
    private final String durationDialogTitle;
    private final String[] durationLabels;
    private final String durationSummary;
    private final String durationTitle;
    private final String[] durationValues = (String[]) GboardClipboardHistorySettings.ALL_DURATIONS.clone();
    private final String entrySummary;
    private final String entryTitle;
    private final String errorSummary;
    private final String errorTitle;
    private final String headerBadge;
    private final String headerSummary;
    private final String sectionBehavior;

    public GboardClipboardHistorySettingsFeature(Context context) {
        this.headerBadge = GboardSettingsText.get(context, C0070R.string.gboard_patches_header_badge);
        this.entryTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_title);
        this.entrySummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_summary);
        this.headerSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_header_summary);
        this.errorTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_error_title);
        this.errorSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_error_summary);
        this.durationTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_title);
        this.durationSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_summary);
        this.durationDialogTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_dialog_title);
        this.durationLabels = new String[]{GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_1h), GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_24h), GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_7d), GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_30d), GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_duration_never)};
        this.sectionBehavior = GboardSettingsText.get(context, C0070R.string.gboard_patches_clipboard_history_section_behavior);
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
    public GboardPatchesSettingsContract.Screen buildScreen(final GboardPatchesSettingsContract.FeatureHost featureHost) {
        if (featureHost != null) {
            try {
                if (featureHost.getContext() != null) {
                    final SharedPreferences preferences = GboardClipboardHistorySettings.preferences(featureHost.getContext());
                    GboardClipboardHistorySettings.ensureDefaults(preferences);
                    final String readDuration = GboardClipboardHistorySettings.readDuration(preferences);
                    String labelFor = labelFor(readDuration);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new GboardPatchesSettingsContract.SelectorRow(this.durationTitle, this.durationSummary, labelFor, true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.clipboard.GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            GboardClipboardHistorySettingsFeature.this.lambda$buildScreen$0(featureHost, preferences, readDuration);
                        }
                    }));
                    return new GboardPatchesSettingsContract.Screen(this.entryTitle, this.headerBadge, this.entryTitle, this.headerSummary, Collections.emptyList(), Collections.singletonList(new GboardPatchesSettingsContract.Section(this.sectionBehavior, arrayList)), GboardPatchesSettingsContract.RefreshPolicy.none(), GboardPatchesSettingsContract.PanelStyle.FLAT);
                }
            } catch (Throwable th) {
                Log.w(TAG, "Failed to render Clipboard History settings screen", th);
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
    /* renamed from: showDurationDialog, reason: merged with bridge method [inline-methods] */
    public void lambda$buildScreen$0(final GboardPatchesSettingsContract.FeatureHost featureHost, final SharedPreferences sharedPreferences, String str) {
        GboardPatchesSettingsContract.showChoiceDialog(featureHost, this.durationDialogTitle, this.durationLabels, this.durationValues, str, null, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.clipboard.GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                GboardClipboardHistorySettingsFeature.lambda$showDurationDialog$0();
            }
        }, new GboardPatchesSettingsContract.StringValueConsumer() { // from class: com.akshaykadam.pixelboard.extension.clipboard.GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda2
            @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.StringValueConsumer
            public final void accept(String str2) {
                GboardClipboardHistorySettingsFeature.lambda$showDurationDialog$1(sharedPreferences, featureHost, str2);
            }
        });
    }

    static /* synthetic */ void lambda$showDurationDialog$0() {
    }

    static /* synthetic */ void lambda$showDurationDialog$1(SharedPreferences sharedPreferences, GboardPatchesSettingsContract.FeatureHost featureHost, String str) {
        GboardClipboardHistorySettings.writeDuration(sharedPreferences, str);
        GboardClipboardHistorySettings.syncToGboardPreferences(featureHost.getContext(), str);
        GboardPatchesSettingsContract.refresh(featureHost);
    }

    private String labelFor(String str) {
        for (int i = 0; i < this.durationValues.length; i++) {
            if (this.durationValues[i].equals(str)) {
                return this.durationLabels[i];
            }
        }
        return this.durationLabels.length > 1 ? this.durationLabels[1] : str;
    }
}
