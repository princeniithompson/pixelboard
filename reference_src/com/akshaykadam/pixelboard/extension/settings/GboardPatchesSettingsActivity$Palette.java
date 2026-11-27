package com.akshaykadam.pixelboard.extension.settings;

final class GboardPatchesSettingsActivity$Palette {
    final int accent;
    final int advancedContainer;
    final int backButtonBackground;
    final int infoContainer;
    final int onPrimary;
    final int pressedOverlay;
    final int surface;
    final int surfaceAlt;
    final int surfaceStroke;
    final int switchThumbUnchecked;
    final int switchTrackUnchecked;
    final int textDisabled;
    final int textPrimary;
    final int textSecondary;
    final int warningContainer;
    final int windowBackground;

    GboardPatchesSettingsActivity$Palette(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11) {
        new GboardPatchesSettingsActivity$Palette(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p10, p2, p8);
        return;
    }

    GboardPatchesSettingsActivity$Palette(int p0, int p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10, int p11, int p12, int p13, int p14, int p15) {
        new Object();
        windowBackground = p0;
        surface = p1;
        surfaceAlt = p2;
        surfaceStroke = p3;
        infoContainer = p4;
        warningContainer = p5;
        advancedContainer = p6;
        textPrimary = p7;
        textSecondary = p8;
        textDisabled = p9;
        accent = p10;
        pressedOverlay = p11;
        onPrimary = p12;
        switchTrackUnchecked = p13;
        switchThumbUnchecked = p14;
        backButtonBackground = p15;
        return;
    }

    static GboardPatchesSettingsActivity$Palette forConfiguration(Configuration p0) {
        GboardPatchesSettingsActivity$Palette.forContext(0, p0);
        return GboardPatchesSettingsActivity$Palette.forContext(..);
    }

