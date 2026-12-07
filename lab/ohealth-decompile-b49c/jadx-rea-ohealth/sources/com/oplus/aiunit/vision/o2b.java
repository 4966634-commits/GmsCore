package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import androidx.annotation.NonNull;
import com.heytap.epona.ipc.local.RemoteTransfer;

/* loaded from: classes8.dex */
public class o2b {
    public static boolean a = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public static class b extends ContentObserver {
        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            boolean unused = o2b.a = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        }

        public b(Handler handler) {
            super(null);
        }
    }

    public static void b(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (a) {
            Log.d("Epona->" + str, d(str2, objArr));
        }
    }

    public static void c(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (a) {
            Log.e("Epona->" + str, d(str2, objArr));
        }
    }

    public static String d(@NonNull String str, @NonNull Object[] objArr) {
        return (str == null || objArr == null || objArr.length <= 0) ? "" : String.format(str, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(Context context) {
        if (context == null || context.getContentResolver() == null || !RemoteTransfer.APP_PLATFORM_PACKAGE_NAME.equals(context.getPackageName())) {
            return;
        }
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new b(null));
    }

    public static void f(String str, @NonNull String str2, @NonNull Object... objArr) {
        if (a) {
            Log.w("Epona->" + str, d(str2, objArr));
        }
    }
}
