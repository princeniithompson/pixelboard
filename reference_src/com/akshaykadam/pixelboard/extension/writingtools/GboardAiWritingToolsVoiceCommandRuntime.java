package com.akshaykadam.pixelboard.extension.writingtools;

public final class GboardAiWritingToolsVoiceCommandRuntime {
    private static final AtomicInteger ERROR_LOG_COUNT = null;
    private static final IdentityHashMap GEN_AI_INIT_CALLS = null;
    private static final Object GEN_AI_INIT_LOCK = null;
    private static final IdentityHashMap GEN_AI_RETRY_ATTEMPTED = null;
    private static final ThreadLocal GEN_AI_RETRY_IN_PROGRESS = null;
    private static final IdentityHashMap GEN_AI_SMART_REFRESHES = null;
    private static final AtomicInteger INFO_LOG_COUNT = null;
    private static final String LOG_PREFIX = "[gboard-writing-tools-voice-commands-18.0.3] ";
    private static final int PROTO_CACHE_LIMIT = 8;
    private static final IdentityHashMap PROTO_REPLACEMENTS = null;
    private static final IdentityHashMap SMART_EDIT_FALLBACK_MODULES = null;
    private static final Object SMART_EDIT_MODULE_LOCK = null;
    private static final String TAG = "GboardPatches";

    static <clinit>() {
        new AtomicInteger();
        INFO_LOG_COUNT = new AtomicInteger(..);
        new AtomicInteger();
        ERROR_LOG_COUNT = new AtomicInteger(..);
        new IdentityHashMap();
        PROTO_REPLACEMENTS = new IdentityHashMap(..);
        new Object();
        GEN_AI_INIT_LOCK = new Object(..);
        new IdentityHashMap();
        GEN_AI_INIT_CALLS = new IdentityHashMap(..);
        new IdentityHashMap();
        GEN_AI_SMART_REFRESHES = new IdentityHashMap(..);
        new IdentityHashMap();
        GEN_AI_RETRY_ATTEMPTED = new IdentityHashMap(..);
        new ThreadLocal();
        GEN_AI_RETRY_IN_PROGRESS = new ThreadLocal(..);
        new Object();
        SMART_EDIT_MODULE_LOCK = new Object(..);
        new IdentityHashMap();
        SMART_EDIT_FALLBACK_MODULES = new IdentityHashMap(..);
        return;
    }

    private GboardAiWritingToolsVoiceCommandRuntime() {
        new Object();
        return;
    }

