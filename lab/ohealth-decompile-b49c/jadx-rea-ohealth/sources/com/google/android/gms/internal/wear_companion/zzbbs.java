package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes3.dex */
public final class zzbbs {
    public static final SharedSetting zza;
    public static final SharedSetting zzb;
    public static final SharedSetting zzc;
    private static final qts zzd;

    static {
        SharedSetting.Builder featureName = SharedSetting.builder(Integer.class).setName("pixel_bedtime_mode").setFeatureName("modes");
        App app = App.APP_ANDROID_COMPANION;
        App app2 = App.APP_PDMS;
        zza = featureName.setReaders(app, app2).setWriters(app, app2).setFallbackValue(1).build();
        zzb = SharedSetting.builder(Integer.class).setName("pixel_interruption_filter").setFeatureName("modes").setReaders(app, app2).setWriters(app, app2).setFallbackValue(1).build();
        zzc = SharedSetting.builder(Integer.class).setName("pixel_mode").setFeatureName("modes").setReaders(app, app2).setWriters(app, app2).setFallbackValue(0).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("modes");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzd = vqsVarF.f();
    }
}
