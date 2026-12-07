package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.international.BuildConfig;

/* loaded from: classes8.dex */
public final class y3e implements h1f {
    @Override // com.oplus.aiunit.vision.h1f
    public boolean a() {
        Context contextA = jf8.a();
        if (contextA == null) {
            return false;
        }
        return BuildConfig.APPLICATION_ID.equals(contextA.getPackageName());
    }
}
