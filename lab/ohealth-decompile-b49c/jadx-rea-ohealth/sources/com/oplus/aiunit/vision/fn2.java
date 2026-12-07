package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;

/* loaded from: classes8.dex */
public class fn2 {
    public static PackageInfo a(Context context) {
        if (!TextUtils.isEmpty("com.coloros.calendar") && context != null) {
            try {
                return context.getPackageManager().getPackageInfo("com.coloros.calendar", 1);
            } catch (PackageManager.NameNotFoundException unused) {
                f2b.g("CalendarVersionUtils", "not this package");
            }
        }
        return null;
    }

    public static int b(Context context) {
        PackageInfo packageInfoA = a(context);
        if (packageInfoA == null) {
            return 0;
        }
        return packageInfoA.versionCode;
    }

    public static boolean c() {
        return b(jf8.a()) >= 7003000;
    }

    public static boolean d() {
        return b(jf8.a()) >= 7001000;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean e(Context context) throws PackageManager.NameNotFoundException {
        boolean z;
        ApplicationInfo applicationInfo;
        ApplicationInfo applicationInfo2;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo("com.coloros.calendar", 128);
            applicationInfo2 = context.getPackageManager().getApplicationInfo("com.android.providers.calendar", 128);
        } catch (Exception e) {
            f2b.g("CalendarVersionUtils", "isMigratedVersion error " + e.getMessage());
        }
        if (!applicationInfo.metaData.getBoolean("mergeVersion") || !applicationInfo2.metaData.getBoolean("mergeVersion")) {
            z = false;
        } else if (Settings.System.getInt(context.getContentResolver(), "key_calendar_migration", 0) == 1) {
            z = true;
        }
        boolean z2 = xim.o() >= 27;
        f2b.o("CalendarVersionUtils", "isMigratedVersion " + z + "isAbove13_1 " + z2);
        return z && z2;
    }
}
