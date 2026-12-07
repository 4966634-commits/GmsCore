package com.oplus.aiunit.vision;

import android.os.Process;
import java.lang.Thread;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class m17 implements Thread.UncaughtExceptionHandler {
    public static final HashSet<a> j = new HashSet<>();
    public static m17 k;
    public Thread.UncaughtExceptionHandler i = Thread.getDefaultUncaughtExceptionHandler();

    public interface a {
        void uncaughtException(Thread thread, Throwable th);
    }

    public m17() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static void a(a aVar) {
        if (aVar != null) {
            j.add(aVar);
        }
    }

    public static synchronized void b() {
        if (k == null) {
            k = new m17();
        }
    }

    public final void c() {
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            Iterator<a> it = j.iterator();
            while (it.hasNext()) {
                try {
                    it.next().uncaughtException(thread, th);
                } catch (Exception unused) {
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.i;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                c();
            }
        } catch (Exception unused2) {
        }
    }
}
