package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzla {
    public static final zzbcr zza;
    public static final zzbcj zzb;
    private static final zzbco zzc;

    static {
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzld.class);
        zzbcpVarZzc.zza("/deeplink/rpc/open_deeplink");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zza = zzbcrVarZzc;
        zzbcj zzbcjVarZzc = zzbcj.zzc("/deeplink/capability/companion/notification_settings", zzm.APP_ANDROID_COMPANION, zzm.APP_IOS_COMPANION);
        zzb = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("deeplink");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(zzbcrVarZzc);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzc = zzbcnVarZzf.zzf();
    }
}
