package com.akshaykadam.pixelboard.extension.advancedvoice;

public final class GboardDictationPayloadDetector {
    private static final Pattern DICTATION_LIBRARY_ENTRY;

    static <clinit>() {
        Pattern.compile("^lib/[^/]+/libdictation_jni\\.so$");
        DICTATION_LIBRARY_ENTRY = Pattern.compile(..);
        return;
    }

    private GboardDictationPayloadDetector() {
        new Object();
        return;
    }

    private static List applicationArchivePaths(ApplicationInfo p0) {
        if (if-nez(p0)) goto L_7;
        Collections.emptyList();
        return Collections.emptyList(..);
      L_7:
        new ArrayList();
        if (if-eqz(sourceDir)) goto L_1d;
        sourceDir.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_1d;
        new ArrayList(..).add(sourceDir);
      L_1d:
        if (if-eqz(splitSourceDirs)) goto L_37;
      L_25:
        if (if-ge(0, splitSourceDirs)) goto L_37;
        if (if-eqz(v3)) goto L_34;
        String.isEmpty();
        if (if-nez(String.isEmpty(..))) goto L_34;
        new ArrayList(..).add(v3);
      L_34:
      L_37:
        return new ArrayList(..);
    }

    public static GboardDictationPayloadDetector$Detection detect(Context p0, List p1) {
        if (if-eqz(p0)) goto L_55;
        if (if-eqz(p1)) goto L_55;
        p1.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_c;
      L_c:
        p0.getApplicationContext();
        if (if-eqz(Context.getApplicationContext(..))) goto L_13;
      L_13:
        Context.getApplicationContext(..).getPackageManager();
        if (if-nez(Context.getPackageManager(..))) goto L_1e;
        GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(0);
        return GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(..);
      L_1e:
        p1.iterator();
      L_22:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_50;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_22;
        Iterator.next(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_37;
      L_37:
        PackageManager.getApplicationInfo(Iterator.next(..), 0);
        GboardDictationPayloadDetector.applicationArchivePaths(PackageManager.getApplicationInfo(..));
        GboardDictationPayloadDetector.inspectPackageArchives(Iterator.next(..), GboardDictationPayloadDetector.applicationArchivePaths(..));
        return GboardDictationPayloadDetector.inspectPackageArchives(..);
        GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(Iterator.next(..));
        return GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(..);
      L_50:
        GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(0);
        return GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(..);
      L_55:
        GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(0);
        return GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(..);
    }

    static GboardDictationPayloadDetector$Detection inspectPackageArchives(String p0, List p1) {
        if (if-eqz(p1)) goto L_80;
        p1.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_a;
      L_a:
        p1.iterator();
      L_12:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_71;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_6e;
        Iterator.next(..).isEmpty();
        if (if-eqz(String.isEmpty(..))) goto L_28;
      L_28:
        new ZipFile(Iterator.next(..));
        new ZipFile(..).entries();
      L_32:
        ZipFile.entries(..).hasMoreElements();
        if (if-eqz(Enumeration.hasMoreElements(..))) goto L_59;
        ZipFile.entries(..).nextElement();
        if (if-eqz(Enumeration.nextElement(..))) goto L_58;
        Enumeration.nextElement(..).getName();
        Pattern.matcher(ZipEntry.getName(..));
        Pattern.matcher(..).matches();
        if (if-eqz(Matcher.matches(..))) goto L_58;
        GboardDictationPayloadDetector$Detection.-$$Nest$smpresent(p0);
        new ZipFile(..).close();
        return GboardDictationPayloadDetector$Detection.-$$Nest$smpresent(..);
      L_58:
      L_59:
        new ZipFile(..).close();
        new ZipFile(..).close();
        1.addSuppressed(0);
      L_6a:
        throw 1;
      L_6c:
      L_6d:
      L_6e:
      L_71:
        if (if-eqz(1)) goto L_7b;
        if (if-eqz(1)) goto L_76;
      L_76:
        GboardDictationPayloadDetector$Detection.-$$Nest$smabsent(p0);
        return GboardDictationPayloadDetector$Detection.-$$Nest$smabsent(..);
      L_7b:
        GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(GboardDictationPayloadDetector$Detection.-$$Nest$smabsent(..));
        return GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(..);
      L_80:
        GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(..));
        return GboardDictationPayloadDetector$Detection.-$$Nest$smunknown(..);
    }

}
