package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$Screen {
    private final String headerBadge;
    private final String headerSummary;
    private final String headerTitle;
    private final GboardPatchesSettingsContract$PanelStyle panelStyle;
    private final GboardPatchesSettingsContract$CommandRow primaryAction;
    private final GboardPatchesSettingsContract$RefreshPolicy refreshPolicy;
    private final boolean restartActionVisible;
    private final List sections;
    private final List statusBlocks;
    private final String toolbarTitle;

    public GboardPatchesSettingsContract$Screen(String p0, String p1, String p2, String p3, List p4) {
        Collections.emptyList();
        p4.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_11;
        Collections.emptyList();
      L_11:
        new GboardPatchesSettingsContract$Section(0, Collections.emptyList(..));
        Collections.singletonList(new GboardPatchesSettingsContract$Section(..));
      L_1c:
        GboardPatchesSettingsContract$RefreshPolicy.none();
        new GboardPatchesSettingsContract$Screen(p0, p1, p2, p3, Collections.emptyList(..), Collections.singletonList(..), GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT, 0);
        return;
    }

    public GboardPatchesSettingsContract$Screen(String p0, String p1, String p2, String p3, List p4, long p5) {
        Collections.emptyList();
        p4.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_11;
        Collections.emptyList();
      L_11:
        new GboardPatchesSettingsContract$Section(0, Collections.emptyList(..));
        Collections.singletonList(new GboardPatchesSettingsContract$Section(..));
      L_1c:
        if (if-lez(Collections.singletonList(..))) goto L_28;
        GboardPatchesSettingsContract$RefreshPolicy.fullScreen(p5, v17);
      L_28:
        GboardPatchesSettingsContract$RefreshPolicy.none();
      L_2d:
        new GboardPatchesSettingsContract$Screen(p0, p1, p2, p3, Collections.emptyList(..), Collections.singletonList(..), GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT, 0);
        return;
    }

    public GboardPatchesSettingsContract$Screen(String p0, String p1, String p2, String p3, List p4, List p5) {
        GboardPatchesSettingsContract$RefreshPolicy.none();
        new GboardPatchesSettingsContract$Screen(p0, p1, p2, p3, p4, p5, GboardPatchesSettingsContract$RefreshPolicy.none(..), GboardPatchesSettingsContract$PanelStyle.FLAT, 0);
        return;
    }

    public GboardPatchesSettingsContract$Screen(String p0, String p1, String p2, String p3, List p4, List p5, GboardPatchesSettingsContract$RefreshPolicy p6) {
        new GboardPatchesSettingsContract$Screen(p0, p1, p2, p3, p4, p5, p6, GboardPatchesSettingsContract$PanelStyle.FLAT, 0);
        return;
    }

    public GboardPatchesSettingsContract$Screen(String p0, String p1, String p2, String p3, List p4, List p5, GboardPatchesSettingsContract$RefreshPolicy p6, GboardPatchesSettingsContract$PanelStyle p7) {
        new GboardPatchesSettingsContract$Screen(p0, p1, p2, p3, p4, p5, p6, p7, 0);
        return;
    }

    public GboardPatchesSettingsContract$Screen(String p0, String p1, String p2, String p3, List p4, List p5, GboardPatchesSettingsContract$RefreshPolicy p6, GboardPatchesSettingsContract$PanelStyle p7, GboardPatchesSettingsContract$CommandRow p8) {
        new GboardPatchesSettingsContract$Screen(p0, p1, p2, p3, p4, p5, p6, p7, p8, 1);
        return;
    }

    public GboardPatchesSettingsContract$Screen(String p0, String p1, String p2, String p3, List p4, List p5, GboardPatchesSettingsContract$RefreshPolicy p6, GboardPatchesSettingsContract$PanelStyle p7, GboardPatchesSettingsContract$CommandRow p8, boolean p9) {
        new Object();
        toolbarTitle = p0;
        headerBadge = p1;
        headerTitle = p2;
        headerSummary = p3;
        new ArrayList(p4);
        Collections.unmodifiableList(new ArrayList(..));
        statusBlocks = Collections.unmodifiableList(..);
        new ArrayList(p5);
        Collections.unmodifiableList(new ArrayList(..));
        sections = Collections.unmodifiableList(..);
        if (if-nez(p6)) goto L_27;
        GboardPatchesSettingsContract$RefreshPolicy.none();
      L_27:
        refreshPolicy = GboardPatchesSettingsContract$RefreshPolicy.none(..);
        if (if-nez(p7)) goto L_2d;
      L_2d:
        panelStyle = GboardPatchesSettingsContract$PanelStyle.FLAT;
        primaryAction = p8;
        restartActionVisible = p9;
        return;
    }

    public String getHeaderBadge() {
        return headerBadge;
    }

    public String getHeaderSummary() {
        return headerSummary;
    }

    public String getHeaderTitle() {
        return headerTitle;
    }

    public GboardPatchesSettingsContract$PanelStyle getPanelStyle() {
        return panelStyle;
    }

    public GboardPatchesSettingsContract$CommandRow getPrimaryAction() {
        return primaryAction;
    }

    public long getRefreshIntervalMs() {
        refreshPolicy.getIntervalMs();
        return GboardPatchesSettingsContract$RefreshPolicy.getIntervalMs(..);
    }

    public GboardPatchesSettingsContract$RefreshPolicy getRefreshPolicy() {
        return refreshPolicy;
    }

    public List getRows() {
        new ArrayList();
        sections.iterator();
      L_b:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_1f;
        List.iterator(..).next();
        Iterator.next(..).getItems();
        new ArrayList(..).addAll(GboardPatchesSettingsContract$Section.getItems(..));
      L_1f:
        Collections.unmodifiableList(new ArrayList(..));
        return Collections.unmodifiableList(..);
    }

    public List getSections() {
        return sections;
    }

    public List getStatusBlocks() {
        return statusBlocks;
    }

    public String getToolbarTitle() {
        return toolbarTitle;
    }

    public boolean isRestartActionVisible() {
        return restartActionVisible;
    }

}
