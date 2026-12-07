package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes7.dex */
public class pve {
    public static boolean a(Context context) {
        f2b.o("PreferencesHelper", "getCleanStep");
        return e(context).getBoolean("clean_step", true);
    }

    public static float b(Context context) {
        f2b.c("PreferencesHelper", "getCurrentStep");
        return e(context).getFloat("curr_step", 0.0f);
    }

    public static long c(Context context) {
        f2b.g("PreferencesHelper", "getElapsedRealtime");
        return e(context).getLong("elapsed_realtime", 0L);
    }

    public static float d(Context context) {
        f2b.c("PreferencesHelper", "getLastSensorStep");
        return e(context).getFloat("last_sensor_time", 0.0f);
    }

    public static SharedPreferences e(Context context) {
        return context.getSharedPreferences("step_share_prefs", 0);
    }

    public static boolean f(Context context) {
        f2b.o("PreferencesHelper", "getShutdown");
        return e(context).getBoolean("shutdown", false);
    }

    public static float g(Context context) {
        f2b.o("PreferencesHelper", "getStepOffset");
        return e(context).getFloat("step_offset", 0.0f);
    }

    public static String h(Context context) {
        f2b.o("PreferencesHelper", "getStepToday");
        return e(context).getString("step_today", "");
    }

    public static void i(Context context, boolean z) {
        f2b.o("PreferencesHelper", "setCleanStep");
        e(context).edit().putBoolean("clean_step", z).apply();
    }

    public static void j(Context context, float f) {
        f2b.c("PreferencesHelper", "setCurrentStep");
        e(context).edit().putFloat("curr_step", f).apply();
    }

    public static void k(Context context, long j) {
        f2b.g("PreferencesHelper", "setElapsedRealtime");
        e(context).edit().putLong("elapsed_realtime", j).apply();
    }

    public static void l(Context context, float f) {
        f2b.c("PreferencesHelper", "setLastSensorStep");
        e(context).edit().putFloat("last_sensor_time", f).apply();
    }

    public static void m(Context context, boolean z) {
        f2b.o("PreferencesHelper", "setShutdown");
        e(context).edit().putBoolean("shutdown", z).apply();
    }

    public static void n(Context context, float f) {
        f2b.o("PreferencesHelper", "setStepOffset");
        e(context).edit().putFloat("step_offset", f).apply();
    }

    public static void o(Context context, String str) {
        f2b.o("PreferencesHelper", "setStepToday");
        e(context).edit().putString("step_today", str).apply();
    }
}
