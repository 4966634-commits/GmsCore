package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.swa;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/swa;", "", "<init>", "()V", "Ljava/lang/Runnable;", "runnable", "", "g", "(Ljava/lang/Runnable;)V", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/concurrent/ExecutorService;", "b", "Ljava/util/concurrent/ExecutorService;", "mExecutorService", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class swa {

    @NotNull
    public static final swa a = new swa();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ExecutorService mExecutorService;

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/oplus/aiunit/vision/swa$a;", "Ljava/util/concurrent/ThreadPoolExecutor;", "", "corePoolSize", "maximumPoolSize", "", "keepAliveTime", "Ljava/util/concurrent/TimeUnit;", DBIndicatorStat.UNIT, "Ljava/util/concurrent/BlockingQueue;", "Ljava/lang/Runnable;", "workQueue", "Ljava/util/concurrent/ThreadFactory;", "factory", "Ljava/util/concurrent/RejectedExecutionHandler;", "handler", "mTimeoutTime", "<init>", "(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;Ljava/util/concurrent/RejectedExecutionHandler;J)V", "Ljava/lang/Thread;", "t", "r", "", "beforeExecute", "(Ljava/lang/Thread;Ljava/lang/Runnable;)V", "", "afterExecute", "(Ljava/lang/Runnable;Ljava/lang/Throwable;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "J", "Landroid/os/Handler;", "j", "Landroid/os/Handler;", "mTimeoutWatcherHandler", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ThreadPoolExecutor implements AutoCloseable {

        /* renamed from: i, reason: from kotlin metadata */
        public final long mTimeoutTime;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Handler mTimeoutWatcherHandler;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/swa$a$a", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.oplus.aiunit.vision.swa$a$a, reason: collision with other inner class name */
        public static final class HandlerC0561a extends Handler {
            public HandlerC0561a(Looper looper) {
                super(looper);
            }

            public static final void b(a aVar) {
                iin.d("耗时>" + aVar.mTimeoutTime + "ms,避免阻塞分发,请优化,已打印堆栈,查看log给对应开发处理");
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Object obj = msg.obj;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Thread");
                Thread thread = (Thread) obj;
                StackTraceElement[] stackTrace = thread.getStackTrace();
                Throwable th = new Throwable("耗时>" + a.this.mTimeoutTime + "ms,避免阻塞分发,请优化");
                th.setStackTrace(stackTrace);
                r6p.c("ListenerDispatcher", "dispatch timeout at Thread:" + thread.getId() + " ", th);
                if (ml0.s()) {
                    return;
                }
                final a aVar = a.this;
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.rwa
                    @Override // java.lang.Runnable
                    public final void run() {
                        swa.a.HandlerC0561a.b(aVar);
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, long j, @Nullable TimeUnit timeUnit, @NotNull BlockingQueue<Runnable> workQueue, @Nullable ThreadFactory threadFactory, @Nullable RejectedExecutionHandler rejectedExecutionHandler, long j2) {
            super(i, i2, j, timeUnit, workQueue, threadFactory, rejectedExecutionHandler);
            Intrinsics.checkNotNullParameter(workQueue, "workQueue");
            this.mTimeoutTime = j2;
            HandlerThread handlerThread = new HandlerThread("h-disph-watch");
            handlerThread.start();
            this.mTimeoutWatcherHandler = new HandlerC0561a(handlerThread.getLooper());
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(@NotNull Runnable r, @Nullable Throwable t) {
            Intrinsics.checkNotNullParameter(r, "r");
            this.mTimeoutWatcherHandler.removeMessages(r.hashCode());
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void beforeExecute(@NotNull Thread t, @NotNull Runnable r) {
            Intrinsics.checkNotNullParameter(t, "t");
            Intrinsics.checkNotNullParameter(r, "r");
            Message messageObtainMessage = this.mTimeoutWatcherHandler.obtainMessage(r.hashCode(), t);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            this.mTimeoutWatcherHandler.sendMessageDelayed(messageObtainMessage, this.mTimeoutTime);
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() throws InterruptedException {
            ro8.a(this);
        }
    }

    static {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        a aVar = new a(1, 6, 100L, TimeUnit.SECONDS, linkedBlockingQueue, new ThreadFactory() { // from class: com.oplus.aiunit.vision.owa
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return swa.d(runnable);
            }
        }, new RejectedExecutionHandler() { // from class: com.oplus.aiunit.vision.pwa
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                swa.e(linkedBlockingQueue, runnable, threadPoolExecutor);
            }
        }, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        mExecutorService = aVar;
        aVar.submit(new Runnable() { // from class: com.oplus.aiunit.vision.qwa
            @Override // java.lang.Runnable
            public final void run() {
                swa.f();
            }
        });
    }

    public static final Thread d(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        Thread thread = new Thread(r);
        thread.setName("h-disph");
        return thread;
    }

    public static final void e(LinkedBlockingQueue linkedBlockingQueue, Runnable runnable, ThreadPoolExecutor executor) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Intrinsics.checkNotNullParameter(executor, "executor");
        r6p.b("ListenerDispatcher", "heytap-dispatch: thread pool has full " + linkedBlockingQueue.size() + " " + runnable + executor);
        throw new RejectedExecutionException("Task " + runnable + "  rejected from " + executor);
    }

    public static final void f() {
        Looper.prepare();
    }

    public final void g(@NotNull Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        mExecutorService.submit(runnable);
    }

    public final void h(@NotNull Runnable runnable) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        mExecutorService.submit(runnable).get();
    }
}
