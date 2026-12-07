package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;

/* loaded from: classes8.dex */
public abstract class wc7 {
    public static volatile wc7 a;

    @Nullable
    public static wc7 b() {
        return a;
    }

    public static void d(wc7 wc7Var) {
        a = wc7Var;
    }

    public abstract void a(String str, String str2);

    public abstract void c(String str, String str2);

    public abstract void e(String str, String str2);
}
