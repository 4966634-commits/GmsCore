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

/* loaded from: classes11.dex */
public class nj extends m9 {
    public static volatile AtomicInteger c = new AtomicInteger(-1);
    public static volatile AtomicInteger d = new AtomicInteger(0);
    public static final ReentrantLock e;
    public static final Condition f;
    public Context a;
    public n9 b;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        e = reentrantLock;
        f = reentrantLock.newCondition();
    }

    public nj(Context context, n9 n9Var) {
        this.a = context;
        this.b = n9Var;
    }

    private void a(Request request) {
        try {
            e.lock();
            vb.b("AcIntercept.Init", Thread.currentThread() + "Request locked, initStatus:" + c.get());
            d.incrementAndGet();
            while (c.get() == 0) {
                vb.b("AcIntercept.Init", Thread.currentThread() + "Request goto wait, initStatus:" + c.get() + ", block num:" + d.get());
                f.await(20L, TimeUnit.SECONDS);
            }
        } catch (Exception e2) {
            vb.a("AcIntercept.Init", "block error:" + e2.getMessage());
        } finally {
            e.unlock();
        }
    }

    private void b(int i) {
        try {
            try {
                vb.b("AcIntercept.Init", Thread.currentThread() + "to wakeup Request before get lock");
                ReentrantLock reentrantLock = e;
                reentrantLock.lock();
                c.set(i);
                vb.b("AcIntercept.Init", Thread.currentThread() + "wakeup Request locked to signal all, initStatus:" + c.get());
                f.signalAll();
                d.set(0);
                vb.b("AcIntercept.Init", Thread.currentThread() + "wakeup Request goto unlock, block num:" + d);
                reentrantLock.unlock();
            } catch (Exception e2) {
                vb.a("AcIntercept.Init", "wakeup error:" + e2.getMessage());
                vb.b("AcIntercept.Init", Thread.currentThread() + "wakeup Request goto unlock, block num:" + d);
                e.unlock();
            }
        } catch (Throwable th) {
            vb.b("AcIntercept.Init", Thread.currentThread() + "wakeup Request goto unlock, block num:" + d);
            e.unlock();
            throw th;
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
        if (!c.compareAndSet(-1, 0)) {
            a(request);
            vb.b("AcIntercept.Init", Thread.currentThread() + " other request, after await, wait size:" + d.get() + ", isGetHostConfigSuccess:" + c.get());
            return chain.proceed(request);
        }
        vb.b("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigRequesting:" + c.get());
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(request.url().scheme());
        sb.append(request.url().host());
        b(lj.c().b(this.a, sb.toString(), this.b) ? 1 : -1);
        vb.b("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigSuccess:" + c.get());
        return chain.proceed(request);
    }
}
