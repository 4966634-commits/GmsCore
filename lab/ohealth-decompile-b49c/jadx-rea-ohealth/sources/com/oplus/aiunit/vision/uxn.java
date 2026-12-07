package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import com.coui.appcompat.uiutil.AnimLevel;

/* loaded from: classes9.dex */
public class uxn {
    public static final AnimLevel a = AnimLevel.MID_END;
    public static int b = -1;

    public static float[] a(@ColorInt int i) {
        return new float[]{((i >> 16) & 255) / 255.0f, ((i >> 8) & 255) / 255.0f, (i & 255) / 255.0f, ((i >> 24) & 255) / 255.0f};
    }

    public static boolean b(AnimLevel animLevel) {
        if (b == -1) {
            b = g();
        }
        return b <= animLevel.getIntValue() && b != -1;
    }

    public static Activity c(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int d(Context context, float f) {
        return Math.round(f * context.getResources().getDisplayMetrics().density);
    }

    public static int e(MotionEvent motionEvent, int i) {
        return Math.min(Math.max(0, i), motionEvent.getPointerCount() - 1);
    }

    public static int f() {
        if (b == -1) {
            b = g();
        }
        return b;
    }

    public static int g() {
        try {
            String str = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str.trim());
        } catch (Exception e) {
            sd2.c("UIUtil", "getAnimLevelVersion e: " + e);
            return -1;
        }
    }

    public static ColorStateList h(Context context, int i) {
        return context.getResources().getColorStateList(i, context.getTheme());
    }

    public static final float i(float f, float f2, float f3) {
        return f + ((f2 - f) * f3);
    }

    public static int j(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int k(Context context) {
        return l(context).y;
    }

    public static Point l(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Point point = new Point();
        if (context != null && (windowManager = (WindowManager) context.getSystemService("window")) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            defaultDisplay.getRealSize(point);
        }
        return point;
    }

    public static int m(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static int n(Context context) {
        return l(context).x;
    }

    public static boolean o(View view) {
        return view.getLocalVisibleRect(new Rect()) && view.getVisibility() == 0 && view.isShown();
    }

    public static int p(Context context, int i) {
        return Math.round(i / context.getResources().getDisplayMetrics().density);
    }

    public static void q(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.forceHasOverlappingRendering(z);
    }

    public static void r(View view, int i, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                if (i == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i2;
                } else if (i == 1) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i2;
                } else if (i == 2) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
                } else if (i == 3) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i2;
                } else if (i == 4) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(i2);
                } else if (i == 5) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(i2);
                }
                view.setLayoutParams(layoutParams);
            }
        }
    }
}
