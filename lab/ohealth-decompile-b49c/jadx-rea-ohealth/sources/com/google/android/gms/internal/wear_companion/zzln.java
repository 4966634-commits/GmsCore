package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzln {
    public static final zzbcr zza;
    public static final zzbcr zzb;
    public static final zzbcj zzc;
    private static final zzbco zzd;

    static {
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzlq.class);
        zzbcpVarZzc.zza("/companion_unpaired/rpc");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zza = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzlm.class);
        zzbcpVarZzc2.zza("/companion_unpaired/ack");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzb = zzbcrVarZzc2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("secure_disconnect_reset", zzm.APP_HOME);
        zzc = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("companion_unpaired");
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzd = zzbcnVarZzf.zzf();
    }
}
