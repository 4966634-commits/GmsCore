package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class c8f {
    public static String a(String str, String str2) {
        return b(str, null, str2);
    }

    public static String b(String str, String str2, String str3) {
        String str4 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str5 = "quick_reply_itemsJson";
        if (str2 != null) {
            str5 = "quick_reply_itemsJson_" + str2;
        }
        return (String) nei.b(str4, str5, str3);
    }

    public static long c(String str, long j) {
        return d(str, null, j);
    }

    public static long d(String str, String str2, long j) {
        String str3 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str4 = "quick_reply_lastSyncedVersion";
        if (str2 != null) {
            str4 = "quick_reply_lastSyncedVersion_" + str2;
        }
        return ((Long) nei.b(str3, str4, Long.valueOf(j))).longValue();
    }

    public static boolean e(String str, String str2, boolean z) {
        String str3 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str4 = "quick_reply_obfuscationMigrated";
        if (str2 != null) {
            str4 = "quick_reply_obfuscationMigrated_" + str2;
        }
        return ((Boolean) nei.b(str3, str4, Boolean.valueOf(z))).booleanValue();
    }

    public static boolean f(String str, boolean z) {
        return e(str, null, z);
    }

    public static long g(String str, long j) {
        return h(str, null, j);
    }

    public static long h(String str, String str2, long j) {
        String str3 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str4 = "quick_reply_version";
        if (str2 != null) {
            str4 = "quick_reply_version_" + str2;
        }
        return ((Long) nei.b(str3, str4, Long.valueOf(j))).longValue();
    }

    public static void i(String str, String str2) {
        j(str, str2, null);
    }

    public static void j(String str, String str2, String str3) {
        String str4 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str5 = "quick_reply_itemsJson";
        if (str3 != null) {
            str5 = "quick_reply_itemsJson_" + str3;
        }
        nei.d(str4, str5, str2);
    }

    public static void k(String str, long j) {
        l(str, j, null);
    }

    public static void l(String str, long j, String str2) {
        String str3 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str4 = "quick_reply_lastSyncedVersion";
        if (str2 != null) {
            str4 = "quick_reply_lastSyncedVersion_" + str2;
        }
        nei.d(str3, str4, Long.valueOf(j));
    }

    public static void m(String str, boolean z) {
        n(str, z, null);
    }

    public static void n(String str, boolean z, String str2) {
        String str3 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str4 = "quick_reply_obfuscationMigrated";
        if (str2 != null) {
            str4 = "quick_reply_obfuscationMigrated_" + str2;
        }
        nei.d(str3, str4, Boolean.valueOf(z));
    }

    public static void o(String str, long j) {
        p(str, j, null);
    }

    public static void p(String str, long j, String str2) {
        String str3 = "heytap_health_notification_" + nei.c(str) + ".xml";
        String str4 = "quick_reply_version";
        if (str2 != null) {
            str4 = "quick_reply_version_" + str2;
        }
        nei.d(str3, str4, Long.valueOf(j));
    }
}
