package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;

/* loaded from: classes8.dex */
public class jf8 {
    public static volatile Context a;

    public static Context a() {
        return a;
    }

    public static Application b() {
        return (Application) a;
    }

    public static void c(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("context is null");
        }
        a = context;
    }
}
