package com.heytap.health.base.task;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Size;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fr3;
import com.oplus.aiunit.vision.lmm;
import com.oplus.aiunit.vision.nz8;
import com.oplus.aiunit.vision.ro8;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

@Keep
/* loaded from: classes8.dex */
public class ThreadUtils {
    private static final int CORE_POOL_SIZE;
    private static final g DEFAULT_PRINTER;
    private static final ScheduledThreadPoolExecutor EXECUTOR;
    private static final Handler MAIN_LOOPER_HANDLER;
    private static final String TAG = "ThreadUtils";
    private static g sDebuggerPrinter;

    public static abstract class a {
        public abstract String a();

        public abstract void b();

        public abstract void c();
    }

    public static class b implements Runnable {
        public final a i;
        public final Runnable j;

        @Override // java.lang.Runnable
        public void run() {
            a aVar = this.i;
            if (aVar != null) {
                aVar.c();
            }
            this.j.run();
            a aVar2 = this.i;
            if (aVar2 != null) {
                aVar2.b();
            }
        }

        public b(Runnable runnable, a aVar) {
            if (runnable == null) {
                throw new NullPointerException("DebuggerRunnable | Runnable must not be null");
            }
            this.j = runnable;
            this.i = aVar;
        }
    }

    public static class c extends a {
        public final a a;
        public long b;
        public g c;

        @Override // com.heytap.health.base.task.ThreadUtils.a
        public String a() {
            String strA;
            String str = "ThreadName= " + ThreadUtils.getName();
            a aVar = this.a;
            if (aVar == null) {
                return str;
            }
            try {
                strA = aVar.a();
            } catch (Exception unused) {
                strA = "";
            }
            return strA + "  " + str;
        }

        @Override // com.heytap.health.base.task.ThreadUtils.a
        public void b() {
            a aVar = this.a;
            if (aVar != null) {
                aVar.b();
            }
            if (lmm.a) {
                this.c.println(a() + " useTime= " + (System.currentTimeMillis() - this.b) + "ms  currentTime= " + System.currentTimeMillis());
            }
        }

        @Override // com.heytap.health.base.task.ThreadUtils.a
        public void c() {
            this.b = System.currentTimeMillis();
            a aVar = this.a;
            if (aVar != null) {
                aVar.c();
            }
        }

        public c(a aVar) {
            this.a = aVar;
            this.c = ThreadUtils.sDebuggerPrinter == null ? new f() : ThreadUtils.sDebuggerPrinter;
        }
    }

    public static final class d extends ScheduledThreadPoolExecutor implements AutoCloseable {
        public d(int i, ThreadFactory threadFactory) {
            super(i, threadFactory);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public void afterExecute(Runnable runnable, Throwable th) throws ExecutionException, InterruptedException {
            super.afterExecute(runnable, th);
            if (th != null) {
                f2b.h(ThreadUtils.TAG, "afterExecute() called with: r = [" + runnable + "], t = [" + th.getMessage() + "]", th);
                if (fr3.a) {
                    throw new RuntimeException(th);
                }
            }
            if (runnable instanceof FutureTask) {
                try {
                    ((FutureTask) runnable).get();
                } catch (InterruptedException e) {
                    f2b.h(ThreadUtils.TAG, "afterExecute: " + e.getMessage(), e);
                } catch (CancellationException unused) {
                    f2b.o(ThreadUtils.TAG, "afterExecute cancelled: " + runnable);
                } catch (ExecutionException e2) {
                    f2b.h(ThreadUtils.TAG, "afterExecute() called with: r = [" + runnable + "], t = [" + e2.getMessage() + "]", e2);
                    if (fr3.a) {
                        throw new RuntimeException(e2);
                    }
                }
            }
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() throws InterruptedException {
            ro8.a(this);
        }
    }

    public static class e implements ThreadFactory {
        public long i;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("TU#");
            long j = this.i;
            this.i = 1 + j;
            sb.append(j);
            return new Thread(runnable, sb.toString());
        }

        public e() {
            this.i = 0L;
        }
    }

    public static class f implements g {
        @Override // com.heytap.health.base.task.ThreadUtils.g
        public void println(String str) {
            f2b.c(ThreadUtils.TAG, str);
        }

        public f() {
        }
    }

    public interface g {
        void println(String str);
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors() + 1;
        CORE_POOL_SIZE = iAvailableProcessors;
        MAIN_LOOPER_HANDLER = new Handler(Looper.getMainLooper());
        f fVar = new f();
        DEFAULT_PRINTER = fVar;
        sDebuggerPrinter = fVar;
        d dVar = new d(iAvailableProcessors, new e());
        EXECUTOR = dVar;
        dVar.allowCoreThreadTimeOut(true);
        dVar.setKeepAliveTime(30L, TimeUnit.SECONDS);
    }

    @Deprecated
    public static Object doInBackground(Runnable runnable) {
        return doInBackground((String) null, runnable);
    }

    public static Object doInUiThread(Runnable runnable) {
        return doInUiThread(runnable, (a) null);
    }

    public static String getName() {
        return Thread.currentThread().getName();
    }

    public static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void removeTask(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Runnable) {
            MAIN_LOOPER_HANDLER.removeCallbacks((Runnable) obj);
        }
        if (obj instanceof ScheduledFuture) {
            EXECUTOR.getQueue().remove(obj);
        }
    }

    public static final void setPrinter(g gVar) {
        if (gVar == null) {
            throw new IllegalArgumentException("ThreadUtils | printer must not be null");
        }
        sDebuggerPrinter = gVar;
    }

    public static void sleep(long j) throws InterruptedException {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    public static Object doInBackground(@Size(max = 12) String str, Runnable runnable) {
        return doInBackground(str, runnable, (a) null);
    }

    public static Object doInUiThread(Runnable runnable, long j) {
        return j <= 0 ? doInUiThread(runnable) : doInUiThread(runnable, j, null);
    }

    @Deprecated
    public static Object doInBackground(Runnable runnable, long j) {
        return doInBackground((String) null, runnable, j);
    }

    public static Object doInBackground(@Size(max = 12) String str, Runnable runnable, long j) {
        return doInBackground(str, runnable, j, null);
    }

    public static Object doInUiThread(Runnable runnable, a aVar) {
        b bVar = new b(runnable, new c(aVar));
        if (isMainThread()) {
            bVar.run();
            return bVar;
        }
        MAIN_LOOPER_HANDLER.post(bVar);
        return bVar;
    }

    public static Object doInBackground(@Size(max = 12) String str, Runnable runnable, long j, a aVar) {
        return EXECUTOR.schedule(new b(new nz8(lmm.c("TU", str), runnable), new c(aVar)), j, TimeUnit.MILLISECONDS);
    }

    public static Object doInUiThread(Runnable runnable, long j, a aVar) {
        b bVar = new b(runnable, new c(aVar));
        MAIN_LOOPER_HANDLER.postDelayed(bVar, j);
        return bVar;
    }

    public static Runnable doInBackground(@Size(max = 12) String str, Runnable runnable, a aVar) {
        b bVar = new b(new nz8(lmm.c("TU", str), runnable), new c(aVar));
        EXECUTOR.execute(bVar);
        return bVar;
    }
}
