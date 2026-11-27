package com.akshaykadam.pixelboard.extension.keyboard;

import android.content.Context;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.advancedvoice.GboardAdvancedVoiceSettingsFeature;
import com.akshaykadam.pixelboard.extension.settings.GboardFeatureGroup;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import com.akshaykadam.pixelboard.extension.settings.GboardSettingsText;
import com.akshaykadam.pixelboard.extension.writingtools.GboardAiWritingToolsSettingsFeature;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class GboardAiVoiceSettingsGroupFeature implements GboardPatchesSettingsContract.Feature {
    private final GboardFeatureGroup delegate;

    public GboardAiVoiceSettingsGroupFeature(Context context) {
        this.delegate = new GboardFeatureGroup(GboardSettingsText.get(context, C0070R.string.gboard_patches_group_ai_voice_title), GboardSettingsText.get(context, C0070R.string.gboard_patches_group_ai_voice_summary), GboardSettingsText.get(context, C0070R.string.gboard_patches_header_badge), GboardSettingsText.get(context, C0070R.string.gboard_patches_group_keyboard_header_summary), GboardSettingsText.get(context, C0070R.string.gboard_patches_group_keyboard_empty_title), GboardSettingsText.get(context, C0070R.string.gboard_patches_group_keyboard_empty_summary), Arrays.asList(new GboardAiWritingToolsSettingsFeature(context), new GboardAdvancedVoiceSettingsFeature(context)));
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public String getEntryTitle() {
        return this.delegate.getEntryTitle();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public String getEntrySummary() {
        return this.delegate.getEntrySummary();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public boolean isAvailable(Context context) {
        return this.delegate.isAvailable(context);
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public List<GboardPatchesSettingsContract.Feature> getNavigationChildren() {
        return this.delegate.getNavigationChildren();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public GboardPatchesSettingsContract.Screen buildScreen(GboardPatchesSettingsContract.FeatureHost featureHost) {
        return this.delegate.buildScreen(featureHost);
    }
}
