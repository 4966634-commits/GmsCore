package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zziy {
    public static final zzbcr zza;
    public static final zzbcj zzb;
    public static final zzbcj zzc;
    public static final zzbcj zzd;
    public static final zzbcj zze;
    private static final zzbco zzf;

    static {
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzis.class);
        zzbcpVarZzc.zza("/contacts_sync/rpc/request_companion_sync");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zza = zzbcrVarZzc;
        zzm zzmVar = zzm.APP_ANDROID_COMPANION;
        zzbcj zzbcjVarZzc = zzbcj.zzc("handle_sync_high_res_photo_request", zzmVar);
        zzb = zzbcjVarZzc;
        zzbcj zzbcjVarZzc2 = zzbcj.zzc("handle_sync_high_res_photo_request_v2", zzmVar);
        zzc = zzbcjVarZzc2;
        zzbcj zzbcjVarZzc3 = zzbcj.zzc("wcs_tethered_two_way_sync", zzm.APP_HOME);
        zzd = zzbcjVarZzc3;
        zzbcj zzbcjVarZzc4 = zzbcj.zzc("companion_tethered_two_way_sync", zzmVar);
        zze = zzbcjVarZzc4;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("contacts_sync");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(zzbcrVarZzc);
        zzbcnVarZzf.zze(zzbcjVarZzc, zzbcjVarZzc2, zzbcjVarZzc3, zzbcjVarZzc4);
        zzf = zzbcnVarZzf.zzf();
    }
}
