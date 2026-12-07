package com.oplus.aiunit.vision;

import android.app.UiModeManager;
import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class kxn {
    public static String a;

    public static String a(Context context) {
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            e("Watch");
        } else if (d(context)) {
            e("tv");
        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.pc")) {
            e("pc");
        } else if (c(context)) {
            e("pad");
        } else if (b()) {
            e("foldPhone");
        } else {
            e("Mobile");
        }
        return a;
    }

    public static boolean b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Method method = cls.getMethod("getInstance", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(cls, null);
            Method method2 = cls.getMethod("hasFeature", String.class);
            method2.setAccessible(true);
            return ((Boolean) method2.invoke(cls.cast(objInvoke), "oplus.hardware.type.fold")).booleanValue();
        } catch (Exception e) {
            lm.c("UCDeviceTypeFactory", e.toString());
            return false;
        }
    }

    public static boolean c(Context context) {
        String strA = rim.a("ro.build.characteristics", "");
        if (strA == null || strA.isEmpty()) {
            return false;
        }
        return strA.contains("tablet");
    }

    public static boolean d(Context context) {
        try {
            return ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 4;
        } catch (Exception e) {
            lm.c("UCDeviceTypeFactory", e.toString());
            return false;
        }
    }

    public static void e(String str) {
        a = str;
    }
}
