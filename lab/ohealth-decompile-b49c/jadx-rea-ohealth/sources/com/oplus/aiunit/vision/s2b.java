package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public class s2b {
    public static boolean a = f();
    public static AtomicBoolean b = new AtomicBoolean(false);
    public static volatile s2b c;

    public static class b extends ContentObserver {
        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            boolean unused = s2b.a = s2b.f();
        }

        public b() {
            super(null);
        }
    }

    public static void c(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (a) {
            Log.d(str, e(str2, objArr));
        }
    }

    public static void d(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (a) {
            Log.e(str, e(str2, objArr));
        }
    }

    public static String e(String str, @NonNull Object[] objArr) {
        return str == null ? "" : objArr.length > 0 ? String.format(str, objArr) : str;
    }

    public static boolean f() {
        return SystemProperties.getBoolean("persist.sys.assert.panic", false);
    }

    public static s2b g() {
        if (c == null) {
            synchronized (s2b.class) {
                try {
                    if (c == null) {
                        c = new s2b();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static void i(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (a) {
            Log.w(str, e(str2, objArr));
        }
    }

    public void h(Context context) {
        if (b.getAndSet(true) || context == null || context.getContentResolver() == null) {
            return;
        }
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new b());
    }
}
