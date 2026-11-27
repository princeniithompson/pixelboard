package com.akshaykadam.pixelboard.extension.advancedvoice;

final class GboardAdvancedVoice1803Runtime$Handles {
    final Field defaultConfigurationField;
    final Field disableAdvancedFeaturesField;
    final Method mddCoroutineLaunchMethod;
    final Constructor mddRequestDownloadConstructor;
    final Field mddScopeField;
    final Field nativeReadinessSupplierField;
    final Method nativeReadinessSupplierMethod;
    final Field ngaInitialStateField;
    final Method ngaStateProviderMethod;
    final Field orationConfigurationField;
    final Method preferenceAvailabilityMethod;
    final Method preferenceCheckedMethod;
    final Method stockPreferenceFactoryMethod;
    final Method stockPreferenceReadBooleanMethod;

    GboardAdvancedVoice1803Runtime$Handles(ClassLoader p0) {
        new Object();
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "scn");
        Class.getDeclaredField("b");
        nativeReadinessSupplierField = Class.getDeclaredField(..);
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "vpu");
        Class.getDeclaredMethod("iM", v2);
        nativeReadinessSupplierMethod = Class.getDeclaredMethod(..);
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "enl");
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "enf");
        Class.getDeclaredField("c");
        orationConfigurationField = Class.getDeclaredField(..);
        orationConfigurationField.getType();
        GboardAdvancedVoice1803Runtime$Handles.requireAssignable(GboardAdvancedVoice1803Runtime$Handles.resolve(..), Field.getType(..), "enl.c is not enf configuration data");
        Class.getDeclaredField("a");
        defaultConfigurationField = Class.getDeclaredField(..);
        defaultConfigurationField.getModifiers();
        Modifier.isStatic(Field.getModifiers(..));
        if (if-eqz(Modifier.isStatic(..))) goto L_10d;
        defaultConfigurationField.getType();
        if (if-ne(Field.getType(..), GboardAdvancedVoice1803Runtime$Handles.resolve(..))) goto L_10d;
        Class.getDeclaredField("H");
        disableAdvancedFeaturesField = Class.getDeclaredField(..);
        disableAdvancedFeaturesField.getType();
        if (if-ne(Field.getType(..), Boolean.TYPE)) goto L_105;
        ngaStateProviderMethod = 0;
        ngaInitialStateField = 0;
        stockPreferenceFactoryMethod = 0;
        stockPreferenceReadBooleanMethod = 0;
        preferenceAvailabilityMethod = 0;
        preferenceCheckedMethod = 0;
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "rtu");
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "absf");
        Class.getDeclaredField("d");
        mddScopeField = Class.getDeclaredField(..);
        mddScopeField.getType();
        GboardAdvancedVoice1803Runtime$Handles.requireAssignable(GboardAdvancedVoice1803Runtime$Handles.resolve(..), Field.getType(..), "rtu.d is not an absf scope");
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "rtt");
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "ablu");
        Class.getDeclaredConstructor(v6);
        mddRequestDownloadConstructor = Class.getDeclaredConstructor(..);
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "absj");
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "absg");
        GboardAdvancedVoice1803Runtime$Handles.resolve(p0, "abnt");
        Class.getDeclaredMethod("L", 4);
        mddCoroutineLaunchMethod = Class.getDeclaredMethod(..);
        GboardAdvancedVoice1803Runtime$Handles.setAccessible(v15);
        return;
      L_105:
        new NoSuchFieldException("enf.H is not boolean");
        throw new NoSuchFieldException(..);
      L_10d:
        new NoSuchFieldException("enf.a is not the static enf default");
        throw new NoSuchFieldException(..);
    }

    private static void requireAssignable(Class p0, Class p1, String p2) {
        p0.isAssignableFrom(p1);
        if (if-eqz(Class.isAssignableFrom(..))) goto L_7;
        return;
      L_7:
        new NoSuchFieldException(p2);
        throw new NoSuchFieldException(..);
    }

    private static Class resolve(ClassLoader p0, String p1) {
        Class.forName(p1, 0, p0);
        return Class.forName(..);
    }

    private static void setAccessible(Object[] p0) {
      L_2:
        if (if-ge(0, v0)) goto L_27;
        if (if-eqz(v3)) goto L_11;
        Field.setAccessible(1);
      L_11:
        if (if-eqz(v3)) goto L_1b;
        Method.setAccessible(1);
      L_1b:
        if (if-eqz(v3)) goto L_24;
        Constructor.setAccessible(1);
      L_24:
      L_27:
        return;
    }

}
