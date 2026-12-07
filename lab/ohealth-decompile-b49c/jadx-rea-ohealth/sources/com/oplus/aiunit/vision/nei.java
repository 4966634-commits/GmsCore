package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class nei {
    public static void a(String str) {
        hnh.m(str).c();
    }

    public static Object b(String str, String str2, Object obj) {
        hnh hnhVarM = hnh.m(str);
        if (obj instanceof String) {
            return hnhVarM.u(str2, (String) obj);
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(hnhVarM.p(str2, ((Integer) obj).intValue()));
        }
        if (obj instanceof Boolean) {
            return Boolean.valueOf(hnhVarM.h(str2, ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Float) {
            return Float.valueOf(hnhVarM.k(str2, ((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(hnhVarM.r(str2, ((Long) obj).longValue()));
        }
        return null;
    }

    public static String c(String str) {
        String strG = o6b.g(str);
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return strG.substring(0, 16);
    }

    public static void d(String str, String str2, Object obj) {
        if (obj == null) {
            return;
        }
        hnh hnhVarM = hnh.m(str);
        if (obj instanceof String) {
            hnhVarM.B(str2, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            hnhVarM.z(str2, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Boolean) {
            hnhVarM.D(str2, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Float) {
            hnhVarM.y(str2, ((Float) obj).floatValue());
        } else if (obj instanceof Long) {
            hnhVarM.A(str2, ((Long) obj).longValue());
        } else {
            hnhVarM.B(str2, obj.toString());
        }
    }
}
