package com.google.common.util.concurrent;

import com.google.common.util.concurrent.g;
import com.oplus.aiunit.vision.a0o;
import com.oplus.aiunit.vision.ba8;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.gfa;
import com.oplus.aiunit.vision.hfa;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.xk8;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes4.dex */
public final class f extends xk8 {

    public static final class a<V> implements Runnable {
        public final Future<V> i;
        public final ba8<? super V> j;

        public a(Future<V> future, ba8<? super V> ba8Var) {
            this.i = future;
            this.j = ba8Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thA;
            Future<V> future = this.i;
            if ((future instanceof gfa) && (thA = hfa.a((gfa) future)) != null) {
                this.j.onFailure(thA);
                return;
            }
            try {
                this.j.onSuccess(f.b(this.i));
            } catch (ExecutionException e) {
                this.j.onFailure(e.getCause());
            } catch (Throwable th) {
                this.j.onFailure(th);
            }
        }

        public String toString() {
            return com.google.common.base.a.c(this).k(this.j).toString();
        }
    }

    public static <V> void a(dwa<V> dwaVar, ba8<? super V> ba8Var, Executor executor) {
        jse.s(ba8Var);
        dwaVar.addListener(new a(dwaVar, ba8Var), executor);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        jse.C(future.isDone(), "Future was expected to be done: %s", future);
        return (V) a0o.a(future);
    }

    public static <V> dwa<V> c(Throwable th) {
        jse.s(th);
        return new g.a(th);
    }

    public static <V> dwa<V> d(V v) {
        return v == null ? (dwa<V>) g.j : new g(v);
    }

    public static dwa<Void> e() {
        return g.j;
    }

    public static <O> dwa<O> f(Callable<O> callable, Executor executor) {
        TrustedListenableFutureTask trustedListenableFutureTaskB = TrustedListenableFutureTask.b(callable);
        executor.execute(trustedListenableFutureTaskB);
        return trustedListenableFutureTaskB;
    }

    public static <I, O> dwa<O> g(dwa<I> dwaVar, f98<? super I, ? extends O> f98Var, Executor executor) {
        return com.google.common.util.concurrent.a.a(dwaVar, f98Var, executor);
    }
}
