package com.oplus.aiunit.vision;

import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class glo {
    public static final boolean a = true;
    public static String b;

    public static boolean a() throws ClassNotFoundException {
        try {
            Class.forName("com.oplus.inner.view.ViewWrapper");
            return true;
        } catch (Exception e) {
            Log.d("ViewNative", e.toString());
            return false;
        }
    }

    public static void b(View view, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String strG = a() ? "com.oplus.inner.view.ViewWrapper" : yb2.c().g();
        b = strG;
        try {
            if (a) {
                Class.forName(strG).getDeclaredMethod("setScrollXForColor", View.class, Integer.TYPE).invoke(null, view, Integer.valueOf(i));
                return;
            }
            Field declaredField = View.class.getDeclaredField("mScrollX");
            declaredField.setAccessible(true);
            declaredField.setInt(view, i);
        } catch (Exception e) {
            Log.d("ViewNative", e.toString());
        }
    }

    public static void c(View view, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String strG = a() ? "com.oplus.inner.view.ViewWrapper" : yb2.c().g();
        b = strG;
        try {
            if (a) {
                Class.forName(strG).getDeclaredMethod("setScrollYForColor", View.class, Integer.TYPE).invoke(null, view, Integer.valueOf(i));
                return;
            }
            Field declaredField = View.class.getDeclaredField("mScrollY");
            declaredField.setAccessible(true);
            declaredField.setInt(view, i);
        } catch (Exception e) {
            Log.d("ViewNative", e.toString());
        }
    }
}
