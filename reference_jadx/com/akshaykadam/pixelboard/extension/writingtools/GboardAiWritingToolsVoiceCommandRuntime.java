package com.akshaykadam.pixelboard.extension.writingtools;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class GboardAiWritingToolsVoiceCommandRuntime {
    private static final String LOG_PREFIX = "[gboard-writing-tools-voice-commands-18.0.3] ";
    private static final int PROTO_CACHE_LIMIT = 8;
    private static final String TAG = "GboardPatches";
    private static final AtomicInteger INFO_LOG_COUNT = new AtomicInteger();
    private static final AtomicInteger ERROR_LOG_COUNT = new AtomicInteger();
    private static final IdentityHashMap<Object, Object> PROTO_REPLACEMENTS = new IdentityHashMap<>();
    private static final Object GEN_AI_INIT_LOCK = new Object();
    private static final IdentityHashMap<Object, GenAiInitCall> GEN_AI_INIT_CALLS = new IdentityHashMap<>();
    private static final IdentityHashMap<Object, Boolean> GEN_AI_SMART_REFRESHES = new IdentityHashMap<>();
    private static final IdentityHashMap<Object, Boolean> GEN_AI_RETRY_ATTEMPTED = new IdentityHashMap<>();
    private static final ThreadLocal<Boolean> GEN_AI_RETRY_IN_PROGRESS = new ThreadLocal<>();
    private static final Object SMART_EDIT_MODULE_LOCK = new Object();
    private static final IdentityHashMap<Class<?>, Object> SMART_EDIT_FALLBACK_MODULES = new IdentityHashMap<>();

    private GboardAiWritingToolsVoiceCommandRuntime() {
    }

    public static boolean applyGenAiInitClientType(Object obj, boolean z) {
        try {
            return applyUnknownClientTypeGate(isFeatureEnabled(), obj, z);
        } catch (Throwable th) {
            logError("GenAI init client-type gate failed", th);
            return z;
        }
    }

    public static void rememberGenAiInitCall(Object obj, Object obj2, Object obj3) {
        if (obj == null || obj2 == null || obj3 == null) {
            return;
        }
        synchronized (GEN_AI_INIT_LOCK) {
            GEN_AI_INIT_CALLS.put(obj2, new GenAiInitCall(obj, obj3));
            if (!Boolean.TRUE.equals(GEN_AI_RETRY_IN_PROGRESS.get())) {
                GEN_AI_RETRY_ATTEMPTED.remove(obj2);
            }
        }
    }

    public static void beginGenAiRefresh(Object obj) {
        if (obj == null) {
            return;
        }
        synchronized (GEN_AI_INIT_LOCK) {
            GEN_AI_SMART_REFRESHES.remove(obj);
        }
    }

    public static void observeGenAiRefreshClientType(Object obj, Object obj2) {
        String str;
        if (obj == null) {
            return;
        }
        if (obj2 instanceof Enum) {
            str = ((Enum) obj2).name();
        } else {
            str = null;
        }
        if (!GboardAiWritingToolsVoiceCommandPolicy.isSmartDictationClientType(str)) {
            return;
        }
        synchronized (GEN_AI_INIT_LOCK) {
            GEN_AI_SMART_REFRESHES.put(obj, Boolean.TRUE);
        }
    }

    public static void finishGenAiRefresh(Object obj) {
        try {
            finishGenAiRefresh(isFeatureEnabled(), obj);
        } catch (Throwable th) {
            logError("GenAI manager refresh retry failed", th);
        }
    }

    static boolean finishGenAiRefresh(boolean z, Object obj) {
        boolean z2;
        synchronized (GEN_AI_INIT_LOCK) {
            z2 = GEN_AI_SMART_REFRESHES.remove(obj) != null;
        }
        return retryGenAiManager(z, z2, obj);
    }

    public static boolean applySmartEditInitClientType(Object obj, boolean z) {
        try {
            return applyUnknownClientTypeGate(isFeatureEnabled(), obj, z);
        } catch (Throwable th) {
            logError("SmartEdit init client-type gate failed", th);
            return z;
        }
    }

    public static boolean shouldEnableSmartEditModule(Object obj) {
        try {
            return shouldEnableSmartEditModule(isFeatureEnabled(), obj);
        } catch (Throwable th) {
            logError("SmartEdit module predicate failed", th);
            return false;
        }
    }

    public static void afterCommandAmbiguityConstructed(Object obj) {
        try {
            applyCommandAmbiguityCapability(isFeatureEnabled(), obj);
        } catch (Throwable th) {
            logError("command ambiguity capability failed", th);
        }
    }

    public static Object applyClassifierModelessFlagValue(Object obj) {
        try {
            return applyClassifierModelessFlagValue(isFeatureEnabled(), obj);
        } catch (Throwable th) {
            logError("classifier modeless flag failed", th);
            return obj;
        }
    }

    public static Object applyClassificationRegexVersion(Object obj) {
        try {
            return applyClassificationRegexVersion(isFeatureEnabled(), obj);
        } catch (Throwable th) {
            logError("classification regex version failed", th);
            return obj;
        }
    }

    public static Object applyVoiceCommandLanguages(Object obj, Object obj2) {
        try {
            return maybeMergeVoiceCommandLanguages(isFeatureEnabled(), obj, obj2);
        } catch (Throwable th) {
            logError("voice-command language merge failed", th);
            return obj2;
        }
    }

    static boolean applyUnknownClientTypeGate(boolean z, Object obj, boolean z2) {
        String str;
        if (obj instanceof Enum) {
            str = ((Enum) obj).name();
        } else {
            str = null;
        }
        boolean shouldPromoteUnknownClientType = GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteUnknownClientType(z, z2, str);
        if (shouldPromoteUnknownClientType) {
            logInfo("promoted transient clientType=" + str);
        }
        return shouldPromoteUnknownClientType || z2;
    }

    public static Object restoreSmartEditGeneratorModule(Object obj, Object obj2, Object obj3) {
        try {
            return restoreSmartEditGeneratorModule(isFeatureEnabled(), obj, obj2, obj3);
        } catch (Throwable th) {
            logError("SmartEdit generator module restore failed", th);
            return obj;
        }
    }

    static Object restoreSmartEditGeneratorModule(boolean z, Object obj, Object obj2, Object obj3) {
        if (!z || obj != null || obj2 == null || !(obj3 instanceof Class)) {
            return obj;
        }
        Class<?> cls = (Class) obj3;
        if (!"hhf".equals(cls.getSimpleName())) {
            return obj;
        }
        try {
            synchronized (SMART_EDIT_MODULE_LOCK) {
                Object obj4 = SMART_EDIT_FALLBACK_MODULES.get(cls);
                if (obj4 != null) {
                    return obj4;
                }
                Method findMethod = findMethod(obj2.getClass(), "b", Class.class);
                if (Modifier.isStatic(findMethod.getModifiers())) {
                    return obj;
                }
                findMethod.setAccessible(true);
                Object invoke = findMethod.invoke(obj2, cls);
                if (invoke != null) {
                    return cls.isInstance(invoke) ? invoke : obj;
                }
                synchronized (SMART_EDIT_MODULE_LOCK) {
                    Object obj5 = SMART_EDIT_FALLBACK_MODULES.get(cls);
                    if (obj5 != null) {
                        return obj5;
                    }
                    ClassLoader classLoader = cls.getClassLoader();
                    if (classLoader == null) {
                        classLoader = obj2.getClass().getClassLoader();
                    }
                    String name = cls.getName();
                    Class<?> cls2 = Class.forName(name.substring(0, name.length() - "hhf".length()) + "hhi", true, classLoader);
                    if (!cls.isAssignableFrom(cls2)) {
                        return obj;
                    }
                    Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    Object newInstance = declaredConstructor.newInstance(new Object[0]);
                    Field findField = findField(obj2.getClass(), "b");
                    findField.setAccessible(true);
                    Object obj6 = findField.get(obj2);
                    findSmartEditModuleInitMethod(cls2, obj6).invoke(newInstance, obj6, null);
                    SMART_EDIT_FALLBACK_MODULES.put(cls, newInstance);
                    logInfo("restored missing SmartEdit generator module=" + cls.getName());
                    return newInstance;
                }
            }
        } catch (InvocationTargetException e) {
            e = e;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            logError("SmartEdit generator module restore failed", e);
            return obj;
        } catch (Throwable th) {
            logError("SmartEdit generator module restore failed", th);
            return obj;
        }
    }

    private static boolean retryGenAiManager(boolean z, boolean z2, Object obj) {
        GenAiInitCall genAiInitCall;
        boolean containsKey;
        if (!z || !z2 || obj == null) {
            return false;
        }
        try {
            synchronized (GEN_AI_INIT_LOCK) {
                genAiInitCall = GEN_AI_INIT_CALLS.get(obj);
                containsKey = GEN_AI_RETRY_ATTEMPTED.containsKey(obj);
            }
            boolean z3 = true;
            if (!GboardAiWritingToolsVoiceCommandPolicy.shouldRetryGenAiManager(z, z2, isGenAiManagerMissing(obj), genAiInitCall != null, containsKey)) {
                return false;
            }
            synchronized (GEN_AI_INIT_LOCK) {
                if (GEN_AI_RETRY_ATTEMPTED.containsKey(obj)) {
                    return false;
                }
                GEN_AI_RETRY_ATTEMPTED.put(obj, Boolean.TRUE);
                Method findGenAiInitMethod = findGenAiInitMethod(genAiInitCall.handler, obj, genAiInitCall.module);
                GEN_AI_RETRY_IN_PROGRESS.set(Boolean.TRUE);
                findGenAiInitMethod.invoke(genAiInitCall.handler, obj, genAiInitCall.module);
                if (isGenAiManagerMissing(obj)) {
                    z3 = false;
                }
                logInfo("retried GenAI manager after Smart Dictation refresh restored=" + z3);
                return z3;
            }
        } catch (Throwable th) {
            try {
                logError("GenAI manager refresh retry failed", th);
                return false;
            } finally {
                GEN_AI_RETRY_IN_PROGRESS.remove();
            }
        }
    }

    private static boolean isGenAiManagerMissing(Object obj) throws ReflectiveOperationException {
        if (obj == null) {
            return false;
        }
        Field findField = findField(obj.getClass(), "genAiVoiceEditManager");
        findField.setAccessible(true);
        if (findField.get(obj) != null) {
            return false;
        }
        return true;
    }

    private static Method findGenAiInitMethod(Object obj, Object obj2, Object obj3) throws NoSuchMethodException {
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            for (Method method : cls.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (method.getName().equals("c") && parameterTypes.length == 2 && parameterTypes[0].isInstance(obj2) && parameterTypes[1].isInstance(obj3) && method.getReturnType() == Void.TYPE && !Modifier.isStatic(method.getModifiers())) {
                    method.setAccessible(true);
                    return method;
                }
            }
        }
        throw new NoSuchMethodException("GenAI init method c(manager,module)");
    }

    private static Method findMethod(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException {
        while (cls != null) {
            try {
                return cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException e) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchMethodException(str);
    }

    private static Method findSmartEditModuleInitMethod(Class<?> cls, Object obj) throws NoSuchMethodException {
        while (cls != null) {
            for (Method method : cls.getDeclaredMethods()) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (method.getName().equals("fw") && parameterTypes.length == 2 && obj != null && parameterTypes[0].isInstance(obj) && "pab".equals(parameterTypes[1].getSimpleName()) && method.getReturnType() == Void.TYPE && !Modifier.isStatic(method.getModifiers())) {
                    method.setAccessible(true);
                    return method;
                }
            }
            cls = cls.getSuperclass();
        }
        throw new NoSuchMethodException("hhi#fw(context,pab)");
    }

    private static Field findField(Class<?> cls, String str) throws NoSuchFieldException {
        while (cls != null) {
            try {
                return cls.getDeclaredField(str);
            } catch (NoSuchFieldException e) {
                cls = cls.getSuperclass();
            }
        }
        throw new NoSuchFieldException(str);
    }

    static boolean shouldEnableSmartEditModule(boolean z, Object obj) throws ReflectiveOperationException {
        return GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteModulePredicate(z, readFieldFlagName(obj), false);
    }

    static void applyCommandAmbiguityCapability(boolean z, Object obj) throws ReflectiveOperationException {
        if (!z || obj == null) {
            return;
        }
        Field declaredField = obj.getClass().getDeclaredField("b");
        if (declaredField.getType() != Boolean.TYPE) {
            return;
        }
        declaredField.setAccessible(true);
        if (GboardAiWritingToolsVoiceCommandPolicy.shouldPromoteCommandAmbiguityCapability(z, declaredField.getBoolean(obj))) {
            declaredField.setBoolean(obj, true);
            logInfo("promoted local targeted-edit capability");
        }
    }

    static Object applyClassifierModelessFlagValue(boolean z, Object obj) {
        return GboardAiWritingToolsVoiceCommandPolicy.maybeOverrideClassifierModelessFlag(z, obj);
    }

    static Object applyClassificationRegexVersion(boolean z, Object obj) {
        return GboardAiWritingToolsVoiceCommandPolicy.maybeOverrideRegexVersion(z, obj);
    }

    static synchronized Object maybeMergeVoiceCommandLanguages(boolean z, Object obj, Object obj2) {
        synchronized (GboardAiWritingToolsVoiceCommandRuntime.class) {
            if (!z || obj == null || obj2 == null) {
                return obj2;
            }
            try {
                Method declaredMethod = obj.getClass().getDeclaredMethod("h", new Class[0]);
                declaredMethod.setAccessible(true);
                if (!GboardAiWritingToolsVoiceCommandPolicy.VOICE_COMMAND_LANGUAGES_FLAG.equals(declaredMethod.invoke(obj, new Object[0]))) {
                    return obj2;
                }
                Object obj3 = PROTO_REPLACEMENTS.get(obj2);
                if (obj3 != null) {
                    return obj3;
                }
                Field declaredField = obj2.getClass().getDeclaredField("b");
                declaredField.setAccessible(true);
                Object obj4 = declaredField.get(obj2);
                if (!(obj4 instanceof List)) {
                    return obj2;
                }
                List<String> list = (List) obj4;
                List<String> mergeRequiredLanguages = GboardAiWritingToolsVoiceCommandPolicy.mergeRequiredLanguages(list);
                if (mergeRequiredLanguages == list) {
                    return obj2;
                }
                Constructor<?> declaredConstructor = obj2.getClass().getDeclaredConstructor(new Class[0]);
                Constructor<?> declaredConstructor2 = obj4.getClass().getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                declaredConstructor2.setAccessible(true);
                Object newInstance = declaredConstructor.newInstance(new Object[0]);
                Object newInstance2 = declaredConstructor2.newInstance(new Object[0]);
                if (!(newInstance2 instanceof List)) {
                    return obj2;
                }
                List list2 = (List) newInstance2;
                list2.addAll(mergeRequiredLanguages);
                declaredField.set(newInstance, newInstance2);
                Method declaredMethod2 = obj2.getClass().getSuperclass().getDeclaredMethod("ca", new Class[0]);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(newInstance, new Object[0]);
                if (PROTO_REPLACEMENTS.size() >= 8) {
                    PROTO_REPLACEMENTS.clear();
                }
                PROTO_REPLACEMENTS.put(obj2, newInstance);
                logInfo("merged voice-command languages=" + String.valueOf(list2));
                return newInstance;
            } catch (Throwable th) {
                logError("voice-command proto reflection failed", th);
                return obj2;
            }
        }
    }

    private static String readFieldFlagName(Object obj) throws ReflectiveOperationException {
        if (obj == null) {
            return null;
        }
        Field declaredField = obj.getClass().getDeclaredField("a");
        if (declaredField.getType() != String.class) {
            return null;
        }
        declaredField.setAccessible(true);
        return (String) declaredField.get(obj);
    }

    private static boolean isFeatureEnabled() {
        Context resolveContext = GboardAiWritingToolsRuntime.resolveContext();
        return resolveContext != null && GboardAiWritingToolsSettings.snapshot(resolveContext).featureEnabled;
    }

    private static void logInfo(String str) {
        if (INFO_LOG_COUNT.incrementAndGet() > 30) {
            return;
        }
        safeLog(str, null);
    }

    private static void logError(String str, Throwable th) {
        if (ERROR_LOG_COUNT.incrementAndGet() > 10) {
            return;
        }
        safeLog(str, th);
    }

    private static void safeLog(String str, Throwable th) {
        try {
            if (th == null) {
                Log.i(TAG, LOG_PREFIX + str);
            } else {
                Log.w(TAG, LOG_PREFIX + str, th);
            }
        } catch (Throwable th2) {
        }
    }

    private static final class GenAiInitCall {
        final Object handler;
        final Object module;

        GenAiInitCall(Object obj, Object obj2) {
            this.handler = obj;
            this.module = obj2;
        }
    }
}
