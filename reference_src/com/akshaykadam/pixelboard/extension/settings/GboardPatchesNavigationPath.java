package com.akshaykadam.pixelboard.extension.settings;

final class GboardPatchesNavigationPath {
    private GboardPatchesNavigationPath() {
        new Object();
        return;
    }

    static ArrayList capture(List p0, GboardPatchesSettingsContract$Feature p1) {
        new ArrayList();
        if (if-nez(p1)) goto L_8;
        return new ArrayList(..);
      L_8:
        if (if-eqz(p0)) goto L_28;
        p0.iterator();
      L_e:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_28;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_27;
        Iterator.next(..).getClass();
        Object.getClass(..).getName();
        new ArrayList(..).add(Class.getName(..));
      L_27:
      L_28:
        p1.getClass();
        Object.getClass(..).getName();
        new ArrayList(..).add(Class.getName(..));
        return new ArrayList(..);
    }

    private static GboardPatchesSettingsContract$Feature findAvailable(Context p0, List p1, String p2) {
        if (if-eqz(p2)) goto L_32;
        if (if-nez(p1)) goto L_6;
      L_6:
        p1.iterator();
      L_a:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_31;
        List.iterator(..).next();
        if (if-eqz(Iterator.next(..))) goto L_a;
        Iterator.next(..).getClass();
        Object.getClass(..).getName();
        p2.equals(Class.getName(..));
        if (if-nez(String.equals(..))) goto L_27;
      L_27:
        Iterator.next(..).isAvailable(p0);
        if (if-eqz(GboardPatchesSettingsContract$Feature.isAvailable(..))) goto L_2e;
      L_2e:
        return Iterator.next(..);
        return Iterator.next(..);
      L_31:
        return Iterator.next(..);
      L_32:
        return Iterator.next(..);
    }

    static List resolve(Context p0, List p1, List p2) {
        if (if-eqz(p2)) goto L_3a;
        p2.isEmpty();
        if (if-eqz(List.isEmpty(..))) goto L_9;
      L_9:
        new ArrayList();
        p2.iterator();
      L_13:
        List.iterator(..).hasNext();
        if (if-eqz(Iterator.hasNext(..))) goto L_39;
        List.iterator(..).next();
        GboardPatchesNavigationPath.findAvailable(p0, p1, Iterator.next(..));
        if (if-nez(GboardPatchesNavigationPath.findAvailable(..))) goto L_2a;
        Collections.emptyList();
        return Collections.emptyList(..);
      L_2a:
        new ArrayList(..).add(GboardPatchesNavigationPath.findAvailable(..));
        GboardPatchesSettingsContract$Feature.getNavigationChildren();
        Collections.emptyList();
        return Collections.emptyList(..);
      L_39:
        return new ArrayList(..);
      L_3a:
        Collections.emptyList();
        return Collections.emptyList(..);
    }

}