    public static void afterCommandAmbiguityConstructed(Object p0) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.applyCommandAmbiguityCapability(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0);
        GboardAiWritingToolsVoiceCommandRuntime.logError("command ambiguity capability failed", p0);
      L_e:
        return;
    }

    public static Object applyClassificationRegexVersion(Object p0) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.applyClassificationRegexVersion(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0);
        return GboardAiWritingToolsVoiceCommandRuntime.applyClassificationRegexVersion(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("classification regex version failed", GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..));
        return GboardAiWritingToolsVoiceCommandRuntime.applyClassificationRegexVersion(..);
    }

    static Object applyClassificationRegexVersion(boolean p0, Object p1) {
        GboardAiWritingToolsVoiceCommandPolicy.maybeOverrideRegexVersion(p0, p1);
        return GboardAiWritingToolsVoiceCommandPolicy.maybeOverrideRegexVersion(..);
    }

    public static Object applyClassifierModelessFlagValue(Object p0) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.applyClassifierModelessFlagValue(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0);
        return GboardAiWritingToolsVoiceCommandRuntime.applyClassifierModelessFlagValue(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("classifier modeless flag failed", GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..));
        return GboardAiWritingToolsVoiceCommandRuntime.applyClassifierModelessFlagValue(..);
    }

    static Object applyClassifierModelessFlagValue(boolean p0, Object p1) {
        GboardAiWritingToolsVoiceCommandPolicy.maybeOverrideClassifierModelessFlag(p0, p1);
        return GboardAiWritingToolsVoiceCommandPolicy.maybeOverrideClassifierModelessFlag(..);
    }

    static void applyCommandAmbiguityCapability(boolean p0, Object p1) {
        if (if-eqz(p0)) goto L_30;
        if (if-nez(p1)) goto L_5;
      L_5:
        p1.getClass();
        Object.getClass(..).getDeclaredField("b");
        Class.getDeclaredField(..).getType();
        if (if-eq(Field.getType(..), Boolean.TYPE)) goto L_18;
        return;
      L_18:
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).getBoolean(p1);
        GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteCommandAmbiguityCapability(p0, Field.getBoolean(..));
        if (if-eqz(GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteCommandAmbiguityCapability(..))) goto L_2f;
        Class.getDeclaredField(..).setBoolean(p1, 1);
        GboardAiWritingToolsVoiceCommandRuntime.logInfo("promoted local targeted-edit capability");
      L_2f:
        return;
      L_30:
        return;
    }

    public static boolean applyGenAiInitClientType(Object p0, boolean p1) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.applyUnknownClientTypeGate(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0, p1);
        return GboardAiWritingToolsVoiceCommandRuntime.applyUnknownClientTypeGate(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("GenAI init client-type gate failed", GboardAiWritingToolsVoiceCommandRuntime.applyUnknownClientTypeGate(..));
        return p1;
    }

    public static boolean applySmartEditInitClientType(Object p0, boolean p1) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.applyUnknownClientTypeGate(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0, p1);
        return GboardAiWritingToolsVoiceCommandRuntime.applyUnknownClientTypeGate(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("SmartEdit init client-type gate failed", GboardAiWritingToolsVoiceCommandRuntime.applyUnknownClientTypeGate(..));
        return p1;
    }

    static boolean applyUnknownClientTypeGate(boolean p0, Object p1, boolean p2) {
        if (if-eqz(v0)) goto L_b;
        p1.name();
      L_b:
      L_c:
        GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteUnknownClientType(p0, p2, 0);
        if (if-eqz(GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteUnknownClientType(..))) goto L_29;
        new StringBuilder();
        new StringBuilder(..).append("promoted transient clientType=");
        StringBuilder.append(..).append(0);
        StringBuilder.append(..).toString();
        GboardAiWritingToolsVoiceCommandRuntime.logInfo(StringBuilder.toString(..));
      L_29:
        if (if-nez(GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteUnknownClientType(..))) goto L_30;
        if (if-eqz(p2)) goto L_2e;
      L_2e:
      L_30:
      L_31:
        return 1;
    }

    public static Object applyVoiceCommandLanguages(Object p0, Object p1) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.maybeMergeVoiceCommandLanguages(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0, p1);
        return GboardAiWritingToolsVoiceCommandRuntime.maybeMergeVoiceCommandLanguages(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("voice-command language merge failed", GboardAiWritingToolsVoiceCommandRuntime.maybeMergeVoiceCommandLanguages(..));
        return p1;
    }

    public static void beginGenAiRefresh(Object p0) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        IdentityHashMap.remove(p0);
        return;
        throw p0;
    }

    private static Field findField(Class p0, String p1) {
      L_1:
        if (if-eqz(p0)) goto L_e;
        p0.getDeclaredField(p1);
        return Class.getDeclaredField(..);
        Class.getDeclaredField(..).getSuperclass();
      L_e:
        new NoSuchFieldException(p1);
        throw new NoSuchFieldException(..);
    }

    private static Method findGenAiInitMethod(Object p0, Object p1, Object p2) {
        p0.getClass();
      L_4:
        if (if-eqz(Object.getClass(..))) goto L_54;
        Object.getClass(..).getDeclaredMethods();
      L_d:
        if (if-ge(0, v1)) goto L_4f;
        Method.getParameterTypes();
        Method.getName();
        Method.getName(..).equals("c");
        if (if-eqz(String.equals(..))) goto L_4c;
        if (if-ne(String.equals(..), 2)) goto L_4c;
        String.equals(..).isInstance(p1);
        if (if-eqz(Class.isInstance(..))) goto L_4c;
        Method.getParameterTypes(..).isInstance(p2);
        if (if-eqz(Class.isInstance(..))) goto L_4c;
        Method.getReturnType();
        if (if-ne(Method.getReturnType(..), Void.TYPE)) goto L_4c;
        Method.getModifiers();
        Modifier.isStatic(Method.getModifiers(..));
        if (if-nez(Modifier.isStatic(..))) goto L_4c;
        Method.setAccessible(1);
        return v4;
      L_4c:
      L_4f:
        Object.getClass(..).getSuperclass();
      L_54:
        new NoSuchMethodException("GenAI init method c(manager,module)");
        throw new NoSuchMethodException(..);
    }

    private static Method findMethod(Class p0, String p1, Class[] p2) {
      L_1:
        if (if-eqz(p0)) goto L_e;
        p0.getDeclaredMethod(p1, p2);
        return Class.getDeclaredMethod(..);
        Class.getDeclaredMethod(..).getSuperclass();
      L_e:
        new NoSuchMethodException(p1);
        throw new NoSuchMethodException(..);
    }

    private static Method findSmartEditModuleInitMethod(Class p0, Object p1) {
      L_1:
        if (if-eqz(p0)) goto L_59;
        p0.getDeclaredMethods();
      L_a:
        if (if-ge(0, v1)) goto L_54;
        Method.getParameterTypes();
        Method.getName();
        Method.getName(..).equals("fw");
        if (if-eqz(String.equals(..))) goto L_51;
        if (if-ne(String.equals(..), 2)) goto L_51;
        if (if-eqz(p1)) goto L_51;
        String.equals(..).isInstance(p1);
        if (if-eqz(Class.isInstance(..))) goto L_51;
        Method.getParameterTypes(..).getSimpleName();
        "pab".equals(Class.getSimpleName(..));
        if (if-eqz(String.equals(..))) goto L_51;
        Method.getReturnType();
        if (if-ne(Method.getReturnType(..), Void.TYPE)) goto L_51;
        Method.getModifiers();
        Modifier.isStatic(Method.getModifiers(..));
        if (if-nez(Modifier.isStatic(..))) goto L_51;
        Method.setAccessible(1);
        return v4;
      L_51:
      L_54:
        p0.getSuperclass();
      L_59:
        new NoSuchMethodException("hhi#fw(context,pab)");
        throw new NoSuchMethodException(..);
    }

    public static void finishGenAiRefresh(Object p0) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.finishGenAiRefresh(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0);
        GboardAiWritingToolsVoiceCommandRuntime.logError("GenAI manager refresh retry failed", p0);
      L_e:
        return;
    }

    static boolean finishGenAiRefresh(boolean p0, Object p1) {
        IdentityHashMap.remove(p1);
        if (if-eqz(IdentityHashMap.remove(..))) goto L_d;
      L_d:
      L_e:
        GboardAiWritingToolsVoiceCommandRuntime.retryGenAiManager(p0, 0, p1);
        return GboardAiWritingToolsVoiceCommandRuntime.retryGenAiManager(..);
        throw GboardAiWritingToolsVoiceCommandRuntime.retryGenAiManager(..);
    }

    private static boolean isFeatureEnabled() {
        GboardAiWritingToolsRuntime.resolveContext();
        if (if-eqz(GboardAiWritingToolsRuntime.resolveContext(..))) goto L_10;
        GboardAiWritingToolsSettings.snapshot(GboardAiWritingToolsRuntime.resolveContext(..));
        if (if-eqz(featureEnabled)) goto L_10;
      L_10:
      L_11:
        return 0;
    }

    private static boolean isGenAiManagerMissing(Object p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getClass();
        GboardAiWritingToolsVoiceCommandRuntime.findField(Object.getClass(..), "genAiVoiceEditManager");
        Field.setAccessible(1);
        Field.get(p0);
        if (if-nez(Field.get(..))) goto L_19;
      L_19:
        return 1;
    }

    private static void logError(String p0, Throwable p1) {
        AtomicInteger.incrementAndGet();
        if (if-le(AtomicInteger.incrementAndGet(..), 10)) goto L_b;
        return;
      L_b:
        GboardAiWritingToolsVoiceCommandRuntime.safeLog(p0, p1);
        return;
    }

    private static void logInfo(String p0) {
        AtomicInteger.incrementAndGet();
        if (if-le(AtomicInteger.incrementAndGet(..), 30)) goto L_b;
        return;
      L_b:
        GboardAiWritingToolsVoiceCommandRuntime.safeLog(p0, 0);
        return;
    }

    static Object maybeMergeVoiceCommandLanguages(boolean p0, Object p1, Object p2) {
        if (if-eqz(p0)) goto L_e1;
        if (if-eqz(p1)) goto L_e1;
        if (if-nez(p2)) goto L_b;
      L_b:
        p1.getClass();
        Object.getClass(..).getDeclaredMethod("h", v3);
        Class.getDeclaredMethod(..).setAccessible(1);
        Class.getDeclaredMethod(..).invoke(p1, v3);
        String.equals(Method.invoke(..));
        if (if-nez(String.equals(..))) goto L_2c;
        return p2;
      L_2c:
        IdentityHashMap.get(p2);
        if (if-eqz(IdentityHashMap.get(..))) goto L_36;
        return IdentityHashMap.get(..);
      L_36:
        p2.getClass();
        Object.getClass(..).getDeclaredField("b");
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).get(p2);
        if (if-nez(v3)) goto L_4d;
        return p2;
      L_4d:
        GboardAiWritingToolsVoiceCommandPolicy.mergeRequiredLanguages(Field.get(..));
        if (if-ne(GboardAiWritingToolsVoiceCommandPolicy.mergeRequiredLanguages(..), Field.get(..))) goto L_59;
        return p2;
      L_59:
        p2.getClass();
        Object.getClass(..).getDeclaredConstructor(v5);
        Field.get(..).getClass();
        Object.getClass(..).getDeclaredConstructor(v5);
        Class.getDeclaredConstructor(..).setAccessible(1);
        Class.getDeclaredConstructor(..).setAccessible(1);
        Class.getDeclaredConstructor(..).newInstance(v5);
        Class.getDeclaredConstructor(..).newInstance(v5);
        if (if-nez(v5)) goto L_85;
        return p2;
      L_85:
        Constructor.newInstance(..).addAll(GboardAiWritingToolsVoiceCommandPolicy.mergeRequiredLanguages(..));
        Class.getDeclaredField(..).set(Constructor.newInstance(..), Constructor.newInstance(..));
        p2.getClass();
        Object.getClass(..).getSuperclass();
        Class.getSuperclass(..).getDeclaredMethod("ca", GboardAiWritingToolsVoiceCommandPolicy.mergeRequiredLanguages(..));
        Class.getDeclaredMethod(..).setAccessible(1);
        Class.getDeclaredMethod(..).invoke(Constructor.newInstance(..), "ca");
        IdentityHashMap.size();
        if (if-lt(IdentityHashMap.size(..), 8)) goto L_b5;
        IdentityHashMap.clear();
      L_b5:
        IdentityHashMap.put(p2, Constructor.newInstance(..));
        String.valueOf(Constructor.newInstance(..));
        new StringBuilder();
        new StringBuilder(..).append("merged voice-command languages=");
        StringBuilder.append(..).append(String.valueOf(..));
        StringBuilder.append(..).toString();
        GboardAiWritingToolsVoiceCommandRuntime.logInfo(StringBuilder.toString(..));
        return Constructor.newInstance(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("voice-command proto reflection failed", StringBuilder.toString(..));
        return p2;
        throw StringBuilder.toString(..);
      L_e1:
        return p2;
    }

    public static void observeGenAiRefreshClientType(Object p0, Object p1) {
        if (if-nez(p0)) goto L_3;
        return;
      L_3:
        if (if-eqz(v0)) goto L_e;
        p1.name();
      L_e:
      L_f:
        GboardAiWritingToolsVoiceCommandPolicy.isSmartDictationClientType(0);
        if (if-nez(GboardAiWritingToolsVoiceCommandPolicy.isSmartDictationClientType(..))) goto L_17;
        return;
      L_17:
        IdentityHashMap.put(p0, Boolean.TRUE);
        return;
        throw p0;
    }

    private static String readFieldFlagName(Object p0) {
        if (if-nez(p0)) goto L_4;
        return 0;
      L_4:
        p0.getClass();
        Object.getClass(..).getDeclaredField("a");
        Class.getDeclaredField(..).getType();
        if (if-eq(Field.getType(..), String.class)) goto L_17;
        return 0;
      L_17:
        Class.getDeclaredField(..).setAccessible(1);
        Class.getDeclaredField(..).get(p0);
        return Field.get(..);
    }

    public static void rememberGenAiInitCall(Object p0, Object p1, Object p2) {
        if (if-eqz(p0)) goto L_2c;
        if (if-eqz(p1)) goto L_2c;
        if (if-nez(p2)) goto L_7;
      L_7:
        new GboardAiWritingToolsVoiceCommandRuntime$GenAiInitCall(p0, p2);
        IdentityHashMap.put(p1, new GboardAiWritingToolsVoiceCommandRuntime$GenAiInitCall(..));
        ThreadLocal.get();
        Boolean.TRUE.equals(ThreadLocal.get(..));
        if (if-nez(Boolean.equals(..))) goto L_27;
        IdentityHashMap.remove(p1);
      L_27:
        return;
        throw GboardAiWritingToolsVoiceCommandRuntime.GEN_AI_RETRY_ATTEMPTED;
      L_2c:
        return;
    }

    public static Object restoreSmartEditGeneratorModule(Object p0, Object p1, Object p2) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.restoreSmartEditGeneratorModule(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0, p1, p2);
        return GboardAiWritingToolsVoiceCommandRuntime.restoreSmartEditGeneratorModule(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("SmartEdit generator module restore failed", p1);
        return GboardAiWritingToolsVoiceCommandRuntime.restoreSmartEditGeneratorModule(..);
    }

    static Object restoreSmartEditGeneratorModule(boolean p0, Object p1, Object p2, Object p3) {
        if (if-eqz(p0)) goto L_113;
        if (if-nez(p1)) goto L_113;
        if (if-eqz(p2)) goto L_113;
        if (if-nez(p0)) goto L_c;
      L_c:
        p3.getSimpleName();
        "hhf".equals(Class.getSimpleName(..));
        if (if-nez(String.equals(..))) goto L_1b;
        return p1;
      L_1b:
        IdentityHashMap.get(p3);
        if (if-eqz(IdentityHashMap.get(..))) goto L_28;
        return IdentityHashMap.get(..);
      L_28:
        p2.getClass();
        GboardAiWritingToolsVoiceCommandRuntime.findMethod(Object.getClass(..), "b", v2);
        Method.getModifiers();
        Modifier.isStatic(Method.getModifiers(..));
        if (if-eqz(Modifier.isStatic(..))) goto L_46;
        return p1;
      L_46:
        Method.setAccessible(1);
        Method.invoke(p2, Method.setAccessible(..));
        if (if-eqz(Method.invoke(..))) goto L_5b;
        p3.isInstance(Method.invoke(..));
        if (if-eqz(Class.isInstance(..))) goto L_5a;
      L_5a:
        return Method.invoke(..);
      L_5b:
        IdentityHashMap.get(p3);
        if (if-eqz(IdentityHashMap.get(..))) goto L_68;
        return IdentityHashMap.get(..);
      L_68:
        p3.getClassLoader();
        if (if-nez(Class.getClassLoader(..))) goto L_76;
        Class.isInstance(..).getClass();
        Object.getClass(..).getClassLoader();
      L_76:
        p3.getName();
        Class.getName(..).length();
        "hhf".length();
        Class.getName(..).substring(0, String.length(..));
        new StringBuilder();
        new StringBuilder(..).append(String.substring(..));
        StringBuilder.append(..).append("hhi");
        StringBuilder.append(..).toString();
        Class.forName(StringBuilder.toString(..), 1, Class.getClassLoader(..));
        p3.isAssignableFrom(Class.forName(..));
        if (if-nez(Class.isAssignableFrom(..))) goto L_a9;
        return Method.invoke(..);
      L_a9:
        Class.forName(..).getDeclaredConstructor(Class.isAssignableFrom(..));
        Class.getDeclaredConstructor(..).setAccessible(1);
        Class.getDeclaredConstructor(..).newInstance("hhi");
        Class.isInstance(..).getClass();
        GboardAiWritingToolsVoiceCommandRuntime.findField(Object.getClass(..), "b");
        Field.setAccessible(1);
        Field.get(Class.isInstance(..));
        GboardAiWritingToolsVoiceCommandRuntime.findSmartEditModuleInitMethod(Class.forName(..), Field.get(..));
        Method.invoke(Constructor.newInstance(..), v8);
        IdentityHashMap.put(p3, Constructor.newInstance(..));
        p3.getName();
        new StringBuilder();
        new StringBuilder(..).append("restored missing SmartEdit generator module=");
        StringBuilder.append(..).append(Class.getName(..));
        StringBuilder.append(..).toString();
        GboardAiWritingToolsVoiceCommandRuntime.logInfo(StringBuilder.toString(..));
        return Constructor.newInstance(..);
        throw StringBuilder.toString(..);
        throw StringBuilder.toString(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("SmartEdit generator module restore failed", GboardAiWritingToolsVoiceCommandRuntime.SMART_EDIT_MODULE_LOCK);
        return Method.invoke(..);
        InvocationTargetException.getCause();
        if (if-nez(InvocationTargetException.getCause(..))) goto L_10e;
      L_10e:
      L_10f:
        GboardAiWritingToolsVoiceCommandRuntime.logError("SmartEdit generator module restore failed", InvocationTargetException.getCause(..));
        return Method.invoke(..);
      L_113:
        return Method.invoke(..);
    }

    private static boolean retryGenAiManager(boolean p0, boolean p1, Object p2) {
        if (if-eqz(p0)) goto L_a5;
        if (if-eqz(p1)) goto L_a5;
        if (if-nez(p2)) goto L_9;
      L_9:
        IdentityHashMap.get(p2);
        IdentityHashMap.containsKey(p2);
        GboardAiWritingToolsVoiceCommandRuntime.isGenAiManagerMissing(p2);
        if (if-eqz(IdentityHashMap.get(..))) goto L_24;
      L_24:
      L_25:
        GboardAiWritingToolsVoiceCommandPolicy.shouldRetryGenAiManager(p0, p1, GboardAiWritingToolsVoiceCommandRuntime.isGenAiManagerMissing(..), 0, IdentityHashMap.containsKey(..));
        if (if-nez(GboardAiWritingToolsVoiceCommandPolicy.shouldRetryGenAiManager(..))) goto L_32;
        ThreadLocal.remove();
        return 0;
      L_32:
        IdentityHashMap.containsKey(p2);
        if (if-eqz(IdentityHashMap.containsKey(..))) goto L_44;
        ThreadLocal.remove();
        return 0;
      L_44:
        IdentityHashMap.put(p2, Boolean.TRUE);
        GboardAiWritingToolsVoiceCommandRuntime.findGenAiInitMethod(handler, p2, module);
        ThreadLocal.set(Boolean.TRUE);
        Method.invoke(handler, ThreadLocal.set(..));
        GboardAiWritingToolsVoiceCommandRuntime.isGenAiManagerMissing(p2);
        if (if-nez(GboardAiWritingToolsVoiceCommandRuntime.isGenAiManagerMissing(..))) goto L_6d;
      L_6d:
      L_6e:
        new StringBuilder();
        new StringBuilder(..).append("retried GenAI manager after Smart Dictation refresh restored=");
        StringBuilder.append(..).append(0);
        StringBuilder.append(..).toString();
        GboardAiWritingToolsVoiceCommandRuntime.logInfo(StringBuilder.toString(..));
        ThreadLocal.remove();
        return 0;
        throw "retried GenAI manager after Smart Dictation refresh restored=";
        throw GboardAiWritingToolsVoiceCommandRuntime.GEN_AI_RETRY_IN_PROGRESS;
        GboardAiWritingToolsVoiceCommandRuntime.logError("GenAI manager refresh retry failed", GboardAiWritingToolsVoiceCommandRuntime.GEN_AI_RETRY_IN_PROGRESS);
        ThreadLocal.remove();
        return 0;
        ThreadLocal.remove();
        throw GboardAiWritingToolsVoiceCommandRuntime.GEN_AI_RETRY_IN_PROGRESS;
      L_a5:
        return 0;
    }

    private static void safeLog(String p0, Throwable p1) {
        if (if-nez(p1)) goto L_1b;
        new StringBuilder();
        new StringBuilder(..).append("[gboard-writing-tools-voice-commands-18.0.3] ");
        StringBuilder.append(..).append(p0);
        StringBuilder.append(..).toString();
        Log.i("GboardPatches", StringBuilder.toString(..));
      L_1b:
        new StringBuilder();
        new StringBuilder(..).append("[gboard-writing-tools-voice-commands-18.0.3] ");
        StringBuilder.append(..).append(StringBuilder.toString(..));
        StringBuilder.append(..).toString();
        Log.w("GboardPatches", StringBuilder.toString(..), StringBuilder.append(..));
      L_2f:
      L_31:
        return;
    }

    public static boolean shouldEnableSmartEditModule(Object p0) {
        GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled();
        GboardAiWritingToolsVoiceCommandRuntime.shouldEnableSmartEditModule(GboardAiWritingToolsVoiceCommandRuntime.isFeatureEnabled(..), p0);
        return GboardAiWritingToolsVoiceCommandRuntime.shouldEnableSmartEditModule(..);
        GboardAiWritingToolsVoiceCommandRuntime.logError("SmartEdit module predicate failed", GboardAiWritingToolsVoiceCommandRuntime.shouldEnableSmartEditModule(..));
        return 0;
    }

    static boolean shouldEnableSmartEditModule(boolean p0, Object p1) {
        GboardAiWritingToolsVoiceCommandRuntime.readFieldFlagName(p1);
        GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteModulePredicate(p0, GboardAiWritingToolsVoiceCommandRuntime.readFieldFlagName(..), 0);
        return GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteModulePredicate(..);
    }

}
