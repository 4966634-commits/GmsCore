package com.google.android.gms.internal.wear_companion;

import java.lang.reflect.AccessibleObject;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class zzjdh {
    public static boolean zza(Class cls) {
        return zzf(cls.getName());
    }

    public static boolean zzb(Class cls) {
        return zzg(cls.getName());
    }

    public static boolean zzc(Class cls) {
        String name = cls.getName();
        return zzg(name) || name.startsWith("kotlin.") || name.startsWith("kotlinx.") || name.startsWith("scala.");
    }

    public static boolean zzd(AccessibleObject accessibleObject, Object obj) {
        return zzjdg.zzb.zza(accessibleObject, obj);
    }

    public static int zze(List list, Class cls) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iZza = ((zzjbh) it.next()).zza(cls);
            if (iZza != zzjbg.zzb) {
                return iZza;
            }
        }
        return zzjbg.zza;
    }

    private static boolean zzf(String str) {
        return str.startsWith("java.") || str.startsWith("javax.");
    }

    private static boolean zzg(String str) {
        return str.startsWith("android.") || str.startsWith("androidx.") || zzf(str);
    }
}
