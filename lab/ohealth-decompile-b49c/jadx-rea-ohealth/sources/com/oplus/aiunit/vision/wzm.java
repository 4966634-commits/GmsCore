package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class wzm {
    public static String a(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "template_resource_record_resMd5";
        if (str2 != null) {
            str5 = "template_resource_record_resMd5_" + str2;
        }
        return (String) nei.b(str4, str5, str3);
    }

    public static void b(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "template_resource_record_resMd5";
        if (str3 != null) {
            str5 = "template_resource_record_resMd5_" + str3;
        }
        nei.d(str4, str5, str2);
    }
}
