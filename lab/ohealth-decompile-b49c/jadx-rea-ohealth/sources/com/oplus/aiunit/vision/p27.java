package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
public final class p27 {

    public class a implements ThreadFactory {
        public final /* synthetic */ String i;
        public final /* synthetic */ AtomicLong j;

        /* renamed from: com.oplus.aiunit.vision.p27$a$a, reason: collision with other inner class name */
        public class C0550a extends tz0 {
            public final /* synthetic */ Runnable i;

            public C0550a(Runnable runnable) {
                this.i = runnable;
            }

            @Override // com.oplus.aiunit.vision.tz0
            public void a() {
                this.i.run();
            }
        }

        public a(String str, AtomicLong atomicLong) {
            this.i = str;
            this.j = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C0550a(runnable));
            threadNewThread.setName(this.i + this.j.getAndIncrement());
            return threadNewThread;
        }
    }

    public class b extends tz0 {
        public final /* synthetic */ String i;
        public final /* synthetic */ ExecutorService j;
        public final /* synthetic */ long k;
        public final /* synthetic */ TimeUnit l;

        public b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
            this.i = str;
            this.j = executorService;
            this.k = j;
            this.l = timeUnit;
        }

        @Override // com.oplus.aiunit.vision.tz0
        public void a() {
            try {
                m2b.f().b("Executing shutdown hook for " + this.i);
                this.j.shutdown();
                if (this.j.awaitTermination(this.k, this.l)) {
                    return;
                }
                m2b.f().b(this.i + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.j.shutdownNow();
            } catch (InterruptedException unused) {
                m2b.f().b(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.i));
                this.j.shutdownNow();
            }
        }
    }

    public static void a(String str, ExecutorService executorService) {
        b(str, executorService, 2L, TimeUnit.SECONDS);
    }

    @SuppressLint({"ThreadPoolCreation"})
    public static void b(String str, ExecutorService executorService, long j, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new b(str, executorService, j, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService c(String str) {
        ExecutorService executorServiceE = e(d(str), new ThreadPoolExecutor.DiscardPolicy());
        a(str, executorServiceE);
        return executorServiceE;
    }

    public static ThreadFactory d(String str) {
        return new a(str, new AtomicLong(1L));
    }

    @SuppressLint({"ThreadPoolCreation"})
    public static ExecutorService e(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }
}