    static GboardPatchesSettingsActivity$Palette forContext(Context p0, Configuration p1) {
        if (if-ne(uiMode, 32)) goto L_10;
      L_10:
      L_11:
        if (if-eqz(p0)) goto L_21d;
        if (if-lt(Build$VERSION.SDK_INT, 31)) goto L_21d;
        if (if-eqz(0)) goto L_12b;
        p0.getColor(17170472);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_accent1_900", Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842801, GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_dark", GboardPatchesSettingsActivity$Palette.resolveThemeColor(..));
        p0.getColor(17170471);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_accent1_800", Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_dark", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_bright_dark", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        p0.getColor(17170491);
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16843827, Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16843829, GboardPatchesSettingsActivity$Palette.resolveThemeColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_primary_dark", GboardPatchesSettingsActivity$Palette.resolveThemeColor(..));
        p0.getColor(17170464);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_on_surface_dark", Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842806, GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        p0.getColor(17170478);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_on_surface_variant_dark", Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842808, GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), 1055286886);
        Color.parseColor("#002D64");
        GboardPatchesSettingsActivity$Palette.resolveAttrByName(p0, "materialColorOnPrimary", Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_on_primary_dark", GboardPatchesSettingsActivity$Palette.resolveAttrByName(..));
        Color.parseColor("#122256");
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_neutral2_800", Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_highest_dark", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        Color.parseColor("#6A749D");
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_neutral2_700", Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_outline_dark", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        Color.parseColor("#122256");
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_accent1_800", Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_highest_dark", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        p0.getColor(17170497);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_accent1_800", Context.getColor(..));
        Color.parseColor("#3F2D16");
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), 1041865114);
      L_12b:
        p0.getColor(17170463);
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842801, Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_light", GboardPatchesSettingsActivity$Palette.resolveThemeColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_lowest_light", -1);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_bright_light", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        p0.getColor(17170495);
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16843827, Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16843829, GboardPatchesSettingsActivity$Palette.resolveThemeColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_primary_light", GboardPatchesSettingsActivity$Palette.resolveThemeColor(..));
        p0.getColor(17170472);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_on_surface_light", Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842806, GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        p0.getColor(17170483);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_on_surface_variant_light", Context.getColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842808, GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), 1055286886);
        GboardPatchesSettingsActivity$Palette.resolveAttrByName(p0, "materialColorOnPrimary", -1);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_on_primary_light", GboardPatchesSettingsActivity$Palette.resolveAttrByName(..));
        Color.parseColor("#D5DBFF");
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_neutral2_200", Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_highest_light", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        Color.parseColor("#717B9B");
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_neutral2_500", Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_outline_light", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        Color.parseColor("#DCE1FF");
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_neutral1_100", Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_surface_container_high_light", GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        p0.getColor(17170490);
        GboardPatchesSettingsActivity$Palette.resolveSystemColor(p0, "system_accent1_100", Context.getColor(..));
        Color.parseColor("#FEF3C7");
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), 1041865114);
      L_213:
        new GboardPatchesSettingsActivity$Palette(GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), -1, GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), 0, GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), Color.parseColor(..), -1, GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..), GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..), GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), GboardPatchesSettingsActivity$Palette.resolveSystemColor(..), GboardPatchesSettingsActivity$Palette.resolveSystemColor(..));
        return new GboardPatchesSettingsActivity$Palette(..);
      L_21d:
      L_21f:
        if (if-eqz(p0)) goto L_30a;
        if (if-eqz(1041865114)) goto L_233;
        Color.parseColor("#081642");
      L_233:
        Color.parseColor("#FEF7FF");
      L_239:
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842801, Color.parseColor(..));
        if (if-eqz(1041865114)) goto L_24a;
        Color.parseColor("#83AEFF");
      L_24a:
        Color.parseColor("#0058B9");
      L_24e:
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16843827, Color.parseColor(..));
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16843829, GboardPatchesSettingsActivity$Palette.resolveThemeColor(..));
        if (if-eqz(1041865114)) goto L_262;
      L_262:
      L_264:
        Color.parseColor("#1D1B20");
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842806, Color.parseColor(..));
        if (if-eqz(1041865114)) goto L_279;
        Color.parseColor("#A0A9D5");
      L_279:
        Color.parseColor("#505A81");
      L_27d:
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, 16842808, Color.parseColor(..));
        if (if-eqz(1041865114)) goto L_28b;
      L_28b:
      L_28d:
        if (if-eqz(1041865114)) goto L_296;
        Color.parseColor("#172860");
      L_296:
      L_298:
        if (if-eqz(1041865114)) goto L_2a1;
        Color.parseColor("#1B2F59");
      L_2a1:
        Color.parseColor("#D9E2FF");
      L_2a5:
        if (if-eqz(1041865114)) goto L_2ae;
        Color.parseColor("#3F2D16");
      L_2ae:
        Color.parseColor("#FEF3C7");
      L_2b2:
        if (if-eqz(1041865114)) goto L_2bd;
        Color.parseColor("#172860");
      L_2bd:
      L_2bf:
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), 1055286886);
        GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), 1041865114);
        if (if-eqz(1041865114)) goto L_2d6;
        Color.parseColor("#002D64");
      L_2d6:
      L_2d8:
        if (if-eqz(1041865114)) goto L_2df;
        Color.parseColor("#122256");
      L_2df:
        Color.parseColor("#D5DBFF");
      L_2e3:
        if (if-eqz(1041865114)) goto L_2ec;
        Color.parseColor("#6A749D");
      L_2ec:
        Color.parseColor("#717B9B");
      L_2f0:
        if (if-eqz(1041865114)) goto L_2f9;
        Color.parseColor("#122256");
      L_2f9:
        Color.parseColor("#DCE1FF");
      L_2fd:
        new GboardPatchesSettingsActivity$Palette(GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), -1, -1, 0, Color.parseColor(..), Color.parseColor(..), -1, GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..), GboardPatchesSettingsActivity$Palette.resolveThemeColor(..), GboardPatchesSettingsActivity.-$$Nest$smblendAlpha(..), -1, Color.parseColor(..), Color.parseColor(..));
        return new GboardPatchesSettingsActivity$Palette(..);
      L_30a:
        if (if-eqz(1041865114)) goto L_364;
        Color.parseColor("#081642");
        Color.parseColor("#081642");
        Color.parseColor("#172860");
        Color.parseColor("#1B2F59");
        Color.parseColor("#3F2D16");
        Color.parseColor("#172860");
        Color.parseColor("#E0E4FF");
        Color.parseColor("#A0A9D5");
        Color.parseColor("#546190");
        Color.parseColor("#83AEFF");
        Color.parseColor("#3383AEFF");
        Color.parseColor("#002D64");
        Color.parseColor("#122256");
        Color.parseColor("#6A749D");
        Color.parseColor("#122256");
        new GboardPatchesSettingsActivity$Palette(Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), 0, Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..));
        return new GboardPatchesSettingsActivity$Palette(..);
      L_364:
        Color.parseColor("#E4E7FF");
        Color.parseColor(0);
        Color.parseColor(Color.parseColor(..));
        Color.parseColor("#232D51");
        Color.parseColor(Color.parseColor(..));
        Color.parseColor(Color.parseColor(..));
        Color.parseColor(Color.parseColor(..));
        Color.parseColor("#1F0058B9");
        Color.parseColor(Color.parseColor(..));
        Color.parseColor(Color.parseColor(..));
        Color.parseColor(Color.parseColor(..));
        new GboardPatchesSettingsActivity$Palette(Color.parseColor(..), -1, -1, 0, Color.parseColor(..), Color.parseColor(..), -1, Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), Color.parseColor(..), -1, Color.parseColor(..), Color.parseColor(..));
        return new GboardPatchesSettingsActivity$Palette(..);
    }

    private static int resolveAttrByName(Context p0, String p1, int p2) {
        if (if-nez(p0)) goto L_5;
        return p2;
      L_5:
        p0.getResources();
        p0.getPackageName();
        Context.getResources(..).getIdentifier(p1, "attr", Context.getPackageName(..));
        if (if-nez(Resources.getIdentifier(..))) goto L_1d;
        p0.getResources();
        Context.getResources(..).getIdentifier(p1, "attr", "android");
      L_1d:
        if (if-eqz(Resources.getIdentifier(..))) goto L_24;
        GboardPatchesSettingsActivity$Palette.resolveThemeColor(p0, Resources.getIdentifier(..), p2);
        return GboardPatchesSettingsActivity$Palette.resolveThemeColor(..);
      L_24:
      L_26:
        return p2;
    }

    private static int resolveSystemColor(Context p0, String p1, int p2) {
        if (if-nez(p0)) goto L_3;
        return p2;
      L_3:
        p0.getResources();
        Context.getResources(..).getIdentifier(p1, "color", "android");
        if (if-eqz(Resources.getIdentifier(..))) goto L_16;
        p0.getColor(Resources.getIdentifier(..));
        return Context.getColor(..);
      L_16:
      L_18:
        return p2;
    }

    private static int resolveThemeColor(Context p0, int p1, int p2) {
        if (if-nez(p0)) goto L_3;
        return p2;
      L_3:
        new TypedValue();
        p0.getTheme();
        Context.getTheme(..).resolveAttribute(p1, new TypedValue(..), 1);
        if (if-eqz(Resources$Theme.resolveAttribute(..))) goto L_2e;
        if (if-lt(type, 28)) goto L_22;
        if (if-gt(type, 31)) goto L_22;
        return data;
      L_22:
        if (if-eqz(resourceId)) goto L_2e;
        data.getColor(resourceId);
        return Context.getColor(..);
      L_2e:
        return p2;
    }

}
