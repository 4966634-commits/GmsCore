package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Looper;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes4.dex */
public final class y9o {
    public static final ExecutorService a = p27.c("awaitEvenIfOnMainThread task continuation executor");

    public static /* synthetic */ Object a(nlm nlmVar, nkm nkmVar) {
        if (nkmVar.p()) {
            nlmVar.c(nkmVar.l());
            return null;
        }
        if (nkmVar.k() == null) {
            return null;
        }
        nlmVar.b(nkmVar.k());
        return null;
    }

    public static /* synthetic */ Object b(CountDownLatch countDownLatch, nkm nkmVar) {
        countDownLatch.countDown();
        return null;
    }

    public static /* synthetic */ Void c(nlm nlmVar, nkm nkmVar) {
        if (nkmVar.p()) {
            nlmVar.e(nkmVar.l());
            return null;
        }
        if (nkmVar.k() == null) {
            return null;
        }
        nlmVar.d(nkmVar.k());
        return null;
    }

    public static /* synthetic */ Void d(nlm nlmVar, nkm nkmVar) {
        if (nkmVar.p()) {
            nlmVar.e(nkmVar.l());
            return null;
        }
        if (nkmVar.k() == null) {
            return null;
        }
        nlmVar.d(nkmVar.k());
        return null;
    }

    public static /* synthetic */ void e(Callable callable, Executor executor, final nlm nlmVar) {
        try {
            ((nkm) callable.call()).i(executor, new b74() { // from class: com.oplus.aiunit.vision.s9o
                @Override // com.oplus.aiunit.vision.b74
                public final Object a(nkm nkmVar) {
                    return y9o.a(nlmVar, nkmVar);
                }
            });
        } catch (Exception e) {
            nlmVar.b(e);
        }
    }

    public static <T> T f(nkm<T> nkmVar) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        nkmVar.i(a, new b74() { // from class: com.oplus.aiunit.vision.o9o
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar2) {
                return y9o.b(countDownLatch, nkmVar2);
            }
        });
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(3L, TimeUnit.SECONDS);
        } else {
            countDownLatch.await(4L, TimeUnit.SECONDS);
        }
        if (nkmVar.p()) {
            return nkmVar.l();
        }
        if (nkmVar.n()) {
            throw new CancellationException("Task is already canceled");
        }
        if (nkmVar.o()) {
            throw new IllegalStateException(nkmVar.k());
        }
        throw new TimeoutException();
    }

    public static boolean g(CountDownLatch countDownLatch, long j, TimeUnit timeUnit) {
        boolean z = false;
        try {
            long nanos = timeUnit.toNanos(j);
            while (true) {
                try {
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                    nanos = (System.nanoTime() + nanos) - System.nanoTime();
                }
            }
            return countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
        } finally {
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static <T> nkm<T> h(final Executor executor, final Callable<nkm<T>> callable) {
        final nlm nlmVar = new nlm();
        executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.p9o
            @Override // java.lang.Runnable
            public final void run() {
                y9o.e(callable, executor, nlmVar);
            }
        });
        return nlmVar.a();
    }

    @SuppressLint({"TaskMainThread"})
    public static <T> nkm<T> i(nkm<T> nkmVar, nkm<T> nkmVar2) {
        final nlm nlmVar = new nlm();
        b74<T, TContinuationResult> b74Var = new b74() { // from class: com.oplus.aiunit.vision.r9o
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar3) {
                return y9o.d(nlmVar, nkmVar3);
            }
        };
        nkmVar.h(b74Var);
        nkmVar2.h(b74Var);
        return nlmVar.a();
    }

    public static <T> nkm<T> j(Executor executor, nkm<T> nkmVar, nkm<T> nkmVar2) {
        final nlm nlmVar = new nlm();
        b74<T, TContinuationResult> b74Var = new b74() { // from class: com.oplus.aiunit.vision.q9o
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar3) {
                return y9o.c(nlmVar, nkmVar3);
            }
        };
        nkmVar.i(executor, b74Var);
        nkmVar2.i(executor, b74Var);
        return nlmVar.a();
    }
}
