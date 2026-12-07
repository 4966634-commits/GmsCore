package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzy {
    public static final zzbcm zza;
    public static final zzbcr zzb;
    public static final zzbcr zzc;
    public static final zzbcj zzd;
    private static final zzbco zze;

    static {
        zzbck zzbckVarZzk = zzbcm.zzk(zzaq.class);
        zzbckVarZzk.zza("/accounts/data/wear_installed_accounts");
        zzbckVarZzk.zzj(zzo.zza);
        zzbckVarZzk.zzd(false);
        zzbckVarZzk.zzb(false);
        zzbckVarZzk.zze(zzm.APP_ANDROID_COMPANION, zzm.APP_IOS_COMPANION);
        zzm zzmVar = zzm.APP_HOME;
        zzbckVarZzk.zzf(zzmVar);
        zzbckVarZzk.zzg(zzw.zza);
        zzbckVarZzk.zzh(zzx.zza);
        zzbcm zzbcmVarZzi = zzbckVarZzk.zzi();
        zza = zzbcmVarZzi;
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzae.class);
        zzbcpVarZzc.zza("/accounts/rpc/remove_wear_accounts_request");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zzb = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzah.class);
        zzbcpVarZzc2.zza("/accounts/rpc/remove_wear_accounts_response");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzc = zzbcrVarZzc2;
        zzbcj zzbcjVarZzc = zzbcj.zzc("/account/capability/watch/account_apis", zzmVar);
        zzd = zzbcjVarZzc;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza("accounts");
        zzbcnVarZzf.zzb(false);
        zzbcnVarZzf.zzd(zzbcmVarZzi);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2);
        zzbcnVarZzf.zze(zzbcjVarZzc);
        zze = zzbcnVarZzf.zzf();
    }
}
