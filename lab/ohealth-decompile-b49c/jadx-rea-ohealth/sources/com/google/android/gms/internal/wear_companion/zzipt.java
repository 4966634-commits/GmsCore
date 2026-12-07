package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public abstract class zzipt {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();

    public abstract Object zza();

    public final Object zzb(zzipr zziprVar, zzirf zzirfVar) {
        ConcurrentHashMap concurrentHashMap = this.zza;
        Object obj = concurrentHashMap.get(zziprVar);
        if (obj != null) {
            return obj;
        }
        Object objZza = zza();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(zziprVar, objZza);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iZza = zzirfVar.zza();
        zzips zzipsVar = null;
        for (int i = 0; i < iZza; i++) {
            if (zzipl.zzf.equals(zzirfVar.zzb(i))) {
                Object objZzc = zzirfVar.zzc(i);
                if (objZzc instanceof zzipx) {
                    if (zzipsVar == null) {
                        zzipsVar = new zzips(this, zziprVar);
                    }
                    ((zzipx) objZzc).zzb(zzipsVar);
                }
            }
        }
        return objZza;
    }

    public final /* synthetic */ ConcurrentHashMap zzc() {
        return this.zza;
    }
}
