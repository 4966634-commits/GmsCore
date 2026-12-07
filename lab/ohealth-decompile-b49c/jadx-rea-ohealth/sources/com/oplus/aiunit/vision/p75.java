package com.oplus.aiunit.vision;

import android.util.Log;

/* loaded from: classes2.dex */
public class p75 {
    public static void a(String str, String str2) {
        Log.d("CommonSync." + str, "(" + Thread.currentThread().getName() + ")" + str2);
    }

    public static void b(String str, String str2) {
        Log.e("CommonSync." + str, "(" + Thread.currentThread().getName() + ")" + str2);
    }

    public static void c(String str, String str2) {
        Log.i("CommonSync." + str, "(" + Thread.currentThread().getName() + ")" + str2);
    }
}
