package com.akshaykadam.pixelboard.extension.writingtools;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesFeatureAvailability;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import com.akshaykadam.pixelboard.extension.settings.GboardSettingsText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class GboardAiWritingToolsSettingsFeature implements GboardPatchesSettingsContract.Feature {
    private static final String TAG = "GboardPatches";
    private final String allKeyboardsSummary;
    private final String allKeyboardsTitle;
    private final String enabledSummary;
    private final String enabledTitle;
    private final String entrySummary;
    private final String entryTitle;
    private final String errorSummary;
    private final String errorTitle;
    private final String headerBadge;
    private final String headerSummary;
    private final String sectionBehavior;

    public GboardAiWritingToolsSettingsFeature(Context context) {
        this.headerBadge = GboardSettingsText.get(context, C0070R.string.gboard_patches_header_badge);
        this.entryTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_title);
        this.entrySummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_summary);
        this.headerSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_header_summary);
        this.errorTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_error_title);
        this.errorSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_error_summary);
        this.enabledTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_enabled_title);
        this.enabledSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_enabled_summary);
        this.allKeyboardsTitle = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_all_keyboards_title);
        this.allKeyboardsSummary = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_all_keyboards_summary);
        this.sectionBehavior = GboardSettingsText.get(context, C0070R.string.gboard_patches_ai_writing_tools_section_behavior);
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
        return GboardPatchesFeatureAvailability.hasFeature(context, GboardPatchesFeatureAvailability.FEATURE_AI_WRITING_TOOLS);
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public GboardPatchesSettingsContract.Screen buildScreen(GboardPatchesSettingsContract.FeatureHost featureHost) {
        if (featureHost != null) {
            try {
                if (featureHost.getContext() != null) {
                    final SharedPreferences preferences = GboardAiWritingToolsSettings.preferences(featureHost.getContext());
                    GboardAiWritingToolsSettings.ensureDefaults(preferences);
                    boolean readEnabled = GboardAiWritingToolsSettings.readEnabled(preferences);
                    boolean readAllKeyboardsEnabled = GboardAiWritingToolsSettings.readAllKeyboardsEnabled(preferences);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new GboardPatchesSettingsContract.ToggleRow(this.enabledTitle, this.enabledSummary, true, readEnabled, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.writingtools.GboardAiWritingToolsSettingsFeature$$ExternalSyntheticLambda0
                        @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
                        public final void accept(boolean z) {
                            GboardAiWritingToolsSettings.writeEnabled(preferences, z);
                        }
                    }));
                    arrayList.add(new GboardPatchesSettingsContract.ToggleRow(this.allKeyboardsTitle, this.allKeyboardsSummary, readEnabled, readAllKeyboardsEnabled, new GboardPatchesSettingsContract.ToggleAction() { // from class: com.akshaykadam.pixelboard.extension.writingtools.GboardAiWritingToolsSettingsFeature$$ExternalSyntheticLambda1
                        @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.ToggleAction
                        public final void accept(boolean z) {
                            GboardAiWritingToolsSettings.writeAllKeyboardsEnabled(preferences, z);
                        }
                    }));
                    return new GboardPatchesSettingsContract.Screen(this.entryTitle, this.headerBadge, this.entryTitle, this.headerSummary, Collections.emptyList(), Collections.singletonList(new GboardPatchesSettingsContract.Section(this.sectionBehavior, arrayList)), GboardPatchesSettingsContract.RefreshPolicy.none(), GboardPatchesSettingsContract.PanelStyle.FLAT);
                }
            } catch (Throwable th) {
                Log.w(TAG, "Failed to render AI Writing Tools settings screen", th);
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
}
