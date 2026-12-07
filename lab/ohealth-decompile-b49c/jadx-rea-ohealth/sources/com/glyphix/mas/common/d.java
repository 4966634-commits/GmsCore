package com.glyphix.mas.common;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public class d {
    private final long b;
    private volatile ScheduledFuture<?> c;
    private final ReentrantLock d = new ReentrantLock();
    private final ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor();

    public d(long j) {
        this.b = j;
    }

    public void a(Runnable runnable) {
        this.d.lock();
        try {
            if (this.c != null) {
                this.c.cancel(false);
            }
            this.c = this.a.schedule(runnable, this.b, TimeUnit.MILLISECONDS);
            this.d.unlock();
        } catch (Throwable th) {
            this.d.unlock();
            throw th;
        }
    }

    public void a() {
        this.a.shutdown();
    }
}
