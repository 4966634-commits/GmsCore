package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes2.dex */
public class enh {
    public static String a(String str, ufl uflVar) {
        return f(jf8.a(), uflVar.C()).u(str, "");
    }

    public static String b(Context context, String str, String str2) {
        return f(context, str).u(str2, "");
    }

    public static boolean c(Context context) {
        return e(context).h("tag_outfits_first_flag", true);
    }

    public static hnh d() {
        return hnh.m("sp_pwatch_face");
    }

    public static hnh e(Context context) {
        return hnh.m("sp_pwatch_face");
    }

    public static hnh f(Context context, String str) {
        return hnh.m(str);
    }

    public static String g(Context context, String str, String str2) {
        return f(context, str).u(str2, "");
    }

    public static long h(String str, String str2) {
        return d().r("tag_individual_timestamp" + str + str2, 0L);
    }

    public static boolean i(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return d().h("tag_wrist_free_screen_on_" + str, true);
    }

    public static boolean j(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        return d().h("tag_wrist_free_screen_on_ing_" + str, i(str));
    }

    public static boolean k(Context context) {
        return e(context).h("tag_paint_need_guide", true);
    }

    public static void l(String str, String str2, ufl uflVar) {
        o(jf8.a(), uflVar.C(), str, str2);
    }

    public static void m(Context context, String str, String str2, String str3) {
        f(context, str).B(str2, str3);
    }

    public static void n(Context context, String str, String str2, long j) {
        f(context, str).A(str2, j);
    }

    public static void o(Context context, String str, String str2, String str3) {
        f(context, str).B(str2, str3);
    }

    public static void p(Context context, boolean z) {
        e(context).D("tag_outfits_first_flag", z);
    }

    public static void q(String str, boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        d().D("tag_wrist_free_screen_on_" + str, z);
    }

    public static void r(String str, boolean z) {
        if (str == null || str.isEmpty()) {
            return;
        }
        d().D("tag_wrist_free_screen_on_ing_" + str, z);
    }

    public static boolean s(Context context) {
        return e(context).h("tag_paint_auto_tip", true);
    }

    public static void t(Context context) {
        e(context).D("tag_paint_auto_tip", false);
    }

    public static void u(Context context) {
        e(context).D("tag_paint_need_guide", false);
    }

    public static void v(String str, String str2, long j) {
        d().A("tag_individual_timestamp" + str + str2, j);
    }
}
