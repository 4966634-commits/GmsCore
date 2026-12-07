package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class t2o {
    public static String a(String str) {
        return b(str, "");
    }

    public static String b(String str, String str2) {
        return c(str, null, str2);
    }

    public static String c(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "update_item_items";
        if (str2 != null) {
            str5 = "update_item_items_" + str2;
        }
        return (String) nei.b(str4, str5, str3);
    }

    public static void d(String str, String str2) {
        e(str, str2, null);
    }

    public static void e(String str, String str2, String str3) {
        String str4 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str5 = "update_item_items";
        if (str3 != null) {
            str5 = "update_item_items_" + str3;
        }
        nei.d(str4, str5, str2);
    }
}
