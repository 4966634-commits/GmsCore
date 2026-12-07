package com.oplus.aiunit.vision;

import java.lang.Thread;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class yhm implements Executor {
    public final Thread.UncaughtExceptionHandler i;
    public final Queue<Runnable> j = new ConcurrentLinkedQueue();
    public final AtomicReference<Thread> k = new AtomicReference<>();

    public class a implements Runnable {
        public final /* synthetic */ c i;
        public final /* synthetic */ Runnable j;

        public a(c cVar, Runnable runnable) {
            this.i = cVar;
            this.j = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            yhm.this.execute(this.i);
        }

        public String toString() {
            return this.j.toString() + "(scheduled in SynchronizationContext)";
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ c i;
        public final /* synthetic */ Runnable j;
        public final /* synthetic */ long k;

        public b(c cVar, Runnable runnable, long j) {
            this.i = cVar;
            this.j = runnable;
            this.k = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            yhm.this.execute(this.i);
        }

        public String toString() {
            return this.j.toString() + "(scheduled in SynchronizationContext with delay of " + this.k + ")";
        }
    }

    public static class c implements Runnable {
        public final Runnable i;
        public boolean j;
        public boolean k;

        public c(Runnable runnable) {
            this.i = (Runnable) jse.t(runnable, "task");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.j) {
                return;
            }
            this.k = true;
            this.i.run();
        }
    }

    public static final class d {
        public final c a;
        public final ScheduledFuture<?> b;

        public /* synthetic */ d(c cVar, ScheduledFuture scheduledFuture, a aVar) {
            this(cVar, scheduledFuture);
        }

        public void a() {
            this.a.j = true;
            this.b.cancel(false);
        }

        public boolean b() {
            c cVar = this.a;
            return (cVar.k || cVar.j) ? false : true;
        }

        public d(c cVar, ScheduledFuture<?> scheduledFuture) {
            this.a = (c) jse.t(cVar, "runnable");
            this.b = (ScheduledFuture) jse.t(scheduledFuture, "future");
        }
    }

    public yhm(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.i = (Thread.UncaughtExceptionHandler) jse.t(uncaughtExceptionHandler, "uncaughtExceptionHandler");
    }

    public final void a() {
        while (qxe.a(this.k, null, Thread.currentThread())) {
            while (true) {
                try {
                    Runnable runnablePoll = this.j.poll();
                    if (runnablePoll == null) {
                        break;
                    }
                    try {
                        runnablePoll.run();
                    } catch (Throwable th) {
                        this.i.uncaughtException(Thread.currentThread(), th);
                    }
                } catch (Throwable th2) {
                    this.k.set(null);
                    throw th2;
                }
            }
            this.k.set(null);
            if (this.j.isEmpty()) {
                return;
            }
        }
    }

    public final void b(Runnable runnable) {
        this.j.add((Runnable) jse.t(runnable, "runnable is null"));
    }

    public final d c(Runnable runnable, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        c cVar = new c(runnable);
        return new d(cVar, scheduledExecutorService.schedule(new a(cVar, runnable), j, timeUnit), null);
    }

    public final d d(Runnable runnable, long j, long j2, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        c cVar = new c(runnable);
        return new d(cVar, scheduledExecutorService.scheduleWithFixedDelay(new b(cVar, runnable, j2), j, j2, timeUnit), null);
    }

    public void e() {
        jse.z(Thread.currentThread() == this.k.get(), "Not called from the SynchronizationContext");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
