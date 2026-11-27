package com.akshaykadam.pixelboard.extension.settings;

public abstract class GboardPatchesSettingsContract$Feature {
    public abstract GboardPatchesSettingsContract$Screen buildScreen(GboardPatchesSettingsContract$FeatureHost p0) {
        // native or abstract
    }

    public abstract String getEntrySummary() {
        // native or abstract
    }

    public abstract String getEntryTitle() {
        // native or abstract
    }

    public List getNavigationChildren() {
        Collections.emptyList();
        return Collections.emptyList(..);
    }

    public boolean isAvailable(Context p0) {
        return 1;
    }

    public void onHidden(GboardPatchesSettingsContract$FeatureHost p0) {
        return;
    }

    public void onVisible(GboardPatchesSettingsContract$FeatureHost p0) {
        return;
    }

    public void openRootEntry(GboardPatchesSettingsContract$FeatureHost p0) {
        GboardPatchesSettingsContract.openFeature(p0, this);
        return;
    }

    public boolean requiresOfflineSpeechLanguages() {
        return 0;
    }

}
