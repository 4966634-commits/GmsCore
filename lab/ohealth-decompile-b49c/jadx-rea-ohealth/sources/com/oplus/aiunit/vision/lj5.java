package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowManager;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.slot.picture.DupInputSlot;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class lj5 {
    public static int a = -1;
    public static final boolean b;
    public static final String c;

    static {
        String str = Build.BRAND;
        b = str.toLowerCase().contains("huawei") || str.toLowerCase().contains("honor") || str.toLowerCase().contains("zte") || str.toLowerCase().contains("Unihertz");
        c = str.toLowerCase();
    }

    public static Resources a(Activity activity) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Resources resources = activity.getResources();
        Configuration configuration = resources.getConfiguration();
        int iE = oth.e(activity);
        int iB = b();
        boolean zE = e(iE, configuration, activity, iB);
        f2b.o("DensityUtils", "[disabledDisplayDpiChange] curDensity: " + configuration.densityDpi + ", defaultDensity: " + iB + ", displayWidth: " + iE);
        if (zE) {
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        return resources;
    }

    public static int b() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            if (a == -1) {
                Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
                Method method = cls.getMethod("getWindowManagerService", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(cls, null);
                Method method2 = objInvoke.getClass().getMethod("getInitialDisplayDensity", Integer.TYPE);
                method2.setAccessible(true);
                a = ((Integer) method2.invoke(objInvoke, 0)).intValue();
            }
            return a;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static boolean c(Activity activity) {
        if (activity != null && activity.getWindow() != null) {
            try {
                WindowManager windowManager = activity.getWindowManager();
                if (windowManager == null) {
                    return false;
                }
                Point point = new Point();
                int i = Build.VERSION.SDK_INT;
                if (i >= 30) {
                    Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
                    point.x = bounds.width();
                    point.y = bounds.height();
                } else {
                    windowManager.getDefaultDisplay().getSize(point);
                }
                int i2 = point.x;
                int i3 = point.y;
                Point point2 = new Point();
                if (i >= 30) {
                    Rect bounds2 = windowManager.getMaximumWindowMetrics().getBounds();
                    point2.x = bounds2.width();
                    point2.y = bounds2.height();
                } else {
                    windowManager.getDefaultDisplay().getRealSize(point2);
                }
                int i4 = point2.x;
                int i5 = point2.y;
                if (i4 > 0 && i5 > 0) {
                    if (Math.min(i2 / i4, i3 / i5) < 0.9f) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean d(Activity activity) {
        if (activity == null) {
            return false;
        }
        try {
            return Build.BRAND.toLowerCase().contains("honor") ? c(activity) : activity.isInMultiWindowMode();
        } catch (Exception e) {
            f2b.v("DensityAdaptUtils", "isInMultiWindowMode() failed, use fallback method: " + e.getMessage());
            return c(activity);
        }
    }

    public static boolean e(int i, Configuration configuration, Activity activity, int i2) {
        boolean z;
        boolean z2;
        f2b.o("DensityAdaptUtils", "isNeedUpdateDensity() displayWidth: " + i + ", defaultDensity: " + i2);
        if (configuration.fontScale != 1.0f) {
            configuration.fontScale = 1.0f;
            z = true;
        } else {
            z = false;
        }
        int i3 = configuration.densityDpi;
        if (i <= 720 || ((z2 = b) && i <= 896)) {
            if (i3 != 320) {
                configuration.densityDpi = y6a.PRIORITY_HIGH_20;
                z = true;
            }
        } else if (i <= 1120 || (z2 && i <= 1223)) {
            if (i3 != 480) {
                configuration.densityDpi = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;
                z = true;
            }
        } else if (i <= 1280) {
            if (i3 != 520) {
                configuration.densityDpi = ScreenMirrorSportProto.DataType.DETAIL_AVG_ROTATIONS_PER_MINUTE_VALUE;
                z = true;
            }
        } else if (i <= 1440 || (z2 && i <= 1344)) {
            if (i3 != 640) {
                configuration.densityDpi = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_HEIGHT;
                z = true;
            }
        } else if (i <= 1644 && c.contains("sony") && i3 != 480) {
            configuration.densityDpi = DupInputSlot.DupOptions.DEFAULT_COMPRESS_TARGET_WIDTH;
            z = true;
        }
        if (!d(activity)) {
            return z;
        }
        configuration.densityDpi = i2;
        return true;
    }
}
