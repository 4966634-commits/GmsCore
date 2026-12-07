package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import androidx.core.content.pm.PackageInfoCompat;
import java.util.List;

/* loaded from: classes8.dex */
public class ml0 {
    public static Boolean a;

    public static void a(Context context, Button button, boolean z) {
        if (z) {
            button.setEnabled(true);
            button.setTextColor(context.getResources().getColor(com.heytap.health.base.R$color.lib_base_action_bar_color));
            return;
        }
        button.setEnabled(false);
        if (o(context)) {
            button.setTextColor(context.getResources().getColor(com.heytap.health.base.R$color.lib_base_grey));
        } else {
            button.setTextColor(context.getResources().getColor(com.heytap.health.base.R$color.lib_base_color_text_disable));
        }
    }

    public static boolean b(Context context, String str) {
        if (context == null) {
            return false;
        }
        return u(context.getPackageManager(), str);
    }

    public static boolean c(String str) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            packageInfo = jf8.a().getPackageManager().getPackageInfo(str, 0);
        } catch (Exception unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            f2b.v("AppUtil", "[getAppName]--> packageName is null or empty");
            return "";
        }
        try {
            PackageManager packageManager = jf8.a().getPackageManager();
            return packageManager.getApplicationLabel(packageManager.getApplicationInfo(str, 128)).toString();
        } catch (Exception e) {
            f2b.g("AppUtil", "[getAppName] e: " + e.getMessage());
            return "";
        }
    }

    public static Integer e() {
        float f = Settings.Global.getFloat(jf8.a().getContentResolver(), "DarkMode_BackgroundMaxL", -1.0f);
        f2b.c("AppUtil", "getDarkModeConfig() value = " + f);
        if (f == 0.0f) {
            return 0;
        }
        if (f == 8.0f) {
            return 1;
        }
        return f == 20.0f ? 2 : null;
    }

    public static int f(Context context, String str) {
        try {
            return (int) PackageInfoCompat.getLongVersionCode(context.getPackageManager().getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e) {
            f2b.g("AppUtil", "getPackageCode e: " + e.getMessage());
            return 0;
        }
    }

    public static int g() {
        return tg0.e;
    }

    public static String h() {
        return tg0.d;
    }

    public static boolean i() {
        Context contextA = jf8.a();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) contextA.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(contextA.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j() {
        return tg0.c.equals("debug");
    }

    public static boolean k() {
        return j();
    }

    public static boolean l() {
        if (a == null) {
            a = Boolean.valueOf((jf8.a().getApplicationInfo().flags & 2) != 0);
        }
        return a.booleanValue();
    }

    public static boolean m() {
        return tg0.c.equals("google");
    }

    public static boolean n() {
        return !tg0.c.equals("release");
    }

    public static boolean o(Context context) {
        if (context instanceof Application) {
            context = bt.j().l();
        }
        if (context == null) {
            return false;
        }
        Configuration configuration = context.getResources().getConfiguration();
        int i = configuration.uiMode & 48;
        f2b.c("AppUtil", "isNightMode | uiMode=" + configuration.uiMode);
        return 32 == i;
    }

    public static boolean p() {
        return tg0.c.equals("release");
    }

    public static boolean q() {
        PowerManager powerManager = (PowerManager) v9k.a().getSystemService("power");
        if (powerManager != null) {
            return powerManager.isPowerSaveMode();
        }
        return false;
    }

    public static boolean r() {
        if (Build.VERSION.SDK_INT >= 31) {
            return jf8.a().getApplicationInfo().isProfileable();
        }
        return false;
    }

    public static boolean s() {
        String str = tg0.c;
        return str.equals("release") || str.equals("releaseT") || str.equals("google") || str.equals("releaseD");
    }

    public static boolean t() {
        return tg0.c.equals("prerelease");
    }

    public static boolean u(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        if (packageManager == null) {
            return false;
        }
        try {
            f2b.c("AppUtil", "testPackageInfo() called " + packageManager.getPackageInfo(str, 16384));
            return true;
        } catch (Exception e) {
            f2b.c("AppUtil", "testPackageInfo() called " + e);
            return false;
        }
    }

    public static void v(View view, boolean z) {
        if (view != null) {
            view.setForceDarkAllowed(z);
        }
    }

    public static boolean w() {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            f2b.v("AppUtil", "android os version < android 14(34) " + i);
            return false;
        }
        try {
            String str = jf8.b().getPackageManager().getPackageInfo("com.heytap.accessory", 0).versionName;
            f2b.o("AppUtil", "useSystemOafCheck, systemOAFVersion:" + str);
            return "14".compareTo(str) < 0;
        } catch (Exception e) {
            f2b.g("AppUtil", "useSystemOafCheck, error:" + e.getMessage());
            return false;
        }
    }
}
