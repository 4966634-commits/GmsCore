package com.google.android.gms.internal.wear_companion;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
class zzjzx {
    private static final zzjzx zza;
    private final Constructor zzb;

    static {
        zza = "Dalvik".equals(System.getProperty("java.vm.name")) ? new zzjzw() : new zzjzx(true);
    }

    public zzjzx(boolean z) throws NoSuchMethodException, SecurityException {
        Constructor declaredConstructor = null;
        try {
            declaredConstructor = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
        } catch (NoClassDefFoundError | NoSuchMethodException unused) {
        }
        this.zzb = declaredConstructor;
    }

    public static zzjzx zzb() {
        return zza;
    }

    public Executor zza() {
        return null;
    }

    public final Object zzc(Method method, Class cls, Object obj, Object... objArr) throws Throwable {
        Constructor constructor = this.zzb;
        return (constructor != null ? (MethodHandles.Lookup) constructor.newInstance(cls, -1) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }
}
