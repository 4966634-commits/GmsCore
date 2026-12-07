package com.google.android.gms.internal.wear_companion;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public abstract class zzjdp {
    public static final zzjdp zzc;

    static {
        zzjdp zzjdoVar;
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    zzjdoVar = new zzjdl(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    zzjdoVar = new zzjdo();
                }
            } catch (Exception unused2) {
                Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod.setAccessible(true);
                zzjdoVar = new zzjdn(declaredMethod);
            }
        } catch (Exception unused3) {
            Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
            declaredMethod2.setAccessible(true);
            int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
            Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
            declaredMethod3.setAccessible(true);
            zzjdoVar = new zzjdm(declaredMethod3, iIntValue);
        }
        zzc = zzjdoVar;
    }

    public static /* synthetic */ void zzb(Class cls) {
        String strZza = zzjck.zza(cls);
        if (strZza != null) {
            throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(strZza));
        }
    }

    public abstract Object zza(Class cls) throws Exception;
}
