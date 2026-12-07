package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.observers.ConsumerSingleObserver;
import io.reactivex.rxjava3.internal.operators.mixed.SingleFlatMapObservable;
import io.reactivex.rxjava3.internal.operators.single.SingleCache;
import io.reactivex.rxjava3.internal.operators.single.SingleCreate;
import io.reactivex.rxjava3.internal.operators.single.SingleDoFinally;
import io.reactivex.rxjava3.internal.operators.single.SingleFlatMap;
import io.reactivex.rxjava3.internal.operators.single.SingleObserveOn;
import io.reactivex.rxjava3.internal.operators.single.SingleSubscribeOn;
import io.reactivex.rxjava3.internal.operators.single.SingleTimeout;
import io.reactivex.rxjava3.internal.operators.single.SingleTimer;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public abstract class lki<T> implements lli<T> {
    public static lki<Long> B(long j, TimeUnit timeUnit) {
        return C(j, timeUnit, mqh.a());
    }

    public static lki<Long> C(long j, TimeUnit timeUnit, fqh fqhVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.r(new SingleTimer(j, timeUnit, fqhVar));
    }

    public static <T> lki<T> E(lli<T> lliVar) {
        Objects.requireNonNull(lliVar, "source is null");
        return lliVar instanceof lki ? gfh.r((lki) lliVar) : gfh.r(new zki(lliVar));
    }

    public static <T> lki<T> f(gli<T> gliVar) {
        Objects.requireNonNull(gliVar, "source is null");
        return gfh.r(new SingleCreate(gliVar));
    }

    public static <T> lki<T> l(gxl<? extends Throwable> gxlVar) {
        Objects.requireNonNull(gxlVar, "supplier is null");
        return gfh.r(new wki(gxlVar));
    }

    public static <T> lki<T> m(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return l(Functions.j(th));
    }

    public static <T> lki<T> q(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return gfh.r(new yki(callable));
    }

    public static <T> lki<T> r(T t) {
        Objects.requireNonNull(t, "item is null");
        return gfh.r(new ali(t));
    }

    public final lki<T> A(long j, TimeUnit timeUnit, fqh fqhVar, lli<? extends T> lliVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.r(new SingleTimeout(this, j, timeUnit, fqhVar, lliVar));
    }

    public final <R> R D(nki<T, ? extends R> nkiVar) {
        Objects.requireNonNull(nkiVar, "converter is null");
        return nkiVar.a(this);
    }

    @Override // com.oplus.aiunit.vision.lli
    public final void a(eli<? super T> eliVar) {
        Objects.requireNonNull(eliVar, "observer is null");
        eli<? super T> eliVarC = gfh.C(this, eliVar);
        Objects.requireNonNull(eliVarC, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            x(eliVarC);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            u17.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final io.reactivex.rxjava3.disposables.a b(a04<? super T> a04Var, a04<? super Throwable> a04Var2) {
        Objects.requireNonNull(a04Var, "onSuccess is null");
        Objects.requireNonNull(a04Var2, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(a04Var, a04Var2);
        a(consumerSingleObserver);
        return consumerSingleObserver;
    }

    public final T c() {
        bp1 bp1Var = new bp1();
        a(bp1Var);
        return (T) bp1Var.a();
    }

    public final lki<T> d() {
        return gfh.r(new SingleCache(this));
    }

    public final <R> lki<R> e(qli<? super T, ? extends R> qliVar) {
        Objects.requireNonNull(qliVar, "transformer is null");
        return E(qliVar.a(this));
    }

    public final lki<T> g(long j, TimeUnit timeUnit) {
        return h(j, timeUnit, mqh.a(), false);
    }

    public final lki<T> h(long j, TimeUnit timeUnit, fqh fqhVar, boolean z) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.r(new oki(this, j, timeUnit, fqhVar, z));
    }

    public final lki<T> i(qr qrVar) {
        Objects.requireNonNull(qrVar, "onFinally is null");
        return gfh.r(new SingleDoFinally(this, qrVar));
    }

    public final lki<T> j(a04<? super Throwable> a04Var) {
        Objects.requireNonNull(a04Var, "onError is null");
        return gfh.r(new tki(this, a04Var));
    }

    public final lki<T> k(a04<? super T> a04Var) {
        Objects.requireNonNull(a04Var, "onSuccess is null");
        return gfh.r(new uki(this, a04Var));
    }

    public final yib<T> n(vse<? super T> vseVar) {
        Objects.requireNonNull(vseVar, "predicate is null");
        return gfh.p(new djb(this, vseVar));
    }

    public final <R> lki<R> o(g98<? super T, ? extends lli<? extends R>> g98Var) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.r(new SingleFlatMap(this, g98Var));
    }

    public final <R> ocd<R> p(g98<? super T, ? extends udd<? extends R>> g98Var) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.q(new SingleFlatMapObservable(this, g98Var));
    }

    public final <R> lki<R> s(g98<? super T, ? extends R> g98Var) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.r(new dli(this, g98Var));
    }

    public final lki<T> t(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.r(new SingleObserveOn(this, fqhVar));
    }

    public final lki<T> u(g98<Throwable, ? extends T> g98Var) {
        Objects.requireNonNull(g98Var, "itemSupplier is null");
        return gfh.r(new fli(this, g98Var, null));
    }

    public final io.reactivex.rxjava3.disposables.a v() {
        return b(Functions.e(), Functions.f);
    }

    public final io.reactivex.rxjava3.disposables.a w(a04<? super T> a04Var) {
        return b(a04Var, Functions.f);
    }

    public abstract void x(eli<? super T> eliVar);

    public final lki<T> y(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.r(new SingleSubscribeOn(this, fqhVar));
    }

    public final lki<T> z(long j, TimeUnit timeUnit) {
        return A(j, timeUnit, mqh.a(), null);
    }
}
