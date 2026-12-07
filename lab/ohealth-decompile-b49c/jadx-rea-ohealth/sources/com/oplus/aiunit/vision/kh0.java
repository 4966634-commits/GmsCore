package com.oplus.aiunit.vision;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import com.oplus.content.OplusFeatureConfigManager;

/* loaded from: classes9.dex */
public class kh0 {
    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature("oplus.hardware.type.fold");
        } catch (Error | Exception e) {
            Log.d("AppFeatureUtil", "Load feature_fold failed : " + e.getMessage());
            return false;
        }
    }

    public static boolean b(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", 0) == 0;
    }

    public static boolean c(Context context) {
        return a(context) && b(context);
    }
}
