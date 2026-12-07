package com.oplus.aiunit.vision;

/* loaded from: classes10.dex */
public class sba {
    public static long A(String str, long j) {
        String str2 = "insight_config_hrvLastShowTime";
        if (str != null) {
            str2 = "insight_config_hrvLastShowTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static void A0(String str) {
        B0(str, null);
    }

    public static String B() {
        return C("");
    }

    public static void B0(String str, String str2) {
        String str3 = "insight_config_singleDimenNotifyFreq";
        if (str2 != null) {
            str3 = "insight_config_singleDimenNotifyFreq_" + str2;
        }
        nei.d("heytap_health_health_impl.xml", str3, str);
    }

    public static String C(String str) {
        return D(null, str);
    }

    public static void C0(int i) {
        D0(i, null);
    }

    public static String D(String str, String str2) {
        String str3 = "insight_config_insightFeedback";
        if (str != null) {
            str3 = "insight_config_insightFeedback_" + str;
        }
        return (String) nei.b("heytap_health_health_impl.xml", str3, str2);
    }

    public static void D0(int i, String str) {
        String str2 = "insight_config_sleepLastShow";
        if (str != null) {
            str2 = "insight_config_sleepLastShow_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Integer.valueOf(i));
    }

    public static String E() {
        return F("");
    }

    public static void E0(long j) {
        F0(j, null);
    }

    public static String F(String str) {
        return G(null, str);
    }

    public static void F0(long j, String str) {
        String str2 = "insight_config_sleepLastShowTime";
        if (str != null) {
            str2 = "insight_config_sleepLastShowTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static String G(String str, String str2) {
        String str3 = "insight_config_signsFeverUnBase";
        if (str != null) {
            str3 = "insight_config_signsFeverUnBase_" + str;
        }
        return (String) nei.b("heytap_health_health_impl.xml", str3, str2);
    }

    public static void G0(int i) {
        H0(i, null);
    }

    public static long H(String str, long j) {
        String str2 = "insight_config_signsLastModifiedTime";
        if (str != null) {
            str2 = "insight_config_signsLastModifiedTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static void H0(int i, String str) {
        String str2 = "insight_config_snoreLastShow";
        if (str != null) {
            str2 = "insight_config_snoreLastShow_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Integer.valueOf(i));
    }

    public static String I() {
        return J("");
    }

    public static void I0(long j) {
        J0(j, null);
    }

    public static String J(String str) {
        return K(null, str);
    }

    public static void J0(long j, String str) {
        String str2 = "insight_config_snoreLastShowTime";
        if (str != null) {
            str2 = "insight_config_snoreLastShowTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static String K(String str, String str2) {
        String str3 = "insight_config_singleDimenNotifyFreq";
        if (str != null) {
            str3 = "insight_config_singleDimenNotifyFreq_" + str;
        }
        return (String) nei.b("heytap_health_health_impl.xml", str3, str2);
    }

    public static void K0(int i) {
        L0(i, null);
    }

    public static int L() {
        return M(-1);
    }

    public static void L0(int i, String str) {
        String str2 = "insight_config_stepLastShow";
        if (str != null) {
            str2 = "insight_config_stepLastShow_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Integer.valueOf(i));
    }

    public static int M(int i) {
        return N(null, i);
    }

    public static void M0(long j) {
        N0(j, null);
    }

    public static int N(String str, int i) {
        String str2 = "insight_config_sleepLastShow";
        if (str != null) {
            str2 = "insight_config_sleepLastShow_" + str;
        }
        return ((Integer) nei.b("heytap_health_health_impl.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void N0(long j, String str) {
        String str2 = "insight_config_stepLastShowTime";
        if (str != null) {
            str2 = "insight_config_stepLastShowTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static long O() {
        return P(-1L);
    }

    public static long P(long j) {
        return Q(null, j);
    }

    public static long Q(String str, long j) {
        String str2 = "insight_config_sleepLastShowTime";
        if (str != null) {
            str2 = "insight_config_sleepLastShowTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static int R() {
        return S(-1);
    }

    public static int S(int i) {
        return T(null, i);
    }

    public static int T(String str, int i) {
        String str2 = "insight_config_snoreLastShow";
        if (str != null) {
            str2 = "insight_config_snoreLastShow_" + str;
        }
        return ((Integer) nei.b("heytap_health_health_impl.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static long U() {
        return V(-1L);
    }

    public static long V(long j) {
        return W(null, j);
    }

    public static long W(String str, long j) {
        String str2 = "insight_config_snoreLastShowTime";
        if (str != null) {
            str2 = "insight_config_snoreLastShowTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static int X() {
        return Y(-1);
    }

    public static int Y(int i) {
        return Z(null, i);
    }

    public static int Z(String str, int i) {
        String str2 = "insight_config_stepLastShow";
        if (str != null) {
            str2 = "insight_config_stepLastShow_" + str;
        }
        return ((Integer) nei.b("heytap_health_health_impl.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static long a() {
        return b(-1L);
    }

    public static long a0() {
        return b0(-1L);
    }

    public static long b(long j) {
        return c(null, j);
    }

    public static long b0(long j) {
        return c0(null, j);
    }

    public static long c(String str, long j) {
        String str2 = "insight_config_bedTime";
        if (str != null) {
            str2 = "insight_config_bedTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static long c0(String str, long j) {
        String str2 = "insight_config_stepLastShowTime";
        if (str != null) {
            str2 = "insight_config_stepLastShowTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static int d() {
        return e(-1);
    }

    public static void d0(long j) {
        e0(j, null);
    }

    public static int e(int i) {
        return f(null, i);
    }

    public static void e0(long j, String str) {
        String str2 = "insight_config_bedTime";
        if (str != null) {
            str2 = "insight_config_bedTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static int f(String str, int i) {
        String str2 = "insight_config_calorieLastShow";
        if (str != null) {
            str2 = "insight_config_calorieLastShow_" + str;
        }
        return ((Integer) nei.b("heytap_health_health_impl.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void f0(int i) {
        g0(i, null);
    }

    public static long g() {
        return h(-1L);
    }

    public static void g0(int i, String str) {
        String str2 = "insight_config_calorieLastShow";
        if (str != null) {
            str2 = "insight_config_calorieLastShow_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Integer.valueOf(i));
    }

    public static long h(long j) {
        return i(null, j);
    }

    public static void h0(long j) {
        i0(j, null);
    }

    public static long i(String str, long j) {
        String str2 = "insight_config_calorieLastShowTime";
        if (str != null) {
            str2 = "insight_config_calorieLastShowTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static void i0(long j, String str) {
        String str2 = "insight_config_calorieLastShowTime";
        if (str != null) {
            str2 = "insight_config_calorieLastShowTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static long j() {
        return k(0L);
    }

    public static void j0(long j) {
        k0(j, null);
    }

    public static long k(long j) {
        return l(null, j);
    }

    public static void k0(long j, String str) {
        String str2 = "insight_config_crossAnaLastModifiedTime";
        if (str != null) {
            str2 = "insight_config_crossAnaLastModifiedTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static long l(String str, long j) {
        String str2 = "insight_config_crossAnaLastModifiedTime";
        if (str != null) {
            str2 = "insight_config_crossAnaLastModifiedTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static void l0(String str) {
        m0(str, null);
    }

    public static String m() {
        return n("");
    }

    public static void m0(String str, String str2) {
        String str3 = "insight_config_crossAnaNotifyFreq";
        if (str2 != null) {
            str3 = "insight_config_crossAnaNotifyFreq_" + str2;
        }
        nei.d("heytap_health_health_impl.xml", str3, str);
    }

    public static String n(String str) {
        return o(null, str);
    }

    public static void n0(int i) {
        o0(i, null);
    }

    public static String o(String str, String str2) {
        String str3 = "insight_config_crossAnaNotifyFreq";
        if (str != null) {
            str3 = "insight_config_crossAnaNotifyFreq_" + str;
        }
        return (String) nei.b("heytap_health_health_impl.xml", str3, str2);
    }

    public static void o0(int i, String str) {
        String str2 = "insight_config_hrLastShow";
        if (str != null) {
            str2 = "insight_config_hrLastShow_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Integer.valueOf(i));
    }

    public static int p() {
        return q(-1);
    }

    public static void p0(long j) {
        q0(j, null);
    }

    public static int q(int i) {
        return r(null, i);
    }

    public static void q0(long j, String str) {
        String str2 = "insight_config_hrLastShowTime";
        if (str != null) {
            str2 = "insight_config_hrLastShowTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static int r(String str, int i) {
        String str2 = "insight_config_hrLastShow";
        if (str != null) {
            str2 = "insight_config_hrLastShow_" + str;
        }
        return ((Integer) nei.b("heytap_health_health_impl.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void r0(int i) {
        s0(i, null);
    }

    public static long s() {
        return t(-1L);
    }

    public static void s0(int i, String str) {
        String str2 = "insight_config_hrvLastShow";
        if (str != null) {
            str2 = "insight_config_hrvLastShow_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Integer.valueOf(i));
    }

    public static long t(long j) {
        return u(null, j);
    }

    public static void t0(long j) {
        u0(j, null);
    }

    public static long u(String str, long j) {
        String str2 = "insight_config_hrLastShowTime";
        if (str != null) {
            str2 = "insight_config_hrLastShowTime_" + str;
        }
        return ((Long) nei.b("heytap_health_health_impl.xml", str2, Long.valueOf(j))).longValue();
    }

    public static void u0(long j, String str) {
        String str2 = "insight_config_hrvLastShowTime";
        if (str != null) {
            str2 = "insight_config_hrvLastShowTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }

    public static int v() {
        return w(-1);
    }

    public static void v0(String str) {
        w0(str, null);
    }

    public static int w(int i) {
        return x(null, i);
    }

    public static void w0(String str, String str2) {
        String str3 = "insight_config_insightFeedback";
        if (str2 != null) {
            str3 = "insight_config_insightFeedback_" + str2;
        }
        nei.d("heytap_health_health_impl.xml", str3, str);
    }

    public static int x(String str, int i) {
        String str2 = "insight_config_hrvLastShow";
        if (str != null) {
            str2 = "insight_config_hrvLastShow_" + str;
        }
        return ((Integer) nei.b("heytap_health_health_impl.xml", str2, Integer.valueOf(i))).intValue();
    }

    public static void x0(String str) {
        y0(str, null);
    }

    public static long y() {
        return z(-1L);
    }

    public static void y0(String str, String str2) {
        String str3 = "insight_config_signsFeverUnBase";
        if (str2 != null) {
            str3 = "insight_config_signsFeverUnBase_" + str2;
        }
        nei.d("heytap_health_health_impl.xml", str3, str);
    }

    public static long z(long j) {
        return A(null, j);
    }

    public static void z0(long j, String str) {
        String str2 = "insight_config_signsLastModifiedTime";
        if (str != null) {
            str2 = "insight_config_signsLastModifiedTime_" + str;
        }
        nei.d("heytap_health_health_impl.xml", str2, Long.valueOf(j));
    }
}
