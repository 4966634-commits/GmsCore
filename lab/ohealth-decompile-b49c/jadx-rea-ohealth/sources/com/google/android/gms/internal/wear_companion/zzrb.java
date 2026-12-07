package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzrb {
    public static final zzbcm zza;
    public static final zzbcm zzb;
    public static final zzbcm zzc;
    public static final zzbcr zzd;
    public static final zzbcj zze;
    private static final zzbco zzf;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzqu.class);
        zzbckVarZzk.zza("/license_v2/data/license_index");
        int i = zzo.zza;
        zzbckVarZzk.zzj(i);
        zzbckVarZzk.zzd(false);
        zzbckVarZzk.zzb(false);
        zzm zzmVar = zzm.APP_ANDROID_COMPANION;
        zzm zzmVar2 = zzm.APP_IOS_COMPANION;
        zzbckVarZzk.zze(zzmVar, zzmVar2);
        zzm zzmVar3 = zzm.APP_HOME;
        zzbckVarZzk.zzf(zzmVar3);
        zzbckVarZzk.zzg(zzra.zza);
        zzbckVarZzk.zzh(zzqx.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbck zzbckVarZzk2 = zzbcm.zzk(zzqo.class);
        zzbckVarZzk2.zza("/license_v2/data/device_license_details");
        zzbckVarZzk2.zzj(i);
        zzbckVarZzk2.zzd(false);
        zzbckVarZzk2.zzb(true);
        zzbckVarZzk2.zze(zzmVar, zzmVar2);
        zzbckVarZzk2.zzf(zzmVar3);
        zzbckVarZzk2.zzg(zzqy.zza);
        zzbckVarZzk2.zzh(zzqw.zza);
        zzbcm zzbcmVarZzi2 = zzbckVarZzk2.zzi();
        zzb = zzbcmVarZzi2;
        zzbck zzbckVarZzk3 = zzbcm.zzk(zzqi.class);
        zzbckVarZzk3.zza("/license_v2/data/app_license_details");
        zzbckVarZzk3.zzj(i);
        zzbckVarZzk3.zzd(false);
        zzbckVarZzk3.zzb(true);
        zzbckVarZzk3.zze(zzmVar, zzmVar2);
        zzbckVarZzk3.zzf(zzmVar3);
        zzbckVarZzk3.zzg(zzqz.zza);
        zzbckVarZzk3.zzh(zzqv.zza);
        zzbcm zzbcmVarZzi3 = zzbckVarZzk3.zzi();
        zzc = zzbcmVarZzi3;
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzrk.class);
        zzbcpVarZzc.zza("/license_v2/rpc/update_license");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zzd = zzbcrVarZzc;
        zzbcj zzbcjVarZzc = zzbcj.zzc("wear_1p_license_v2", zzmVar3);
        zze = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("license_v2");
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(zzbcmVarZzi, zzbcmVarZzi2, zzbcmVarZzi3);
        zzbcnVarZzf.zzc(zzbcrVarZzc);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzf = zzbcnVarZzf.zzf();
    }
}
