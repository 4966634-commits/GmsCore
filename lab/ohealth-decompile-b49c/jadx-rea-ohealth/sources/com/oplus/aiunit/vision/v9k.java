package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.base.app.ConfigKeys;

/* loaded from: classes8.dex */
public final class v9k {
    public static Context a() {
        return (Context) b(ConfigKeys.APPLICATION_CONTEXT);
    }

    public static <T> T b(Object obj) {
        return (T) c().c(obj);
    }

    public static rs3 c() {
        return rs3.e();
    }

    public static rs3 d(Context context) {
        rs3.e().d().put(ConfigKeys.APPLICATION_CONTEXT, context);
        return rs3.e();
    }
}
