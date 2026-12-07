package com.google.android.clockwork.api.common.settings;

import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class zzat {
    public static final zbs zza;
    public static final zbs zzb;
    public static final SharedSetting zzc;
    private static final qts zzd;

    static {
        App app = App.APP_HOME;
        zbs zbsVarC = zbs.c("watch_consistent_notification_blocking_capability", app);
        zza = zbsVarC;
        App app2 = App.APP_ANDROID_COMPANION;
        zbs zbsVarC2 = zbs.c("companion_consistent_notification_blocking_capability", app2);
        zzb = zbsVarC2;
        SharedSetting.Builder featureName = SharedSetting.builder(zzaq.class).setName("muted_apps").setFeatureName("muted_apps");
        App app3 = App.APP_IOS_COMPANION;
        zzc = featureName.setReaders(app2, app3, app).setWriters(app2, app3, app).setToBytesConverter(zzas.zza).setFromBytesConverter(zzar.zza).setFallbackValue(null).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("muted_apps");
        vqsVarF.b(false);
        vqsVarF.e(zbsVarC, zbsVarC2);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzd = vqsVarF.f();
    }
}
