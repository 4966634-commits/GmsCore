package com.oplus.aiunit.vision;

import android.util.Log;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes8.dex */
public class km8 {
    public static boolean a = false;
    public static bs9 b;

    public static void a(String str, String str2) {
        if (a) {
            Log.d(str, str2);
            bs9 bs9Var = b;
            if (bs9Var != null) {
                bs9Var.d(str, str2);
            }
        }
    }

    public static void b(String str, String str2) {
        if (a) {
            Log.e(str, str2);
            bs9 bs9Var = b;
            if (bs9Var != null) {
                bs9Var.e(str, str2);
            }
        }
    }

    public static String c() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (i > 1 && i <= 5) {
                sb.append("(");
                sb.append(stackTraceElement.getClassName());
                sb.append(Consistents.CONTACT_DOS);
                sb.append(stackTraceElement.getMethodName());
                sb.append("),");
            }
            if (i > 4) {
                break;
            }
            i++;
        }
        return sb.toString();
    }

    public static String d(Throwable th) {
        bs9 bs9Var = b;
        return bs9Var != null ? bs9Var.a(th) : "";
    }

    public static void e(String str, String str2) {
        if (a) {
            Log.i(str, str2);
            bs9 bs9Var = b;
            if (bs9Var != null) {
                bs9Var.i(str, str2);
            }
        }
    }

    public static void f(String str, String str2) {
        bs9 bs9Var;
        if (!a || (bs9Var = b) == null) {
            return;
        }
        bs9Var.i(str, str2);
    }

    public static void g(boolean z) {
        a = z;
    }

    public static void h(bs9 bs9Var) {
        b = bs9Var;
    }

    public static void i(String str, String str2) {
        if (a) {
            Log.w(str, str2);
            bs9 bs9Var = b;
            if (bs9Var != null) {
                bs9Var.w(str, str2);
            }
        }
    }
}
