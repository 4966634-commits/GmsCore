package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;

/* loaded from: classes8.dex */
public class f0b {
    public static boolean a(Context context) {
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0;
        } catch (Settings.SettingNotFoundException e) {
            f2b.g("LocationServiceHelper", "isLocationEnabled error: " + e.getMessage());
            return false;
        }
    }
}
