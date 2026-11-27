package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsSettingsFeature {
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

    public GboardAiWritingToolsSettingsFeature(Context p0) {
        new Object();
        GboardSettingsText.get(p0, R$string.gboard_patches_header_badge);
        headerBadge = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_title);
        entryTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_summary);
        entrySummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_header_summary);
        headerSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_error_title);
        errorTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_error_summary);
        errorSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_enabled_title);
        enabledTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_enabled_summary);
        enabledSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_all_keyboards_title);
        allKeyboardsTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_all_keyboards_summary);
        allKeyboardsSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_ai_writing_tools_section_behavior);
        sectionBehavior = GboardSettingsText.get(..);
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

    static void lambda$buildScreen$0(SharedPreferences p0, boolean p1) {
        GboardAiWritingToolsSettings.writeEnabled(p0, p1);
        return;
    }

    static void lambda$buildScreen$1(SharedPreferences p0, boolean p1) {
        GboardAiWritingToolsSettings.writeAllKeyboardsEnabled(p0, p1);
        return;
    }

    public GboardPatchesSettingsContract$Screen buildScreen(GboardPatchesSettingsContract$FeatureHost p0) {
        if (if-eqz(p0)) goto L_6e;
        p0.getContext();
        if (if-nez(GboardPatchesSettingsContract$FeatureHost.getContext(..))) goto L_b;
      L_b:
        p0.getContext();
        GboardAiWritingToolsSettings.preferences(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        GboardAiWritingToolsSettings.ensureDefaults(GboardAiWritingToolsSettings.preferences(..));
        GboardAiWritingToolsSettings.readEnabled(GboardAiWritingToolsSettings.preferences(..));
        GboardAiWritingToolsSettings.readAllKeyboardsEnabled(GboardAiWritingToolsSettings.preferences(..));
        new ArrayList();
        new GboardAiWritingToolsSettingsFeature$$ExternalSyntheticLambda0(GboardAiWritingToolsSettings.preferences(..));
        new GboardPatchesSettingsContract$ToggleRow(enabledTitle, enabledSummary, 1, GboardAiWritingToolsSettings.readEnabled(..), new GboardAiWritingToolsSettingsFeature$$ExternalSyntheticLambda0(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        new GboardAiWritingToolsSettingsFeature$$ExternalSyntheticLambda1(GboardAiWritingToolsSettings.preferences(..));
        new GboardPatchesSettingsContract$ToggleRow(allKeyboardsTitle, allKeyboardsSummary, GboardAiWritingToolsSettings.readEnabled(..), GboardAiWritingToolsSettings.readAllKeyboardsEnabled(..), new GboardAiWritingToolsSettingsFeature$$ExternalSyntheticLambda1(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$ToggleRow(..));
        Collections.emptyList();
        new GboardPatchesSettingsContract$Section(sectionBehavior, new ArrayList(..));
        Collections.singletonList(new GboardPatchesSettingsContract$Section(..));
        GboardPatchesSettingsContract$RefreshPolicy.none();
        new GboardPatchesSettingsContract$Screen(entryTitle, headerBadge, entryTitle, headerSummary, Collections.emptyList(..), Collections.singletonList(..), GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT);
        return new GboardPatchesSettingsContract$Screen(..);
      L_6e:
        GboardAiWritingToolsSettingsFeature.buildErrorScreen();
        return GboardAiWritingToolsSettingsFeature.buildErrorScreen(..);
        Log.w("GboardPatches", "Failed to render AI Writing Tools settings screen", GboardAiWritingToolsSettingsFeature.buildErrorScreen(..));
        GboardAiWritingToolsSettingsFeature.buildErrorScreen();
        return GboardAiWritingToolsSettingsFeature.buildErrorScreen(..);
    }

    public String getEntrySummary() {
        return entrySummary;
    }

    public String getEntryTitle() {
        return entryTitle;
    }

    public boolean isAvailable(Context p0) {
        GboardPatchesFeatureAvailability.hasFeature(p0, "com.akshaykadam.pixelboard.feature.ai_writing_tools");
        return GboardPatchesFeatureAvailability.hasFeature(..);
    }

}
