package com.akshaykadam.pixelboard.extension.settings;

final class GboardManagedDialogRunner {
    private GboardManagedDialogRunner() {
        new Object();
        return;
    }

    static void lambda$run$0(AtomicBoolean p0, Runnable p1) {
        p0.compareAndSet(0, 1);
        if (if-eqz(AtomicBoolean.compareAndSet(..))) goto L_f;
        if (if-eqz(p1)) goto L_f;
        p1.run();
      L_f:
        return;
    }

    static Throwable run(GboardPatchesSettingsContract$ManagedDialogAction p0, Runnable p1, Runnable p2) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        new AtomicBoolean(0);
        new GboardManagedDialogRunner$$ExternalSyntheticLambda0(new AtomicBoolean(..), p2);
        if (if-eqz(p1)) goto L_14;
        p1.run();
      L_14:
        p0.show(new GboardManagedDialogRunner$$ExternalSyntheticLambda0(..));
        if (if-nez(GboardPatchesSettingsContract$ManagedDialogAction.show(..))) goto L_1d;
        Runnable.run();
      L_1d:
        return 0;
        Runnable.run();
        return GboardPatchesSettingsContract$ManagedDialogAction.show(..);
    }

}
