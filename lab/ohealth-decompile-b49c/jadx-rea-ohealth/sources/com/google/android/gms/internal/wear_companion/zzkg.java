package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzkg {
    public static final zzbcj zza;
    public static final zzbcj zzb;
    public static final zzbcj zzc;
    private static final zzbco zzd;

    static {
        zzm zzmVar = zzm.APP_HOME;
        zzbcj zzbcjVarZzc = zzbcj.zzc("periodic_full_sync_capability", zzmVar);
        zza = zzbcjVarZzc;
        zzbcj zzbcjVarZzc2 = zzbcj.zzc("periodic_full_sync_v2_capability", zzmVar);
        zzb = zzbcjVarZzc2;
        zzbcj zzbcjVarZzc3 = zzbcj.zzc("companion_periodic_full_sync_enabled_capability", zzm.APP_ANDROID_COMPANION);
        zzc = zzbcjVarZzc3;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("periodic_full_sync");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(new zzbcr[0]);
        zzbcnVarZzf.zze(zzbcjVarZzc, zzbcjVarZzc2, zzbcjVarZzc3);
        zzd = zzbcnVarZzf.zzf();
    }
}
