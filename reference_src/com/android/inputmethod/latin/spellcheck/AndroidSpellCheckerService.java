package com.android.inputmethod.latin.spellcheck;

public class AndroidSpellCheckerService extends jrw {
    private static final wpm f;
    public final djc a;
    private final jsf g;
    private jso h;
    private final odg i;

    static <clinit>() {
        wpm.i("com/android/inputmethod/latin/spellcheck/AndroidSpellCheckerService");
        f = wpm.i(..);
        return;
    }

    public AndroidSpellCheckerService() {
        new Object();
        pxx.b();
        new djc(pxx.b(..));
        new jrw();
        new fcy(new jrw(..), 1);
        i = new fcy(..);
        a = new djc(..);
        g = new Object(..);
        return;
    }

    public final void a() {
        AndroidSpellCheckerService.f.d();
        wpc.d(..).j("com/android/inputmethod/latin/spellcheck/AndroidSpellCheckerService", "initialize", 72, "AndroidSpellCheckerService.java");
        wpj.j(..).t("initialize...");
        jrw.getApplicationContext();
        lob.c();
        lob.c(..).b(jrw.getApplicationContext(..), ire.b);
        c = lob.b(..);
        jsm.a.g();
        odi.g(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_41;
        lob.c(..).b(jrw.getApplicationContext(..), ire.a);
        d = lob.b(..);
      L_41:
        lob.c(..).b(jrw.getApplicationContext(..), ire.c);
        e = lob.b(..);
        jse.a();
        if (if-eqz(jse.a(..))) goto L_5b;
        c = c;
        d = d;
        e = e;
      L_5b:
        b = 1;
        esk.class.getFields();
        g.getAndSet(1);
        if (if-nez(AtomicBoolean.getAndSet(..))) goto L_f3;
      L_70:
        if (if-ge(0, AtomicBoolean.getAndSet(..))) goto L_ee;
        Field.getName();
        "metadata".equals(Field.getName(..));
        if (if-eqz(String.equals(..))) goto L_87;
        Field.getInt(v8);
        d = Field.getInt(..);
      L_87:
        Field.getInt(..).getName();
        fxs.b.matcher(Field.getName(..));
        Pattern.matcher(..).matches();
        if (if-eqz(Matcher.matches(..))) goto L_eb;
        Pattern.matcher(..).group(1);
        Pattern.matcher(..).group(2);
        Pattern.matcher(..).group(3);
        TextUtils.isEmpty(Matcher.group(..));
        if (if-nez(TextUtils.isEmpty(..))) goto L_eb;
        Field.getInt(..).getName();
        rzj.b(Matcher.group(..), Matcher.group(..));
        Field.getInt(..).getInt(Field.getInt(..));
        Integer.valueOf(Matcher.group(..));
        Integer.valueOf(..).intValue();
        new fxr(Field.getInt(..), Integer.intValue(..));
        e.put(rzj.b(..), new fxr(..));
        fxs.a.h(ofi.a);
        wpm.h(..).i(Field.getInt(..));
        wpj.i(..).j("com/google/android/apps/inputmethod/libs/delight5/FileLocationUtils", "setExternalRawResources", 375, "FileLocationUtils.java");
        wpj.j(..).t("setExternalRawResources()");
      L_eb:
      L_ee:
        f.countDown();
      L_f3:
        AndroidSpellCheckerService.getApplicationContext();
        Delight5Facilitator.g(AndroidSpellCheckerService.getApplicationContext(..));
        AndroidSpellCheckerService.getApplicationContext();
        jsm.e.g();
        odi.g(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_111;
        jso.a(AndroidSpellCheckerService.getApplicationContext(..));
      L_111:
      L_112:
        h = 0;
        g.e(nho.b);
        qxx.b.g();
        odi.g(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_13a;
        Objects.requireNonNull(a);
        new bxw(a, 12);
        nho.b.execute(new bxw(..));
      L_13a:
        qxx.b.i(i);
        AndroidSpellCheckerService.f.d();
        wpc.d(..).j("com/android/inputmethod/latin/spellcheck/AndroidSpellCheckerService", "initialize", 82, "AndroidSpellCheckerService.java");
        wpj.j(..).t("initialize...done");
        return;
    }

    public final SpellCheckerService$Session createSession() {
        if (if-nez(b)) goto L_a;
        new SpellCheckerService$Session();
      L_a:
        jsm.d.g();
        odi.g(..).booleanValue();
        if (if-eqz(Boolean.booleanValue(..))) goto L_3f;
        new SpellCheckerService$Session(..).getApplicationContext();
        new LanguageIdentifier(AndroidSpellCheckerService.getApplicationContext(..), 0);
        AndroidSpellCheckerService.f.b();
        wpc.b(..).j("com/android/inputmethod/latin/spellcheck/AndroidSpellCheckerService", "createSession", 139, "AndroidSpellCheckerService.java");
        wpj.j(..).w("%s is created", new LanguageIdentifier(..));
      L_3d:
      L_3f:
      L_41:
        pxx.b();
        new SpellCheckerService$Session(..).getApplicationContext();
        new jsj(g, new LanguageIdentifier(..), h, pxx.b(..), AndroidSpellCheckerService.getApplicationContext(..));
      L_53:
        return new jsj(..);
    }

    public final void onDestroy() {
        if (if-eqz(b)) goto L_3a;
        g.g();
        if (if-eqz(h)) goto L_22;
        nhg.a();
        Objects.requireNonNull(h);
        new bxw(h, 13);
        c.execute(new bxw(..));
      L_22:
        Objects.requireNonNull(a);
        new bxw(a, 14);
        nho.b.execute(new bxw(..));
        qxx.b.k(i);
      L_3a:
        jrw.onDestroy();
        return;
    }

}
