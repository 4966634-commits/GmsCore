package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzawf {
    public static final zzbcm zza;
    public static final zzbcm zzb;
    public static final zzbcr zzc;
    public static final zzbcr zzd;
    public static final zzbcr zze;
    public static final zzbcr zzf;
    public static final zzbcr zzg;
    public static final zzbcj zzh;
    private static final zzbco zzi;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzawq.class);
        zzbckVarZzk.zza("/favorites/data/favorite");
        int i = zzo.zzc;
        zzbckVarZzk.zzj(i);
        zzbckVarZzk.zzd(true);
        zzbckVarZzk.zzb(false);
        zzm zzmVar = zzm.APP_ANDROID_COMPANION;
        zzm zzmVar2 = zzm.APP_IOS_COMPANION;
        zzbckVarZzk.zze(zzmVar, zzmVar2);
        zzm zzmVar3 = zzm.APP_HOME;
        zzbckVarZzk.zzf(zzmVar3);
        zzbckVarZzk.zzg(zzawc.zza);
        zzbckVarZzk.zzh(zzawd.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbck zzbckVarZzk2 = zzbcm.zzk(zzawt.class);
        zzbckVarZzk2.zza("/favorites/data/favorites_order");
        zzbckVarZzk2.zzj(i);
        zzbckVarZzk2.zzd(true);
        zzbckVarZzk2.zzb(false);
        zzbckVarZzk2.zze(zzmVar, zzmVar2);
        zzbckVarZzk2.zzf(zzmVar3);
        zzbckVarZzk2.zzg(zzawb.zza);
        zzbckVarZzk2.zzh(zzawe.zza);
        zzbcm zzbcmVarZzi2 = zzbckVarZzk2.zzi();
        zzb = zzbcmVarZzi2;
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzavu.class);
        zzbcpVarZzc.zza("/favorites/rpc/add_favorite");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zzc = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzawn.class);
        zzbcpVarZzc2.zza("/favorites/rpc/remove_favorite");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzd = zzbcrVarZzc2;
        zzbcp zzbcpVarZzc3 = zzbcr.zzc(zzawa.class);
        zzbcpVarZzc3.zza("/favorites/rpc/change_favorites_order");
        zzbcr zzbcrVarZzc3 = zzbcpVarZzc3.zzc();
        zze = zzbcrVarZzc3;
        zzbcp zzbcpVarZzc4 = zzbcr.zzc(zzavx.class);
        zzbcpVarZzc4.zza("/favorites/rpc/change_active_watch_face");
        zzbcr zzbcrVarZzc4 = zzbcpVarZzc4.zzc();
        zzf = zzbcrVarZzc4;
        zzbcp zzbcpVarZzc5 = zzbcr.zzc(zzawi.class);
        zzbcpVarZzc5.zza("/favorites/rpc/favorites_operation_response");
        zzbcr zzbcrVarZzc5 = zzbcpVarZzc5.zzc();
        zzg = zzbcrVarZzc5;
        zzbcj zzbcjVarZzc = zzbcj.zzc("use_editing_session_styles_and_complications", zzmVar);
        zzh = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("favorites");
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(zzbcmVarZzi, zzbcmVarZzi2);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2, zzbcrVarZzc3, zzbcrVarZzc4, zzbcrVarZzc5);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zzi = zzbcnVarZzf.zzf();
    }
}
