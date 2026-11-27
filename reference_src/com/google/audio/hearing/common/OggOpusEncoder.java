package com.google.audio.hearing.common;

public final class OggOpusEncoder {
    private static final wpm a;
    private long b;

    static <clinit>() {
        wpm.i("com/google/audio/hearing/common/OggOpusEncoder");
        a = wpm.i(..);
        System.loadLibrary("ogg_opus_encoder");
        OggOpusEncoder.a.d();
        a.cq(wpc.d(..), "System did not find libogg_opus_encoder.so! Make sure your JVM explicitly loads this lib, particularly if you are on Android.", "com/google/audio/hearing/common/OggOpusEncoder", "<clinit>", 89, "OggOpusEncoder.java", "ogg_opus_encoder");
      L_23:
        return;
    }

    public OggOpusEncoder() {
        new Object();
        b = 0L;
        return;
    }

    private byte[] flush(long p0) {
        // native or abstract
    }

    private void free(long p0) {
        // native or abstract
    }

    private int getFrameSize(long p0) {
        // native or abstract
    }

    private int getLookaheadSize(long p0) {
        // native or abstract
    }

    private long init(int p0, int p1, int p2, boolean p3) {
        // native or abstract
    }

    private byte[] processAudioBytes(long p0, byte[] p1, int p2, int p3) {
        // native or abstract
    }

    public final byte[] a() {
        if (if-eqz(v4)) goto L_14;
        OggOpusEncoder.flush(b, v1);
        OggOpusEncoder.free(b, v5);
        b = 0L;
        return OggOpusEncoder.flush(..);
      L_14:
        OggOpusEncoder.a.c();
        wpc.c(..).j("com/google/audio/hearing/common/OggOpusEncoder", "flushAndStop", 65, "OggOpusEncoder.java");
        wpj.j(..).t("stop() called multiple times or without call to initialize()!");
        return 0;
    }

    public final byte[] b(byte[] p0, int p1) {
        OggOpusEncoder.processAudioBytes(b, v2, p0, 0, p1);
        return OggOpusEncoder.processAudioBytes(..);
    }

    public final void c(int p0) {
        if (if-eqz(b)) goto L_b;
        OggOpusEncoder.a();
      L_b:
        OggOpusEncoder.init(p0, 24000, 16000, 1);
        b = OggOpusEncoder.init(..);
        return;
    }

    protected final void finalize() {
        Object.finalize();
        if (if-eqz(b)) goto L_2b;
        OggOpusEncoder.a.c();
        wpc.c(..).j("com/google/audio/hearing/common/OggOpusEncoder", "finalize", 74, "OggOpusEncoder.java");
        wpj.j(..).t("Native OggOpusEncoder resources weren't cleaned up. You must call stop()!");
        OggOpusEncoder.free(b, "Native OggOpusEncoder resources weren't cleaned up. You must call stop()!");
      L_2b:
        return;
    }

}
