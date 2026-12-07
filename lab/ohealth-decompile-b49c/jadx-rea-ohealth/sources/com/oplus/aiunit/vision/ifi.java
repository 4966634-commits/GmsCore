package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;

/* loaded from: classes10.dex */
public class ifi {
    public static boolean a(Context context, @NonNull String str) {
        return hnh.m("com.heytap.health_preference").h(str, false);
    }

    public static int b(Context context, @NonNull String str) {
        return hnh.m("com.heytap.health_preference").o(str);
    }

    public static String c(Context context, @NonNull String str) {
        return hnh.m("com.heytap.health_preference").u(str, null);
    }

    public static String d(Context context, @NonNull String str, String str2) {
        return hnh.m("com.heytap.health_preference").u(str, str2);
    }

    public static void e(Context context, @NonNull String str, boolean z) {
        hnh.m("com.heytap.health_preference").D(str, z);
    }

    public static void f(Context context, @NonNull String str, int i) {
        hnh.m("com.heytap.health_preference").z(str, i);
    }

    public static void g(Context context, @NonNull String str, String str2) {
        hnh.m("com.heytap.health_preference").B(str, str2);
    }
}
