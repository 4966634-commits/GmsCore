package com.google.android.libraries.wear.companion.odsa.log;

import android.os.Build;
import android.util.Log;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes4.dex */
public class OdsaLog {
    private static final boolean ENG_BUILD;
    private static final boolean SHIP_BUILD;
    static final String TAG = "ODSA";

    static {
        boolean zEquals;
        boolean zEquals2;
        try {
            Class<?> cls = Class.forName("android.os.SemSystemProperties");
            zEquals2 = "true".equals(cls.getMethod("get", String.class, String.class).invoke(cls, "ro.product_ship", "false"));
            zEquals = "eng".equals(Build.TYPE);
        } catch (Exception unused) {
            zEquals = false;
            zEquals2 = true;
        }
        SHIP_BUILD = zEquals2;
        ENG_BUILD = zEquals;
        Log.i(TAG, "Binary type [SHIP_BUILD: " + zEquals2 + "], [ENG_BUILD: " + zEquals + "]");
    }

    private OdsaLog() {
    }

    public static void d(String str) {
        Log.d(TAG, getClickableLogcatMessage(str));
    }

    public static void e(String str) {
        Log.e(TAG, getClickableLogcatMessage(str));
    }

    private static String getClickableLogcatMessage(String str) {
        int i;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= stackTrace.length) {
                i = -1;
                break;
            }
            i = i3 + 1;
            if (stackTrace[i3].getMethodName().compareTo("d") == 0 || stackTrace[i3].getMethodName().compareTo("e") == 0 || stackTrace[i3].getMethodName().compareTo(CmcdData.OBJECT_TYPE_INIT_SEGMENT) == 0 || stackTrace[i3].getMethodName().compareTo("v") == 0 || stackTrace[i3].getMethodName().compareTo("w") == 0 || stackTrace[i3].getMethodName().compareTo(CmcdData.STREAMING_FORMAT_SS) == 0) {
                break;
            }
            i3 = i;
        }
        if (i != -1) {
            String className = stackTrace[i].getClassName();
            String strSubstring = className.substring(className.lastIndexOf(".") + 1);
            return String.format("%-100s", str) + "[at " + className + "." + stackTrace[i].getMethodName() + "(" + strSubstring + ".java:" + String.valueOf(stackTrace[i].getLineNumber()) + ")]";
        }
        StringBuilder sb = new StringBuilder();
        while (true) {
            int length = stackTrace.length;
            if (i2 >= length) {
                return "Current thread does not contains valid method name - msg: " + str + ", stackTraceElements size: " + length + ", stack trace: " + sb.toString();
            }
            sb.append(stackTrace[i2].toString());
            sb.append(Consistents.CONTACT_DOS);
            i2++;
        }
    }

    public static void i(String str) {
        Log.i(TAG, getClickableLogcatMessage(str));
    }

    public static boolean isShipBuild() {
        return SHIP_BUILD;
    }

    public static void s(String str) {
        if (isShipBuild()) {
            return;
        }
        Log.w(TAG, getClickableLogcatMessage(str));
    }

    public static void v(String str) {
        Log.v(TAG, getClickableLogcatMessage(str));
    }

    public static void w(String str) {
        Log.w(TAG, getClickableLogcatMessage(str));
    }

    public static void e(String str, StackTraceElement stackTraceElement) {
        Log.e(TAG, getClickableLogcatMessage(str, stackTraceElement));
    }

    public static String getClickableLogcatMessage(String str, StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        String strSubstring = className.substring(className.lastIndexOf(".") + 1);
        return String.format("%-100s", str) + "[at " + className + "." + stackTraceElement.getMethodName() + "(" + strSubstring + ".java:" + String.valueOf(stackTraceElement.getLineNumber()) + ")]";
    }
}
