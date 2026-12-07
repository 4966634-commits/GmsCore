package com.oplus.aiunit.vision;

import android.util.Log;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class q44 {
    public static void a(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            f2b.c("Sync_Contacts", str + ": " + str2);
            return;
        }
        f2b.c("Sync_Contacts", str + ": " + String.format(Locale.US, str2, objArr));
    }

    public static void b(String str, String str2, Throwable th) {
        f2b.g("Sync_Contacts", str + ": " + str2 + '\n' + Log.getStackTraceString(th));
    }

    public static void c(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            f2b.g("Sync_Contacts", str + ": " + str2);
            return;
        }
        f2b.g("Sync_Contacts", str + ": " + String.format(Locale.US, str2, objArr));
    }

    public static void d(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            f2b.o("Sync_Contacts", str + ": " + str2);
            return;
        }
        f2b.o("Sync_Contacts", str + ": " + String.format(Locale.US, str2, objArr));
    }

    public static void e(String str, String str2, Throwable th) {
        f2b.v("Sync_Contacts", str + ": " + str2 + '\n' + Log.getStackTraceString(th));
    }

    public static void f(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            f2b.v("Sync_Contacts", str + ": " + str2);
            return;
        }
        f2b.v("Sync_Contacts", str + ": " + String.format(Locale.US, str2, objArr));
    }
}
