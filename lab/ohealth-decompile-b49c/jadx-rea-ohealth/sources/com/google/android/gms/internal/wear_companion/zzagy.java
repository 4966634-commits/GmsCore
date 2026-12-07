package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzagy {
    public static final zzbcr zza;
    public static final zzbcr zzb;
    public static final zzbcj zzc;
    private static final zzbco zzd;

    static {
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzahb.class);
        zzbcpVarZzc.zza("/enable_phone_switching/rpc/enable_phone_switching_request");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zza = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzahg.class);
        zzbcpVarZzc2.zza("/enable_phone_switching/rpc/enable_phone_switching_response");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzb = zzbcrVarZzc2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("phone_switching", zzm.APP_ANDROID_SETUP_WIZARD, zzm.APP_HOME);
        zzc = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("enable_phone_switching");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzd = zzbcnVarZzf.zzf();
    }
}
