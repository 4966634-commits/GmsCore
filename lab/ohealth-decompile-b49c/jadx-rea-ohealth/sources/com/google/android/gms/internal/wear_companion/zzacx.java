package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzacx {
    public static final zzbcm zza;
    public static final zzbcm zzb;
    public static final zzbcj zzc;
    private static final zzbco zzd;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzadf.class);
        zzbckVarZzk.zza("/notifications_rate_limiting/experiment");
        int i = zzo.zza;
        zzbckVarZzk.zzj(i);
        zzbckVarZzk.zzd(false);
        zzbckVarZzk.zzb(false);
        zzm zzmVar = zzm.APP_ANDROID_COMPANION;
        zzbckVarZzk.zze(zzmVar);
        zzm zzmVar2 = zzm.APP_HOME;
        zzbckVarZzk.zzf(zzmVar2);
        zzbckVarZzk.zzg(zzacv.zza);
        zzbckVarZzk.zzh(zzacw.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbck zzbckVarZzk2 = zzbcm.zzk(zzacr.class);
        zzbckVarZzk2.zza("/notifications/data/notification_dismissal_request");
        zzbckVarZzk2.zzj(i);
        zzbckVarZzk2.zzd(false);
        zzbckVarZzk2.zzb(false);
        zzbckVarZzk2.zze(zzmVar, zzm.APP_IOS_COMPANION);
        zzbckVarZzk2.zzf(zzmVar2);
        zzbckVarZzk2.zzg(zzacu.zza);
        zzbckVarZzk2.zzh(zzact.zza);
        zzbcm zzbcmVarZzi2 = zzbckVarZzk2.zzi();
        zzb = zzbcmVarZzi2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("dynamic_notification_bridging_mode", zzmVar);
        zzc = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("notifications");
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(zzbcmVarZzi, zzbcmVarZzi2);
        zzbcnVarZzf.zzc(new zzbcr[0]);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzd = zzbcnVarZzf.zzf();
    }
}
