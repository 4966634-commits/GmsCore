package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzafn {
    public static final zzbcm zza;
    public static final zzbcr zzb;
    public static final zzbcr zzc;
    private static final zzbco zzd;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzafv.class);
        zzbckVarZzk.zza("/remote_events/supported_events");
        zzbckVarZzk.zzj(zzo.zza);
        zzbckVarZzk.zzd(false);
        zzbckVarZzk.zzb(false);
        zzbckVarZzk.zze(zzm.APP_HOME);
        zzbckVarZzk.zzf(zzm.APP_ANDROID_COMPANION, zzm.APP_IOS_COMPANION);
        zzbckVarZzk.zzg(zzafl.zza);
        zzbckVarZzk.zzh(zzafm.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzafc.class);
        zzbcpVarZzc.zza("/remote_events/rpc/remote_event_request");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zzb = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzaff.class);
        zzbcpVarZzc2.zza("/remote_events/rpc/remote_event_response");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzc = zzbcrVarZzc2;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("remote_events");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(zzbcmVarZzi);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2);
        zzbcnVarZzf.zze(new zzbcj[0]);
        zzd = zzbcnVarZzf.zzf();
    }
}
