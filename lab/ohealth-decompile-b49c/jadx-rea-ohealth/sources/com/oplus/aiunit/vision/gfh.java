package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import io.reactivex.rxjava3.internal.schedulers.ExecutorScheduler;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public final class gfh {
    public static volatile a04<? super Throwable> a;
    public static volatile g98<? super Runnable, ? extends Runnable> b;
    public static volatile g98<? super gxl<fqh>, ? extends fqh> c;
    public static volatile g98<? super gxl<fqh>, ? extends fqh> d;
    public static volatile g98<? super gxl<fqh>, ? extends fqh> e;
    public static volatile g98<? super gxl<fqh>, ? extends fqh> f;
    public static volatile g98<? super fqh, ? extends fqh> g;
    public static volatile g98<? super fqh, ? extends fqh> h;
    public static volatile g98<? super fqh, ? extends fqh> i;
    public static volatile g98<? super fqh, ? extends fqh> j;
    public static volatile g98<? super f28, ? extends f28> k;
    public static volatile g98<? super ocd, ? extends ocd> l;
    public static volatile g98<? super ix3, ? extends ix3> m;
    public static volatile g98<? super yib, ? extends yib> n;
    public static volatile g98<? super lki, ? extends lki> o;
    public static volatile g98<? super sk3, ? extends sk3> p;
    public static volatile mk1<? super f28, ? super itl, ? extends itl> q;
    public static volatile mk1<? super yib, ? super ijb, ? extends ijb> r;
    public static volatile mk1<? super ocd, ? super bed, ? extends bed> s;
    public static volatile mk1<? super lki, ? super eli, ? extends eli> t;
    public static volatile mk1<? super sk3, ? super bl3, ? extends bl3> u;
    public static volatile mk1<? super j7e, ? super itl[], ? extends itl[]> v;
    public static volatile py1 w;
    public static volatile boolean x;
    public static volatile boolean y;

    public gfh() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> ijb<? super T> A(yib<T> yibVar, ijb<? super T> ijbVar) {
        mk1<? super yib, ? super ijb, ? extends ijb> mk1Var = r;
        return mk1Var != null ? (ijb) a(mk1Var, yibVar, ijbVar) : ijbVar;
    }

    public static <T> bed<? super T> B(ocd<T> ocdVar, bed<? super T> bedVar) {
        mk1<? super ocd, ? super bed, ? extends bed> mk1Var = s;
        return mk1Var != null ? (bed) a(mk1Var, ocdVar, bedVar) : bedVar;
    }

    public static <T> eli<? super T> C(lki<T> lkiVar, eli<? super T> eliVar) {
        mk1<? super lki, ? super eli, ? extends eli> mk1Var = t;
        return mk1Var != null ? (eli) a(mk1Var, lkiVar, eliVar) : eliVar;
    }

    public static <T> itl<? super T> D(f28<T> f28Var, itl<? super T> itlVar) {
        mk1<? super f28, ? super itl, ? extends itl> mk1Var = q;
        return mk1Var != null ? (itl) a(mk1Var, f28Var, itlVar) : itlVar;
    }

    public static void E(g98<? super fqh, ? extends fqh> g98Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        g = g98Var;
    }

    public static void F(a04<? super Throwable> a04Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        a = a04Var;
    }

    public static void G(g98<? super fqh, ? extends fqh> g98Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        i = g98Var;
    }

    public static void H(g98<? super fqh, ? extends fqh> g98Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        j = g98Var;
    }

    public static void I(mk1<? super sk3, ? super bl3, ? extends bl3> mk1Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        u = mk1Var;
    }

    public static void J(mk1<? super f28, ? super itl, ? extends itl> mk1Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        q = mk1Var;
    }

    public static void K(mk1<? super yib, ijb, ? extends ijb> mk1Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        r = mk1Var;
    }

    public static void L(mk1<? super ocd, ? super bed, ? extends bed> mk1Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        s = mk1Var;
    }

    public static void M(mk1<? super j7e, ? super itl[], ? extends itl[]> mk1Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        v = mk1Var;
    }

    public static void N(mk1<? super lki, ? super eli, ? extends eli> mk1Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        t = mk1Var;
    }

    public static void O(g98<? super fqh, ? extends fqh> g98Var) {
        if (x) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        h = g98Var;
    }

    public static void P(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static <T, U, R> R a(mk1<T, U, R> mk1Var, T t2, U u2) {
        try {
            return mk1Var.apply(t2, u2);
        } catch (Throwable th) {
            throw ExceptionHelper.h(th);
        }
    }

    public static <T, R> R b(g98<T, R> g98Var, T t2) {
        try {
            return g98Var.apply(t2);
        } catch (Throwable th) {
            throw ExceptionHelper.h(th);
        }
    }

    public static fqh c(g98<? super gxl<fqh>, ? extends fqh> g98Var, gxl<fqh> gxlVar) {
        Object objB = b(g98Var, gxlVar);
        Objects.requireNonNull(objB, "Scheduler Supplier result can't be null");
        return (fqh) objB;
    }

    public static fqh d(gxl<fqh> gxlVar) {
        try {
            fqh fqhVar = gxlVar.get();
            Objects.requireNonNull(fqhVar, "Scheduler Supplier result can't be null");
            return fqhVar;
        } catch (Throwable th) {
            throw ExceptionHelper.h(th);
        }
    }

    public static fqh e(Executor executor, boolean z, boolean z2) {
        return new ExecutorScheduler(executor, z, z2);
    }

    public static fqh f(gxl<fqh> gxlVar) {
        Objects.requireNonNull(gxlVar, "Scheduler Supplier can't be null");
        g98<? super gxl<fqh>, ? extends fqh> g98Var = c;
        return g98Var == null ? d(gxlVar) : c(g98Var, gxlVar);
    }

    public static fqh g(gxl<fqh> gxlVar) {
        Objects.requireNonNull(gxlVar, "Scheduler Supplier can't be null");
        g98<? super gxl<fqh>, ? extends fqh> g98Var = e;
        return g98Var == null ? d(gxlVar) : c(g98Var, gxlVar);
    }

    public static fqh h(gxl<fqh> gxlVar) {
        Objects.requireNonNull(gxlVar, "Scheduler Supplier can't be null");
        g98<? super gxl<fqh>, ? extends fqh> g98Var = f;
        return g98Var == null ? d(gxlVar) : c(g98Var, gxlVar);
    }

    public static fqh i(gxl<fqh> gxlVar) {
        Objects.requireNonNull(gxlVar, "Scheduler Supplier can't be null");
        g98<? super gxl<fqh>, ? extends fqh> g98Var = d;
        return g98Var == null ? d(gxlVar) : c(g98Var, gxlVar);
    }

    public static boolean j(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static boolean k() {
        return y;
    }

    public static void l() {
        x = true;
    }

    public static sk3 m(sk3 sk3Var) {
        g98<? super sk3, ? extends sk3> g98Var = p;
        return g98Var != null ? (sk3) b(g98Var, sk3Var) : sk3Var;
    }

    public static <T> ix3<T> n(ix3<T> ix3Var) {
        g98<? super ix3, ? extends ix3> g98Var = m;
        return g98Var != null ? (ix3) b(g98Var, ix3Var) : ix3Var;
    }

    public static <T> f28<T> o(f28<T> f28Var) {
        g98<? super f28, ? extends f28> g98Var = k;
        return g98Var != null ? (f28) b(g98Var, f28Var) : f28Var;
    }

    public static <T> yib<T> p(yib<T> yibVar) {
        g98<? super yib, ? extends yib> g98Var = n;
        return g98Var != null ? (yib) b(g98Var, yibVar) : yibVar;
    }

    public static <T> ocd<T> q(ocd<T> ocdVar) {
        g98<? super ocd, ? extends ocd> g98Var = l;
        return g98Var != null ? (ocd) b(g98Var, ocdVar) : ocdVar;
    }

    public static <T> lki<T> r(lki<T> lkiVar) {
        g98<? super lki, ? extends lki> g98Var = o;
        return g98Var != null ? (lki) b(g98Var, lkiVar) : lkiVar;
    }

    public static boolean s() {
        py1 py1Var = w;
        if (py1Var == null) {
            return false;
        }
        try {
            return py1Var.getAsBoolean();
        } catch (Throwable th) {
            throw ExceptionHelper.h(th);
        }
    }

    public static fqh t(fqh fqhVar) {
        g98<? super fqh, ? extends fqh> g98Var = g;
        return g98Var == null ? fqhVar : (fqh) b(g98Var, fqhVar);
    }

    public static void u(Throwable th) {
        a04<? super Throwable> a04Var = a;
        if (th == null) {
            th = ExceptionHelper.b("onError called with a null Throwable.");
        } else if (!j(th)) {
            th = new UndeliverableException(th);
        }
        if (a04Var != null) {
            try {
                a04Var.accept(th);
                return;
            } catch (Throwable th2) {
                P(th2);
            }
        }
        th.getClass();
        P(th);
    }

    public static fqh v(fqh fqhVar) {
        g98<? super fqh, ? extends fqh> g98Var = i;
        return g98Var == null ? fqhVar : (fqh) b(g98Var, fqhVar);
    }

    public static fqh w(fqh fqhVar) {
        g98<? super fqh, ? extends fqh> g98Var = j;
        return g98Var == null ? fqhVar : (fqh) b(g98Var, fqhVar);
    }

    public static Runnable x(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        g98<? super Runnable, ? extends Runnable> g98Var = b;
        return g98Var == null ? runnable : (Runnable) b(g98Var, runnable);
    }

    public static fqh y(fqh fqhVar) {
        g98<? super fqh, ? extends fqh> g98Var = h;
        return g98Var == null ? fqhVar : (fqh) b(g98Var, fqhVar);
    }

    public static bl3 z(sk3 sk3Var, bl3 bl3Var) {
        mk1<? super sk3, ? super bl3, ? extends bl3> mk1Var = u;
        return mk1Var != null ? (bl3) a(mk1Var, sk3Var, bl3Var) : bl3Var;
    }
}
