package com.akshaykadam.pixelboard.extension.settings;

public class GboardPatchesSettingsContract$RadioRow extends GboardPatchesSettingsContract$Row {
    private final boolean checked;
    private final Drawable iconDrawable;
    private final Runnable selectAction;

    public GboardPatchesSettingsContract$RadioRow(CharSequence p0, String p1, boolean p2, boolean p3, Runnable p4) {
        new GboardPatchesSettingsContract$RadioRow(p0, p1, p2, p3, p4, 0);
        return;
    }

    public GboardPatchesSettingsContract$RadioRow(CharSequence p0, String p1, boolean p2, boolean p3, Runnable p4, Drawable p5) {
        new GboardPatchesSettingsContract$Row(p0, p1, p2);
        checked = p3;
        selectAction = p4;
        iconDrawable = p5;
        return;
    }

    public Drawable getIconDrawable() {
        return iconDrawable;
    }

    public Runnable getSelectAction() {
        return selectAction;
    }

    public boolean isChecked() {
        return checked;
    }

}
