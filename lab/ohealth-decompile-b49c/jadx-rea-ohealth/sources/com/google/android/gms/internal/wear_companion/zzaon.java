package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzaon {
    public static final zzbcm zza;
    public static final zzbcm zzb;
    public static final zzbcj zzc;
    private static final zzbco zzd;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzaoi.class);
        zzbckVarZzk.zza("/tiles/data/providers");
        int i = zzo.zzc;
        zzbckVarZzk.zzj(i);
        zzbckVarZzk.zzd(true);
        zzbckVarZzk.zzb(false);
        zzm zzmVar = zzm.APP_ANDROID_COMPANION;
        zzm zzmVar2 = zzm.APP_IOS_COMPANION;
        zzbckVarZzk.zze(zzmVar, zzmVar2);
        zzm zzmVar3 = zzm.APP_HOME;
        zzbckVarZzk.zzf(zzmVar3);
        zzbckVarZzk.zzg(zzaom.zza);
        zzbckVarZzk.zzh(zzaok.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbck zzbckVarZzk2 = zzbcm.zzk(zzanz.class);
        zzbckVarZzk2.zza("/tiles/data/configs");
        zzbckVarZzk2.zzj(i);
        zzbckVarZzk2.zzd(true);
        zzbckVarZzk2.zzb(true);
        zzbckVarZzk2.zze(zzmVar3, zzmVar, zzmVar2);
        zzbckVarZzk2.zzf(zzmVar3, zzmVar, zzmVar2);
        zzbckVarZzk2.zzg(zzaol.zza);
        zzbckVarZzk2.zzh(zzaoj.zza);
        zzbcm zzbcmVarZzi2 = zzbckVarZzk2.zzi();
        zzb = zzbcmVarZzi2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("/tiles/capability/home", zzmVar3);
        zzc = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("tiles");
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(zzbcmVarZzi, zzbcmVarZzi2);
        zzbcnVarZzf.zzc(new zzbcr[0]);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzd = zzbcnVarZzf.zzf();
    }
}
