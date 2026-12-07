package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class pg {
    public static boolean a(float f) {
        AcLogUtil.e("AcOpenScreenUtil", "widthDp :" + f);
        return f < 600.0f;
    }

    public static int[] b(@NotNull Context context) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i;
        int i2;
        int i3;
        int iIntValue = 0;
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            int i4 = displayMetrics.widthPixels;
            try {
                iIntValue = displayMetrics.heightPixels;
                int iIntValue2 = ((Integer) Display.class.getMethod("getRawWidth", null).invoke(defaultDisplay, null)).intValue();
                try {
                    iIntValue = ((Integer) Display.class.getMethod("getRawHeight", null).invoke(defaultDisplay, null)).intValue();
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    Display.class.getMethod("getRealSize", Point.class).invoke(defaultDisplay, point);
                    i3 = point.x;
                    try {
                        i2 = point.y;
                    } catch (Exception e) {
                        e = e;
                        iIntValue = i3;
                        i = iIntValue;
                        AcLogUtil.e("AcOpenScreenUtil", e.getMessage());
                        i2 = i;
                        i3 = iIntValue;
                        return new int[]{i3, i2};
                    }
                } catch (Exception e2) {
                    e = e2;
                    i = iIntValue;
                    iIntValue = iIntValue2;
                }
            } catch (Exception e3) {
                e = e3;
                i = iIntValue;
                iIntValue = i4;
            }
        } catch (Exception e4) {
            e = e4;
            i = 0;
        }
        return new int[]{i3, i2};
    }

    public static boolean c(@NotNull Context context, int i) {
        if (context == null) {
            return true;
        }
        if (i >= 0) {
            return a(i / context.getResources().getDisplayMetrics().density);
        }
        AcLogUtil.e("AcOpenScreenUtil", "width :" + i + " and Build.VERSION.SDK_INT:" + Build.VERSION.SDK_INT);
        return true;
    }

    public static void d(Activity activity) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AcLogUtil.i("AcOpenScreenUtil", "getRealScreenSize,0=" + b(activity)[0] + ",1=" + b(activity)[1]);
        int[] iArrB = b(activity);
        if (c(activity, Math.min(iArrB[0], iArrB[1]))) {
            activity.setRequestedOrientation(1);
        } else {
            activity.setRequestedOrientation(2);
        }
    }
}
