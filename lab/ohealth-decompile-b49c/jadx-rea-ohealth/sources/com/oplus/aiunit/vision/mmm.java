package com.oplus.aiunit.vision;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public final class mmm {
    public static <TResult> TResult a(@NonNull nkm<TResult> nkmVar) throws ExecutionException, InterruptedException {
        ise.j();
        ise.h();
        ise.m(nkmVar, "Task must not be null");
        if (nkmVar.o()) {
            return (TResult) j(nkmVar);
        }
        ciq ciqVar = new ciq(null);
        k(nkmVar, ciqVar);
        ciqVar.b();
        return (TResult) j(nkmVar);
    }

    public static <TResult> TResult b(@NonNull nkm<TResult> nkmVar, long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        ise.j();
        ise.h();
        ise.m(nkmVar, "Task must not be null");
        ise.m(timeUnit, "TimeUnit must not be null");
        if (nkmVar.o()) {
            return (TResult) j(nkmVar);
        }
        ciq ciqVar = new ciq(null);
        k(nkmVar, ciqVar);
        if (ciqVar.c(j, timeUnit)) {
            return (TResult) j(nkmVar);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    @NonNull
    @Deprecated
    public static <TResult> nkm<TResult> c(@NonNull Executor executor, @NonNull Callable<TResult> callable) {
        ise.m(executor, "Executor must not be null");
        ise.m(callable, "Callback must not be null");
        p3t p3tVar = new p3t();
        executor.execute(new f5t(p3tVar, callable));
        return p3tVar;
    }

    @NonNull
    public static <TResult> nkm<TResult> d() {
        p3t p3tVar = new p3t();
        p3tVar.w();
        return p3tVar;
    }

    @NonNull
    public static <TResult> nkm<TResult> e(@NonNull Exception exc) {
        p3t p3tVar = new p3t();
        p3tVar.u(exc);
        return p3tVar;
    }

    @NonNull
    public static <TResult> nkm<TResult> f(TResult tresult) {
        p3t p3tVar = new p3t();
        p3tVar.s(tresult);
        return p3tVar;
    }

    @NonNull
    public static nkm<Void> g(@Nullable Collection<? extends nkm<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return f(null);
        }
        Iterator<? extends nkm<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        p3t p3tVar = new p3t();
        hkq hkqVar = new hkq(collection.size(), p3tVar);
        Iterator<? extends nkm<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            k(it2.next(), hkqVar);
        }
        return p3tVar;
    }

    @NonNull
    public static nkm<Void> h(@Nullable nkm<?>... nkmVarArr) {
        return (nkmVarArr == null || nkmVarArr.length == 0) ? f(null) : g(Arrays.asList(nkmVarArr));
    }

    @NonNull
    public static <T> nkm<T> i(@NonNull nkm<T> nkmVar, long j, @NonNull TimeUnit timeUnit) {
        ise.m(nkmVar, "Task must not be null");
        ise.b(j > 0, "Timeout must be positive");
        ise.m(timeUnit, "TimeUnit must not be null");
        final qrq qrqVar = new qrq();
        final nlm nlmVar = new nlm(qrqVar);
        final ygq ygqVar = new ygq(Looper.getMainLooper());
        ygqVar.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.rjq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                nlmVar.d(new TimeoutException());
            }
        }, timeUnit.toMillis(j));
        nkmVar.b(new lfd() { // from class: com.oplus.aiunit.vision.ejq
            @Override // com.oplus.aiunit.vision.lfd
            public final /* synthetic */ void onComplete(nkm nkmVar2) {
                ygqVar.removeCallbacksAndMessages(null);
                nlm nlmVar2 = nlmVar;
                if (nkmVar2.p()) {
                    nlmVar2.e(nkmVar2.l());
                } else {
                    if (nkmVar2.n()) {
                        qrqVar.c();
                        return;
                    }
                    Exception excK = nkmVar2.k();
                    Objects.requireNonNull(excK);
                    nlmVar2.d(excK);
                }
            }
        });
        return nlmVar.a();
    }

    public static Object j(@NonNull nkm nkmVar) throws ExecutionException {
        if (nkmVar.p()) {
            return nkmVar.l();
        }
        if (nkmVar.n()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(nkmVar.k());
    }

    public static void k(nkm nkmVar, riq riqVar) {
        Executor executor = ylm.b;
        nkmVar.g(executor, riqVar);
        nkmVar.e(executor, riqVar);
        nkmVar.a(executor, riqVar);
    }
}
