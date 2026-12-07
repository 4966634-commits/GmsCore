package com.google.common.util.concurrent;

import com.google.common.util.concurrent.d;
import com.oplus.aiunit.vision.dwa;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.uoe;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public abstract class a<I, O, F, T> extends d.a<O> implements Runnable {
    public dwa<? extends I> i;
    public F j;

    /* renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    public static final class C0226a<I, O> extends a<I, O, f98<? super I, ? extends O>, O> {
        public C0226a(dwa<? extends I> dwaVar, f98<? super I, ? extends O> f98Var) {
            super(dwaVar, f98Var);
        }

        @Override // com.google.common.util.concurrent.a
        public void c(O o) {
            set(o);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public O b(f98<? super I, ? extends O> f98Var, I i) {
            return f98Var.apply(i);
        }
    }

    public a(dwa<? extends I> dwaVar, F f) {
        this.i = (dwa) jse.s(dwaVar);
        this.j = (F) jse.s(f);
    }

    public static <I, O> dwa<O> a(dwa<I> dwaVar, f98<? super I, ? extends O> f98Var, Executor executor) {
        jse.s(f98Var);
        C0226a c0226a = new C0226a(dwaVar, f98Var);
        dwaVar.addListener(c0226a, h.c(executor, c0226a));
        return c0226a;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void afterDone() {
        maybePropagateCancellationTo(this.i);
        this.i = null;
        this.j = null;
    }

    public abstract T b(F f, I i) throws Exception;

    public abstract void c(T t);

    @Override // com.google.common.util.concurrent.AbstractFuture
    public String pendingToString() {
        String str;
        dwa<? extends I> dwaVar = this.i;
        F f = this.j;
        String strPendingToString = super.pendingToString();
        if (dwaVar != null) {
            str = "inputFuture=[" + dwaVar + "], ";
        } else {
            str = "";
        }
        if (f != null) {
            return str + "function=[" + f + "]";
        }
        if (strPendingToString == null) {
            return null;
        }
        return str + strPendingToString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        dwa<? extends I> dwaVar = this.i;
        F f = this.j;
        if ((isCancelled() | (dwaVar == null)) || (f == null)) {
            return;
        }
        this.i = null;
        if (dwaVar.isCancelled()) {
            setFuture(dwaVar);
            return;
        }
        try {
            try {
                Object objB = b(f, f.b(dwaVar));
                this.j = null;
                c(objB);
            } catch (Throwable th) {
                try {
                    uoe.a(th);
                    setException(th);
                } finally {
                    this.j = null;
                }
            }
        } catch (Error e) {
            setException(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            setException(e2.getCause());
        } catch (Exception e3) {
            setException(e3);
        }
    }
}
