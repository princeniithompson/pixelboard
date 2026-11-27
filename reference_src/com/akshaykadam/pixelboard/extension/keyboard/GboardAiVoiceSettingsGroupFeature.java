package com.akshaykadam.pixelboard.extension.keyboard;

public final class GboardAiVoiceSettingsGroupFeature {
    private final GboardFeatureGroup delegate;

    public GboardAiVoiceSettingsGroupFeature(Context p0) {
        new Object();
        GboardSettingsText.get(p0, R$string.gboard_patches_group_ai_voice_title);
        GboardSettingsText.get(p0, R$string.gboard_patches_group_ai_voice_summary);
        GboardSettingsText.get(p0, R$string.gboard_patches_header_badge);
        GboardSettingsText.get(p0, R$string.gboard_patches_group_keyboard_header_summary);
        GboardSettingsText.get(p0, R$string.gboard_patches_group_keyboard_empty_title);
        GboardSettingsText.get(p0, R$string.gboard_patches_group_keyboard_empty_summary);
        new GboardAiWritingToolsSettingsFeature(p0);
        new GboardAdvancedVoiceSettingsFeature(p0);
        Arrays.asList(2);
        new GboardFeatureGroup(GboardSettingsText.get(..), GboardSettingsText.get(..), GboardSettingsText.get(..), GboardSettingsText.get(..), GboardSettingsText.get(..), GboardSettingsText.get(..), Arrays.asList(..));
        delegate = new GboardFeatureGroup(..);
        return;
    }

    public GboardPatchesSettingsContract$Screen buildScreen(GboardPatchesSettingsContract$FeatureHost p0) {
        delegate.buildScreen(p0);
        return GboardFeatureGroup.buildScreen(..);
    }

    public String getEntrySummary() {
        delegate.getEntrySummary();
        return GboardFeatureGroup.getEntrySummary(..);
    }

    public String getEntryTitle() {
        delegate.getEntryTitle();
        return GboardFeatureGroup.getEntryTitle(..);
    }

    public List getNavigationChildren() {
        delegate.getNavigationChildren();
        return GboardFeatureGroup.getNavigationChildren(..);
    }

    public boolean isAvailable(Context p0) {
        delegate.isAvailable(p0);
        return GboardFeatureGroup.isAvailable(..);
    }

}
