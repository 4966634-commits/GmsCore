package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes7.dex */
public class n9o {
    public static String a(Throwable th) {
        return TextUtils.isEmpty(th.getMessage()) ? Log.getStackTraceString(th) : th.getMessage();
    }

    public static String b() {
        return hnh.l().u("user_ssoid", "default");
    }

    public static String c(String str, String str2) {
        String strE = b() != null ? o6b.e(b()) : "";
        if (str2 == null) {
            str2 = "";
        }
        return String.format("%s_%s_%s", str, strE, o6b.e(str2));
    }

    public static String d(Object obj) {
        return Objects.toString(obj, "");
    }

    public static void e(Object obj) {
        fjm.a("手表的数据  ReponseData --> " + Objects.toString(obj, "数据为null"));
    }

    public static void f(Object obj) {
        fjm.a("发送的数据  sendData --> " + Objects.toString(obj, "数据为null"));
    }
}
