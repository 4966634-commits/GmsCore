package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class vbd {
    public static int a(String str, int i) {
        String str2 = "obb_resource_version";
        if (str != null) {
            str2 = "obb_resource_version_" + str;
        }
        return ((Integer) nei.b("heytap_health_watchface.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void b(long j) {
        c(j, null);
    }

    public static void c(long j, String str) {
        String str2 = "obb_resource_downloadTimestamp";
        if (str != null) {
            str2 = "obb_resource_downloadTimestamp_" + str;
        }
        nei.d("heytap_health_watchface.xml", str2, Long.valueOf(j));
    }

    public static void d(int i, String str) {
        String str2 = "obb_resource_version";
        if (str != null) {
            str2 = "obb_resource_version_" + str;
        }
        nei.d("heytap_health_watchface.xml", str2, Integer.valueOf(i));
    }
}
