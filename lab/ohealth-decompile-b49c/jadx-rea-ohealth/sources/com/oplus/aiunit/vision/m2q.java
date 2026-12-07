package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;

/* loaded from: classes8.dex */
public final class m2q {

    @SuppressLint({"StaticFieldLeak"})
    public static Context a = null;
    public static boolean b = false;

    public static Context a() {
        return a;
    }

    public static boolean b() {
        return b;
    }

    public static void c(Context context) {
        a = context;
        b = true;
    }
}
