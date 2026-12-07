package com.coloros.sceneservice.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class LogUtils {
    public static final int CALLER_LENGTH_LONG = 4;
    public static String HEAD = "SceneServiceSDK.";
    public static boolean isCanDebugApp = false;
    private static boolean sDebugPrivateLog = false;
    private static boolean sDebugTempLog = false;
    private static boolean sDebugThread = false;
    private static boolean sDebuggable;
    private static int sLevel;

    static {
        if (isAssertPanicLog()) {
            sDebuggable = true;
        } else {
            sDebuggable = false;
        }
        isCanDebugApp = getPropValue("ScenceService.debug");
        init();
    }

    public static void d(String str, String str2) {
        if (sLevel <= 3) {
            if (!sDebugThread) {
                Log.d(HEAD + str, str2);
                return;
            }
            Log.d(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2);
        }
    }

    public static void debug(String str, String str2) {
        if (sDebuggable) {
            if (!sDebugThread) {
                Log.d(HEAD + str, str2);
                return;
            }
            Log.d(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2);
        }
    }

    public static void e(String str, String str2) {
        if (sLevel <= 6) {
            if (!sDebugThread) {
                Log.e(HEAD + str, str2);
                return;
            }
            Log.e(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2);
        }
    }

    private static boolean getPropValue(String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, str, Boolean.FALSE);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Exception e) {
            Log.e(HEAD, "isAssertPanic(): ", e);
            return false;
        }
    }

    public static void i(String str, String str2) {
        if (sLevel <= 4) {
            if (!sDebugThread) {
                Log.i(HEAD + str, str2);
                return;
            }
            Log.i(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2);
        }
    }

    private static void init() {
        if (sDebuggable) {
            sLevel = 2;
            sDebugThread = true;
            sDebugPrivateLog = true;
            sDebugTempLog = true;
            return;
        }
        sLevel = 4;
        sDebugThread = false;
        sDebugPrivateLog = false;
        sDebugTempLog = false;
    }

    private static boolean isAssertPanicLog() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, "persist.sys.assert.panic", Boolean.FALSE);
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            return false;
        } catch (Exception e) {
            Log.e(HEAD, "isAssertPanic(): ", e);
            return false;
        }
    }

    public static boolean isDebuggable() {
        return sDebuggable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oppoRefreshLogSwitch(Context context) {
        if (context == null) {
            return;
        }
        sDebuggable = isAssertPanicLog();
        Log.w("LogUtils", "oppoRefreshLogSwitch sDebuggable : " + sDebuggable);
        init();
    }

    public static void privateLog(String str, String str2) {
        if (sDebugPrivateLog) {
            if (!sDebugThread) {
                Log.i(HEAD + str, str2);
                return;
            }
            Log.i(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2);
        }
    }

    public static void registerLogSwitchObserver(final Context context) {
        context.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), true, new ContentObserver(new Handler()) { // from class: com.coloros.sceneservice.utils.LogUtils.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                LogUtils.oppoRefreshLogSwitch(context);
            }
        });
    }

    public static void v(String str, String str2) {
        if (sLevel <= 2) {
            if (!sDebugThread) {
                Log.v(HEAD + str, str2);
                return;
            }
            Log.v(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2);
        }
    }

    public static void w(String str, String str2) {
        if (sLevel <= 5) {
            if (!sDebugThread) {
                Log.w(HEAD + str, str2);
                return;
            }
            Log.w(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (sLevel <= 3) {
            if (sDebugThread) {
                Log.d(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2, th);
                return;
            }
            Log.d(HEAD + str, str2, th);
        }
    }

    public static void e(String str, String str2, Throwable th) {
        if (sLevel <= 6) {
            if (sDebugThread) {
                Log.e(HEAD + str, "(" + Thread.currentThread().getName() + ")" + str2, th);
                return;
            }
            Log.e(HEAD + str, str2, th);
        }
    }
}
