package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzsi {
    public static final zzbcr zza;
    public static final zzbcr zzb;
    public static final zzbcj zzc;
    public static final zzbcj zzd;
    private static final zzbco zze;

    static {
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzwd.class);
        zzbcpVarZzc.zza("/adaptive_media_bridging/rpc/media_update");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zza = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzaac.class);
        zzbcpVarZzc2.zza("/adaptive_media_bridging/rpc/watch_request");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzb = zzbcrVarZzc2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("force_adaptive_media_bridging", zzm.APP_MEDIA_SESSIONS);
        zzc = zzbcjVarZzc;
        zzbcj zzbcjVarZzc2 = zzbcj.zzc("adaptive_media_bridging", zzm.APP_ANDROID_COMPANION);
        zzd = zzbcjVarZzc2;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("adaptive_media_bridging");
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2);
        zzbcnVarZzf.zze(zzbcjVarZzc, zzbcjVarZzc2);
        zze = zzbcnVarZzf.zzf();
    }
}
