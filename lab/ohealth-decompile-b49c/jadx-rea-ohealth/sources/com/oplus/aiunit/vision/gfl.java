package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class gfl {
    public static String a(String str, String str2) {
        String str3 = "template_sticker_resource_record_resMd5";
        if (str != null) {
            str3 = "template_sticker_resource_record_resMd5_" + str;
        }
        return (String) nei.b("heytap_health_watchface.xml", str3, str2);
    }

    public static void b(String str, String str2) {
        String str3 = "template_sticker_resource_record_resMd5";
        if (str2 != null) {
            str3 = "template_sticker_resource_record_resMd5_" + str2;
        }
        nei.d("heytap_health_watchface.xml", str3, str);
    }
}
