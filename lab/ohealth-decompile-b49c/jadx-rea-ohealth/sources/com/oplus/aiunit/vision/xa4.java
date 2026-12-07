package com.oplus.aiunit.vision;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class xa4 implements Thread.UncaughtExceptionHandler {
    public final a i;
    public final c8i j;
    public final Thread.UncaughtExceptionHandler k;
    public final y94 l;
    public final AtomicBoolean m = new AtomicBoolean(false);

    public interface a {
        void a(c8i c8iVar, Thread thread, Throwable th);
    }

    public xa4(a aVar, c8i c8iVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, y94 y94Var) {
        this.i = aVar;
        this.j = c8iVar;
        this.k = uncaughtExceptionHandler;
        this.l = y94Var;
    }

    public boolean a() {
        return this.m.get();
    }

    public final boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            m2b.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            m2b.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.l.c()) {
            return true;
        }
        m2b.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.m.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.i.a(this.j, thread, th);
                } else {
                    m2b.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
                m2b.f().b("Completed exception processing. Invoking default exception handler.");
                this.k.uncaughtException(thread, th);
                this.m.set(false);
            } catch (Exception e) {
                m2b.f().e("An error occurred in the uncaught exception handler", e);
                m2b.f().b("Completed exception processing. Invoking default exception handler.");
                this.k.uncaughtException(thread, th);
                this.m.set(false);
            }
        } catch (Throwable th2) {
            m2b.f().b("Completed exception processing. Invoking default exception handler.");
            this.k.uncaughtException(thread, th);
            this.m.set(false);
            throw th2;
        }
    }
}
