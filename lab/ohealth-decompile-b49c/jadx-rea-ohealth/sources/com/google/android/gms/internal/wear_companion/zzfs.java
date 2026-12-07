package com.google.android.gms.internal.wear_companion;

import androidx.core.app.NotificationCompat;

/* loaded from: classes3.dex */
public final class zzfs {
    public static final zzbcr zza;
    public static final zzbcr zzb;
    public static final zzbcr zzc;
    public static final zzbcr zzd;
    public static final zzbcr zze;
    public static final zzbcr zzf;
    public static final zzbcr zzg;
    public static final zzbcr zzh;
    public static final zzbcj zzi;
    public static final zzbcj zzj;
    public static final zzbcj zzk;
    public static final zzbcj zzl;
    private static final zzbco zzm;

    static {
        zzbcp zzbcpVarZzc = zzbcr.zzc(zzbcq.class);
        zzbcpVarZzc.zza("/call/rpc/reset_call_state");
        zzbcr zzbcrVarZzc = zzbcpVarZzc.zzc();
        zza = zzbcrVarZzc;
        zzbcp zzbcpVarZzc2 = zzbcr.zzc(zzfr.class);
        zzbcpVarZzc2.zza("/call/rpc/call");
        zzbcr zzbcrVarZzc2 = zzbcpVarZzc2.zzc();
        zzb = zzbcrVarZzc2;
        zzbcp zzbcpVarZzc3 = zzbcr.zzc(zzfl.class);
        zzbcpVarZzc3.zza("/call/rpc/call_action_request");
        zzbcr zzbcrVarZzc3 = zzbcpVarZzc3.zzc();
        zzc = zzbcrVarZzc3;
        zzbcp zzbcpVarZzc4 = zzbcr.zzc(zzhd.class);
        zzbcpVarZzc4.zza("/call/rpc/call_reject_request");
        zzbcr zzbcrVarZzc4 = zzbcpVarZzc4.zzc();
        zzd = zzbcrVarZzc4;
        zzbcp zzbcpVarZzc5 = zzbcr.zzc(zzgg.class);
        zzbcpVarZzc5.zza("/call/rpc/call_dial_request");
        zzbcr zzbcrVarZzc5 = zzbcpVarZzc5.zzc();
        zze = zzbcrVarZzc5;
        zzbcp zzbcpVarZzc6 = zzbcr.zzc(zzgr.class);
        zzbcpVarZzc6.zza("/call/rpc/call_dtmf_request");
        zzbcr zzbcrVarZzc6 = zzbcpVarZzc6.zzc();
        zzf = zzbcrVarZzc6;
        zzbcp zzbcpVarZzc7 = zzbcr.zzc(zzfv.class);
        zzbcpVarZzc7.zza("/call/rpc/call_audio_state");
        zzbcr zzbcrVarZzc7 = zzbcpVarZzc7.zzc();
        zzg = zzbcrVarZzc7;
        zzbcp zzbcpVarZzc8 = zzbcr.zzc(zzbcq.class);
        zzbcpVarZzc8.zza("/call/rpc/silence_ringer");
        zzbcr zzbcrVarZzc8 = zzbcpVarZzc8.zzc();
        zzh = zzbcrVarZzc8;
        zzm zzmVar = zzm.APP_HOME;
        zzbcj zzbcjVarZzc = zzbcj.zzc("call_v2_capability", zzmVar);
        zzi = zzbcjVarZzc;
        zzbcj zzbcjVarZzc2 = zzbcj.zzc("notification_bridged_calls_capability", zzmVar);
        zzj = zzbcjVarZzc2;
        zzm zzmVar2 = zzm.APP_ANDROID_COMPANION;
        zzbcj zzbcjVarZzc3 = zzbcj.zzc("full_companion_call_control_capability", zzmVar2);
        zzk = zzbcjVarZzc3;
        zzbcj zzbcjVarZzc4 = zzbcj.zzc("calling_answer_from_watch_and_phone", zzmVar2);
        zzl = zzbcjVarZzc4;
        zzbcn zzbcnVarZzf = zzbco.zzf();
        zzbcnVarZzf.zza(NotificationCompat.CATEGORY_CALL);
        zzbcnVarZzf.zzb(true);
        zzbcnVarZzf.zzd(new zzbcm[0]);
        zzbcnVarZzf.zzc(zzbcrVarZzc, zzbcrVarZzc2, zzbcrVarZzc3, zzbcrVarZzc4, zzbcrVarZzc5, zzbcrVarZzc6, zzbcrVarZzc7, zzbcrVarZzc8);
        zzbcnVarZzf.zze(zzbcjVarZzc, zzbcjVarZzc2, zzbcjVarZzc3, zzbcjVarZzc4);
        zzm = zzbcnVarZzf.zzf();
    }
}
