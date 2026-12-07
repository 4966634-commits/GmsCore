package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import android.util.Log;

/* loaded from: classes6.dex */
public class fbq {
    public static boolean a = false;
    public static boolean b = false;

    public static Context a(Context context) {
        return (context == null || context.getApplicationContext() == null) ? context : context.getApplicationContext();
    }

    public static boolean b() {
        if (!a) {
            Log.e("IDHelper", "1001");
            return false;
        }
        if (!b) {
            Log.e("IDHelper", "1002");
            return false;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return true;
        }
        Log.e("IDHelper", "1003");
        return false;
    }
}
