package com.akshaykadam.pixelboard.extension.settings;

import android.content.Context;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class GboardFeatureGroup implements GboardPatchesSettingsContract.Feature {
    private static final String TAG = "GboardPatches";
    private final List<GboardPatchesSettingsContract.Feature> children;
    private final String emptySummary;
    private final String emptyTitle;
    private final String entrySummary;
    private final String entryTitle;
    private final String headerBadge;
    private final String headerSummary;

    public GboardFeatureGroup(String str, String str2, String str3, String str4, String str5, String str6, List<GboardPatchesSettingsContract.Feature> list) {
        this.entryTitle = str;
        this.entrySummary = str2;
        this.headerBadge = str3;
        this.headerSummary = str4;
        this.emptyTitle = str5;
        this.emptySummary = str6;
        this.children = Collections.unmodifiableList(new ArrayList(list));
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
        return !availableChildren(context).isEmpty();
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public List<GboardPatchesSettingsContract.Feature> getNavigationChildren() {
        return this.children;
    }

    @Override // com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract.Feature
    public GboardPatchesSettingsContract.Screen buildScreen(final GboardPatchesSettingsContract.FeatureHost featureHost) {
        List<GboardPatchesSettingsContract.Feature> availableChildren = availableChildren(featureHost.getContext());
        if (availableChildren.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new GboardPatchesSettingsContract.StatusBlock(this.emptyTitle, this.emptySummary));
            return new GboardPatchesSettingsContract.Screen(this.entryTitle, this.headerBadge, this.entryTitle, this.headerSummary, arrayList, (List<GboardPatchesSettingsContract.Section>) Collections.emptyList());
        }
        ArrayList arrayList2 = new ArrayList();
        for (final GboardPatchesSettingsContract.Feature feature : availableChildren) {
            arrayList2.add(new GboardPatchesSettingsContract.NavigationRow(feature.getEntryTitle(), feature.getEntrySummary(), true, new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardFeatureGroup$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    GboardPatchesSettingsContract.openFeature(GboardPatchesSettingsContract.FeatureHost.this, feature);
                }
            }));
        }
        return new GboardPatchesSettingsContract.Screen(this.entryTitle, this.headerBadge, this.entryTitle, this.headerSummary, (List<GboardPatchesSettingsContract.StatusBlock>) Collections.emptyList(), (List<GboardPatchesSettingsContract.Section>) Collections.singletonList(new GboardPatchesSettingsContract.Section(GboardSettingsText.get(featureHost.getContext(), C0070R.string.gboard_patches_section_features), arrayList2)));
    }

    private List<GboardPatchesSettingsContract.Feature> availableChildren(Context context) {
        ArrayList arrayList = new ArrayList();
        for (GboardPatchesSettingsContract.Feature feature : this.children) {
            if (feature != null) {
                try {
                    if (feature.isAvailable(context)) {
                        arrayList.add(feature);
                    }
                } catch (Throwable th) {
                    Log.w(TAG, "Failed to evaluate grouped feature availability: " + feature.getClass().getName(), th);
                }
            }
        }
        return arrayList;
    }
}
