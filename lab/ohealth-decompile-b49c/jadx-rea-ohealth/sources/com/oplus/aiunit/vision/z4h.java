package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;

/* loaded from: classes12.dex */
public class z4h {
    public static String a(Context context) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return n6a.f().e(context);
        }
        x1b.b("cannot run on main thread");
        return null;
    }
}
