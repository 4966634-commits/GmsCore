package com.google.android.clockwork.api.common.settings;

import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class zzc {
    public static final SharedSetting zza;
    private static final qts zzb;

    static {
        SharedSetting.Builder featureName = SharedSetting.builder(zzr.class).setName("disabled_calendars").setFeatureName("calendar_sync");
        App app = App.APP_ANDROID_COMPANION;
        zza = featureName.setReaders(app, App.APP_HOME).setWriters(app).setToBytesConverter(zza.zza).setFromBytesConverter(zzb.zza).setFallbackValue(null).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("calendar_sync");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzb = vqsVarF.f();
    }
}
