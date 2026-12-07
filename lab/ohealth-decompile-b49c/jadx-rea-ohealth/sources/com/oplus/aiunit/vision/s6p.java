package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.util.Log;

/* loaded from: classes12.dex */
public class s6p {
    public static void a(String str) {
        if (e()) {
            Log.d("WearableLog", f(str));
        }
    }

    public static void b(String str, String str2) {
        if (e()) {
            Log.d("WearableLog." + str, f(str2));
        }
    }

    public static void c(String str, String str2) {
        Log.e("WearableLog." + str, f(str2));
    }

    public static void d(String str, String str2) {
        Log.i("WearableLog." + str, f(str2));
    }

    @SuppressLint({"PrivateApi"})
    public static boolean e() {
        try {
            return ((Boolean) Class.forName("android.os.SystemProperties").getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, "persist.sys.assert.panic", Boolean.FALSE)).booleanValue();
        } catch (Exception e) {
            Log.e("WearableLog", "isDebugEnabled e: " + e.getMessage());
            return false;
        }
    }

    public static String f(String str) {
        return Thread.currentThread().getId() + ":" + str;
    }
}
