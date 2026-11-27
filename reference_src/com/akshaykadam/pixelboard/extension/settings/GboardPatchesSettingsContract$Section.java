package com.akshaykadam.pixelboard.extension.settings;

public final class GboardPatchesSettingsContract$Section {
    private final String description;
    private final List items;
    private final GboardPatchesSettingsContract$SectionStyle style;
    private final String title;

    public GboardPatchesSettingsContract$Section(String p0, String p1, GboardPatchesSettingsContract$SectionStyle p2, List p3) {
        new Object();
        title = p0;
        description = p1;
        if (if-nez(p2)) goto L_b;
      L_b:
        style = GboardPatchesSettingsContract$SectionStyle.DEFAULT;
        new ArrayList(p3);
        Collections.unmodifiableList(new ArrayList(..));
        items = Collections.unmodifiableList(..);
        return;
    }

    public GboardPatchesSettingsContract$Section(String p0, List p1) {
        new GboardPatchesSettingsContract$Section(p0, 0, GboardPatchesSettingsContract$SectionStyle.DEFAULT, p1);
        return;
    }

    public String getDescription() {
        return description;
    }

    public List getItems() {
        return items;
    }

    public GboardPatchesSettingsContract$SectionStyle getStyle() {
        return style;
    }

    public String getTitle() {
        return title;
    }

}
