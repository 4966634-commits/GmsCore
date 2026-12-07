package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.provider.Settings;

/* loaded from: classes8.dex */
public class w75 {
    public static volatile w75 c = null;
    public static boolean d = true;
    public static boolean e = false;
    public boolean a = false;
    public Context b;

    public class b extends ContentObserver {
        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            boolean unused = w75.e = w75.this.d();
            v1e.b("Change MODE to debug mode : " + w75.e);
        }

        public b() {
            super(null);
        }
    }

    public static w75 e() {
        if (c == null) {
            synchronized (w75.class) {
                try {
                    if (c == null) {
                        c = new w75();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public final boolean d() {
        return Settings.Secure.getInt(this.b.getContentResolver(), "oplus_appplatform_debug", 0) == 1;
    }

    public void f(Context context) {
        if (this.a) {
            return;
        }
        this.a = true;
        boolean z = SystemProperties.getBoolean("ro.build.release_type", true);
        d = z;
        if (z) {
            return;
        }
        this.b = context;
        e = d();
        context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("oplus_appplatform_debug"), false, new b());
        v1e.c("Current MODE is debug mode : " + e);
    }

    public boolean g() {
        return !d && e;
    }
}
