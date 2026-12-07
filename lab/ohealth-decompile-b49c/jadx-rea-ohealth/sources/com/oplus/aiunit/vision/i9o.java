package com.oplus.aiunit.vision;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;

/* loaded from: classes2.dex */
public class i9o {
    public static SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd");

    public static boolean a(String str, Class cls) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            Method declaredMethod = Runtime.getRuntime().getClass().getDeclaredMethod("loadLibrary0", ClassLoader.class, String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(Runtime.getRuntime(), classLoader, str);
            return true;
        } catch (IllegalAccessException e) {
            Log.e("Nearx-Util", "loadLibrary : " + e.toString());
            return false;
        } catch (NoSuchMethodException e2) {
            Log.e("Nearx-Util", "loadLibrary : " + e2.toString());
            return false;
        } catch (InvocationTargetException e3) {
            Log.e("Nearx-Util", "loadLibrary : " + e3.toString());
            return false;
        } catch (Throwable th) {
            Log.e("Nearx-Util", "loadLibrary : " + th.toString());
            return false;
        }
    }
}
