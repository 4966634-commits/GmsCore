package com.google.android.gms.internal.smartdevice;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
final class zzee {
    public static final /* synthetic */ int zza = 0;
    private static final zzeo zzb;

    static {
        int i = zzdz.zza;
        zzb = new zzeq();
    }

    public static zzeo zza() {
        return zzb;
    }

    public static Object zzb(Object obj, int i, List list, zzct zzctVar, Object obj2, zzeo zzeoVar) {
        if (zzctVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzctVar.zza(iIntValue)) {
                    obj2 = zzc(obj, i, iIntValue, obj2, zzeoVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Integer num = (Integer) list.get(i3);
            int iIntValue2 = num.intValue();
            if (zzctVar.zza(iIntValue2)) {
                if (i3 != i2) {
                    list.set(i2, num);
                }
                i2++;
            } else {
                obj2 = zzc(obj, i, iIntValue2, obj2, zzeoVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    public static Object zzc(Object obj, int i, int i2, Object obj2, zzeo zzeoVar) {
        if (obj2 == null) {
            obj2 = zzeoVar.zza(obj);
        }
        zzeoVar.zzh(obj2, i, i2);
        return obj2;
    }

    public static void zzd(zzeo zzeoVar, Object obj, Object obj2) {
        zzcp zzcpVar = (zzcp) obj;
        zzep zzepVarZzc = zzcpVar.zzc;
        zzep zzepVar = ((zzcp) obj2).zzc;
        if (!zzep.zza().equals(zzepVar)) {
            if (zzep.zza().equals(zzepVarZzc)) {
                zzepVarZzc = zzep.zzc(zzepVarZzc, zzepVar);
            } else {
                zzepVarZzc.zzb(zzepVar);
            }
        }
        zzcpVar.zzc = zzepVarZzc;
    }

    public static boolean zze(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
