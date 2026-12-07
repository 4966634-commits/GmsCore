package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzkw {
    public static final zzbcj zza;
    public static final zzbcj zzb;
    private static final zzbco zzc;

    static {
        zzm zzmVar = zzm.APP_HOME;
        zzbcj zzbcjVarZzc = zzbcj.zzc("sync_photos_for_all_contacts", zzmVar);
        zza = zzbcjVarZzc;
        zzbcj zzbcjVarZzc2 = zzbcj.zzc("sync_photos_for_all_contacts_v2", zzmVar);
        zzb = zzbcjVarZzc2;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("sync_photos");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(new zzbcr[0]);
        zzbcnVarZzf.zze(zzbcjVarZzc, zzbcjVarZzc2);
        zzc = zzbcnVarZzf.zzf();
    }
}
