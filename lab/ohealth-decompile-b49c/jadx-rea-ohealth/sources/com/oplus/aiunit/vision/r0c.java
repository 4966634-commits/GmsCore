package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class r0c {
    public static String A(String str) {
        return B(null, str);
    }

    public static void A0(int i, String str) {
        String str2 = "menstrual_config_wrist_temperature_tip_show_count";
        if (str != null) {
            str2 = "menstrual_config_wrist_temperature_tip_show_count_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Integer.valueOf(i));
    }

    public static String B(String str, String str2) {
        String str3 = "menstrual_config_menstrual_cycle_predictive_data";
        if (str != null) {
            str3 = "menstrual_config_menstrual_cycle_predictive_data_" + str;
        }
        return (String) nei.b("heytap_health_null.xml", str3, str2);
    }

    public static int C(String str, int i) {
        String str2 = "menstrual_config_period_setting_days";
        if (str != null) {
            str2 = "menstrual_config_period_setting_days_" + str;
        }
        return ((Integer) nei.b("heytap_health_null.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static long D(String str, long j) {
        String str2 = "menstrual_config_setting_create_time";
        if (str != null) {
            str2 = "menstrual_config_setting_create_time_" + str;
        }
        return ((Long) nei.b("heytap_health_null.xml", str2, Long.valueOf(j))).longValue();
    }

    public static long E(String str, long j) {
        String str2 = "menstrual_config_setting_modify_time";
        if (str != null) {
            str2 = "menstrual_config_setting_modify_time_" + str;
        }
        return ((Long) nei.b("heytap_health_null.xml", str2, Long.valueOf(j))).longValue();
    }

    public static boolean F() {
        return H(true);
    }

    public static boolean G(String str, boolean z) {
        String str2 = "menstrual_config_switch_remind";
        if (str != null) {
            str2 = "menstrual_config_switch_remind_" + str;
        }
        return ((Boolean) nei.b("heytap_health_null.xml", str2, Boolean.valueOf(z))).booleanValue();
    }

    public static boolean H(boolean z) {
        return G(null, z);
    }

    public static long I() {
        return J(0L);
    }

    public static long J(long j) {
        return K(null, j);
    }

    public static long K(String str, long j) {
        String str2 = "menstrual_config_symptomLastSyncTime";
        if (str != null) {
            str2 = "menstrual_config_symptomLastSyncTime_" + str;
        }
        return ((Long) nei.b("heytap_health_null.xml", str2, Long.valueOf(j))).longValue();
    }

    public static int L() {
        return M(0);
    }

    public static int M(int i) {
        return N(null, i);
    }

    public static int N(String str, int i) {
        String str2 = "menstrual_config_wrist_temperature_tip_last_show_date";
        if (str != null) {
            str2 = "menstrual_config_wrist_temperature_tip_last_show_date_" + str;
        }
        return ((Integer) nei.b("heytap_health_null.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static int O() {
        return P(0);
    }

    public static int P(int i) {
        return Q(null, i);
    }

    public static int Q(String str, int i) {
        String str2 = "menstrual_config_wrist_temperature_tip_last_show_time";
        if (str != null) {
            str2 = "menstrual_config_wrist_temperature_tip_last_show_time_" + str;
        }
        return ((Integer) nei.b("heytap_health_null.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static int R() {
        return S(0);
    }

    public static int S(int i) {
        return T(null, i);
    }

    public static int T(String str, int i) {
        String str2 = "menstrual_config_wrist_temperature_tip_show_count";
        if (str != null) {
            str2 = "menstrual_config_wrist_temperature_tip_show_count_" + str;
        }
        return ((Integer) nei.b("heytap_health_null.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void U(int i, String str) {
        String str2 = "menstrual_config_algo_cycle__days";
        if (str != null) {
            str2 = "menstrual_config_algo_cycle__days_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Integer.valueOf(i));
    }

    public static void V(int i, String str) {
        String str2 = "menstrual_config_algo_period_days";
        if (str != null) {
            str2 = "menstrual_config_algo_period_days_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Integer.valueOf(i));
    }

    public static void W(String str) {
        X(str, null);
    }

    public static void X(String str, String str2) {
        String str3 = "menstrual_config_cycle_correction_closed";
        if (str2 != null) {
            str3 = "menstrual_config_cycle_correction_closed_" + str2;
        }
        nei.d("heytap_health_null.xml", str3, str);
    }

    public static void Y(int i, String str) {
        String str2 = "menstrual_config_cycle_setting_days";
        if (str != null) {
            str2 = "menstrual_config_cycle_setting_days_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Integer.valueOf(i));
    }

    public static void Z(String str, boolean z) {
        a0(str, z, null);
    }

    public static int a(String str, int i) {
        String str2 = "menstrual_config_algo_cycle__days";
        if (str != null) {
            str2 = "menstrual_config_algo_cycle__days_" + str;
        }
        return ((Integer) nei.b("heytap_health_null.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void a0(String str, boolean z, String str2) {
        String str3 = "heytap_health_null_" + nei.c(str) + ".xml";
        String str4 = "menstrual_config_clear_period_data_device_sent_success";
        if (str2 != null) {
            str4 = "menstrual_config_clear_period_data_device_sent_success_" + str2;
        }
        nei.d(str3, str4, Boolean.valueOf(z));
    }

    public static int b(String str, int i) {
        String str2 = "menstrual_config_algo_period_days";
        if (str != null) {
            str2 = "menstrual_config_algo_period_days_" + str;
        }
        return ((Integer) nei.b("heytap_health_null.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void b0(long j, String str) {
        String str2 = "menstrual_config_last_period_days";
        if (str != null) {
            str2 = "menstrual_config_last_period_days_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Long.valueOf(j));
    }

    public static String c() {
        return d("");
    }

    public static void c0(String str) {
        d0(str, null);
    }

    public static String d(String str) {
        return e(null, str);
    }

    public static void d0(String str, String str2) {
        String str3 = "menstrual_config_last_sent_device_cycle_data";
        if (str2 != null) {
            str3 = "menstrual_config_last_sent_device_cycle_data_" + str2;
        }
        nei.d("heytap_health_null.xml", str3, str);
    }

    public static String e(String str, String str2) {
        String str3 = "menstrual_config_cycle_correction_closed";
        if (str != null) {
            str3 = "menstrual_config_cycle_correction_closed_" + str;
        }
        return (String) nei.b("heytap_health_null.xml", str3, str2);
    }

    public static void e0(String str) {
        f0(str, null);
    }

    public static int f(String str, int i) {
        String str2 = "menstrual_config_cycle_setting_days";
        if (str != null) {
            str2 = "menstrual_config_cycle_setting_days_" + str;
        }
        return ((Integer) nei.b("heytap_health_null.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void f0(String str, String str2) {
        String str3 = "menstrual_config_last_sent_device_cycle_data_v1";
        if (str2 != null) {
            str3 = "menstrual_config_last_sent_device_cycle_data_v1_" + str2;
        }
        nei.d("heytap_health_null.xml", str3, str);
    }

    public static boolean g(String str) {
        return i(str, false);
    }

    public static void g0(String str) {
        h0(str, null);
    }

    public static boolean h(String str, String str2, boolean z) {
        String str3 = "heytap_health_null_" + nei.c(str) + ".xml";
        String str4 = "menstrual_config_clear_period_data_device_sent_success";
        if (str2 != null) {
            str4 = "menstrual_config_clear_period_data_device_sent_success_" + str2;
        }
        return ((Boolean) nei.b(str3, str4, Boolean.valueOf(z))).booleanValue();
    }

    public static void h0(String str, String str2) {
        String str3 = "menstrual_config_last_sent_device_symptom_data";
        if (str2 != null) {
            str3 = "menstrual_config_last_sent_device_symptom_data_" + str2;
        }
        nei.d("heytap_health_null.xml", str3, str);
    }

    public static boolean i(String str, boolean z) {
        return h(str, null, z);
    }

    public static void i0(boolean z) {
        j0(z, null);
    }

    public static long j(String str, long j) {
        String str2 = "menstrual_config_last_period_days";
        if (str != null) {
            str2 = "menstrual_config_last_period_days_" + str;
        }
        return ((Long) nei.b("heytap_health_null.xml", str2, Long.valueOf(j))).longValue();
    }

    public static void j0(boolean z, String str) {
        String str2 = "menstrual_config_latest_cycle_no_ovulation";
        if (str != null) {
            str2 = "menstrual_config_latest_cycle_no_ovulation_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Boolean.valueOf(z));
    }

    public static String k() {
        return l("");
    }

    public static void k0(String str) {
        l0(str, null);
    }

    public static String l(String str) {
        return m(null, str);
    }

    public static void l0(String str, String str2) {
        String str3 = "menstrual_config_marked_symptom";
        if (str2 != null) {
            str3 = "menstrual_config_marked_symptom_" + str2;
        }
        nei.d("heytap_health_null.xml", str3, str);
    }

    public static String m(String str, String str2) {
        String str3 = "menstrual_config_last_sent_device_cycle_data";
        if (str != null) {
            str3 = "menstrual_config_last_sent_device_cycle_data_" + str;
        }
        return (String) nei.b("heytap_health_null.xml", str3, str2);
    }

    public static void m0(String str) {
        n0(str, null);
    }

    public static String n() {
        return o("");
    }

    public static void n0(String str, String str2) {
        String str3 = "menstrual_config_menstrual_cycle_predictive_data";
        if (str2 != null) {
            str3 = "menstrual_config_menstrual_cycle_predictive_data_" + str2;
        }
        nei.d("heytap_health_null.xml", str3, str);
    }

    public static String o(String str) {
        return p(null, str);
    }

    public static void o0(int i, String str) {
        String str2 = "menstrual_config_period_setting_days";
        if (str != null) {
            str2 = "menstrual_config_period_setting_days_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Integer.valueOf(i));
    }

    public static String p(String str, String str2) {
        String str3 = "menstrual_config_last_sent_device_cycle_data_v1";
        if (str != null) {
            str3 = "menstrual_config_last_sent_device_cycle_data_v1_" + str;
        }
        return (String) nei.b("heytap_health_null.xml", str3, str2);
    }

    public static void p0(long j, String str) {
        String str2 = "menstrual_config_setting_create_time";
        if (str != null) {
            str2 = "menstrual_config_setting_create_time_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Long.valueOf(j));
    }

    public static String q() {
        return r("");
    }

    public static void q0(long j, String str) {
        String str2 = "menstrual_config_setting_modify_time";
        if (str != null) {
            str2 = "menstrual_config_setting_modify_time_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Long.valueOf(j));
    }

    public static String r(String str) {
        return s(null, str);
    }

    public static void r0(boolean z) {
        s0(z, null);
    }

    public static String s(String str, String str2) {
        String str3 = "menstrual_config_last_sent_device_symptom_data";
        if (str != null) {
            str3 = "menstrual_config_last_sent_device_symptom_data_" + str;
        }
        return (String) nei.b("heytap_health_null.xml", str3, str2);
    }

    public static void s0(boolean z, String str) {
        String str2 = "menstrual_config_switch_remind";
        if (str != null) {
            str2 = "menstrual_config_switch_remind_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Boolean.valueOf(z));
    }

    public static boolean t() {
        return v(false);
    }

    public static void t0(long j) {
        u0(j, null);
    }

    public static boolean u(String str, boolean z) {
        String str2 = "menstrual_config_latest_cycle_no_ovulation";
        if (str != null) {
            str2 = "menstrual_config_latest_cycle_no_ovulation_" + str;
        }
        return ((Boolean) nei.b("heytap_health_null.xml", str2, Boolean.valueOf(z))).booleanValue();
    }

    public static void u0(long j, String str) {
        String str2 = "menstrual_config_symptomLastSyncTime";
        if (str != null) {
            str2 = "menstrual_config_symptomLastSyncTime_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Long.valueOf(j));
    }

    public static boolean v(boolean z) {
        return u(null, z);
    }

    public static void v0(int i) {
        w0(i, null);
    }

    public static String w() {
        return x("");
    }

    public static void w0(int i, String str) {
        String str2 = "menstrual_config_wrist_temperature_tip_last_show_date";
        if (str != null) {
            str2 = "menstrual_config_wrist_temperature_tip_last_show_date_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Integer.valueOf(i));
    }

    public static String x(String str) {
        return y(null, str);
    }

    public static void x0(int i) {
        y0(i, null);
    }

    public static String y(String str, String str2) {
        String str3 = "menstrual_config_marked_symptom";
        if (str != null) {
            str3 = "menstrual_config_marked_symptom_" + str;
        }
        return (String) nei.b("heytap_health_null.xml", str3, str2);
    }

    public static void y0(int i, String str) {
        String str2 = "menstrual_config_wrist_temperature_tip_last_show_time";
        if (str != null) {
            str2 = "menstrual_config_wrist_temperature_tip_last_show_time_" + str;
        }
        nei.d("heytap_health_null.xml", str2, Integer.valueOf(i));
    }

    public static String z() {
        return A("");
    }

    public static void z0(int i) {
        A0(i, null);
    }
}
