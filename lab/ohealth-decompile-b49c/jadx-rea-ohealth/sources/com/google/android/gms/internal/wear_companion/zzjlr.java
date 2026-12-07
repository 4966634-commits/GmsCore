package com.google.android.gms.internal.wear_companion;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
final class zzjlr {
    private static final zzjlr zza = new zzjlr();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzjma zzb = new zzjkx();

    private zzjlr() {
    }

    public static zzjlr zza() {
        return zza;
    }

    public final zzjlz zzb(Class cls) {
        zzjkh.zza(cls, "messageType");
        ConcurrentMap concurrentMap = this.zzc;
        zzjlz zzjlzVar = (zzjlz) concurrentMap.get(cls);
        if (zzjlzVar != null) {
            return zzjlzVar;
        }
        zzjlz zzjlzVarZza = this.zzb.zza(cls);
        zzjkh.zza(cls, "messageType");
        zzjlz zzjlzVar2 = (zzjlz) concurrentMap.putIfAbsent(cls, zzjlzVarZza);
        return zzjlzVar2 != null ? zzjlzVar2 : zzjlzVarZza;
    }
}
