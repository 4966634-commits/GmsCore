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
public final class IncomingCallSettingsApi {

    @Keep
    public static final SharedSetting<Boolean> SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH;
    private static final qts zza;

    static {
        SharedSetting.Builder featureName = SharedSetting.builder(Boolean.class).setName("silence_incoming_call_while_wearing_watch").setFeatureName("incoming_call_settings");
        App app = App.APP_ANDROID_COMPANION;
        SETTING_SILENCE_INCOMING_CALL_WHILE_WEARING_WATCH = featureName.setReaders(app).setWriters(app).setFallbackValue(Boolean.FALSE).build();
        vqs vqsVarF = qts.f();
        vqsVarF.a("incoming_call_settings");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zza = vqsVarF.f();
    }

    private IncomingCallSettingsApi() {
    }
}
