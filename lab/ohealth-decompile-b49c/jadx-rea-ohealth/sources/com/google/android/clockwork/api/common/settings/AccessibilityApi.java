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
public final class AccessibilityApi {

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_MAGNIFICATION;

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_TALKBACK_ENABLED;

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_TALKBACK_PRESENT;

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_WEAR_ACCESSIBILITY_GESTURE_ENABLED;
    public static final WatchSpecificSetting zza;
    private static final qts zzb;

    static {
        WatchSpecificSetting.Builder featureName = WatchSpecificSetting.builder(Boolean.class).setName("magnification").setFeatureName("accessibility");
        App app = App.APP_ANDROID_COMPANION;
        App app2 = App.APP_HOME;
        App app3 = App.APP_IOS_COMPANION;
        WatchSpecificSetting.Builder writers = featureName.setReaders(app, app2, app3).setWriters(app, app2, app3);
        Boolean bool = Boolean.FALSE;
        SETTING_MAGNIFICATION = writers.setFallbackValue(bool).build();
        SETTING_TALKBACK_PRESENT = WatchSpecificSetting.builder(Boolean.class).setName("talkback_present").setFeatureName("accessibility").setReaders(app, app3).setWriters(app2).setFallbackValue(bool).build();
        SETTING_TALKBACK_ENABLED = WatchSpecificSetting.builder(Boolean.class).setName("talkback_enabled").setFeatureName("accessibility").setReaders(app, app2, app3).setWriters(app, app2, app3).setFallbackValue(bool).build();
        zza = WatchSpecificSetting.builder(Integer.class).setName("dialer_rtt_visibility").setFeatureName("accessibility").setReaders(app, app2).setWriters(app, app2).setFallbackValue(null).build();
        SETTING_WEAR_ACCESSIBILITY_GESTURE_ENABLED = WatchSpecificSetting.builder(Boolean.class).setName("wear_accessibility_gesture_enabled").setFeatureName("accessibility").setReaders(app, app2).setWriters(app, app2).setFallbackValue(bool).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("accessibility");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzb = vqsVarF.f();
    }

    private AccessibilityApi() {
    }
}
