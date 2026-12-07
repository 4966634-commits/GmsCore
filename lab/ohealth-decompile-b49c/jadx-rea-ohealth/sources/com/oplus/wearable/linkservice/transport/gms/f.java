package com.oplus.wearable.linkservice.transport.gms;

import android.os.SystemClock;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.kz0;
import com.oplus.aiunit.vision.r6p;
import com.oplus.wearable.linkservice.sdk.common.ModuleInfo;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes12.dex */
public class f {
    public LinkedBlockingQueue<a> a;
    public final int b;
    public long c;
    public long d;
    public ExecutorService e;
    public ExecutorService f;
    public b g;
    public long h = TimeUnit.SECONDS.toMillis(10);

    public static class a {
        public ModuleInfo a;
        public kz0 b;
        public long c;
        public int d;

        public a(ModuleInfo moduleInfo, kz0 kz0Var, long j, int i) {
            this.a = moduleInfo;
            this.b = kz0Var;
            this.c = j;
            this.d = i;
        }
    }

    public interface b {
        void a(ModuleInfo moduleInfo, kz0 kz0Var, int i);
    }

    public f(int i, long j, b bVar) {
        this.b = i;
        this.c = j;
        this.g = bVar;
    }

    public final synchronized void c() {
        try {
            LinkedBlockingQueue<a> linkedBlockingQueue = this.a;
            if (linkedBlockingQueue != null) {
                linkedBlockingQueue.clear();
            }
            ExecutorService executorService = this.e;
            if (executorService != null) {
                executorService.shutdownNow();
            }
            ExecutorService executorService2 = this.f;
            if (executorService2 != null) {
                executorService2.shutdownNow();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void d() {
        r6p.d("TransmitBuffer", "init:");
        this.a = new LinkedBlockingQueue<>(this.b);
        this.e = iw8.e("TransmitBuffer_send");
        ExecutorService executorServiceE = iw8.e("TransmitBuffer_timeout");
        this.f = executorServiceE;
        executorServiceE.submit(new Runnable() { // from class: com.oplus.aiunit.vision.ytn
            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                this.i.f();
            }
        });
    }

    public final /* synthetic */ void e(a aVar) {
        this.g.a(aVar.a, aVar.b, aVar.d);
    }

    public final /* synthetic */ void f() throws InterruptedException {
        Future<?> futureSubmit;
        while (true) {
            try {
                final a aVarTake = this.a.take();
                long jUptimeMillis = aVarTake.c - (SystemClock.uptimeMillis() - this.d);
                r6p.a("TransmitBuffer", "need wait interval = " + jUptimeMillis);
                if (jUptimeMillis > 0) {
                    try {
                        Thread.sleep(jUptimeMillis);
                    } catch (InterruptedException e) {
                        r6p.b("TransmitBuffer", "wait interval exception " + jUptimeMillis + " " + e.getMessage());
                    }
                }
                synchronized (this) {
                    futureSubmit = this.e.submit(new Runnable() { // from class: com.oplus.aiunit.vision.ztn
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.e(aVarTake);
                        }
                    });
                }
                try {
                    try {
                        futureSubmit.get(this.h, TimeUnit.MILLISECONDS);
                    } catch (ExecutionException e2) {
                        r6p.b("TransmitBuffer", "execute wait timeout exception " + e2.getMessage());
                    } catch (TimeoutException e3) {
                        r6p.b("TransmitBuffer", "call send timeout " + this.h + "ms " + e3.getMessage());
                    }
                    this.d = SystemClock.uptimeMillis();
                } catch (Throwable th) {
                    this.d = SystemClock.uptimeMillis();
                    throw th;
                }
            } catch (InterruptedException e4) {
                r6p.k("TransmitBuffer", "take queue interrupt " + e4.getMessage());
                return;
            }
        }
    }

    public void g() {
        r6p.d("TransmitBuffer", "release:");
        c();
        this.g = null;
    }

    public void h() {
        r6p.d("TransmitBuffer", "reset:");
        c();
        d();
    }

    public boolean i(ModuleInfo moduleInfo, kz0 kz0Var, int i) throws InterruptedException {
        try {
            this.a.put(new a(moduleInfo, kz0Var, this.c, i));
            return true;
        } catch (InterruptedException e) {
            r6p.b("TransmitBuffer", "send: " + e);
            return false;
        }
    }
}
