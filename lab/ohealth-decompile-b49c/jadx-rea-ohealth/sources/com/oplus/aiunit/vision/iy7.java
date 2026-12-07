package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class iy7 {
    public static boolean a(String str) {
        return c(str, false);
    }

    public static boolean b(String str, String str2, boolean z) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "flexible_variable_record_usedAlbumV2";
        if (str2 != null) {
            str4 = "flexible_variable_record_usedAlbumV2_" + str2;
        }
        return ((Boolean) nei.b(str3, str4, Boolean.valueOf(z))).booleanValue();
    }

    public static boolean c(String str, boolean z) {
        return b(str, null, z);
    }

    public static void d(String str, boolean z) {
        e(str, z, null);
    }

    public static void e(String str, boolean z, String str2) {
        String str3 = "heytap_health_watchface_" + nei.c(str) + ".xml";
        String str4 = "flexible_variable_record_usedAlbumV2";
        if (str2 != null) {
            str4 = "flexible_variable_record_usedAlbumV2_" + str2;
        }
        nei.d(str3, str4, Boolean.valueOf(z));
    }
}
