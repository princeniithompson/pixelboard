package com.akshaykadam.pixelboard.extension.advancedvoice;

import android.content.Context;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.rambler.GboardRambler1803StockPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class GboardAdvancedVoice1803Runtime {
    private static final int ADVANCED_VOICE_PREFERENCE_KEY = 2132019569;
    private static final int AUTO_PUNCTUATION_PREFERENCE_KEY = 2132019570;
    private static final String LOG_PREFIX = "[gboard-advanced-voice-18.0.3] ";
    private static final String TAG = "GboardPatches";
    private static final AtomicInteger INFO_LOG_COUNT = new AtomicInteger();
    private static final AtomicInteger ERROR_LOG_COUNT = new AtomicInteger();
    private static final ConcurrentHashMap<Class<?>, Field> FLAG_NAME_FIELDS = new ConcurrentHashMap<>();
    private static final Map<ClassLoader, WeakReference<Handles>> HANDLES_BY_LOADER = new WeakHashMap();

    private GboardAdvancedVoice1803Runtime() {
    }

    public static void seedApplicationContext(Context context) {
        try {
            GboardAdvancedVoice1803RuntimeSettings.seedApplicationContext(context);
        } catch (Throwable th) {
            logError("constructor context seed failed", th);
        }
    }

    public static Object afterFlagValue(Object obj, Object obj2) {
        if (!GboardAdvancedVoice1803RuntimeSettings.isEnabled()) {
            return obj2;
        }
        try {
            String readFlagName = readFlagName(obj);
            Object maybeForceStockRouteValue = GboardRambler1803StockPolicy.maybeForceStockRouteValue(readFlagName, GboardAdvancedVoice1803StockPolicy.maybeForceStockFlag(readFlagName, obj2));
            if (Boolean.FALSE.equals(obj2) && Boolean.TRUE.equals(maybeForceStockRouteValue)) {
                logInfo("forced " + readFlagName + " via nxw#g()");
            }
            return maybeForceStockRouteValue;
        } catch (Throwable th) {
            logError("flag override failed", th);
            return obj2;
        }
    }

    public static boolean afterNativeReadiness(boolean z) {
        if (z || !GboardAdvancedVoice1803RuntimeSettings.isEnabled()) {
            return z;
        }
        try {
            Handles handles = handles(runtimeClassLoader());
            boolean shouldPromoteNativeReadiness = GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(Boolean.valueOf(z), readMemoizedNativeReadiness(handles.nativeReadinessSupplierField, handles.nativeReadinessSupplierMethod));
            if (shouldPromoteNativeReadiness) {
                logInfo("promoted ric#a() after memoized dictation_jni readiness succeeded");
            }
            return shouldPromoteNativeReadiness;
        } catch (Throwable th) {
            logError("native readiness check failed", th);
            return z;
        }
    }

    public static void afterInitialVoiceSettings(Context context, Object obj) {
        if (!GboardAdvancedVoice1803RuntimeSettings.isEnabled() || context == null || obj == null) {
            return;
        }
        try {
            Handles handles = handles(obj.getClass().getClassLoader());
            if (maybeRestoreInitialVoiceSettings(true, null, handles.ngaStateProviderMethod.invoke(null, new Object[0]), handles.ngaInitialStateField.get(null), context, obj, handles.stockPreferenceFactoryMethod, handles.stockPreferenceReadBooleanMethod, handles.preferenceAvailabilityMethod, handles.preferenceCheckedMethod)) {
                logInfo("restored official rows while NgaState=INITIAL");
            }
        } catch (Throwable th) {
            logError("INITIAL voice settings restore failed", th);
        }
    }

    public static void afterMddProviderConstructed(Object obj) {
    }

    public static boolean after1803NativeSplitReadiness(boolean z) {
        if (z || !GboardAdvancedVoice1803RuntimeSettings.isEnabled()) {
            return z;
        }
        try {
            Method declaredMethod = Class.forName("com.google.android.libraries.inputmethod.nativelib.NativeLibHelper", false, runtimeClassLoader()).getDeclaredMethod("c", String.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            boolean shouldPromoteNativeReadiness = GboardAdvancedVoice1803Policy.shouldPromoteNativeReadiness(Boolean.valueOf(z), Boolean.TRUE.equals(declaredMethod.invoke(null, "dictation_jni", false)));
            if (shouldPromoteNativeReadiness) {
                logInfo("promoted fused native split readiness after dictation_jni load succeeded");
            }
            return shouldPromoteNativeReadiness;
        } catch (Throwable th) {
            logError("fused native split readiness check failed", th);
            return z;
        }
    }

    public static Object includeExactZhTwSupportedLocale(Object obj) {
        return obj;
    }

    public static boolean beforeFormatterConstructed(Locale locale, Object obj, boolean z) {
        return z;
    }

    static String readFlagName(Object obj) throws ReflectiveOperationException {
        Field resolveFlagNameField;
        if (obj == null || (resolveFlagNameField = resolveFlagNameField(obj.getClass())) == null) {
            return null;
        }
        return (String) resolveFlagNameField.get(obj);
    }

    private static Field resolveFlagNameField(Class<?> cls) throws NoSuchFieldException {
        Field field = FLAG_NAME_FIELDS.get(cls);
        if (field != null) {
            return field;
        }
        Field declaredField = cls.getDeclaredField("a");
        if (declaredField.getType() != String.class) {
            return null;
        }
        declaredField.setAccessible(true);
        Field putIfAbsent = FLAG_NAME_FIELDS.putIfAbsent(cls, declaredField);
        return putIfAbsent != null ? putIfAbsent : declaredField;
    }

    static boolean readMemoizedNativeReadiness(Field field, Method method) throws ReflectiveOperationException {
        Object obj;
        if (field == null || method == null || (obj = field.get(null)) == null) {
            return false;
        }
        return Boolean.TRUE.equals(method.invoke(obj, new Object[0]));
    }

    static boolean maybeRequestExactZhTwMdd(boolean z, Throwable th, AtomicBoolean atomicBoolean, Object obj, Field field, Constructor<?> constructor, Method method) {
        return false;
    }

    static boolean maybeEnableExactZhTwFormatter(Object[] objArr, Field field, Field field2, Field field3) {
        return false;
    }

    static boolean maybeRestoreInitialVoiceSettings(boolean z, Throwable th, Object obj, Object obj2, Object obj3, Object obj4, Method method, Method method2, Method method3, Method method4) throws ReflectiveOperationException {
        Object invoke;
        if (!z || th != null || obj == null || obj != obj2 || obj3 == null || obj4 == null || method == null || method2 == null || method3 == null || method4 == null || (invoke = method.invoke(null, obj3)) == null) {
            return false;
        }
        Object invoke2 = method2.invoke(invoke, Integer.valueOf(C0070R.string.string_0x7f140971), true);
        Object invoke3 = method2.invoke(invoke, Integer.valueOf(C0070R.string.string_0x7f140972), true);
        if (!(invoke2 instanceof Boolean) || !(invoke3 instanceof Boolean)) {
            return false;
        }
        try {
            method4.invoke(obj4, Integer.valueOf(C0070R.string.string_0x7f140971), invoke2);
            method4.invoke(obj4, Integer.valueOf(C0070R.string.string_0x7f140972), invoke3);
            method3.invoke(obj4, Integer.valueOf(C0070R.string.string_0x7f140971), true);
            method3.invoke(obj4, Integer.valueOf(C0070R.string.string_0x7f140972), true);
            return true;
        } catch (Throwable th2) {
            rollbackInitialVoiceSettings(obj4, method3, method4);
            logError("INITIAL voice settings apply failed", th2);
            return false;
        }
    }

    private static void rollbackInitialVoiceSettings(Object obj, Method method, Method method2) {
        invokePreferenceBooleanSafely(method, obj, C0070R.string.string_0x7f140971, false);
        invokePreferenceBooleanSafely(method, obj, C0070R.string.string_0x7f140972, false);
        invokePreferenceBooleanSafely(method2, obj, C0070R.string.string_0x7f140971, false);
        invokePreferenceBooleanSafely(method2, obj, C0070R.string.string_0x7f140972, false);
    }

    private static void invokePreferenceBooleanSafely(Method method, Object obj, int i, boolean z) {
        try {
            method.invoke(obj, Integer.valueOf(i), Boolean.valueOf(z));
        } catch (Throwable th) {
        }
    }

    private static Handles handles(ClassLoader classLoader) throws Exception {
        if (classLoader == null) {
            classLoader = runtimeClassLoader();
        }
        synchronized (HANDLES_BY_LOADER) {
            WeakReference<Handles> weakReference = HANDLES_BY_LOADER.get(classLoader);
            Handles handles = weakReference == null ? null : weakReference.get();
            if (handles != null) {
                return handles;
            }
            Handles handles2 = new Handles(classLoader);
            HANDLES_BY_LOADER.put(classLoader, new WeakReference<>(handles2));
            return handles2;
        }
    }

    private static ClassLoader runtimeClassLoader() {
        ClassLoader classLoader = GboardAdvancedVoice1803Runtime.class.getClassLoader();
        if (classLoader == null) {
            throw new IllegalStateException("Advanced Voice runtime has no ClassLoader");
        }
        return classLoader;
    }

    private static void logInfo(String str) {
        try {
            if (INFO_LOG_COUNT.getAndIncrement() >= 30) {
                return;
            }
            Log.i(TAG, LOG_PREFIX + str);
        } catch (Throwable th) {
        }
    }

    private static void logError(String str, Throwable th) {
        try {
            if (ERROR_LOG_COUNT.getAndIncrement() >= 8) {
                return;
            }
            Log.w(TAG, LOG_PREFIX + str, th);
        } catch (Throwable th2) {
        }
    }

    private static final class Handles {
        final Field defaultConfigurationField;
        final Field disableAdvancedFeaturesField;
        final Method mddCoroutineLaunchMethod;
        final Constructor<?> mddRequestDownloadConstructor;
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

        Handles(ClassLoader classLoader) throws Exception {
            this.nativeReadinessSupplierField = resolve(classLoader, "scn").getDeclaredField("b");
            this.nativeReadinessSupplierMethod = resolve(classLoader, "vpu").getDeclaredMethod("iM", new Class[0]);
            Class<?> resolve = resolve(classLoader, "enl");
            Class<?> resolve2 = resolve(classLoader, "enf");
            this.orationConfigurationField = resolve.getDeclaredField("c");
            requireAssignable(resolve2, this.orationConfigurationField.getType(), "enl.c is not enf configuration data");
            this.defaultConfigurationField = resolve2.getDeclaredField("a");
            if (!Modifier.isStatic(this.defaultConfigurationField.getModifiers()) || this.defaultConfigurationField.getType() != resolve2) {
                throw new NoSuchFieldException("enf.a is not the static enf default");
            }
            this.disableAdvancedFeaturesField = resolve2.getDeclaredField("H");
            if (this.disableAdvancedFeaturesField.getType() != Boolean.TYPE) {
                throw new NoSuchFieldException("enf.H is not boolean");
            }
            this.ngaStateProviderMethod = null;
            this.ngaInitialStateField = null;
            this.stockPreferenceFactoryMethod = null;
            this.stockPreferenceReadBooleanMethod = null;
            this.preferenceAvailabilityMethod = null;
            this.preferenceCheckedMethod = null;
            Class<?> resolve3 = resolve(classLoader, "rtu");
            Class<?> resolve4 = resolve(classLoader, "absf");
            this.mddScopeField = resolve3.getDeclaredField("d");
            requireAssignable(resolve4, this.mddScopeField.getType(), "rtu.d is not an absf scope");
            this.mddRequestDownloadConstructor = resolve(classLoader, "rtt").getDeclaredConstructor(resolve3, Locale.class, resolve(classLoader, "ablu"));
            this.mddCoroutineLaunchMethod = resolve(classLoader, "absj").getDeclaredMethod("L", resolve4, resolve(classLoader, "absg"), resolve(classLoader, "abnt"), Integer.TYPE);
            setAccessible(this.nativeReadinessSupplierField, this.nativeReadinessSupplierMethod, this.orationConfigurationField, this.defaultConfigurationField, this.disableAdvancedFeaturesField, this.mddScopeField, this.mddRequestDownloadConstructor, this.mddCoroutineLaunchMethod, this.ngaStateProviderMethod, this.ngaInitialStateField, this.stockPreferenceFactoryMethod, this.stockPreferenceReadBooleanMethod, this.preferenceAvailabilityMethod, this.preferenceCheckedMethod);
        }

        private static Class<?> resolve(ClassLoader classLoader, String str) throws ClassNotFoundException {
            return Class.forName(str, false, classLoader);
        }

        private static void requireAssignable(Class<?> cls, Class<?> cls2, String str) throws NoSuchFieldException {
            if (!cls.isAssignableFrom(cls2)) {
                throw new NoSuchFieldException(str);
            }
        }

        private static void setAccessible(Object... objArr) {
            for (Object obj : objArr) {
                if (obj instanceof Field) {
                    ((Field) obj).setAccessible(true);
                } else if (obj instanceof Method) {
                    ((Method) obj).setAccessible(true);
                } else if (obj instanceof Constructor) {
                    ((Constructor) obj).setAccessible(true);
                }
            }
        }
    }
}
