package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class tf9 {
    public static void a(String str) {
        nei.a("heytap_health_watchface_" + nei.c(str) + ".xml");
    }

    public static String b(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "wf_home_data_data";
        if (str2 != null) {
            str5 = "wf_home_data_data_" + str2;
        }
        return (String) nei.b(str4, str5, str3);
    }

    public static void c(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "wf_home_data_data";
        if (str3 != null) {
            str5 = "wf_home_data_data_" + str3;
        }
        nei.d(str4, str5, str2);
    }
}
