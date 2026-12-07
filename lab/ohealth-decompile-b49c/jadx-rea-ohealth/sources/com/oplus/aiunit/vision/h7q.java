package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.customer.feedback.sdk.util.LogUtil;

/* loaded from: classes12.dex */
public class h7q {
    public static void a(String str) {
        x7q x7qVar = x7q.d;
        synchronized (x7qVar) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    if (str.endsWith("/")) {
                        x7qVar.a = str;
                    } else {
                        x7qVar.a = str + "/";
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(String str, String str2, boolean z, int i) throws InterruptedException {
        int iLastIndexOf;
        int i2;
        if (z) {
            a(null);
        }
        String className = "";
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace != null && stackTrace.length > 1 && (className = stackTrace[1].getClassName()) != null && (iLastIndexOf = className.lastIndexOf(46)) > -1 && (i2 = iLastIndexOf + 1) < className.length()) {
            className = className.substring(i2);
        }
        n7q n7qVar = new n7q(System.currentTimeMillis(), i, className, str);
        x7q x7qVar = x7q.d;
        if (x7qVar.a == null) {
            LogUtil.e("FbLogUpdater", "log saved path is null.");
            return;
        }
        if (x7qVar.b == null) {
            synchronized (x7qVar) {
                try {
                    if (x7qVar.b == null) {
                        Thread thread = new Thread(new u7q(x7qVar));
                        x7qVar.b = thread;
                        thread.setDaemon(true);
                        x7qVar.b.start();
                    }
                } finally {
                }
            }
        }
        try {
            x7qVar.c.put(n7qVar);
        } catch (InterruptedException e) {
            LogUtil.e("FbLogUpdater", "exceptionInfo：" + e);
        }
    }
}
