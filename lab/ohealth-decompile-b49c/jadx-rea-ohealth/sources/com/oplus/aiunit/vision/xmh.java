package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class xmh {
    public static long a(String str) {
        return b(str, 0L);
    }

    public static long b(String str, long j) {
        return c(str, null, j);
    }

    public static long c(String str, String str2, long j) {
        String str3 = "heytap_health_calendar_" + nei.c(str) + ".xml";
        String str4 = "calendarsync_synctime_lastSyncTime";
        if (str2 != null) {
            str4 = "calendarsync_synctime_lastSyncTime_" + str2;
        }
        return ((Long) nei.b(str3, str4, Long.valueOf(j))).longValue();
    }

    public static void d(String str, long j) {
        e(str, j, null);
    }

    public static void e(String str, long j, String str2) {
        String str3 = "heytap_health_calendar_" + nei.c(str) + ".xml";
        String str4 = "calendarsync_synctime_lastSyncTime";
        if (str2 != null) {
            str4 = "calendarsync_synctime_lastSyncTime_" + str2;
        }
        nei.d(str3, str4, Long.valueOf(j));
    }
}
