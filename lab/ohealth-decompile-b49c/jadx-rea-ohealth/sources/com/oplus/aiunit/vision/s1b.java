package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import java.util.List;

/* loaded from: classes2.dex */
public class s1b {
    public static Handler a;
    public static boolean b;
    public static Toast c;
    public static long d;
    public static String e;

    public static /* synthetic */ void a(String str, String str2, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - d;
        if (TextUtils.equals(str, e) && j < 5000) {
            r6p.k(str2, "logToast: " + str);
            return;
        }
        Toast toast = c;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(context, str, 0);
        c = toastMakeText;
        toastMakeText.show();
        d = jCurrentTimeMillis;
        e = str;
    }

    public static boolean b(Context context) throws SecurityException {
        ComponentName componentName;
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getSystemService("activity")).getRunningTasks(1);
        if (runningTasks == null || runningTasks.size() < 1 || (componentName = runningTasks.get(0).topActivity) == null) {
            return false;
        }
        return TextUtils.equals(context.getPackageName(), componentName.getPackageName());
    }

    public static synchronized void c(final Context context, final String str, final String str2) {
        try {
            r6p.k(str, "logToast: " + str2);
            if (b) {
                if (a == null) {
                    synchronized (s1b.class) {
                        try {
                            if (a == null) {
                                a = new Handler(Looper.getMainLooper());
                            }
                        } finally {
                        }
                    }
                }
                if (b(context)) {
                    a.post(new Runnable() { // from class: com.oplus.aiunit.vision.r1b
                        @Override // java.lang.Runnable
                        public final void run() {
                            s1b.a(str2, str, context);
                        }
                    });
                } else {
                    r6p.d("LogToast", "app not foreground");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void d(boolean z) {
        b = z;
    }
}
