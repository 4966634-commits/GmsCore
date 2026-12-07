package com.heytap.accessory.pair.utils;

import android.content.Context;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;

/* loaded from: classes8.dex */
public class PlatformUtils {
    public static final String SECURITY_PREFS = "fast_pair_sdk_preferences";

    public static Context getDefaultStorageContext() {
        return jf8.a().createDeviceProtectedStorageContext();
    }

    public static hnh getPrivateSharedPreferences() {
        return hnh.m(SECURITY_PREFS);
    }
}
