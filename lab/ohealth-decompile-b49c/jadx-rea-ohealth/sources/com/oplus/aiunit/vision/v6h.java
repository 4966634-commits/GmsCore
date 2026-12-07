package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.dmf;
import com.oplus.epona.Request;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class v6h {
    public final int a = 64;
    public ExecutorService b = e();
    public ArrayDeque<dmf.b> c = new ArrayDeque<>();
    public ArrayDeque<dmf.b> d = new ArrayDeque<>();

    public static /* synthetic */ Thread a(String str, Boolean bool, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(bool.booleanValue());
        return thread;
    }

    public synchronized void b(dmf.b bVar) {
        try {
            if (this.d.size() < 64) {
                this.d.add(bVar);
                this.b.execute(bVar);
            } else {
                this.c.add(bVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final ThreadFactory c(final String str, final Boolean bool) {
        return new ThreadFactory() { // from class: com.oplus.aiunit.vision.t6h
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return v6h.a(str, bool, runnable);
            }
        };
    }

    public void d(dmf dmfVar) {
    }

    public final synchronized ExecutorService e() {
        try {
            if (this.b == null) {
                this.b = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), c("Epona Route", Boolean.FALSE));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    public void f(dmf.b bVar, boolean z) {
        synchronized (this) {
            try {
                this.d.remove(bVar);
                if (!z) {
                    this.c.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        i();
    }

    public void g(dmf dmfVar) {
    }

    public dmf h(Request request) {
        return dmf.e(this, request);
    }

    public final synchronized void i() {
        if (this.d.size() >= 64) {
            return;
        }
        if (this.c.isEmpty()) {
            return;
        }
        Iterator<dmf.b> it = this.c.iterator();
        while (it.hasNext()) {
            dmf.b next = it.next();
            this.d.add(next);
            this.b.execute(next);
            this.c.remove(next);
            if (this.d.size() >= 64) {
                return;
            }
        }
    }
}
