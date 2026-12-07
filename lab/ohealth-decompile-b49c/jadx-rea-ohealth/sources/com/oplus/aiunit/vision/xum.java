package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class xum {
    public static long a(String str, long j) {
        return b(str, null, j);
    }

    public static long b(String str, String str2, long j) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "template_install_status_record_installTime";
        if (str2 != null) {
            str4 = "template_install_status_record_installTime_" + str2;
        }
        return ((Long) nei.b(str3, str4, Long.valueOf(j))).longValue();
    }

    public static String c(String str, String str2) {
        return d(str, null, str2);
    }

    public static String d(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "template_install_status_record_previewPath";
        if (str2 != null) {
            str5 = "template_install_status_record_previewPath_" + str2;
        }
        return (String) nei.b(str4, str5, str3);
    }

    public static void e(String str, long j) {
        f(str, j, null);
    }

    public static void f(String str, long j, String str2) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "template_install_status_record_installTime";
        if (str2 != null) {
            str4 = "template_install_status_record_installTime_" + str2;
        }
        nei.d(str3, str4, Long.valueOf(j));
    }

    public static void g(String str, String str2) {
        h(str, str2, null);
    }

    public static void h(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "template_install_status_record_previewPath";
        if (str3 != null) {
            str5 = "template_install_status_record_previewPath_" + str3;
        }
        nei.d(str4, str5, str2);
    }
}
