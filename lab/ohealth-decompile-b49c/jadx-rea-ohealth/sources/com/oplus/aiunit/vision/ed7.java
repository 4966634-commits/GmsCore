package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* loaded from: classes8.dex */
public class ed7 {
    public static String[] a(int i) {
        return jf8.a().getResources().getStringArray(i);
    }

    public static int b(int i) {
        return jf8.a().getResources().getDimensionPixelSize(i);
    }

    public static String c(int i) {
        return jf8.a().getString(i);
    }

    public static String d(String str) {
        return c(jf8.a().getResources().getIdentifier(str, TypedValues.Custom.S_STRING, jf8.a().getPackageName()));
    }
}
