package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.util.AcLogUtil;

/* loaded from: classes11.dex */
public class g9 {
    public static String a(Context context) {
        return context.getPackageName();
    }

    public static int b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Exception e) {
            AcLogUtil.e("AcApkInfoHelper", "getVersionCode " + e.getMessage());
            return 0;
        }
    }

    public static String c(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception e) {
            AcLogUtil.e("AcApkInfoHelper", "getVersionName " + e.getMessage());
            return "0";
        }
    }
}
