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
public final class LockStatusApi {

    @Keep
    public static final WatchSpecificSetting<zzad> SETTING_LOCK_STATUS;
    private static final qts zza;

    static {
        WatchSpecificSetting.Builder featureName = WatchSpecificSetting.builder(zzad.class).setName("lock_status").setFeatureName("lock_status");
        App app = App.APP_HOME;
        SETTING_LOCK_STATUS = featureName.setReaders(app, App.APP_IOS_COMPANION, App.APP_ANDROID_COMPANION).setWriters(app).setToBytesConverter(zzaf.zza).setFromBytesConverter(zzae.zza).setFallbackValue(null).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("lock_status");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zza = vqsVarF.f();
    }

    private LockStatusApi() {
    }
}
