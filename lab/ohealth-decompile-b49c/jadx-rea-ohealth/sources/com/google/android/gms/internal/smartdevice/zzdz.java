package com.google.android.gms.internal.smartdevice;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes3.dex */
final class zzdz {
    public static final /* synthetic */ int zza = 0;
    private static final zzdz zzb = new zzdz();
    private final ConcurrentMap zzd = new ConcurrentHashMap();
    private final zzed zzc = new zzdj();

    private zzdz() {
    }

    public static zzdz zza() {
        return zzb;
    }

    public final zzec zzb(Class cls) {
        zzcv.zzc(cls, "messageType");
        zzec zzecVar = (zzec) this.zzd.get(cls);
        if (zzecVar != null) {
            return zzecVar;
        }
        zzec zzecVarZza = this.zzc.zza(cls);
        zzcv.zzc(cls, "messageType");
        zzec zzecVar2 = (zzec) this.zzd.putIfAbsent(cls, zzecVarZza);
        return zzecVar2 == null ? zzecVarZza : zzecVar2;
    }
}
