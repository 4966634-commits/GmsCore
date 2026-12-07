package com.google.android.clockwork.api.common.settings;

import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class zzcc {
    public static final SharedSetting zza;
    private static final qts zzb;

    static {
        SharedSetting.Builder featureName = SharedSetting.builder(zzcf.class).setName("supported_locales").setFeatureName("supported_locales");
        App app = App.APP_HOME;
        App app2 = App.APP_ANDROID_COMPANION;
        zza = featureName.setReaders(app, app2).setWriters(app2).setToBytesConverter(zzca.zza).setFromBytesConverter(zzcb.zza).setFallbackValue(null).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("supported_locales");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzb = vqsVarF.f();
    }
}
