package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzhl {
    public static final zzbcr zza;
    public static final zzbcr zzb;
    public static final zzbcj zzc;
    private static final zzbco zzd;

    static {
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzho.class);
        zzbcpVarZzc.zza("/cdm/rpc/cdm_message");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zza = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzhr.class);
        zzbcpVarZzc2.zza("/cdm/rpc/cdm_message_ack");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzb = zzbcrVarZzc2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("cdm_permission_sync_watch", zzm.APP_ANDROID_SETUP_WIZARD);
        zzc = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("cdm");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzd = zzbcnVarZzf.zzf();
    }
}
