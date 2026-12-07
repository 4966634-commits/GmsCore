package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class ll0 {
    public static String b = "";
    public static int c;
    public static final String[] j;
    public static final Set<String> k;
    public static final Object a = new Object();
    public static Long d = 0L;
    public static String e = "";
    public static Context f = null;
    public static Context g = null;
    public static String h = null;
    public static String i = "HLog_AppUtil";
    public static int[] l = {82, 95};
    public static int[] m = {88, 95};
    public static int n = 1001;
    public static boolean o = false;

    static {
        String[] strArr = {"DZ", "EG", "AE", "BH", "OM", "QA", "KE", "MA", "TN", "SA", "NG", "UA", "AU", "NZ", "JP", "TW", "SG", "TH", "MY", "KH", "PH", "PK", "LK", "BD", "NP", "MM", "HK", "LK", "ZA", "NP", "KZ", "MX", "PE", "CL", "VN", "ID"};
        j = strArr;
        k = new HashSet(Arrays.asList(strArr));
    }

    public static void A(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (!str.contains("-")) {
                if (str.contains(".")) {
                    String strReplace = str.replace(".", "");
                    if (TextUtils.isEmpty(strReplace) || strReplace.length() <= 0) {
                        return;
                    }
                    d = Long.valueOf(Long.parseLong(strReplace));
                    return;
                }
                return;
            }
            String[] strArrSplit = str.split("-");
            if (strArrSplit.length <= 0 || (str2 = strArrSplit[0]) == null || str2.length() <= 0 || !strArrSplit[0].contains(".")) {
                return;
            }
            String strReplace2 = strArrSplit[0].replace(".", "");
            if (TextUtils.isEmpty(strReplace2) || strReplace2.length() <= 0) {
                return;
            }
            d = Long.valueOf(Long.parseLong(strReplace2));
        } catch (Throwable unused) {
        }
    }

    public static boolean B(Context context, String str) {
        if (context == null) {
            Log.e(i, "verifyPermission: context is null");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            Log.e(i, "verifyPermission: permission is empty");
            return false;
        }
        try {
            if (context.checkCallingPermission(str) == 0) {
                Log.d(i, "verifyPermission: caller has permission: " + str);
                return true;
            }
            Log.e(i, "verifyPermission: caller does not have permission: " + str);
            return false;
        } catch (SecurityException e2) {
            Log.e(i, "verifyPermission: SecurityException when checking permission: " + str, e2);
            return false;
        } catch (Throwable th) {
            Log.e(i, "verifyPermission: exception occurred", th);
            return false;
        }
    }

    public static boolean C(Context context) {
        if (context == null) {
            Log.e(i, "verifySystemApp: context is null");
            return false;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.e(i, "verifySystemApp: PackageManager is null");
                return false;
            }
            int callingUid = Binder.getCallingUid();
            String[] packagesForUid = packageManager.getPackagesForUid(callingUid);
            if (packagesForUid != null && packagesForUid.length != 0) {
                for (String str : packagesForUid) {
                    try {
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                        if (applicationInfo == null) {
                            return false;
                        }
                        int i2 = applicationInfo.flags;
                        if ((i2 & 1) == 0 && (i2 & 128) == 0) {
                            Log.e(i, "verifySystemApp: caller is not a system app: " + str);
                            return false;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        Log.w(i, "verifySystemApp: package not found: " + str);
                        return false;
                    }
                }
                Log.d(i, "verifySystemApp: caller is system app. packages: " + Arrays.toString(packagesForUid));
                return true;
            }
            Log.e(i, "verifySystemApp: no packages found for uid: " + callingUid);
            return false;
        } catch (Throwable th) {
            Log.e(i, "verifySystemApp: exception occurred", th);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a() throws ClassNotFoundException {
        String country;
        String strF = h66.f();
        if (TextUtils.isEmpty(strF) || !strF.trim().equalsIgnoreCase(fz6.h)) {
            String strN = n("persist.sys.oplus.region", "");
            if (TextUtils.isEmpty(strN)) {
                strN = n("persist.sys." + fz6.c + ".region", "");
            }
            String str = TextUtils.isEmpty(strN) ? "" : strN;
            if ("oc".equalsIgnoreCase(str)) {
                PackageManager packageManager = b().getPackageManager();
                StringBuilder sb = new StringBuilder();
                sb.append(fz6.c);
                sb.append(".version.exp");
                String strG = !packageManager.hasSystemFeature(sb.toString()) ? g() : str;
                Log.d(i, "reloadRegionValue mRegion = " + strG + " tempRegion = " + strN);
                country = strG;
            }
        } else {
            country = n("persist.sys.oplus.region", "");
            if (country.isEmpty()) {
                country = n("persist.sys.oem.region", g());
                if ("OverSeas".equalsIgnoreCase(country)) {
                    country = b().getResources().getConfiguration().locale.getCountry();
                    if (g().equalsIgnoreCase(country)) {
                        country = "OC";
                    }
                }
            }
        }
        if (TextUtils.isEmpty(country)) {
            country = b().getResources().getConfiguration().locale.getCountry();
            if (g().equalsIgnoreCase(country)) {
                country = g();
            }
            if (TextUtils.isEmpty(country)) {
                country = g();
            }
            Log.d(i, "autoRegionValue = " + country);
        }
        return country;
    }

    public static Context b() {
        return f;
    }

    public static Context c() {
        return g;
    }

    public static int d() {
        try {
            Context context = f;
            if (context != null) {
                return context.getApplicationInfo().uid;
            }
            return 0;
        } catch (Throwable th) {
            Log.e(i, "getAppUid : " + th.toString());
            return 0;
        }
    }

    public static int e(Context context) {
        if (-1 == c && context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    c = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                }
            } catch (Throwable th) {
                Log.e(i, "getAppVersionCode : " + th.toString());
            }
        }
        return c;
    }

    public static String f(Context context) {
        if (TextUtils.isEmpty(e) && context != null) {
            try {
                e = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e2) {
                Log.e(i, "getAppVersionName : " + e2.toString());
            }
        }
        return e;
    }

    public static String g() {
        return ipl.b(l);
    }

    public static String h() {
        return ipl.b(m);
    }

    public static boolean i() {
        boolean z = Boolean.parseBoolean(n("persist.sys.assert.panic", "false"));
        boolean z2 = Boolean.parseBoolean(n("persist.sys.assert.enable", "false"));
        if (z || z2) {
            o = true;
            return true;
        }
        o = false;
        return false;
    }

    public static String j(Context context) {
        try {
            String strV = v(b());
            String packageName = context.getPackageName();
            if (TextUtils.isEmpty(strV) || strV.equals(packageName)) {
                return "main";
            }
            int iIndexOf = strV.indexOf(":");
            if (iIndexOf <= 0 || iIndexOf >= strV.length() - 1) {
                return strV.replace('.', '_');
            }
            String strSubstring = strV.substring(iIndexOf + 1);
            int iLastIndexOf = strSubstring.lastIndexOf(":");
            if (iLastIndexOf > 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            int iIndexOf2 = strSubstring.indexOf(".");
            if (iIndexOf2 > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf2);
            }
            if (!strSubstring.isEmpty()) {
                strV = strSubstring;
            }
            return strV.replace('.', '_');
        } catch (Exception unused) {
            return "main";
        }
    }

    public static String k(Context context) {
        return context != null ? context.getPackageName() : "";
    }

    public static String l() throws ClassNotFoundException {
        if (TextUtils.isEmpty(h)) {
            w();
        }
        if (i()) {
            Log.d("HLog", ipl.a("getRegion = " + h));
        }
        return h;
    }

    public static long m() {
        return d.longValue();
    }

    public static String n(String str, String str2) {
        return (String) zqg.c(zqg.a("android.os.SystemProperties"), "get", new Class[]{String.class, String.class}, new Object[]{str, str2});
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return h().equalsIgnoreCase(str);
    }

    public static boolean p() {
        return o;
    }

    public static boolean q() {
        return !g().equalsIgnoreCase(l());
    }

    public static boolean r(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !g().equalsIgnoreCase(str);
    }

    public static boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return k.contains(str.toUpperCase());
    }

    public static boolean t() {
        return d() < n;
    }

    public static String u(Context context) {
        String str = b;
        if (str != null) {
            return str;
        }
        synchronized (a) {
            try {
                String str2 = b;
                if (str2 != null) {
                    return str2;
                }
                if (context == null) {
                    return str2;
                }
                String strV = v(context);
                b = strV;
                return strV;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String v(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        Iterator<ActivityManager.RunningAppProcessInfo> it = (runningAppProcesses == null || runningAppProcesses.isEmpty()) ? null : runningAppProcesses.iterator();
        if (it == null) {
            return null;
        }
        while (it.hasNext()) {
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next != null && next.pid == Process.myPid()) {
                return next.processName;
            }
        }
        return null;
    }

    public static void w() throws ClassNotFoundException {
        String strF = h66.f();
        if (TextUtils.isEmpty(strF) || !strF.trim().equalsIgnoreCase(fz6.h)) {
            String strN = n("persist.sys.oplus.region", "");
            if (TextUtils.isEmpty(strN)) {
                strN = n("persist.sys." + fz6.c + ".region", "");
            }
            if (!TextUtils.isEmpty(strN)) {
                h = strN;
            }
            if ("oc".equalsIgnoreCase(h)) {
                if (!b().getPackageManager().hasSystemFeature(fz6.c + ".version.exp")) {
                    h = g();
                }
            }
            Log.d(i, "reloadRegionValue mRegion = " + h + " tempRegion = " + strN);
        } else {
            String strN2 = n("persist.sys.oplus.region", "");
            h = strN2;
            if (strN2.isEmpty()) {
                String strN3 = n("persist.sys.oem.region", g());
                h = strN3;
                if ("OverSeas".equalsIgnoreCase(strN3)) {
                    String country = b().getResources().getConfiguration().locale.getCountry();
                    if (g().equalsIgnoreCase(country)) {
                        h = "OC";
                    } else {
                        h = country;
                    }
                }
            }
        }
        if (TextUtils.isEmpty(h)) {
            String country2 = b().getResources().getConfiguration().locale.getCountry();
            if (g().equalsIgnoreCase(country2)) {
                h = g();
            } else {
                h = country2;
            }
            if (TextUtils.isEmpty(h)) {
                h = g();
            }
            Log.d(i, "reloadRegionValue 兜底mRegion = " + h);
        }
    }

    public static void x(Context context) {
        if (context != null) {
            if (context.getApplicationContext() != null) {
                f = context.getApplicationContext();
            } else if (context instanceof Application) {
                f = context;
            }
        }
    }

    public static void y(Context context) {
        g = context;
    }

    public static void z(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Log.d("HLog", ipl.a("set getRegion = " + str));
        h = str;
    }
}
