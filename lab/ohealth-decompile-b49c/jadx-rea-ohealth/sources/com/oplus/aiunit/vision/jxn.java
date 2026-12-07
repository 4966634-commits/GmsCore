package com.oplus.aiunit.vision;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes12.dex */
public class jxn {
    public static int a() throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName(ixn.a());
            return ((Integer) cls.getDeclaredMethod(ixn.h(), null).invoke(cls, null)).intValue();
        } catch (Exception e) {
            lm.c("UCDeviceInfoUtil", e.toString());
            return 0;
        }
    }

    public static String b() {
        String strA = rim.a(y0q.b("zg&j}adl&~mz{agf&gxd}{zge"), "");
        return "".equals(strA) ? rim.a(y0q.b("zg&j}adl&~mz{agf&gxxgzge"), "") : strA;
    }

    public static boolean c(@Nullable Context context) {
        if (context == null) {
            lm.f("UCDeviceInfoUtil", "getTalkBackState getTalkBackState context == null");
            return false;
        }
        if (Settings.Secure.getInt(context.getContentResolver(), "accessibility_enabled", 0) == 1) {
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList = ((AccessibilityManager) context.getSystemService("accessibility")).getEnabledAccessibilityServiceList(1);
            if (enabledAccessibilityServiceList.isEmpty()) {
                lm.f("UCDeviceInfoUtil", "getTalkBackState getTalkBackState accessibilityServices isEmpty");
                return false;
            }
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if ("com.google.android.marvin.talkback".equals(accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName) && "com.google.android.marvin.talkback.TalkBackService".equals(accessibilityServiceInfo.getResolveInfo().serviceInfo.name)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean d() {
        String strD = ixn.d();
        return strD.equalsIgnoreCase(Build.BRAND) || strD.equalsIgnoreCase(rim.a("ro.product.brand.sub", ixn.b()));
    }

    public static boolean e(Context context) {
        String strF = ixn.f();
        if (context.getPackageManager().hasSystemFeature(lxn.a())) {
            return true;
        }
        String str = Build.BRAND;
        return strF.equalsIgnoreCase(str) || "Kepler".equalsIgnoreCase(str);
    }
}
