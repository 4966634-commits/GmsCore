package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class fr6 {
    public static String a() {
        return b("");
    }

    public static String b(String str) {
        return c(null, str);
    }

    public static String c(String str, String str2) {
        String str3 = "wf_home_data_ecgRegionNoActivate";
        if (str != null) {
            str3 = "wf_home_data_ecgRegionNoActivate_" + str;
        }
        return (String) nei.b("heytap_health_operation.xml", str3, str2);
    }

    public static String d() {
        return e("");
    }

    public static String e(String str) {
        return f(null, str);
    }

    public static String f(String str, String str2) {
        String str3 = "wf_home_data_ecgRegionWhiteList";
        if (str != null) {
            str3 = "wf_home_data_ecgRegionWhiteList_" + str;
        }
        return (String) nei.b("heytap_health_operation.xml", str3, str2);
    }

    public static String g() {
        return h("");
    }

    public static String h(String str) {
        return i(null, str);
    }

    public static String i(String str, String str2) {
        String str3 = "wf_home_data_ecgRtosRegionNoActivate";
        if (str != null) {
            str3 = "wf_home_data_ecgRtosRegionNoActivate_" + str;
        }
        return (String) nei.b("heytap_health_operation.xml", str3, str2);
    }

    public static String j() {
        return k("");
    }

    public static String k(String str) {
        return l(null, str);
    }

    public static String l(String str, String str2) {
        String str3 = "wf_home_data_ecgRtosRegionWhiteList";
        if (str != null) {
            str3 = "wf_home_data_ecgRtosRegionWhiteList_" + str;
        }
        return (String) nei.b("heytap_health_operation.xml", str3, str2);
    }

    public static void m(String str) {
        n(str, null);
    }

    public static void n(String str, String str2) {
        String str3 = "wf_home_data_ecgRegionNoActivate";
        if (str2 != null) {
            str3 = "wf_home_data_ecgRegionNoActivate_" + str2;
        }
        nei.d("heytap_health_operation.xml", str3, str);
    }

    public static void o(String str) {
        p(str, null);
    }

    public static void p(String str, String str2) {
        String str3 = "wf_home_data_ecgRegionWhiteList";
        if (str2 != null) {
            str3 = "wf_home_data_ecgRegionWhiteList_" + str2;
        }
        nei.d("heytap_health_operation.xml", str3, str);
    }

    public static void q(String str) {
        r(str, null);
    }

    public static void r(String str, String str2) {
        String str3 = "wf_home_data_ecgRtosRegionNoActivate";
        if (str2 != null) {
            str3 = "wf_home_data_ecgRtosRegionNoActivate_" + str2;
        }
        nei.d("heytap_health_operation.xml", str3, str);
    }

    public static void s(String str) {
        t(str, null);
    }

    public static void t(String str, String str2) {
        String str3 = "wf_home_data_ecgRtosRegionWhiteList";
        if (str2 != null) {
            str3 = "wf_home_data_ecgRtosRegionWhiteList_" + str2;
        }
        nei.d("heytap_health_operation.xml", str3, str);
    }
}
