package com.oplus.aiunit.vision;

/* loaded from: classes7.dex */
public class p1l {
    public static boolean a() {
        return c(false);
    }

    public static boolean b(String str, boolean z) {
        String str2 = "sports_impl_config_exerciseLoadUsed";
        if (str != null) {
            str2 = "sports_impl_config_exerciseLoadUsed_" + str;
        }
        return ((Boolean) nei.b("heytap_health_sport.xml", str2, Boolean.valueOf(z))).booleanValue();
    }

    public static boolean c(boolean z) {
        return b(null, z);
    }

    public static int d() {
        return e(0);
    }

    public static int e(int i) {
        return f(null, i);
    }

    public static int f(String str, int i) {
        String str2 = "sports_impl_config_homeSportsTabLastSportMode";
        if (str != null) {
            str2 = "sports_impl_config_homeSportsTabLastSportMode_" + str;
        }
        return ((Integer) nei.b("heytap_health_sport.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static boolean g(String str, boolean z) {
        String str2 = "sports_impl_config_thirdIntensityShowed";
        if (str != null) {
            str2 = "sports_impl_config_thirdIntensityShowed_" + str;
        }
        return ((Boolean) nei.b("heytap_health_sport.xml", str2, Boolean.valueOf(z))).booleanValue();
    }

    public static void h(boolean z) {
        i(z, null);
    }

    public static void i(boolean z, String str) {
        String str2 = "sports_impl_config_exerciseLoadUsed";
        if (str != null) {
            str2 = "sports_impl_config_exerciseLoadUsed_" + str;
        }
        nei.d("heytap_health_sport.xml", str2, Boolean.valueOf(z));
    }

    public static void j(int i) {
        k(i, null);
    }

    public static void k(int i, String str) {
        String str2 = "sports_impl_config_homeSportsTabLastSportMode";
        if (str != null) {
            str2 = "sports_impl_config_homeSportsTabLastSportMode_" + str;
        }
        nei.d("heytap_health_sport.xml", str2, Integer.valueOf(i));
    }

    public static void l(boolean z, String str) {
        String str2 = "sports_impl_config_thirdIntensityShowed";
        if (str != null) {
            str2 = "sports_impl_config_thirdIntensityShowed_" + str;
        }
        nei.d("heytap_health_sport.xml", str2, Boolean.valueOf(z));
    }
}
