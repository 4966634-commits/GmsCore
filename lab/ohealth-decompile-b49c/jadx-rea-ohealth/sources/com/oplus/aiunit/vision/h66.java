package com.oplus.aiunit.vision;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.wearable.support.watchface.common.Constants;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class h66 {
    public static String a = "";
    public static String b = null;
    public static int c = -1;
    public static long d = 600000;

    public static int a() {
        int iIntValue;
        String str;
        String str2;
        int i = c;
        if (i >= 0) {
            return i;
        }
        try {
            if (Build.VERSION.SDK_INT > 29) {
                str = "com.oplus.os.OplusBuild";
                str2 = "get" + fz6.o + "VERSION";
            } else {
                str = "com." + fz6.m + ".os." + fz6.n;
                str2 = "get" + fz6.i + "VERSION";
            }
            iIntValue = ((Integer) zqg.c(zqg.a(str), str2, null, null)).intValue();
        } catch (Exception e) {
            Log.e("DeviceUtil", "getBrandOSVersion : " + e.toString());
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            try {
                String strC = c();
                if (strC.startsWith("V1.4")) {
                    return 3;
                }
                if (strC.startsWith(Constants.HeyBuildVersion.V2_0)) {
                    return 4;
                }
                if (strC.startsWith("V2.1")) {
                    return 5;
                }
            } catch (Exception e2) {
                Log.e("DeviceUtil", "getBrandOSVersion : " + e2.toString());
            }
        }
        c = iIntValue;
        return iIntValue;
    }

    public static String b() {
        return Build.BRAND;
    }

    public static String c() {
        return (i() || k()) ? d() : j() ? rz1.c() : "UNKNOWN";
    }

    public static String d() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        if (TextUtils.isEmpty(a)) {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Method method = cls.getMethod("get", String.class, String.class);
                String str = (String) method.invoke(cls, "ro.build.version.oplusrom", "0");
                a = str;
                if (str.isEmpty() || a.equals("0")) {
                    a = (String) method.invoke(cls, "ro.build.version." + fz6.c + DBTableConstants.UserBoundDeviceTable.ROM, "0");
                }
            } catch (Exception e) {
                Log.e("DeviceUtil", "getMobileRomVersionOld : " + e.toString());
            }
        }
        return a;
    }

    public static String e() {
        return String.valueOf((i() || k()) ? a() : j() ? rz1.b() : -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f() throws ClassNotFoundException {
        String strG;
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        String strB = b();
        if (fz6.b.equalsIgnoreCase(strB)) {
            strG = g();
            if (!fz6.e.equalsIgnoreCase(strG)) {
                strG = strB;
            }
        } else if (!fz6.e.equalsIgnoreCase(strB)) {
            strG = fz6.g;
            if (!strG.equalsIgnoreCase(strB)) {
                try {
                } catch (Throwable th) {
                    Log.e("DeviceUtil", "getPhoneBrand : " + th.toString());
                }
                if (!ll0.b().getPackageManager().hasSystemFeature("com." + fz6.h + ".mobilephone")) {
                    strG = null;
                }
            }
        }
        if (!TextUtils.isEmpty(strG)) {
            strB = strG;
        }
        b = strB;
        return strB;
    }

    public static String g() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.product.brand.sub", "");
        } catch (Exception e) {
            Log.e("DeviceUtil", "getSubBrand : " + e.toString());
            return "";
        }
    }

    public static boolean h() {
        return SystemClock.elapsedRealtime() < d;
    }

    public static boolean i() {
        return fz6.b.equalsIgnoreCase(TextUtils.isEmpty(b) ? f() : b);
    }

    public static boolean j() {
        return fz6.g.equalsIgnoreCase(TextUtils.isEmpty(b) ? f() : b);
    }

    public static boolean k() {
        return fz6.e.equalsIgnoreCase(TextUtils.isEmpty(b) ? f() : b);
    }
}
