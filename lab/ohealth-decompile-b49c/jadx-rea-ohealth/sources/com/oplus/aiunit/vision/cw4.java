package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class cw4 {
    public final SharedPreferences a;
    public final nr7 b;
    public final Object c;
    public nlm<Void> d;
    public boolean e;
    public boolean f;

    @Nullable
    public Boolean g;
    public final nlm<Void> h;

    public cw4(nr7 nr7Var) {
        Object obj = new Object();
        this.c = obj;
        this.d = new nlm<>();
        this.e = false;
        this.f = false;
        this.h = new nlm<>();
        Context contextK = nr7Var.k();
        this.b = nr7Var;
        this.a = CommonUtils.q(contextK);
        Boolean boolB = b();
        this.g = boolB == null ? a(contextK) : boolB;
        synchronized (obj) {
            try {
                if (d()) {
                    this.d.e(null);
                    this.e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public static Boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            m2b.f().e("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    @Nullable
    public final Boolean a(Context context) {
        Boolean boolG = g(context);
        if (boolG == null) {
            this.f = false;
            return null;
        }
        this.f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolG));
    }

    @Nullable
    public final Boolean b() {
        if (!this.a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f = false;
        return Boolean.valueOf(this.a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    public void c(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.h.e(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.g;
            zBooleanValue = bool != null ? bool.booleanValue() : e();
            f(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public final boolean e() {
        try {
            return this.b.t();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public final void f(boolean z) {
        m2b.f().b(String.format("Crashlytics automatic data collection %s by %s.", z ? "ENABLED" : "DISABLED", this.g == null ? "global Firebase setting" : this.f ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    public nkm<Void> h() {
        nkm<Void> nkmVarA;
        synchronized (this.c) {
            nkmVarA = this.d.a();
        }
        return nkmVarA;
    }

    public nkm<Void> i(Executor executor) {
        return y9o.j(executor, this.h.a(), h());
    }
}
