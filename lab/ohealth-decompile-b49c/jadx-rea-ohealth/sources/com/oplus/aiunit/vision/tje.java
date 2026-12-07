package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class tje {
    public static boolean a() {
        return c(false);
    }

    public static boolean b(String str, boolean z) {
        String str2 = "photo_use_flag_isUsed";
        if (str != null) {
            str2 = "photo_use_flag_isUsed_" + str;
        }
        return ((Boolean) nei.b("heytap_health_watchface.xml", str2, Boolean.valueOf(z))).booleanValue();
    }

    public static boolean c(boolean z) {
        return b(null, z);
    }

    public static boolean d() {
        return f(false);
    }

    public static boolean e(String str, boolean z) {
        String str2 = "photo_use_flag_isWatchUsed";
        if (str != null) {
            str2 = "photo_use_flag_isWatchUsed_" + str;
        }
        return ((Boolean) nei.b("heytap_health_watchface.xml", str2, Boolean.valueOf(z))).booleanValue();
    }

    public static boolean f(boolean z) {
        return e(null, z);
    }

    public static void g(boolean z) {
        h(z, null);
    }

    public static void h(boolean z, String str) {
        String str2 = "photo_use_flag_isUsed";
        if (str != null) {
            str2 = "photo_use_flag_isUsed_" + str;
        }
        nei.d("heytap_health_watchface.xml", str2, Boolean.valueOf(z));
    }

    public static void i(boolean z) {
        j(z, null);
    }

    public static void j(boolean z, String str) {
        String str2 = "photo_use_flag_isWatchUsed";
        if (str != null) {
            str2 = "photo_use_flag_isWatchUsed_" + str;
        }
        nei.d("heytap_health_watchface.xml", str2, Boolean.valueOf(z));
    }
}
