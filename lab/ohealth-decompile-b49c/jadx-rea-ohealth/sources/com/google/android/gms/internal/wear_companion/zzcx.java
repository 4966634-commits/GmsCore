package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzcx {
    public static final zzbcm zza;
    public static final zzbcj zzb;
    private static final zzbco zzc;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzcu.class);
        zzbckVarZzk.zza("/audit_recording/data/event");
        zzbckVarZzk.zzj(zzo.zza);
        zzbckVarZzk.zzd(false);
        zzbckVarZzk.zzb(false);
        zzm zzmVar = zzm.APP_HOME;
        zzbckVarZzk.zze(zzmVar);
        zzbckVarZzk.zzf(zzm.APP_ANDROID_COMPANION, zzm.APP_IOS_COMPANION);
        zzbckVarZzk.zzg(zzcw.zza);
        zzbckVarZzk.zzh(zzcv.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbcj zzbcjVarZzc = zzbcj.zzc("/audit_recording/capability/watch/add_session_id", zzmVar);
        zzb = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("audit_recording");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(zzbcmVarZzi);
        zzbcnVarZzf.zzc(new zzbcr[0]);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzc = zzbcnVarZzf.zzf();
    }
}
