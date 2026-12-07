package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeCreate;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeFlatten;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeObserveOn;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeSubscribeOn;
import io.reactivex.rxjava3.internal.operators.maybe.MaybeZipArray;
import java.util.Objects;
import java.util.concurrent.Callable;

/* loaded from: classes12.dex */
public abstract class yib<T> implements ljb<T> {
    public static <T> yib<T> b(jjb<T> jjbVar) {
        Objects.requireNonNull(jjbVar, "onSubscribe is null");
        return gfh.p(new MaybeCreate(jjbVar));
    }

    public static <T> yib<T> d() {
        return gfh.p(bjb.i);
    }

    public static <T> yib<T> g(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return gfh.p(new fjb(callable));
    }

    public static <T> yib<T> h(T t) {
        Objects.requireNonNull(t, "item is null");
        return gfh.p(new gjb(t));
    }

    public static <T1, T2, R> yib<R> p(ljb<? extends T1> ljbVar, ljb<? extends T2> ljbVar2, mk1<? super T1, ? super T2, ? extends R> mk1Var) {
        Objects.requireNonNull(ljbVar, "source1 is null");
        Objects.requireNonNull(ljbVar2, "source2 is null");
        Objects.requireNonNull(mk1Var, "zipper is null");
        return q(Functions.l(mk1Var), ljbVar, ljbVar2);
    }

    @SafeVarargs
    public static <T, R> yib<R> q(g98<? super Object[], ? extends R> g98Var, ljb<? extends T>... ljbVarArr) {
        Objects.requireNonNull(ljbVarArr, "sources is null");
        if (ljbVarArr.length == 0) {
            return d();
        }
        Objects.requireNonNull(g98Var, "zipper is null");
        return gfh.p(new MaybeZipArray(ljbVarArr, g98Var));
    }

    @Override // com.oplus.aiunit.vision.ljb
    public final void a(ijb<? super T> ijbVar) {
        Objects.requireNonNull(ijbVar, "observer is null");
        ijb<? super T> ijbVarA = gfh.A(this, ijbVar);
        Objects.requireNonNull(ijbVarA, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            m(ijbVarA);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            u17.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final yib<T> c(a04<? super T> a04Var) {
        a04 a04VarE = Functions.e();
        Objects.requireNonNull(a04Var, "onSuccess is null");
        a04 a04VarE2 = Functions.e();
        qr qrVar = Functions.c;
        return gfh.p(new kjb(this, a04VarE, a04Var, a04VarE2, qrVar, qrVar, qrVar));
    }

    public final yib<T> e(vse<? super T> vseVar) {
        Objects.requireNonNull(vseVar, "predicate is null");
        return gfh.p(new cjb(this, vseVar));
    }

    public final <R> yib<R> f(g98<? super T, ? extends ljb<? extends R>> g98Var) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.p(new MaybeFlatten(this, g98Var));
    }

    public final <R> yib<R> i(g98<? super T, ? extends R> g98Var) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.p(new io.reactivex.rxjava3.internal.operators.maybe.a(this, g98Var));
    }

    public final yib<T> j(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.p(new MaybeObserveOn(this, fqhVar));
    }

    public final io.reactivex.rxjava3.disposables.a k() {
        return l(Functions.e(), Functions.f, Functions.c);
    }

    public final io.reactivex.rxjava3.disposables.a l(a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar) {
        Objects.requireNonNull(a04Var, "onSuccess is null");
        Objects.requireNonNull(a04Var2, "onError is null");
        Objects.requireNonNull(qrVar, "onComplete is null");
        return (io.reactivex.rxjava3.disposables.a) o(new MaybeCallbackObserver(a04Var, a04Var2, qrVar));
    }

    public abstract void m(ijb<? super T> ijbVar);

    public final yib<T> n(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.p(new MaybeSubscribeOn(this, fqhVar));
    }

    public final <E extends ijb<? super T>> E o(E e) {
        a(e);
        return e;
    }
}
