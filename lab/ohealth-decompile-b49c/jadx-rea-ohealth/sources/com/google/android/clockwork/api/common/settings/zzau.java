package com.google.android.clockwork.api.common.settings;

import com.google.android.libraries.wear.protogen.App;
import com.google.android.libraries.wear.protogen.SharedSetting;
import com.oplus.aiunit.vision.eos;
import com.oplus.aiunit.vision.qts;
import com.oplus.aiunit.vision.vqs;
import com.oplus.aiunit.vision.yws;
import com.oplus.aiunit.vision.zbs;

/* loaded from: classes5.dex */
public final class zzau {
    public static final SharedSetting zza = SharedSetting.builder(String.class).setName("proxy_dns_servers").setFeatureName("network_state").setReaders(App.APP_HOME).setWriters(App.APP_ANDROID_COMPANION).setFallbackValue(null).build();
    private static final qts zzb;

    static {
        vqs vqsVarF = qts.f();
        vqsVarF.a("network_state");
        vqsVarF.b(false);
        vqsVarF.e(new zbs[0]);
        vqsVarF.d(new eos[0]);
        vqsVarF.c(new yws[0]);
        zzb = vqsVarF.f();
    }
}
