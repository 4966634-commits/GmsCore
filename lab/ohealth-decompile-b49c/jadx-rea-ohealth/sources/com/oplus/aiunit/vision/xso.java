package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class xso {
    public static void a(String str, boolean z) {
        b(str, z, null);
    }

    public static void b(String str, boolean z, String str2) {
        String str3 = "heytap_health_null_" + nei.c(str) + ".xml";
        String str4 = "watchappstatus_isMusicInstalled";
        if (str2 != null) {
            str4 = "watchappstatus_isMusicInstalled_" + str2;
        }
        nei.d(str3, str4, Boolean.valueOf(z));
    }

    public static void c(String str, boolean z) {
        d(str, z, null);
    }

    public static void d(String str, boolean z, String str2) {
        String str3 = "heytap_health_null_" + nei.c(str) + ".xml";
        String str4 = "watchappstatus_isWeatherInstalled";
        if (str2 != null) {
            str4 = "watchappstatus_isWeatherInstalled_" + str2;
        }
        nei.d(str3, str4, Boolean.valueOf(z));
    }
}
