package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes10.dex */
public class bso {
    public static boolean a(Context context, String str, boolean z) {
        return c(context).getBoolean(str, z);
    }

    public static boolean b(String str, boolean z) {
        return a(jf8.a(), str, z);
    }

    public static SharedPreferences c(Context context) {
        return context.getSharedPreferences("wallet_share", 0);
    }

    public static void d(Context context, String str, boolean z) {
        c(context).edit().putBoolean(str, z).apply();
    }

    public static void e(String str, boolean z) {
        d(jf8.a(), str, z);
    }
}
