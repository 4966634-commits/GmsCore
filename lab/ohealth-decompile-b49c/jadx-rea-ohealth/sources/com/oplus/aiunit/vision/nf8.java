package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* loaded from: classes8.dex */
public class nf8 {
    public static PackageInfo a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                return context.getPackageManager().getPackageInfo(str, 1);
            } catch (PackageManager.NameNotFoundException unused) {
                f2b.g("GlobalClockVersionUtils", "not this package");
            }
        }
        return null;
    }

    public static boolean b(Context context) {
        boolean z = a(context, "com.coloros.alarmclock") != null;
        if (!z) {
            z = a(context, "com.oneplus.deskclock") != null;
        }
        f2b.o("GlobalClockVersionUtils", "isClockInstalled --> " + z);
        return z;
    }

    public static boolean c(Context context) {
        int i;
        PackageInfo packageInfoA = a(context, "com.coloros.alarmclock");
        if (packageInfoA == null) {
            packageInfoA = a(context, "com.oneplus.deskclock");
            f2b.o("GlobalClockVersionUtils", "try get oneplus clock version");
            i = 14004010;
        } else {
            i = 7003000;
        }
        if (packageInfoA == null) {
            f2b.o("GlobalClockVersionUtils", "packageInfo is null");
            return false;
        }
        f2b.o("GlobalClockVersionUtils", "packageInfo versionCode is " + packageInfoA.versionCode);
        return packageInfoA.versionCode >= i;
    }
}
