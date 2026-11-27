package com.google.mlkit.vision.common.internal;

public class MobileVisionBase {
    public static final dgw b;
    public final zev a;
    private final AtomicBoolean c;
    private final Executor d;
    private final se e;

    static <clinit>() {
        new dgw("MobileVisionBase");
        b = new dgw(..);
        return;
    }

    public MobileVisionBase(zev p0, Executor p1) {
        new Object();
        new AtomicBoolean(0);
        c = new AtomicBoolean(..);
        a = p0;
        new se(0, 0, 0);
        e = new se(..);
        d = p1;
        a.incrementAndGet();
        new nvb(12);
        p0.c(p1, new nvb(..), a);
        new zfe(2);
        zfc.c(..).m(new zfe(..));
        return;
    }

    public void close() {
        c.getAndSet(1);
        if (if-nez(AtomicBoolean.getAndSet(..))) goto L_31;
        e.o();
        a.get();
        if (if-gtz(AtomicInteger.get(..))) goto L_1c;
      L_1c:
        lgy.ar(0);
        new lln();
        new yaj(a, new lln(..), 19, 0);
        b.b(d, new yaj(..));
      L_31:
        return;
      L_33:
        throw a;
    }

    public final lxk jg(aaat p0) {
        c.get();
        if (if-nez(AtomicBoolean.get(..))) goto L_37;
        if (if-lt(b, 32)) goto L_29;
        if (if-lt(c, 32)) goto L_29;
        new aaav(this, p0, 0);
        a.c(d, new aaav(..), a);
      L_29:
        new zei("InputImage width and height should be at least 32!", 3);
        lgy.aX(new zei(..));
      L_37:
        new zei("This detector is already closed!", 14);
        lgy.aX(new zei(..));
      L_45:
        return lgy.aX(..);
      L_46:
        throw lgy.aX(..);
    }

}
