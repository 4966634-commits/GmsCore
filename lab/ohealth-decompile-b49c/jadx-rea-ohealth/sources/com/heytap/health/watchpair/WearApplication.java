package com.heytap.health.watchpair;

import android.app.Application;
import com.oplus.aiunit.vision.mz0;

/* loaded from: classes2.dex */
public class WearApplication extends Application {
    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        mz0.h().k(this);
    }
}
