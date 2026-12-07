package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class zsc {
    public static boolean a(String str, boolean z) {
        String str2 = "nfc_tips_card_record_quickTransferNeverRemind";
        if (str != null) {
            str2 = "nfc_tips_card_record_quickTransferNeverRemind_" + str;
        }
        return ((Boolean) nei.b("heytap_health_watchface.xml", str2, Boolean.valueOf(z))).booleanValue();
    }

    public static boolean b(boolean z) {
        return a(null, z);
    }

    public static void c(boolean z) {
        d(z, null);
    }

    public static void d(boolean z, String str) {
        String str2 = "nfc_tips_card_record_quickTransferNeverRemind";
        if (str != null) {
            str2 = "nfc_tips_card_record_quickTransferNeverRemind_" + str;
        }
        nei.d("heytap_health_watchface.xml", str2, Boolean.valueOf(z));
    }
}
