package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.content.Context;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class f4e {
    public static String a(Context context, int i) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return "";
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = activityManager.getRunningAppProcesses().iterator();
        while (it.hasNext()) {
            ActivityManager.RunningAppProcessInfo next = it.next();
            try {
            } catch (Exception e) {
                s2b.d("Epona->PackageUtils", "get processName form running app processes exception %s", e.getMessage());
            }
            if (next.pid == i) {
                return c(next);
            }
            continue;
        }
        return "";
    }

    public static String b(int i, int i2) {
        Context contextG = az6.g();
        if (contextG == null) {
            return "";
        }
        String[] packagesForUid = contextG.getPackageManager().getPackagesForUid(i);
        return (packagesForUid == null || packagesForUid.length != 1) ? a(contextG, i2) : packagesForUid[0];
    }

    public static String c(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        String[] strArr = runningAppProcessInfo.pkgList;
        if (strArr != null && strArr.length != 0) {
            return strArr[0];
        }
        String str = runningAppProcessInfo.processName;
        return str.contains(":") ? str.substring(0, str.indexOf(":")) : str;
    }
}
