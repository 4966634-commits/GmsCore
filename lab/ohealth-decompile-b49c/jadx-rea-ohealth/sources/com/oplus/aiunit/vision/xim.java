package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.core.content.pm.PackageInfoCompat;
import androidx.core.text.TextUtilsCompat;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.sporthealth.blib.Consistents;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import java.util.UUID;

/* loaded from: classes8.dex */
public class xim {
    public static final String a = "OPPO";
    public static final String b = "OnePlus";
    public static final String c = "realme";
    public static String d;
    public static String e;
    public static String f;
    public static String g;

    public static boolean A() {
        return ActivityManager.isUserAMonkey();
    }

    public static boolean B() {
        return "motorola".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean C() {
        return b.equalsIgnoreCase(Build.BRAND);
    }

    public static boolean D() {
        return C() && !l5d.h();
    }

    public static boolean E() {
        return a("OPPO") && !l5d.g();
    }

    public static boolean F() {
        return l5d.k() || l5d.i(jf8.a()) || E();
    }

    public static boolean G() {
        return "google".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean H() {
        return TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public static boolean I() {
        return c.equalsIgnoreCase(Build.BRAND);
    }

    public static boolean J() {
        return "samsung".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean K() {
        return I() || E();
    }

    public static boolean L() {
        return "sony".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean a(String str) {
        String str2 = d;
        if (str2 != null) {
            return str2.equals(str);
        }
        String strA = mim.a("ro.miui.ui.version.name");
        e = strA;
        if (TextUtils.isEmpty(strA)) {
            String strA2 = mim.a("ro.build.version.emui");
            e = strA2;
            if (TextUtils.isEmpty(strA2)) {
                String strA3 = mim.a("ro.build.version.opporom");
                e = strA3;
                if (TextUtils.isEmpty(strA3)) {
                    String strA4 = mim.a("ro.vivo.os.version");
                    e = strA4;
                    if (TextUtils.isEmpty(strA4)) {
                        String strA5 = mim.a("ro.smartisan.version");
                        e = strA5;
                        if (TextUtils.isEmpty(strA5)) {
                            String str3 = Build.DISPLAY;
                            e = str3;
                            if (str3.toUpperCase().contains("FLYME")) {
                                d = "FLYME";
                            } else {
                                e = "unknown";
                                d = Build.MANUFACTURER.toUpperCase();
                            }
                        } else {
                            d = "SMARTISAN";
                        }
                    } else {
                        d = "VIVO";
                    }
                } else {
                    d = "OPPO";
                }
            } else {
                d = "EMUI";
            }
        } else {
            d = "MIUI";
        }
        return d.equals(str);
    }

    public static boolean b() {
        boolean zB = Build.VERSION.SDK_INT >= 33 ? PermissionsUtil.b(jf8.a(), "android.permission.POST_NOTIFICATIONS") : true;
        f2b.o("SystemUtils", "post notification permission is " + zB);
        return zB;
    }

    public static boolean c() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    public static boolean d() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i = 0; i < 10; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean e() {
        return "0".equals(m("ro.secure"));
    }

    public static boolean f() {
        return "1".equals(m("ro.debuggable"));
    }

    @SuppressLint({"HardwareIds"})
    public static String g() {
        if (TextUtils.isEmpty(f)) {
            f = h(i());
        }
        return f;
    }

    public static String h(String str) {
        if (str == null || str.isEmpty()) {
            return new String(new char[64]).replace("\u0000", "0");
        }
        return str + new String(new char[64 - str.length()]).replace("\u0000", "0");
    }

    @SuppressLint({"HardwareIds"})
    public static String i() {
        f2b.c("SystemUtils", "getAndroidId | androidId=" + g);
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        String string = Settings.Secure.getString(v9k.a().getContentResolver(), "android_id");
        g = string;
        return string;
    }

    public static String j() {
        return mim.a("ro.build.version.opporom");
    }

    public static String k() {
        String strReplace = new UUID(Build.DISPLAY.hashCode(), Build.MANUFACTURER.hashCode()).toString().replace("-", "");
        f2b.c("SystemUtils", "client:" + strReplace);
        return strReplace;
    }

    public static String l() {
        return mim.a("ro.build.version.ota");
    }

    @SuppressLint({"PrivateApi"})
    public static String m(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e2) {
            f2b.g("SystemUtils", "Unable to read prop " + str + Consistents.CONTACT_DOS + e2);
            return null;
        }
    }

    public static String n() {
        String strA = mim.a("ro.build.version.oplusrom");
        if (TextUtils.isEmpty(strA)) {
            strA = mim.a("ro.build.version.opporom");
            if (TextUtils.isEmpty(strA)) {
                strA = "V3.0.0";
            }
        }
        f2b.o("SystemUtils", "getRomVersion=" + strA);
        return strA;
    }

    @Deprecated
    public static int o() throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        int iP = p("com.oplus.os.OplusBuild", "getOplusOSVERSION");
        if (iP == 0) {
            iP = p("com.color.os.ColorBuild", "getColorOSVERSION");
        }
        f2b.o("SystemUtils", "[getRomVersionCode] --> romVersion=" + iP);
        return iP;
    }

    public static int p(String str, String str2) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName(str);
            Object objInvoke = cls.getDeclaredMethod(str2, null).invoke(cls, null);
            if (objInvoke != null) {
                return ((Integer) objInvoke).intValue();
            }
            f2b.v("SystemUtils", "[getRomVersionForClazz] --> method.invoke()=null");
            return 0;
        } catch (Exception e2) {
            f2b.g("SystemUtils", "[getRomVersionForClazz] --> clazzStr=" + str + "error=" + e2.getMessage());
            return 0;
        }
    }

    @SuppressLint({"HardwareIds"})
    public static String q() {
        f2b.c("SystemUtils", "getSN---oppo account sdk---start getSN");
        String strA = null;
        try {
            strA = mim.a("ro.serialno");
            f2b.c("SystemUtils", "getSN---oppo account sdk---SN:" + strA);
            return strA;
        } catch (Exception e2) {
            f2b.c("SystemUtils", "getSN---Exception:" + e2.toString());
            return strA;
        }
    }

    public static int r(Context context, String str) {
        try {
            return (int) PackageInfoCompat.getLongVersionCode(context.getPackageManager().getPackageInfo(str, 0));
        } catch (PackageManager.NameNotFoundException e2) {
            f2b.g("SystemUtils", "getVersionCode() exception = " + e2.getMessage());
            return 0;
        }
    }

    public static String s(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            f2b.g("SystemUtils", "getVersionName() exception = " + e2.getMessage());
            return "";
        }
    }

    public static boolean t() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean u(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) > 0;
    }

    public static boolean v() {
        boolean zC = c();
        boolean zD = d();
        boolean zE = e();
        boolean zF = f();
        f2b.c("SystemUtils", "isDeviceRooted | checkRootMethod1 is " + zC + ", checkRootMethod2 is " + zD + ", checkRootMethod3 is " + zE + ", checkRootMethod4 is " + zF);
        return zC || zD || zE || zF;
    }

    public static boolean w(Context context) {
        return context.getPackageManager().hasSystemFeature("oppo.version.exp");
    }

    public static boolean x() {
        return D() && "CN".equalsIgnoreCase(mim.a("ro.build.region")) && mim.a("ro.rom.version").startsWith("Hydrogen OS");
    }

    public static boolean y() {
        return o() >= 17;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean z() {
        boolean z;
        String str = Build.BRAND;
        if (!"xiaomi".equalsIgnoreCase(str)) {
            z = "Redmi".equalsIgnoreCase(str);
        }
        return z;
    }
}
