package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class dse {
    public static void a(String str) {
        nei.a("heytap_health_watchface_" + nei.c(str) + ".xml");
    }

    public static String b(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "pre_download_resource_resMd5";
        if (str2 != null) {
            str5 = "pre_download_resource_resMd5_" + str2;
        }
        return (String) nei.b(str4, str5, str3);
    }

    public static String c(String str, String str2) {
        String str3 = "pre_download_resource_resMd5";
        if (str != null) {
            str3 = "pre_download_resource_resMd5_" + str;
        }
        return (String) nei.b("heytap_health_watchface.xml", str3, str2);
    }

    public static void d(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "pre_download_resource_resMd5";
        if (str3 != null) {
            str5 = "pre_download_resource_resMd5_" + str3;
        }
        nei.d(str4, str5, str2);
    }

    public static void e(String str, String str2) {
        String str3 = "pre_download_resource_resMd5";
        if (str2 != null) {
            str3 = "pre_download_resource_resMd5_" + str2;
        }
        nei.d("heytap_health_watchface.xml", str3, str);
    }
}
