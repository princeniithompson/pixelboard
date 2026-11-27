package com.akshaykadam.pixelboard.extension.settings;

import com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsContract;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
final class GboardManagedDialogRunner {
    private GboardManagedDialogRunner() {
    }

    static Throwable run(GboardPatchesSettingsContract.ManagedDialogAction managedDialogAction, Runnable runnable, final Runnable runnable2) {
        if (managedDialogAction == null) {
            return null;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Runnable runnable3 = new Runnable() { // from class: com.akshaykadam.pixelboard.extension.settings.GboardManagedDialogRunner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GboardManagedDialogRunner.lambda$run$0(atomicBoolean, runnable2);
            }
        };
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th) {
                runnable3.run();
                return th;
            }
        }
        if (!managedDialogAction.show(runnable3)) {
            runnable3.run();
        }
        return null;
    }

    static /* synthetic */ void lambda$run$0(AtomicBoolean atomicBoolean, Runnable runnable) {
        if (atomicBoolean.compareAndSet(false, true) && runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th) {
            }
        }
    }
}
