package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class mad {
    public static mad c;
    public static Handler d;
    public final AtomicInteger a = new AtomicInteger(1);
    public ExecutorService b;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            Thread thread = (Thread) message.obj;
            r6p.b("OafThreadPool", "handleMessage: timeout " + message.what + " " + thread);
            thread.interrupt();
        }
    }

    public static class b extends ThreadPoolExecutor implements AutoCloseable {
        public final Handler i;
        public final long j;

        public b(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, Handler handler, long j2) {
            super(i, i2, j, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
            this.i = handler;
            this.j = j2;
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) {
            this.i.removeMessages(runnable.hashCode());
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void beforeExecute(Thread thread, Runnable runnable) {
            this.i.sendMessageDelayed(this.i.obtainMessage(runnable.hashCode(), thread), this.j);
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() throws InterruptedException {
            ro8.a(this);
        }
    }

    public mad() {
        HandlerThread handlerThread = new HandlerThread("oaf-timeout");
        handlerThread.start();
        d = new a(handlerThread.getLooper());
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.b = new b(0, 1, 30L, TimeUnit.SECONDS, linkedBlockingQueue, new ThreadFactory() { // from class: com.oplus.aiunit.vision.kad
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return this.i.d(runnable);
            }
        }, new RejectedExecutionHandler() { // from class: com.oplus.aiunit.vision.lad
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                mad.a(linkedBlockingQueue, runnable, threadPoolExecutor);
            }
        }, d, 15000L);
    }

    public static /* synthetic */ void a(LinkedBlockingQueue linkedBlockingQueue, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        r6p.b("OafThreadPool", "OafThreadPool: thread pool has full " + linkedBlockingQueue.size() + " " + runnable + threadPoolExecutor);
        throw new RejectedExecutionException("Task " + runnable.toString() + " rejected from " + threadPoolExecutor.toString());
    }

    public static void c() {
        if (c == null) {
            synchronized (mad.class) {
                try {
                    if (c == null) {
                        c = new mad();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void e(Runnable runnable) {
        c();
        d.post(runnable);
    }

    public static void f(Runnable runnable) {
        c();
        c.b.submit(runnable);
    }

    public final /* synthetic */ Thread d(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("oaf-pool-" + this.a.getAndIncrement());
        return thread;
    }
}
