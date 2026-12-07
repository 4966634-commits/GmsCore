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
public final class WristOrientationApi {

    @Keep
    public static final WatchSpecificSetting<Integer> SETTING_WRIST_ORIENTATION_MODE;
    private static final qts zza;

    static {
        WatchSpecificSetting.Builder featureName = WatchSpecificSetting.builder(Integer.class).setName("wrist_orientation_mode").setFeatureName("wrist_orientation");
        App app = App.APP_ANDROID_COMPANION;
        App app2 = App.APP_HOME;
        SETTING_WRIST_ORIENTATION_MODE = featureName.setReaders(app, app2).setWriters(app, app2).setFallbackValue(0).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("wrist_orientation");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zza = vqsVarF.f();
    }

    private WristOrientationApi() {
    }
}
