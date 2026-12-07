package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes2.dex */
public class dnh {
    public static String a(Context context, String str, String str2) {
        return f(context, str).getString(str2, "");
    }

    public static long b(Context context, String str, String str2) {
        return f(context, str).getLong(str2, 0L);
    }

    public static long c(Context context, String str, vfl vflVar) {
        return b(context, vflVar.t(), "tag_manager_resource_download_url" + str);
    }

    public static boolean d(Context context) {
        return e(context).getBoolean("tag_outfits_first_flag", true);
    }

    public static SharedPreferences e(Context context) {
        return f(context, "sp_pwatch_face");
    }

    public static SharedPreferences f(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    public static String g(Context context, String str, String str2) {
        return f(context, str).getString(str2, "");
    }

    public static boolean h(Context context) {
        return e(context).getBoolean("tag_move_old_data", false);
    }

    public static void i(Context context, String str, String str2) {
        f(context, str).edit().remove(str2).apply();
    }

    public static void j(Context context, String str, String str2) {
        i(context, str2, "tag_manager_resource_download_url" + str);
    }

    public static void k(Context context, String str, String str2, String str3) {
        f(context, str).edit().putString(str2, str3).apply();
    }

    public static void l(Context context, String str, String str2, long j) {
        f(context, str).edit().putLong(str2, j).apply();
    }

    public static void m(Context context, String str, long j, String str2) {
        l(context, str2, "tag_manager_resource_download_url" + str, j);
    }

    public static void n(Context context, String str, String str2, String str3) {
        f(context, str).edit().putString(str2, str3).apply();
    }

    public static void o(Context context, boolean z) {
        e(context).edit().putBoolean("tag_move_old_data", z).apply();
    }

    public static void p(Context context, boolean z) {
        e(context).edit().putBoolean("tag_outfits_first_flag", z).apply();
    }
}
