package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* loaded from: classes12.dex */
public class lde {
    public static volatile lde f;
    public volatile boolean a = false;
    public Context b;
    public cz6 c;
    public ein d;
    public vpc e;

    public static lde a() {
        if (f == null) {
            synchronized (lde.class) {
                try {
                    if (f == null) {
                        f = new lde();
                    }
                } finally {
                }
            }
        }
        return f;
    }

    public final String b() {
        return xbo.b() ? "com.oplus.systemcore" : lz3.a();
    }

    public synchronized void c(@NonNull Context context) {
        try {
            if (this.a) {
                return;
            }
            this.a = true;
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            this.b = context;
            if (context != null && TextUtils.equals(context.getPackageName(), b())) {
                i4i.b();
                w1e.e(this.b);
                x75.e().f(this.b);
            }
            this.c = new cz6(this.b);
            this.d = new ein(this.b);
            this.e = new vpc(this.b);
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean d() {
        return !x75.e().g();
    }

    public boolean e(String str, int i) {
        return this.d.h(str, i);
    }
}
