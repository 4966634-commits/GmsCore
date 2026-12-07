package com.google.android.clockwork.api.common.settings;

import androidx.annotation.Keep;
import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class SyncApi {

    @Keep
    public static final SharedSetting<Boolean> SETTING_CALENDAR_SYNC;

    @Keep
    public static final SharedSetting<Boolean> SETTING_CALL_SYNC;
    public static final SharedSetting zza;
    private static final qts zzb;

    static {
        SharedSetting.Builder featureName = SharedSetting.builder(Boolean.class).setName("calendar_sync").setFeatureName("sync");
        App app = App.APP_ANDROID_COMPANION;
        SharedSetting.Builder writers = featureName.setReaders(app).setWriters(app);
        Boolean bool = Boolean.TRUE;
        SETTING_CALENDAR_SYNC = writers.setFallbackValue(bool).build();
        SETTING_CALL_SYNC = SharedSetting.builder(Boolean.class).setName("call_sync").setFeatureName("sync").setReaders(app).setWriters(app).setFallbackValue(bool).build();
        zza = SharedSetting.builder(Boolean.class).setName("dnd_sync_enabled").setFeatureName("sync").setReaders(app, App.APP_HOME).setWriters(app).setFallbackValue(Boolean.FALSE).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("sync");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzb = vqsVarF.f();
    }

    private SyncApi() {
    }
}
