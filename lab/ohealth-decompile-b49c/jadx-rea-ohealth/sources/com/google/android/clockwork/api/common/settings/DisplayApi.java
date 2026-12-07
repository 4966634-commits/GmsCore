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
public final class DisplayApi {

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_ALWAYS_ON_DISPLAY;

    @Keep
    public static final WatchSpecificSetting<Float> SETTING_FONT_SCALE;

    @Keep
    public static final WatchSpecificSetting<Integer> SETTING_SCREEN_OFF_TIMEOUT_MS;

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_TILT_TO_WAKE;

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_TOUCH_TO_WAKE;
    private static final qts zza;

    static {
        WatchSpecificSetting.Builder featureName = WatchSpecificSetting.builder(Boolean.class).setName("always_on_display").setFeatureName("display");
        App app = App.APP_ANDROID_COMPANION;
        App app2 = App.APP_HOME;
        SETTING_ALWAYS_ON_DISPLAY = featureName.setReaders(app, app2).setWriters(app, app2).setFallbackValue(null).build();
        WatchSpecificSetting.Builder writers = WatchSpecificSetting.builder(Boolean.class).setName("tilt_to_wake").setFeatureName("display").setReaders(app, app2).setWriters(app, app2);
        Boolean bool = Boolean.TRUE;
        SETTING_TILT_TO_WAKE = writers.setFallbackValue(bool).build();
        WatchSpecificSetting.Builder featureName2 = WatchSpecificSetting.builder(Boolean.class).setName("touch_to_wake").setFeatureName("display");
        App app3 = App.APP_IOS_COMPANION;
        SETTING_TOUCH_TO_WAKE = featureName2.setReaders(app, app2, app3).setWriters(app, app2, app3).setFallbackValue(bool).build();
        SETTING_SCREEN_OFF_TIMEOUT_MS = WatchSpecificSetting.builder(Integer.class).setName("screen_off_timeout_ms").setFeatureName("display").setReaders(app, app2, app3).setWriters(app, app2, app3).setFallbackValue(5000).build();
        SETTING_FONT_SCALE = WatchSpecificSetting.builder(Float.class).setName("font_scale").setFeatureName("display").setReaders(app, app2, app3).setWriters(app, app2, app3).setFallbackValue(Float.valueOf(1.0f)).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("display");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zza = vqsVarF.f();
    }

    private DisplayApi() {
    }
}
