package com.akshaykadam.pixelboard.extension.settings;

final class GboardRestartCrashRecoveryGuard {
    static final String RESTORE_MARKER_KEY = "pref_restart_restore_crash_recovery_clean_flag";
    static final String STOCK_CLEAN_FLAG_KEY = "crash_recovery_enable_clean_flag";

    private GboardRestartCrashRecoveryGuard() {
        new Object();
        return;
    }

    private static void clearMarkerBestEffort(SharedPreferences p0) {
        p0.edit();
        SharedPreferences.edit(..).remove("pref_restart_restore_crash_recovery_clean_flag");
        SharedPreferences$Editor.remove(..).commit();
      L_f:
        return;
    }

    static boolean prepare(Context p0) {
        if (if-nez(p0)) goto L_5;
      L_5:
        p0.getApplicationContext();
      L_9:
        if (if-eqz(Context.getApplicationContext(..))) goto L_c;
      L_c:
        if (if-nez(Context.getApplicationContext(..))) goto L_f;
        return 0;
      L_f:
        GboardRestartCrashRecoveryGuard.stockPreferences(Context.getApplicationContext(..));
        GboardPatchesSettings.preferences(Context.getApplicationContext(..));
        GboardRestartCrashRecoveryGuard.prepare(GboardRestartCrashRecoveryGuard.stockPreferences(..), GboardPatchesSettings.preferences(..));
        return GboardRestartCrashRecoveryGuard.prepare(..);
        return 0;
    }

    static boolean prepare(SharedPreferences p0, SharedPreferences p1) {
        if (if-eqz(p0)) goto L_42;
        if (if-nez(p1)) goto L_8;
      L_8:
        p0.getBoolean("crash_recovery_enable_clean_flag", 1);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_11;
        return 1;
      L_11:
        p1.edit();
        SharedPreferences.edit(..).putBoolean("pref_restart_restore_crash_recovery_clean_flag", 1);
        SharedPreferences$Editor.commit();
        if (if-nez(SharedPreferences$Editor.commit(..))) goto L_26;
        GboardRestartCrashRecoveryGuard.clearMarkerBestEffort(p1);
        return 0;
      L_26:
        p0.edit();
        SharedPreferences.edit(..).putBoolean("crash_recovery_enable_clean_flag", 0);
        SharedPreferences$Editor.commit();
        if (if-eqz(SharedPreferences$Editor.commit(..))) goto L_35;
        return 1;
      L_35:
      L_37:
        GboardRestartCrashRecoveryGuard.rollbackAfterFailedPreparation(p0, p1);
        return 0;
        GboardRestartCrashRecoveryGuard.clearMarkerBestEffort(p1);
        return 0;
        return 0;
      L_42:
        return 0;
    }

    static boolean restoreIfPending(Context p0) {
        if (if-nez(p0)) goto L_5;
      L_5:
        p0.getApplicationContext();
      L_9:
        if (if-eqz(Context.getApplicationContext(..))) goto L_c;
      L_c:
        if (if-nez(Context.getApplicationContext(..))) goto L_f;
        return 0;
      L_f:
        GboardRestartCrashRecoveryGuard.stockPreferences(Context.getApplicationContext(..));
        GboardPatchesSettings.preferences(Context.getApplicationContext(..));
        GboardRestartCrashRecoveryGuard.restoreIfPending(GboardRestartCrashRecoveryGuard.stockPreferences(..), GboardPatchesSettings.preferences(..));
        return GboardRestartCrashRecoveryGuard.restoreIfPending(..);
        return 0;
    }

    static boolean restoreIfPending(SharedPreferences p0, SharedPreferences p1) {
        if (if-eqz(p0)) goto L_30;
        if (if-nez(p1)) goto L_8;
      L_8:
        p1.getBoolean("pref_restart_restore_crash_recovery_clean_flag", 0);
        if (if-nez(SharedPreferences.getBoolean(..))) goto L_10;
        return 1;
      L_10:
        p0.edit();
        SharedPreferences.edit(..).putBoolean("crash_recovery_enable_clean_flag", 1);
        SharedPreferences$Editor.commit();
        if (if-nez(SharedPreferences$Editor.commit(..))) goto L_21;
        return 0;
      L_21:
        p1.edit();
        SharedPreferences.edit(..).remove("pref_restart_restore_crash_recovery_clean_flag");
        SharedPreferences$Editor.remove(..).commit();
        return SharedPreferences$Editor.commit(..);
        return 0;
      L_30:
        return 0;
    }

    private static void rollbackAfterFailedPreparation(SharedPreferences p0, SharedPreferences p1) {
        p0.edit();
        SharedPreferences.edit(..).putBoolean("crash_recovery_enable_clean_flag", 1);
        SharedPreferences$Editor.commit();
        if (if-eqz(SharedPreferences$Editor.commit(..))) goto L_14;
        GboardRestartCrashRecoveryGuard.clearMarkerBestEffort(p1);
      L_14:
      L_16:
        return;
    }

    private static SharedPreferences stockPreferences(Context p0) {
        p0.isDeviceProtectedStorage();
        if (if-nez(Context.isDeviceProtectedStorage(..))) goto L_17;
        p0.createDeviceProtectedStorageContext();
        if (if-eqz(Context.createDeviceProtectedStorageContext(..))) goto L_f;
      L_f:
        new IllegalStateException("Device-protected context required for Gboard crash recovery settings.");
        throw new IllegalStateException(..);
      L_17:
        PreferenceManager.getDefaultSharedPreferences(new IllegalStateException(..));
        return PreferenceManager.getDefaultSharedPreferences(..);
    }

}
