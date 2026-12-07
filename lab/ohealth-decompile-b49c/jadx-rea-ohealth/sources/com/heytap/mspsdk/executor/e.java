package com.heytap.mspsdk.executor;

import com.heytap.mspsdk.log.MspLog;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes9.dex */
public class e implements a {
    public static e c;
    public static final TimeUnit d = TimeUnit.SECONDS;
    public static final BlockingQueue<Runnable> e = new LinkedBlockingQueue(30);
    public final ThreadPoolExecutor a;
    public final AtomicLong b = new AtomicLong(0);

    public e() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(3, 15, 60L, d, e, f(), e());
        this.a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static /* synthetic */ Thread a(final e eVar, final Runnable runnable) {
        eVar.getClass();
        Thread thread = new Thread(new Runnable() { // from class: com.heytap.mspsdk.executor.d
            @Override // java.lang.Runnable
            public final void run() {
                e.b(this.i, runnable);
            }
        }, "MSPSDK-Pool-" + eVar.b.incrementAndGet());
        thread.setDaemon(false);
        return thread;
    }

    public static /* synthetic */ void b(e eVar, Runnable runnable) {
        eVar.getClass();
        runnable.run();
    }

    public static /* synthetic */ void c(e eVar, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        eVar.getClass();
        if (threadPoolExecutor.isShutdown()) {
            return;
        }
        threadPoolExecutor.getQueue().poll();
        threadPoolExecutor.execute(runnable);
        MspLog.v("ThreadExecutor", "Task rejected");
    }

    public static a d() {
        if (c == null) {
            c = new e();
        }
        return c;
    }

    public final RejectedExecutionHandler e() {
        return new RejectedExecutionHandler() { // from class: com.heytap.mspsdk.executor.c
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                e.c(this.a, runnable, threadPoolExecutor);
            }
        };
    }

    @Override // com.heytap.mspsdk.executor.a
    public void execute(Runnable runnable) {
        ThreadPoolExecutor threadPoolExecutor = this.a;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(runnable);
        }
    }

    public final ThreadFactory f() {
        return new ThreadFactory() { // from class: com.heytap.mspsdk.executor.b
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return e.a(this.i, runnable);
            }
        };
    }
}
