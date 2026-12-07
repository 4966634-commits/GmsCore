package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class i9 extends m9 {
    public Context a;
    public final int b = -1;
    public final int c = 0;
    public final int d = 1;
    public volatile AtomicInteger e = new AtomicInteger(-1);
    public volatile AtomicInteger f = new AtomicInteger(0);
    public final ReentrantLock g;
    public final Condition h;
    public fj i;

    public i9(Context context, fj fjVar) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.g = reentrantLock;
        this.h = reentrantLock.newCondition();
        this.a = context;
        this.i = fjVar;
    }

    public final void a(Request request) {
        try {
            vb.b("AcIntercept.Init", Thread.currentThread() + "Request before lock reqUrl:" + request.url());
            this.g.lock();
            vb.b("AcIntercept.Init", Thread.currentThread() + "Request locked, initStatus:" + this.e.get() + ", reqUrl:" + request.url());
            this.f.incrementAndGet();
            while (this.e.get() == 0) {
                vb.b("AcIntercept.Init", Thread.currentThread() + "Request goto wait, initStatus:" + this.e.get() + ", block num:" + this.f.get() + ", reqUrl:" + request.url());
                this.h.await(20L, TimeUnit.SECONDS);
            }
        } catch (Exception e) {
            vb.a("AcIntercept.Init", "block error:" + e.getMessage());
        } finally {
            vb.b("AcIntercept.Init", Thread.currentThread() + "Request goto unlock reqUrl:" + request.url());
            this.g.unlock();
        }
    }

    public final void b(int i) {
        try {
            vb.b("AcIntercept.Init", Thread.currentThread() + "to wakeup Request before get lock");
            this.g.lock();
            this.e.set(i);
            vb.b("AcIntercept.Init", Thread.currentThread() + "wakeup Request locked to signal all, initStatus:" + this.e.get());
            this.h.signalAll();
            this.f.set(0);
        } catch (Exception e) {
            vb.a("AcIntercept.Init", "wakeup error:" + e.getMessage());
        } finally {
            vb.b("AcIntercept.Init", Thread.currentThread() + "wakeup Request goto unlock, block num:" + this.f);
            this.g.unlock();
        }
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            vb.b("AcIntercept.Init", "ignore intercept!");
            return chain.proceed(request);
        }
        vb.b("AcIntercept.Init", Thread.currentThread() + "go init interceptor");
        if (!this.e.compareAndSet(-1, 0)) {
            a(request);
            vb.b("AcIntercept.Init", Thread.currentThread() + " other request, after await, wait size:" + this.f.get() + ", isGetHostConfigSuccess:" + this.e.get());
            return chain.proceed(request);
        }
        vb.b("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigRequesting:" + this.e.get());
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(request.url().scheme());
        sb.append(request.url().host());
        b(qa.c().b(this.a, sb.toString(), this.i) ? 1 : -1);
        vb.b("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigSuccess:" + this.e.get());
        return chain.proceed(request);
    }
}
