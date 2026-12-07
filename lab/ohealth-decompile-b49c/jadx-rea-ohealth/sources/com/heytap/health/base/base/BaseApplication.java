package com.heytap.health.base.base;

import android.app.Application;
import android.content.Context;
import com.oplus.aiunit.vision.dzg;
import com.oplus.aiunit.vision.i1f;
import com.oplus.aiunit.vision.jf8;

/* loaded from: classes8.dex */
public abstract class BaseApplication extends Application {
    public static BaseApplication i;

    public static BaseApplication a() {
        return i;
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        dzg.a(this);
        jf8.c(this);
        i1f.b();
        i = this;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
    }
}
