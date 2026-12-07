package com.heytap.accessory.pair.utils;

import android.content.Context;
import com.oplus.aiunit.vision.jf8;

/* loaded from: classes8.dex */
public class ContextUtils {
    private static Context sContext;

    public static Context createDeviceProtectedStorageContextCompat() {
        return sContext.createDeviceProtectedStorageContext();
    }

    public static Context getContext() {
        return jf8.a();
    }

    public static void setContext(Context context) {
        sContext = context;
    }
}
