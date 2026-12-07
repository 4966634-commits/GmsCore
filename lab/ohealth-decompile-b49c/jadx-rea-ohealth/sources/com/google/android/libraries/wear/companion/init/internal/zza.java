package com.google.android.libraries.wear.companion.init.internal;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class zza {
    private final Application zza;

    public zza(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.zza = application;
    }

    public final Context zza() {
        Context applicationContext = this.zza.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    public final Context zzb() {
        Context applicationContext = this.zza.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return applicationContext;
    }

    public final PackageManager zzc() {
        PackageManager packageManager = this.zza.getApplicationContext().getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return packageManager;
    }
}
