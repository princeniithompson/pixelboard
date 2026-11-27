package com.akshaykadam.pixelboard.extension.clipboard;

public final class GboardClipboardHistorySettingsFeature {
    private static final String TAG = "GboardPatches";
    private final String durationDialogTitle;
    private final String[] durationLabels;
    private final String durationSummary;
    private final String durationTitle;
    private final String[] durationValues;
    private final String entrySummary;
    private final String entryTitle;
    private final String errorSummary;
    private final String errorTitle;
    private final String headerBadge;
    private final String headerSummary;
    private final String sectionBehavior;

    public static void $r8$lambda$9WTiGOwPoH0GPTH6QFvyJtZebBg(GboardClipboardHistorySettingsFeature p0, GboardPatchesSettingsContract$FeatureHost p1, SharedPreferences p2, String p3) {
        p0.lambda$buildScreen$0(p1, p2, p3);
        return;
    }

    public GboardClipboardHistorySettingsFeature(Context p0) {
        new Object();
        GboardSettingsText.get(p0, R$string.gboard_patches_header_badge);
        headerBadge = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_title);
        entryTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_summary);
        entrySummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_header_summary);
        headerSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_error_title);
        errorTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_error_summary);
        errorSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_title);
        durationTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_summary);
        durationSummary = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_dialog_title);
        durationDialogTitle = GboardSettingsText.get(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_1h);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_24h);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_7d);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_30d);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_duration_never);
        durationLabels = v0;
        String[].clone();
        durationValues = String[].clone(..);
        GboardSettingsText.get(p0, R$string.gboard_patches_clipboard_history_section_behavior);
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

    private String labelFor(String p0) {
      L_1:
        if (if-ge(0, durationValues)) goto L_18;
        durationValues.equals(p0);
        if (if-eqz(String.equals(..))) goto L_15;
        return durationLabels;
      L_15:
      L_18:
        if (if-le(durationLabels, 1)) goto L_22;
      L_22:
        return durationLabels;
    }

    private void lambda$buildScreen$0(GboardPatchesSettingsContract$FeatureHost p0, SharedPreferences p1, String p2) {
        GboardClipboardHistorySettingsFeature.showDurationDialog(p0, p1, p2);
        return;
    }

    static void lambda$showDurationDialog$0() {
        return;
    }

    static void lambda$showDurationDialog$1(SharedPreferences p0, GboardPatchesSettingsContract$FeatureHost p1, String p2) {
        GboardClipboardHistorySettings.writeDuration(p0, p2);
        p1.getContext();
        GboardClipboardHistorySettings.syncToGboardPreferences(GboardPatchesSettingsContract$FeatureHost.getContext(..), p2);
        GboardPatchesSettingsContract.refresh(p1);
        return;
    }

    private void showDurationDialog(GboardPatchesSettingsContract$FeatureHost p0, SharedPreferences p1, String p2) {
        new GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda1();
        new GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda2(p1, p0);
        GboardPatchesSettingsContract.showChoiceDialog(p0, durationDialogTitle, durationLabels, durationValues, p2, 0, new GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda1(..), new GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda2(..));
        return;
    }

    public GboardPatchesSettingsContract$Screen buildScreen(GboardPatchesSettingsContract$FeatureHost p0) {
        if (if-eqz(p0)) goto L_5b;
        p0.getContext();
        if (if-nez(GboardPatchesSettingsContract$FeatureHost.getContext(..))) goto L_d;
      L_d:
        p0.getContext();
        GboardClipboardHistorySettings.preferences(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        GboardClipboardHistorySettings.ensureDefaults(GboardClipboardHistorySettings.preferences(..));
        GboardClipboardHistorySettings.readDuration(GboardClipboardHistorySettings.preferences(..));
        GboardClipboardHistorySettingsFeature.labelFor(GboardClipboardHistorySettings.readDuration(..));
        new ArrayList();
        new GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda0(this, p0, GboardClipboardHistorySettings.preferences(..), GboardClipboardHistorySettings.readDuration(..));
        new GboardPatchesSettingsContract$SelectorRow(durationTitle, durationSummary, GboardClipboardHistorySettingsFeature.labelFor(..), 1, new GboardClipboardHistorySettingsFeature$$ExternalSyntheticLambda0(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$SelectorRow(..));
        Collections.emptyList();
        new GboardPatchesSettingsContract$Section(sectionBehavior, new ArrayList(..));
        Collections.singletonList(new GboardPatchesSettingsContract$Section(..));
        GboardPatchesSettingsContract$RefreshPolicy.none();
        new GboardPatchesSettingsContract$Screen(entryTitle, headerBadge, entryTitle, headerSummary, Collections.emptyList(..), Collections.singletonList(..), GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT);
        return new GboardPatchesSettingsContract$Screen(..);
      L_5b:
        GboardClipboardHistorySettingsFeature.buildErrorScreen();
        return GboardClipboardHistorySettingsFeature.buildErrorScreen(..);
        Log.w("GboardPatches", "Failed to render Clipboard History settings screen", GboardClipboardHistorySettingsFeature.buildErrorScreen(..));
        GboardClipboardHistorySettingsFeature.buildErrorScreen();
        return GboardClipboardHistorySettingsFeature.buildErrorScreen(..);
    }

    public String getEntrySummary() {
        return entrySummary;
    }

    public String getEntryTitle() {
        return entryTitle;
    }

}
