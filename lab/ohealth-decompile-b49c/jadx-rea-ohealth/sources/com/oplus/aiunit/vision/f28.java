package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.core.BackpressureStrategy;
import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableCreate;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableFlatMapMaybe;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableFromIterable;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableInternalHelper$RequestMax;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableObserveOn;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureDrop;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableSubscribeOn;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableUnsubscribeOn;
import io.reactivex.rxjava3.internal.subscribers.LambdaSubscriber;
import io.reactivex.rxjava3.internal.subscribers.StrictSubscriber;
import java.util.Objects;

/* loaded from: classes12.dex */
public abstract class f28<T> implements j4f<T> {
    public static final int i = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    public static int a() {
        return i;
    }

    public static <T> f28<T> b(q28<T> q28Var, BackpressureStrategy backpressureStrategy) {
        Objects.requireNonNull(q28Var, "source is null");
        Objects.requireNonNull(backpressureStrategy, "mode is null");
        return gfh.o(new FlowableCreate(q28Var, backpressureStrategy));
    }

    public static <T> f28<T> e() {
        return gfh.o(k28.j);
    }

    public static <T> f28<T> k(Iterable<? extends T> iterable) {
        Objects.requireNonNull(iterable, "source is null");
        return gfh.o(new FlowableFromIterable(iterable));
    }

    public static <T> f28<T> l(j4f<? extends T> j4fVar) {
        if (j4fVar instanceof f28) {
            return gfh.o((f28) j4fVar);
        }
        Objects.requireNonNull(j4fVar, "publisher is null");
        return gfh.o(new n28(j4fVar));
    }

    public final f28<T> A(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.o(new FlowableUnsubscribeOn(this, fqhVar));
    }

    public final f28<T> c(a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, qr qrVar2) {
        Objects.requireNonNull(a04Var, "onNext is null");
        Objects.requireNonNull(a04Var2, "onError is null");
        Objects.requireNonNull(qrVar, "onComplete is null");
        Objects.requireNonNull(qrVar2, "onAfterTerminate is null");
        return gfh.o(new i28(this, a04Var, a04Var2, qrVar, qrVar2));
    }

    public final f28<T> d(a04<? super T> a04Var) {
        a04<? super Throwable> a04VarE = Functions.e();
        qr qrVar = Functions.c;
        return c(a04Var, a04VarE, qrVar, qrVar);
    }

    public final f28<T> f(vse<? super T> vseVar) {
        Objects.requireNonNull(vseVar, "predicate is null");
        return gfh.o(new l28(this, vseVar));
    }

    public final <R> f28<R> g(g98<? super T, ? extends j4f<? extends R>> g98Var) {
        return h(g98Var, false, a(), a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> f28<R> h(g98<? super T, ? extends j4f<? extends R>> g98Var, boolean z, int i2, int i3) {
        Objects.requireNonNull(g98Var, "mapper is null");
        fcd.b(i2, "maxConcurrency");
        fcd.b(i3, "bufferSize");
        if (!(this instanceof lph)) {
            return gfh.o(new FlowableFlatMap(this, g98Var, z, i2, i3));
        }
        Object obj = ((lph) this).get();
        return obj == null ? e() : t28.a(obj, g98Var);
    }

    public final <R> f28<R> i(g98<? super T, ? extends ljb<? extends R>> g98Var) {
        return j(g98Var, false, Integer.MAX_VALUE);
    }

    public final <R> f28<R> j(g98<? super T, ? extends ljb<? extends R>> g98Var, boolean z, int i2) {
        Objects.requireNonNull(g98Var, "mapper is null");
        fcd.b(i2, "maxConcurrency");
        return gfh.o(new FlowableFlatMapMaybe(this, g98Var, z, i2));
    }

    public final <R> f28<R> m(g98<? super T, ? extends R> g98Var) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.o(new o28(this, g98Var));
    }

    public final f28<T> n(fqh fqhVar) {
        return o(fqhVar, false, a());
    }

    public final f28<T> o(fqh fqhVar, boolean z, int i2) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        fcd.b(i2, "bufferSize");
        return gfh.o(new FlowableObserveOn(this, fqhVar, z, i2));
    }

    public final f28<T> p() {
        return q(a(), false, true);
    }

    public final f28<T> q(int i2, boolean z, boolean z2) {
        fcd.b(i2, "capacity");
        return gfh.o(new FlowableOnBackpressureBuffer(this, i2, z2, z, Functions.c));
    }

    public final f28<T> r() {
        return gfh.o(new FlowableOnBackpressureDrop(this));
    }

    public final f28<T> s() {
        return gfh.o(new FlowableOnBackpressureLatest(this));
    }

    @Override // com.oplus.aiunit.vision.j4f
    public final void subscribe(itl<? super T> itlVar) {
        if (itlVar instanceof v28) {
            w((v28) itlVar);
        } else {
            Objects.requireNonNull(itlVar, "subscriber is null");
            w(new StrictSubscriber(itlVar));
        }
    }

    public final io.reactivex.rxjava3.disposables.a t(a04<? super T> a04Var, a04<? super Throwable> a04Var2) {
        return v(a04Var, a04Var2, Functions.c);
    }

    public final io.reactivex.rxjava3.disposables.a v(a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar) {
        Objects.requireNonNull(a04Var, "onNext is null");
        Objects.requireNonNull(a04Var2, "onError is null");
        Objects.requireNonNull(qrVar, "onComplete is null");
        LambdaSubscriber lambdaSubscriber = new LambdaSubscriber(a04Var, a04Var2, qrVar, FlowableInternalHelper$RequestMax.INSTANCE);
        w(lambdaSubscriber);
        return lambdaSubscriber;
    }

    public final void w(v28<? super T> v28Var) {
        Objects.requireNonNull(v28Var, "subscriber is null");
        try {
            itl<? super T> itlVarD = gfh.D(this, v28Var);
            Objects.requireNonNull(itlVarD, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            x(itlVarD);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public abstract void x(itl<? super T> itlVar);

    public final f28<T> y(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return z(fqhVar, !(this instanceof FlowableCreate));
    }

    public final f28<T> z(fqh fqhVar, boolean z) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.o(new FlowableSubscribeOn(this, fqhVar, z));
    }
}
