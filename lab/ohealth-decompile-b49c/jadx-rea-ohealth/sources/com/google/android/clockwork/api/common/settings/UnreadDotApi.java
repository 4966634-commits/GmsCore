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
public final class UnreadDotApi {

    @Keep
    public static final WatchSpecificSetting<Boolean> SETTING_SHOW_UNREAD_DOT;
    private static final qts zza;

    static {
        WatchSpecificSetting.Builder featureName = WatchSpecificSetting.builder(Boolean.class).setName("show_unread_dot").setFeatureName("unread_dot");
        App app = App.APP_ANDROID_COMPANION;
        App app2 = App.APP_HOME;
        App app3 = App.APP_IOS_COMPANION;
        SETTING_SHOW_UNREAD_DOT = featureName.setReaders(app, app2, app3).setWriters(app, app2, app3).setFallbackValue(Boolean.TRUE).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("unread_dot");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zza = vqsVarF.f();
    }

    private UnreadDotApi() {
    }
}
