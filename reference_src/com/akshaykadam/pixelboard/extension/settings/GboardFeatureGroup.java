package com.akshaykadam.pixelboard.extension.settings;

public final class GboardFeatureGroup {
    private static final String TAG = "GboardPatches";
    private final List children;
    private final String emptySummary;
    private final String emptyTitle;
    private final String entrySummary;
    private final String entryTitle;
    private final String headerBadge;
    private final String headerSummary;

    public GboardFeatureGroup(String p0, String p1, String p2, String p3, String p4, String p5, List p6) {
        new Object();
        entryTitle = p0;
        entrySummary = p1;
        headerBadge = p2;
        headerSummary = p3;
        emptyTitle = p4;
        emptySummary = p5;
        new ArrayList(p6);
        Collections.unmodifiableList(new ArrayList(..));
        children = Collections.unmodifiableList(..);
        return;
    }

    private List availableChildren(Context p0) {
        new ArrayList();
        children.iterator();
      L_b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_47;
        List.iterator(..).next();
        if (if-nez(Iterator.next(..))) goto L_1a;
      L_1a:
        Iterator.next(..).isAvailable(p0);
        if (if-eqz(GboardPatchesSettingsContract$Feature.isAvailable(..))) goto L_23;
        new ArrayList(..).add(Iterator.next(..));
      L_23:
        Iterator.next(..).getClass();
        Object.getClass(..).getName();
        new StringBuilder();
        new StringBuilder(..).append("Failed to evaluate grouped feature availability: ");
        StringBuilder.append(..).append(Class.getName(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), GboardPatchesSettingsContract$Feature.isAvailable(..));
      L_46:
      L_47:
        return new ArrayList(..);
    }

    static void lambda$buildScreen$0(GboardPatchesSettingsContract$FeatureHost p0, GboardPatchesSettingsContract$Feature p1) {
        GboardPatchesSettingsContract.openFeature(p0, p1);
        return;
    }

    public GboardPatchesSettingsContract$Screen buildScreen(GboardPatchesSettingsContract$FeatureHost p0) {
        p0.getContext();
        GboardFeatureGroup.availableChildren(GboardPatchesSettingsContract$FeatureHost.getContext(..));
        List.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_32;
        new ArrayList();
        new GboardPatchesSettingsContract$StatusBlock(emptyTitle, emptySummary);
        new ArrayList(..).add(new GboardPatchesSettingsContract$StatusBlock(..));
        Collections.emptyList();
        new GboardPatchesSettingsContract$Screen(entryTitle, headerBadge, entryTitle, headerSummary, new ArrayList(..), Collections.emptyList(..));
        return new GboardPatchesSettingsContract$Screen(..);
      L_32:
        new ArrayList();
        emptyTitle.iterator();
      L_3b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_5e;
        List.iterator(..).next();
        Iterator.next(..).getEntryTitle();
        Iterator.next(..).getEntrySummary();
        new GboardFeatureGroup$$ExternalSyntheticLambda0(new GboardPatchesSettingsContract$StatusBlock(..), Iterator.next(..));
        new GboardPatchesSettingsContract$NavigationRow(GboardPatchesSettingsContract$Feature.getEntryTitle(..), GboardPatchesSettingsContract$Feature.getEntrySummary(..), 1, new GboardFeatureGroup$$ExternalSyntheticLambda0(..));
        new ArrayList(..).add(new GboardPatchesSettingsContract$NavigationRow(..));
      L_5e:
        Collections.emptyList();
        GboardPatchesSettingsContract$FeatureHost.getContext();
        GboardSettingsText.get(GboardPatchesSettingsContract$FeatureHost.getContext(..), R$string.gboard_patches_section_features);
        new GboardPatchesSettingsContract$Section(GboardSettingsText.get(..), new ArrayList(..));
        Collections.singletonList(new GboardPatchesSettingsContract$Section(..));
        new GboardPatchesSettingsContract$Screen(entryTitle, headerBadge, entryTitle, headerSummary, Collections.emptyList(..), Collections.singletonList(..));
        return new GboardPatchesSettingsContract$Screen(..);
    }

    public String getEntrySummary() {
        return entrySummary;
    }

    public String getEntryTitle() {
        return entryTitle;
    }

    public List getNavigationChildren() {
        return children;
    }

    public boolean isAvailable(Context p0) {
        GboardFeatureGroup.availableChildren(p0);
        List.isEmpty();
        return List.isEmpty(..);
    }

}
