package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@SuppressLint({"HealthLint_AndroidLogDetector"})
/* loaded from: classes8.dex */
public class f2b {
    public static final boolean a = ml0.n();

    public static /* synthetic */ void a(String str, String str2, String str3, vki vkiVar) throws Exception {
        if (a) {
            Log.i(s(str), "Health_" + str2);
            return;
        }
        String strB = tv.b(str3, str2);
        Log.i(s(str), "Health_" + strB);
    }

    public static void b(String str) {
        if (a) {
            Log.d("Health_", str);
            v2b.b("Health_", str);
        }
    }

    public static void c(String str, String str2) {
        if (a) {
            Log.d(s(str), "Health_" + str2);
            v2b.b(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (a) {
            String str3 = str2 + "\n" + m(th);
            Log.d(s(str), "Health_" + str3);
            v2b.b(str, str3);
        }
    }

    public static String e(String str) {
        if (str == null) {
            return "";
        }
        Matcher matcher = Pattern.compile("\\b(\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3})\\b").matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String[] strArrSplit = matcher.group(1).split("\\.");
            matcher.appendReplacement(stringBuffer, strArrSplit[0] + ".***." + strArrSplit[2] + "." + strArrSplit[3]);
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static void f(String str) {
        Log.e("Health_", str);
        v2b.c("Health_", str);
        j("Health_", str);
    }

    public static void g(String str, String str2) {
        Log.e(s(str), "Health_" + str2);
        v2b.c(str, str2);
        j(str, str2);
    }

    public static void h(String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("\n");
        sb.append(a ? m(th) : th.getMessage());
        String string = sb.toString();
        Log.e(s(str), "Health_" + string);
        v2b.c(str, string);
        j(str, string);
    }

    public static void i(final String str, final String str2, final String str3) {
        if (str3 == null) {
            v("Health_", "[encryptionI] --> key is null");
        } else {
            lki.f(new gli() { // from class: com.oplus.aiunit.vision.z1b
                @Override // com.oplus.aiunit.vision.gli
                public final void a(vki vkiVar) throws Exception {
                    f2b.a(str, str2, str3, vkiVar);
                }
            }).y(pz8.a()).v();
            v2b.e(str, str2);
        }
    }

    public static void j(String str, String str2) {
        wc7 wc7VarB = wc7.b();
        if (wc7VarB != null) {
            wc7VarB.a(str, str2);
        }
    }

    public static void k(String str, String str2) {
        wc7 wc7VarB = wc7.b();
        if (wc7VarB != null) {
            wc7VarB.c(str, str2);
        }
    }

    public static void l(String str, String str2) {
        wc7 wc7VarB = wc7.b();
        if (wc7VarB != null) {
            wc7VarB.e(str, str2);
        }
    }

    public static String m(@Nullable Throwable th) {
        return Log.getStackTraceString(th);
    }

    public static void n(String str) {
        Log.i("Health_", str);
        v2b.e("Health_", str);
        k("Health_", str);
    }

    public static void o(String str, String str2) {
        Log.i(s(str), "Health_" + str2);
        v2b.e(str, str2);
        k(str, str2);
    }

    public static void p(String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("\n");
        sb.append(a ? m(th) : th.getMessage());
        String string = sb.toString();
        Log.i(s(str), "Health_" + string);
        v2b.e(str, string);
        k(str, string);
    }

    public static void q(Context context) {
        v2b.f(context);
        Log.i("LogUtils", "Health_init");
        v2b.e("Health_", "onCreate app version name is: " + ml0.h());
    }

    @SuppressLint({"WrongConstant"})
    public static boolean r(@Nullable String str, int i) {
        return Log.isLoggable(str, i);
    }

    public static String s(String str) {
        if (str == null || str.isEmpty()) {
            str = "Health_";
        }
        String strSubstring = str.length() > 23 ? str.substring(0, 23) : str;
        y0b.k(str);
        return strSubstring;
    }

    public static String t(String str) {
        return Pattern.compile("([0-9A-Fa-f]{2}):([0-9A-Fa-f]{2}):([0-9A-Fa-f]{2}):([0-9A-Fa-f]{2}):([0-9A-Fa-f]{2}):([0-9A-Fa-f]{2})").matcher(str).replaceAll("$1:**:$3:$4:$5:$6");
    }

    public static void u(String str, String str2) {
        if (a) {
            Log.v(s(str), "Health_" + str2);
            v2b.i(str, str2);
        }
    }

    public static void v(String str, String str2) {
        Log.w(s(str), "Health_" + str2);
        v2b.j(str, str2);
        l(str, str2);
    }

    public static void w(String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("\n");
        sb.append(a ? m(th) : th.getMessage());
        String string = sb.toString();
        Log.w(s(str), "Health_" + string);
        v2b.j(str, string);
        l(str, string);
    }
}
