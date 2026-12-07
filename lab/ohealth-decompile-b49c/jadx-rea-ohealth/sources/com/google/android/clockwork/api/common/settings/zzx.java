package com.google.android.clockwork.api.common.settings;

import com.google.android.libraries.wear.protogen.App;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.fvs;
import com.oplus.aiunit.vision.qgs;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class zzx {
    public static final eos zza;
    public static final yws zzb;
    public static final yws zzc;
    public static final yws zzd;
    public static final yws zze;
    public static final yws zzf;
    private static final qts zzg;

    static {
        qgs qgsVarK = eos.k(zzcj.class);
        qgsVarK.a("/lock_screen/data/supported_lock_screen_types");
        qgsVarK.i(com.google.android.gms.internal.wear_companion.zzo.zza);
        qgsVarK.c(false);
        qgsVarK.b(false);
        qgsVarK.d(App.APP_ANDROID_COMPANION);
        qgsVarK.e(App.APP_HOME);
        qgsVarK.f(zzv.zza);
        qgsVarK.g(zzw.zza);
        eos eosVarH = qgsVarK.h();
        zza = eosVarH;
        fvs fvsVarC = yws.c(zzi.class);
        fvsVarC.a("/lock_screen/rpc/change_request");
        yws ywsVarB = fvsVarC.b();
        zzb = ywsVarB;
        fvs fvsVarC2 = yws.c(zzbs.class);
        fvsVarC2.a("/lock_screen/rpc/notify_configuration_finished_request");
        yws ywsVarB2 = fvsVarC2.b();
        zzc = ywsVarB2;
        fvs fvsVarC3 = yws.c(zzbj.class);
        fvsVarC3.a("/lock_screen/rpc/notify_lock_screen_unlock_finished_request");
        yws ywsVarB3 = fvsVarC3.b();
        zzd = ywsVarB3;
        fvs fvsVarC4 = yws.c(zzba.class);
        fvsVarC4.a("/lock_screen/rpc/notify_configuration_started_request");
        yws ywsVarB4 = fvsVarC4.b();
        zze = ywsVarB4;
        fvs fvsVarC5 = yws.c(zzf.class);
        fvsVarC5.a("/lock_screen/rpc/cancel_ongoing_lock_configuration");
        yws ywsVarB5 = fvsVarC5.b();
        zzf = ywsVarB5;
        vqs vqsVarF = qts.f();
        vqsVarF.a("lock_screen");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(eosVarH);
        vqsVarF.c(ywsVarB, ywsVarB2, ywsVarB3, ywsVarB4, ywsVarB5);
        zzg = vqsVarF.f();
    }
}
