package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzhz {
    public static final zzbcm zza;
    public static final zzbcj zzb;
    private static final zzbco zzc;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzic.class);
        zzbckVarZzk.zza("/complication_providers/data/provider_app");
        zzbckVarZzk.zzj(zzo.zzc);
        zzbckVarZzk.zzd(true);
        zzbckVarZzk.zzb(false);
        zzbckVarZzk.zze(zzm.APP_ANDROID_COMPANION, zzm.APP_IOS_COMPANION);
        zzm zzmVar = zzm.APP_HOME;
        zzbckVarZzk.zzf(zzmVar);
        zzbckVarZzk.zzg(zzhx.zza);
        zzbckVarZzk.zzh(zzhy.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbcj zzbcjVarZzc = zzbcj.zzc("restrict_complications", zzmVar);
        zzb = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("complication_providers");
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(zzbcmVarZzi);
        zzbcnVarZzf.zzc(new zzbcr[0]);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzc = zzbcnVarZzf.zzf();
    }
}
