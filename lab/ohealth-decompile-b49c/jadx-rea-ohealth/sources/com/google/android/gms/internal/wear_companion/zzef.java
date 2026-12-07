package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzef {
    public static final zzbcm zza;
    public static final zzbcr zzb;
    public static final zzbcr zzc;
    public static final zzbcj zzd;
    private static final zzbco zze;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzdw.class);
        zzbckVarZzk.zza("/batterystate/data/batterystate");
        zzbckVarZzk.zzj(zzo.zza);
        zzbckVarZzk.zzd(false);
        zzbckVarZzk.zzb(false);
        zzbckVarZzk.zze(zzm.APP_ANDROID_COMPANION, zzm.APP_IOS_COMPANION);
        zzm zzmVar = zzm.APP_HOME;
        zzbckVarZzk.zzf(zzmVar);
        zzbckVarZzk.zzg(zzee.zza);
        zzbckVarZzk.zzh(zzed.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzdz.class);
        zzbcpVarZzc.zza("/batterystate/rpc/batterystate_request");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zzb = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzec.class);
        zzbcpVarZzc2.zza("/batterystate/rpc/batterystate_response");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzc = zzbcrVarZzc2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("battery_api_v2", zzmVar);
        zzd = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("batterystate");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(zzbcmVarZzi);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zze = zzbcnVarZzf.zzf();
    }
}
