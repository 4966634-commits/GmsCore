package com.google.android.clockwork.api.common.settings;

import androidx.annotation.Keep;
import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class ModesApi {

    @Keep
    public static final WatchSpecificSetting<Integer> SETTING_AUDIO_VOLUME_MUTED;

    @Keep
    public static final WatchSpecificSetting<Integer> SETTING_MODE_RINGER;

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_USE_MODE_RINGER;
    public static final SharedSetting zza;
    public static final WatchSpecificSetting zzb;
    public static final WatchSpecificSetting zzc;
    private static final qts zzd;

    static {
        SharedSetting.Builder featureName = SharedSetting.builder(Integer.class).setName("interruption_filter").setFeatureName("modes");
        App app = App.APP_ANDROID_COMPANION;
        App app2 = App.APP_HOME;
        zza = featureName.setReaders(app, app2).setWriters(app, app2).setFallbackValue(1).build();
        WatchSpecificSetting.Builder writers = WatchSpecificSetting.builder(Boolean.class).setName("do_not_disturb").setFeatureName("modes").setReaders(app).setWriters(app2);
        Boolean bool = Boolean.FALSE;
        zzb = writers.setFallbackValue(bool).build();
        zzc = WatchSpecificSetting.builder(Boolean.class).setName("theater_mode").setFeatureName("modes").setReaders(app).setWriters(app2).setFallbackValue(bool).build();
        SETTING_AUDIO_VOLUME_MUTED = WatchSpecificSetting.builder(Integer.class).setName("audio_volume_muted").setFeatureName("modes").setReaders(app).setWriters(app2).setFallbackValue(0).build();
        SETTING_USE_MODE_RINGER = WatchSpecificSetting.builder(Boolean.class).setName("use_mode_ringer").setFeatureName("modes").setReaders(app).setWriters(app2).setFallbackValue(bool).build();
        SETTING_MODE_RINGER = WatchSpecificSetting.builder(Integer.class).setName("mode_ringer").setFeatureName("modes").setReaders(app).setWriters(app2).setFallbackValue(2).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("modes");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzd = vqsVarF.f();
    }

    private ModesApi() {
    }
}
