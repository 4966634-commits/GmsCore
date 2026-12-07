package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class baa {
    public static long a() {
        return b(-1L);
    }

    public static long b(long j) {
        return c(null, j);
    }

    public static long c(String str, long j) {
        String str2 = "insighthomesp_lastFetchInsightTime";
        if (str != null) {
            str2 = "insighthomesp_lastFetchInsightTime_" + str;
        }
        return ((Long) nei.b("heytap_health_null.xml", str2, Long.valueOf(j))).longValue();
    }

    public static void d(long j) {
        e(j, null);
    }

    public static void e(long j, String str) {
        String str2 = "insighthomesp_lastFetchInsightTime";
        if (str != null) {
            str2 = "insighthomesp_lastFetchInsightTime_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Long.valueOf(j));
    }
}
