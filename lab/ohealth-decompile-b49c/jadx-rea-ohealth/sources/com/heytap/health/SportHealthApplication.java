package com.heytap.health;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.Configuration;
import com.heytap.health.base.base.BaseApplication;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.th0;

/* loaded from: classes8.dex */
public class SportHealthApplication extends BaseApplication implements Configuration.Provider {
    public th0 j;

    public static SportHealthApplication b() {
        return (SportHealthApplication) BaseApplication.a();
    }

    @Override // com.heytap.health.base.base.BaseApplication, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        this.j = th0.a(this);
    }

    public final boolean c(Intent intent) {
        ComponentName component;
        return (intent == null || (component = intent.getComponent()) == null || !component.getClassName().equalsIgnoreCase("com.platform.account.webview.activity.AccountWebViewActivity")) ? false : true;
    }

    @Override // androidx.work.Configuration.Provider
    @NonNull
    public Configuration getWorkManagerConfiguration() {
        return new Configuration.Builder().setDefaultProcessName(getApplicationContext().getPackageName() + ":transport").build();
    }

    public int mzNightModeUseOf() {
        f2b.c("SportHealthApplication", "mzNightModeUseOf() called Build.VERSION.SDK_INT=" + Build.VERSION.SDK_INT);
        return 0;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull android.content.res.Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Exception e) {
            f2b.g("SportHealthApplication", e.toString());
        }
    }

    @Override // com.heytap.health.base.base.BaseApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        f2b.o("SportHealthApplication", "onCreate app version name is: " + ml0.h() + " process is " + c0f.a());
        this.j.b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        boolean zC = c(intent);
        f2b.c("SportHealthApplication", "startActivity isAccountIntent is " + zC);
        if (c0f.b(this) || !zC) {
            super.startActivity(intent);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent, @Nullable Bundle bundle) {
        boolean zC = c(intent);
        f2b.c("SportHealthApplication", "startActivity options isAccountIntent is " + zC);
        if (c0f.b(this) || !zC) {
            super.startActivity(intent, bundle);
        }
    }
}
