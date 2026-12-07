package com.google.android.clockwork.api.common.settings;

import androidx.annotation.Keep;
import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class LocationApi {

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_COMBINED_LOCATION;
    public static final WatchSpecificSetting zza;
    private static final qts zzb;

    static {
        WatchSpecificSetting.Builder featureName = WatchSpecificSetting.builder(Boolean.class).setName("combined_location").setFeatureName("location");
        App app = App.APP_ANDROID_COMPANION;
        App app2 = App.APP_IOS_COMPANION;
        App app3 = App.APP_HOME;
        WatchSpecificSetting.Builder writers = featureName.setReaders(app, app2, app3).setWriters(app, app2, app3);
        Boolean bool = Boolean.FALSE;
        SETTING_COMBINED_LOCATION = writers.setFallbackValue(bool).build();
        zza = WatchSpecificSetting.builder(Boolean.class).setName("network_location_opt_in").setFeatureName("location").setReaders(app3).setWriters(app, app2).setFallbackValue(bool).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("location");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzb = vqsVarF.f();
    }

    private LocationApi() {
    }
}
