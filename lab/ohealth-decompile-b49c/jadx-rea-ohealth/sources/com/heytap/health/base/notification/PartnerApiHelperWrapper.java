package com.heytap.health.base.notification;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.WorkerThread;
import com.google.android.clockwork.companion.partnerapi.AppNotificationConfig;
import com.google.android.clockwork.companion.partnerapi.BatchSetAppNotificationConfigsCallback;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u9e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class PartnerApiHelperWrapper {
    public static final int a;
    public static final int b;
    public static final ThreadFactory c;
    public static final ExecutorService d;

    public static class BatchSetCallback extends BatchSetAppNotificationConfigsCallback.Stub {
        private static final String TAG = "BatchSetCallback";
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean setSuccess = false;

        public boolean getSetResult() throws InterruptedException {
            try {
                boolean zAwait = this.countDownLatch.await(10L, TimeUnit.SECONDS);
                StringBuilder sb = new StringBuilder();
                sb.append("getSetResult, timeout? ");
                sb.append(zAwait ? "false" : "true");
                f2b.c(TAG, sb.toString());
            } catch (InterruptedException unused) {
                f2b.g(TAG, "getSetResult, InterruptedException");
            }
            return this.setSuccess;
        }

        @Override // com.google.android.clockwork.companion.partnerapi.BatchSetAppNotificationConfigsCallback
        public void onResult(Map map) throws RemoteException {
            for (Object obj : map.keySet()) {
                f2b.c(TAG, "onResult, key: " + obj + ", value: " + map.get(obj));
            }
            this.setSuccess = true;
            this.countDownLatch.countDown();
        }

        @Override // com.google.android.clockwork.companion.partnerapi.BatchSetAppNotificationConfigsCallback
        public void onTimeout() throws RemoteException {
            f2b.g(TAG, "onTimeout");
            this.setSuccess = false;
            this.countDownLatch.countDown();
        }
    }

    public class a implements ThreadFactory {
        public AtomicInteger i = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "PartnerApiHelperWrapper # " + this.i.getAndIncrement());
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() + 1;
        a = iAvailableProcessors;
        int iAvailableProcessors2 = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        b = iAvailableProcessors2;
        a aVar = new a();
        c = aVar;
        d = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors2, 15L, TimeUnit.SECONDS, new ArrayBlockingQueue(50), aVar, new RejectedExecutionHandler() { // from class: com.oplus.aiunit.vision.v9e
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                f2b.g("PartnerApiHelperWrapper", "reject!");
            }
        });
    }

    @WorkerThread
    public static boolean d(Context context, List<AppNotificationConfig> list) {
        BatchSetCallback batchSetCallback = new BatchSetCallback();
        u9e.a(context, list, batchSetCallback);
        return batchSetCallback.getSetResult();
    }

    @WorkerThread
    public static List<AppNotificationConfig> e(final Context context) {
        try {
            return (List) d.submit(new Callable() { // from class: com.oplus.aiunit.vision.w9e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return u9e.c(context);
                }
            }).get(10L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            f2b.g("PartnerApiHelperWrapper", "getAppNotificationConfigs, InterruptedException");
            return new ArrayList();
        } catch (ExecutionException unused2) {
            f2b.g("PartnerApiHelperWrapper", "getAppNotificationConfigs, ExecutionException");
            return new ArrayList();
        } catch (TimeoutException unused3) {
            f2b.g("PartnerApiHelperWrapper", "getAppNotificationConfigs, TimeoutException");
            return new ArrayList();
        }
    }

    @WorkerThread
    public static int f(final Context context, final AppNotificationConfig appNotificationConfig) {
        try {
            return ((Integer) d.submit(new Callable() { // from class: com.oplus.aiunit.vision.x9e
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Integer.valueOf(u9e.f(context, appNotificationConfig));
                }
            }).get(10L, TimeUnit.SECONDS)).intValue();
        } catch (InterruptedException unused) {
            f2b.g("PartnerApiHelperWrapper", "setAppNotificationConfig, InterruptedException");
            return -1;
        } catch (ExecutionException unused2) {
            f2b.g("PartnerApiHelperWrapper", "setAppNotificationConfig, ExecutionException");
            return -1;
        } catch (TimeoutException unused3) {
            f2b.g("PartnerApiHelperWrapper", "setAppNotificationConfig, TimeoutException");
            return -1;
        }
    }
}
