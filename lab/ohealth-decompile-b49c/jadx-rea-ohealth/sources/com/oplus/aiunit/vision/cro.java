package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class cro {
    public static final boolean a = ml0.s();

    public static void a(String str, String str2) {
        f2b.c(c(str), str2);
    }

    public static void b(String str, String str2) {
        f2b.g(c(str), str2);
    }

    public static String c(String str) {
        return "WAL." + str;
    }

    public static void d(String str, String str2) {
        f2b.o(c(str), str2);
    }

    public static void e(String str, String str2) {
        if (!a || str2 == null) {
            return;
        }
        v2b.e("WAL." + str, str2);
    }

    public static void f(String str, Throwable th) {
        StackTraceElement[] stackTrace;
        if (!a || th == null || (stackTrace = th.getStackTrace()) == null) {
            return;
        }
        for (StackTraceElement stackTraceElement : stackTrace) {
            v2b.j("WAL." + str, "at " + stackTraceElement);
        }
    }

    public static void g(String str, String str2) {
        f2b.v(c(str), str2);
    }

    public static void h(String str, String str2, Throwable th) {
        if (th != null) {
            String strC = c(str);
            f2b.v(strC, str2 + th.getMessage());
            f(strC, th);
        }
    }
}
