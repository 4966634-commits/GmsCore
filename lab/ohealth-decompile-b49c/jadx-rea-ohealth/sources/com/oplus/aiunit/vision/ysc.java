package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class ysc {
    public static int a(String str, int i) {
        return b(str, null, i);
    }

    public static int b(String str, String str2, int i) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "nfc_tap_support_record_firmwareVersionCode";
        if (str2 != null) {
            str4 = "nfc_tap_support_record_firmwareVersionCode_" + str2;
        }
        return ((Integer) nei.b(str3, str4, Integer.valueOf(i))).intValue();
    }

    public static long c(String str, long j) {
        return d(str, null, j);
    }

    public static long d(String str, String str2, long j) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "nfc_tap_support_record_lastSyncTime";
        if (str2 != null) {
            str4 = "nfc_tap_support_record_lastSyncTime_" + str2;
        }
        return ((Long) nei.b(str3, str4, Long.valueOf(j))).longValue();
    }

    public static int e(String str, int i) {
        return f(str, null, i);
    }

    public static int f(String str, String str2, int i) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "nfc_tap_support_record_phoneSupport";
        if (str2 != null) {
            str4 = "nfc_tap_support_record_phoneSupport_" + str2;
        }
        return ((Integer) nei.b(str3, str4, Integer.valueOf(i))).intValue();
    }

    public static void g(String str, int i) {
        h(str, i, null);
    }

    public static void h(String str, int i, String str2) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "nfc_tap_support_record_firmwareVersionCode";
        if (str2 != null) {
            str4 = "nfc_tap_support_record_firmwareVersionCode_" + str2;
        }
        nei.d(str3, str4, Integer.valueOf(i));
    }

    public static void i(String str, long j) {
        j(str, j, null);
    }

    public static void j(String str, long j, String str2) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "nfc_tap_support_record_lastSyncTime";
        if (str2 != null) {
            str4 = "nfc_tap_support_record_lastSyncTime_" + str2;
        }
        nei.d(str3, str4, Long.valueOf(j));
    }

    public static void k(String str, int i) {
        l(str, i, null);
    }

    public static void l(String str, int i, String str2) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "nfc_tap_support_record_phoneSupport";
        if (str2 != null) {
            str4 = "nfc_tap_support_record_phoneSupport_" + str2;
        }
        nei.d(str3, str4, Integer.valueOf(i));
    }
}
