package com.oplus.aiunit.vision;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Process;

/* loaded from: classes11.dex */
public final class b4e {
    public static Drawable a(String str) {
        try {
            return jf8.a().getPackageManager().getApplicationIcon(str);
        } catch (Exception e) {
            jd6.b("PackageUtil", e.toString());
            return jf8.a().getDrawable(com.heytap.health.sleep.R$drawable.health_sleep_bg_app_icon);
        }
    }

    public static String b(String str) {
        try {
            PackageManager packageManager = jf8.a().getPackageManager();
            return packageManager.getPackageInfo(str, 0).applicationInfo.loadLabel(packageManager).toString();
        } catch (Exception e) {
            jd6.b("PackageUtil", e.toString());
            return "";
        }
    }

    public static long c() {
        long jQ = hnh.m("health_share_preference_disturb").q("disturb_authorize_time");
        if (jQ == -1) {
            jQ = hnh.l().q("disturb_authorize_time");
            if (jQ != -1) {
                hnh.m("health_share_preference_disturb").A("disturb_authorize_time", jQ);
            }
        }
        return jQ;
    }

    public static int d() {
        try {
            int iStartOpNoThrow = ((AppOpsManager) jf8.a().getSystemService("appops")).startOpNoThrow("android:get_usage_stats", Process.myUid(), jf8.a().getPackageName());
            jd6.c("PackageUtil", "getUsageStatsPermissionMode mode = " + iStartOpNoThrow);
            return iStartOpNoThrow;
        } catch (Exception e) {
            jd6.b("PackageUtil", e.toString());
            return 3;
        }
    }

    public static void e(Context context) {
        try {
            Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
            intent.setFlags(268435456);
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            context.startActivity(intent);
        } catch (Exception e) {
            jd6.b("PackageUtil", e.toString());
            f(context);
        }
    }

    public static void f(Context context) {
        try {
            Intent intent = new Intent("android.settings.USAGE_ACCESS_SETTINGS");
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            jd6.b("PackageUtil", e.toString());
        }
    }

    public static boolean g() {
        boolean z = d() == 0;
        if (z && c() == -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jd6.c("PackageUtil", "authorize time = " + jCurrentTimeMillis);
            hnh.m("health_share_preference_disturb").A("disturb_authorize_time", jCurrentTimeMillis);
        }
        return z;
    }

    public static boolean h(String str) {
        jd6.c("PackageUtil", "isSystemAppEnable action : " + str + ", size = " + jf8.a().getPackageManager().queryIntentActivities(new Intent(str), 65536).size());
        return !r0.isEmpty();
    }

    public static boolean i() {
        return h("android.settings.USAGE_ACCESS_SETTINGS");
    }
}
