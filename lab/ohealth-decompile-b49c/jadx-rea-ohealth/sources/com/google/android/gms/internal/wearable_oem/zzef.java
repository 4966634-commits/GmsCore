package com.google.android.gms.internal.wearable_oem;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
final class zzef {
    private static final zzef zza = new zzef();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzej zzb = new zzdp();

    private zzef() {
    }

    public static zzef zza() {
        return zza;
    }

    public final zzei zzb(Class cls) {
        zzdb.zza(cls, "messageType");
        ConcurrentMap concurrentMap = this.zzc;
        zzei zzeiVar = (zzei) concurrentMap.get(cls);
        if (zzeiVar != null) {
            return zzeiVar;
        }
        zzei zzeiVarZza = this.zzb.zza(cls);
        zzdb.zza(cls, "messageType");
        zzei zzeiVar2 = (zzei) concurrentMap.putIfAbsent(cls, zzeiVarZza);
        return zzeiVar2 != null ? zzeiVar2 : zzeiVarZza;
    }
}
