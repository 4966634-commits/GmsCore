package com.oplus.aiunit.vision;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;

/* loaded from: classes12.dex */
public class nb8 {
    public static Boolean a;

    public static boolean a(ModuleInfo moduleInfo, ModuleInfo moduleInfo2) {
        if (moduleInfo == null || moduleInfo2 == null) {
            return false;
        }
        return moduleInfo.equals(moduleInfo2);
    }

    public static boolean b() throws PackageManager.NameNotFoundException {
        if (!l9o.b()) {
            return false;
        }
        if (a == null) {
            try {
                a = Boolean.TRUE;
            } catch (Exception unused) {
                a = Boolean.FALSE;
                return false;
            }
        }
        if (!a.booleanValue()) {
            r6p.d("GMSUtils", "WearableOptionsClass not find");
            return false;
        }
        try {
            ApplicationInfo applicationInfo = jf8.a().getPackageManager().getApplicationInfo("com.google.android.gms", 0);
            boolean z = applicationInfo != null && applicationInfo.enabled;
            if (!z) {
                r6p.d("GMSUtils", "gms disable");
            }
            return z;
        } catch (PackageManager.NameNotFoundException e) {
            r6p.k("GMSUtils", "getPackageManager: failed " + e);
            return false;
        }
    }
}
