package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public interface zzbpj {
    static /* synthetic */ void zzb(zzbpj zzbpjVar, zzbph zzbphVar, zziys zziysVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            zziysVar = null;
        }
        zzbpjVar.zza(zzbphVar, zziysVar, 1L);
    }

    static /* synthetic */ void zzd(zzbpj zzbpjVar, zzbpk zzbpkVar, long j, zziys zziysVar, long j2, int i, Object obj) {
        if ((i & 4) != 0) {
            zziysVar = null;
        }
        zzbpjVar.zzc(zzbpkVar, j, zziysVar, 1L);
    }

    void zza(zzbph zzbphVar, zziys zziysVar, long j);

    void zzc(zzbpk zzbpkVar, long j, zziys zziysVar, long j2);

    zzbpi zze(zzbph zzbphVar, zziys zziysVar);

    void zzf(boolean z);
}
