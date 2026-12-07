package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.core.BackpressureStrategy;
import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.observers.LambdaObserver;
import io.reactivex.rxjava3.internal.operators.flowable.FlowableOnBackpressureError;
import io.reactivex.rxjava3.internal.operators.observable.ObservableCombineLatest;
import io.reactivex.rxjava3.internal.operators.observable.ObservableConcatMap;
import io.reactivex.rxjava3.internal.operators.observable.ObservableCreate;
import io.reactivex.rxjava3.internal.operators.observable.ObservableDoFinally;
import io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMap;
import io.reactivex.rxjava3.internal.operators.observable.ObservableFlatMapMaybe;
import io.reactivex.rxjava3.internal.operators.observable.ObservableInterval;
import io.reactivex.rxjava3.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.rxjava3.internal.operators.observable.ObservableObserveOn;
import io.reactivex.rxjava3.internal.operators.observable.ObservableRange;
import io.reactivex.rxjava3.internal.operators.observable.ObservableRepeatUntil;
import io.reactivex.rxjava3.internal.operators.observable.ObservableRepeatWhen;
import io.reactivex.rxjava3.internal.operators.observable.ObservableReplay;
import io.reactivex.rxjava3.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.rxjava3.internal.operators.observable.ObservableScalarXMap;
import io.reactivex.rxjava3.internal.operators.observable.ObservableSubscribeOn;
import io.reactivex.rxjava3.internal.operators.observable.ObservableThrottleFirstTimed;
import io.reactivex.rxjava3.internal.operators.observable.ObservableThrottleLatest;
import io.reactivex.rxjava3.internal.operators.observable.ObservableTimeoutTimed;
import io.reactivex.rxjava3.internal.operators.observable.ObservableTimer;
import io.reactivex.rxjava3.internal.operators.observable.ObservableUnsubscribeOn;
import io.reactivex.rxjava3.internal.operators.observable.ObservableZip;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public abstract class ocd<T> implements udd<T> {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            a = iArr;
            try {
                iArr[BackpressureStrategy.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BackpressureStrategy.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BackpressureStrategy.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[BackpressureStrategy.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T> ocd<T> I() {
        return gfh.q(bdd.i);
    }

    public static <T> ocd<T> J(gxl<? extends Throwable> gxlVar) {
        Objects.requireNonNull(gxlVar, "supplier is null");
        return gfh.q(new cdd(gxlVar));
    }

    public static <T> ocd<T> K(Throwable th) {
        Objects.requireNonNull(th, "throwable is null");
        return J(Functions.j(th));
    }

    public static ocd<Long> N0(long j, TimeUnit timeUnit) {
        return O0(j, timeUnit, mqh.a());
    }

    public static ocd<Long> O0(long j, TimeUnit timeUnit, fqh fqhVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableTimer(Math.max(j, 0L), timeUnit, fqhVar));
    }

    @SafeVarargs
    public static <T> ocd<T> V(T... tArr) {
        Objects.requireNonNull(tArr, "items is null");
        return tArr.length == 0 ? I() : tArr.length == 1 ? d0(tArr[0]) : gfh.q(new edd(tArr));
    }

    public static <T> ocd<T> V0(udd<T> uddVar) {
        Objects.requireNonNull(uddVar, "source is null");
        return uddVar instanceof ocd ? gfh.q((ocd) uddVar) : gfh.q(new hdd(uddVar));
    }

    public static <T> ocd<T> W(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return gfh.q(new fdd(callable));
    }

    public static <T1, T2, R> ocd<R> W0(udd<? extends T1> uddVar, udd<? extends T2> uddVar2, mk1<? super T1, ? super T2, ? extends R> mk1Var) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        Objects.requireNonNull(mk1Var, "zipper is null");
        return d1(Functions.l(mk1Var), false, g(), uddVar, uddVar2);
    }

    public static <T> ocd<T> X(Iterable<? extends T> iterable) {
        Objects.requireNonNull(iterable, "source is null");
        return gfh.q(new gdd(iterable));
    }

    public static <T1, T2, T3, R> ocd<R> X0(udd<? extends T1> uddVar, udd<? extends T2> uddVar2, udd<? extends T3> uddVar3, h98<? super T1, ? super T2, ? super T3, ? extends R> h98Var) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        Objects.requireNonNull(uddVar3, "source3 is null");
        Objects.requireNonNull(h98Var, "zipper is null");
        return d1(Functions.m(h98Var), false, g(), uddVar, uddVar2, uddVar3);
    }

    public static <T1, T2, T3, T4, R> ocd<R> Y0(udd<? extends T1> uddVar, udd<? extends T2> uddVar2, udd<? extends T3> uddVar3, udd<? extends T4> uddVar4, i98<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> i98Var) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        Objects.requireNonNull(uddVar3, "source3 is null");
        Objects.requireNonNull(uddVar4, "source4 is null");
        Objects.requireNonNull(i98Var, "zipper is null");
        return d1(Functions.n(i98Var), false, g(), uddVar, uddVar2, uddVar3, uddVar4);
    }

    public static <T1, T2, T3, T4, T5, R> ocd<R> Z0(udd<? extends T1> uddVar, udd<? extends T2> uddVar2, udd<? extends T3> uddVar3, udd<? extends T4> uddVar4, udd<? extends T5> uddVar5, j98<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> j98Var) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        Objects.requireNonNull(uddVar3, "source3 is null");
        Objects.requireNonNull(uddVar4, "source4 is null");
        Objects.requireNonNull(uddVar5, "source5 is null");
        Objects.requireNonNull(j98Var, "zipper is null");
        return d1(Functions.o(j98Var), false, g(), uddVar, uddVar2, uddVar3, uddVar4, uddVar5);
    }

    public static ocd<Long> a0(long j, long j2, TimeUnit timeUnit, fqh fqhVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, fqhVar));
    }

    public static <T1, T2, T3, T4, T5, T6, R> ocd<R> a1(udd<? extends T1> uddVar, udd<? extends T2> uddVar2, udd<? extends T3> uddVar3, udd<? extends T4> uddVar4, udd<? extends T5> uddVar5, udd<? extends T6> uddVar6, k98<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> k98Var) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        Objects.requireNonNull(uddVar3, "source3 is null");
        Objects.requireNonNull(uddVar4, "source4 is null");
        Objects.requireNonNull(uddVar5, "source5 is null");
        Objects.requireNonNull(uddVar6, "source6 is null");
        Objects.requireNonNull(k98Var, "zipper is null");
        return d1(Functions.p(k98Var), false, g(), uddVar, uddVar2, uddVar3, uddVar4, uddVar5, uddVar6);
    }

    public static ocd<Long> b0(long j, TimeUnit timeUnit) {
        return a0(j, j, timeUnit, mqh.a());
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> ocd<R> b1(udd<? extends T1> uddVar, udd<? extends T2> uddVar2, udd<? extends T3> uddVar3, udd<? extends T4> uddVar4, udd<? extends T5> uddVar5, udd<? extends T6> uddVar6, udd<? extends T7> uddVar7, l98<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> l98Var) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        Objects.requireNonNull(uddVar3, "source3 is null");
        Objects.requireNonNull(uddVar4, "source4 is null");
        Objects.requireNonNull(uddVar5, "source5 is null");
        Objects.requireNonNull(uddVar6, "source6 is null");
        Objects.requireNonNull(uddVar7, "source7 is null");
        Objects.requireNonNull(l98Var, "zipper is null");
        return d1(Functions.q(l98Var), false, g(), uddVar, uddVar2, uddVar3, uddVar4, uddVar5, uddVar6, uddVar7);
    }

    public static ocd<Long> c0(long j, long j2, long j3, long j4, TimeUnit timeUnit, fqh fqhVar) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        }
        if (j2 == 0) {
            return I().t(j3, timeUnit, fqhVar);
        }
        long j5 = (j2 - 1) + j;
        if (j > 0 && j5 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, fqhVar));
    }

    public static <T, R> ocd<R> c1(Iterable<? extends udd<? extends T>> iterable, g98<? super Object[], ? extends R> g98Var) {
        Objects.requireNonNull(g98Var, "zipper is null");
        Objects.requireNonNull(iterable, "sources is null");
        return gfh.q(new ObservableZip(null, iterable, g98Var, g(), false));
    }

    public static <T> ocd<T> d0(T t) {
        Objects.requireNonNull(t, "item is null");
        return gfh.q(new io.reactivex.rxjava3.internal.operators.observable.c(t));
    }

    @SafeVarargs
    public static <T, R> ocd<R> d1(g98<? super Object[], ? extends R> g98Var, boolean z, int i, udd<? extends T>... uddVarArr) {
        Objects.requireNonNull(uddVarArr, "sources is null");
        if (uddVarArr.length == 0) {
            return I();
        }
        Objects.requireNonNull(g98Var, "zipper is null");
        fcd.b(i, "bufferSize");
        return gfh.q(new ObservableZip(uddVarArr, null, g98Var, i, z));
    }

    @SafeVarargs
    public static <T> ocd<T> f0(udd<? extends T>... uddVarArr) {
        return V(uddVarArr).P(Functions.g(), uddVarArr.length);
    }

    public static int g() {
        return f28.a();
    }

    public static <T> ocd<T> g0() {
        return gfh.q(kdd.i);
    }

    public static <T1, T2, R> ocd<R> i(udd<? extends T1> uddVar, udd<? extends T2> uddVar2, mk1<? super T1, ? super T2, ? extends R> mk1Var) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        Objects.requireNonNull(mk1Var, "combiner is null");
        return l(new udd[]{uddVar, uddVar2}, Functions.l(mk1Var), g());
    }

    public static <T, R> ocd<R> j(Iterable<? extends udd<? extends T>> iterable, g98<? super Object[], ? extends R> g98Var) {
        return k(iterable, g98Var, g());
    }

    public static <T, R> ocd<R> k(Iterable<? extends udd<? extends T>> iterable, g98<? super Object[], ? extends R> g98Var, int i) {
        Objects.requireNonNull(iterable, "sources is null");
        Objects.requireNonNull(g98Var, "combiner is null");
        fcd.b(i, "bufferSize");
        return gfh.q(new ObservableCombineLatest(null, iterable, g98Var, i << 1, false));
    }

    public static <T, R> ocd<R> l(udd<? extends T>[] uddVarArr, g98<? super Object[], ? extends R> g98Var, int i) {
        Objects.requireNonNull(uddVarArr, "sources is null");
        if (uddVarArr.length == 0) {
            return I();
        }
        Objects.requireNonNull(g98Var, "combiner is null");
        fcd.b(i, "bufferSize");
        return gfh.q(new ObservableCombineLatest(uddVarArr, null, g98Var, i << 1, false));
    }

    public static <T> ocd<T> n(udd<? extends T> uddVar, udd<? extends T> uddVar2) {
        Objects.requireNonNull(uddVar, "source1 is null");
        Objects.requireNonNull(uddVar2, "source2 is null");
        return o(uddVar, uddVar2);
    }

    @SafeVarargs
    public static <T> ocd<T> o(udd<? extends T>... uddVarArr) {
        Objects.requireNonNull(uddVarArr, "sources is null");
        return uddVarArr.length == 0 ? I() : uddVarArr.length == 1 ? V0(uddVarArr[0]) : gfh.q(new ObservableConcatMap(V(uddVarArr), Functions.g(), g(), ErrorMode.BOUNDARY));
    }

    public static <T> ocd<T> q(odd<T> oddVar) {
        Objects.requireNonNull(oddVar, "source is null");
        return gfh.q(new ObservableCreate(oddVar));
    }

    public static ocd<Integer> q0(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i2);
        }
        if (i2 == 0) {
            return I();
        }
        if (i2 == 1) {
            return d0(Integer.valueOf(i));
        }
        if (i + (i2 - 1) <= 2147483647L) {
            return gfh.q(new ObservableRange(i, i2));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    public static <T> ocd<T> r(gxl<? extends udd<? extends T>> gxlVar) {
        Objects.requireNonNull(gxlVar, "supplier is null");
        return gfh.q(new tcd(gxlVar));
    }

    public final ocd<T> A(qr qrVar) {
        return D(Functions.e(), qrVar);
    }

    public final ocd<T> A0(T t) {
        return o(d0(t), this);
    }

    public final ocd<T> B(a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, qr qrVar2) {
        Objects.requireNonNull(a04Var, "onNext is null");
        Objects.requireNonNull(a04Var2, "onError is null");
        Objects.requireNonNull(qrVar, "onComplete is null");
        Objects.requireNonNull(qrVar2, "onAfterTerminate is null");
        return gfh.q(new xcd(this, a04Var, a04Var2, qrVar, qrVar2));
    }

    public final io.reactivex.rxjava3.disposables.a B0(a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar) {
        Objects.requireNonNull(a04Var, "onNext is null");
        Objects.requireNonNull(a04Var2, "onError is null");
        Objects.requireNonNull(qrVar, "onComplete is null");
        LambdaObserver lambdaObserver = new LambdaObserver(a04Var, a04Var2, qrVar, Functions.e());
        subscribe(lambdaObserver);
        return lambdaObserver;
    }

    public final ocd<T> C(a04<? super Throwable> a04Var) {
        a04<? super T> a04VarE = Functions.e();
        qr qrVar = Functions.c;
        return B(a04VarE, a04Var, qrVar, qrVar);
    }

    public abstract void C0(bed<? super T> bedVar);

    public final ocd<T> D(a04<? super io.reactivex.rxjava3.disposables.a> a04Var, qr qrVar) {
        Objects.requireNonNull(a04Var, "onSubscribe is null");
        Objects.requireNonNull(qrVar, "onDispose is null");
        return gfh.q(new ycd(this, a04Var, qrVar));
    }

    public final ocd<T> D0(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableSubscribeOn(this, fqhVar));
    }

    public final ocd<T> E(a04<? super T> a04Var) {
        a04<? super Throwable> a04VarE = Functions.e();
        qr qrVar = Functions.c;
        return B(a04Var, a04VarE, qrVar, qrVar);
    }

    public final <E extends bed<? super T>> E E0(E e) {
        subscribe(e);
        return e;
    }

    public final ocd<T> F(a04<? super io.reactivex.rxjava3.disposables.a> a04Var) {
        return D(a04Var, Functions.c);
    }

    public final ocd<T> F0(vse<? super T> vseVar) {
        Objects.requireNonNull(vseVar, "stopPredicate is null");
        return gfh.q(new xdd(this, vseVar));
    }

    public final ocd<T> G(qr qrVar) {
        Objects.requireNonNull(qrVar, "onTerminate is null");
        return B(Functions.e(), Functions.a(qrVar), qrVar, Functions.c);
    }

    public final ocd<T> G0(long j, TimeUnit timeUnit) {
        return H0(j, timeUnit, mqh.a());
    }

    public final lki<T> H(long j) {
        if (j >= 0) {
            return gfh.r(new zcd(this, j, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j);
    }

    public final ocd<T> H0(long j, TimeUnit timeUnit, fqh fqhVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableThrottleFirstTimed(this, j, timeUnit, fqhVar));
    }

    public final ocd<T> I0(long j, TimeUnit timeUnit, fqh fqhVar, boolean z) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableThrottleLatest(this, j, timeUnit, fqhVar, z));
    }

    public final ocd<T> J0(long j, TimeUnit timeUnit, boolean z) {
        return I0(j, timeUnit, mqh.a(), z);
    }

    public final ocd<T> K0(long j, TimeUnit timeUnit) {
        return M0(j, timeUnit, null, mqh.a());
    }

    public final ocd<T> L(vse<? super T> vseVar) {
        Objects.requireNonNull(vseVar, "predicate is null");
        return gfh.q(new ddd(this, vseVar));
    }

    public final ocd<T> L0(long j, TimeUnit timeUnit, udd<? extends T> uddVar) {
        Objects.requireNonNull(uddVar, "fallback is null");
        return M0(j, timeUnit, uddVar, mqh.a());
    }

    public final lki<T> M() {
        return H(0L);
    }

    public final ocd<T> M0(long j, TimeUnit timeUnit, udd<? extends T> uddVar, fqh fqhVar) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableTimeoutTimed(this, j, timeUnit, fqhVar, uddVar));
    }

    public final <R> ocd<R> N(g98<? super T, ? extends udd<? extends R>> g98Var) {
        return Q(g98Var, false);
    }

    public final <R> ocd<R> P(g98<? super T, ? extends udd<? extends R>> g98Var, int i) {
        return S(g98Var, false, i, g());
    }

    public final <R> R P0(rcd<T, ? extends R> rcdVar) {
        Objects.requireNonNull(rcdVar, "converter is null");
        return rcdVar.b(this);
    }

    public final <R> ocd<R> Q(g98<? super T, ? extends udd<? extends R>> g98Var, boolean z) {
        return R(g98Var, z, Integer.MAX_VALUE);
    }

    public final f28<T> Q0(BackpressureStrategy backpressureStrategy) {
        Objects.requireNonNull(backpressureStrategy, "strategy is null");
        m28 m28Var = new m28(this);
        int i = a.a[backpressureStrategy.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? m28Var.p() : gfh.o(new FlowableOnBackpressureError(m28Var)) : m28Var : m28Var.s() : m28Var.r();
    }

    public final <R> ocd<R> R(g98<? super T, ? extends udd<? extends R>> g98Var, boolean z, int i) {
        return S(g98Var, z, i, g());
    }

    public final lki<List<T>> R0() {
        return S0(16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> ocd<R> S(g98<? super T, ? extends udd<? extends R>> g98Var, boolean z, int i, int i2) {
        Objects.requireNonNull(g98Var, "mapper is null");
        fcd.b(i, "maxConcurrency");
        fcd.b(i2, "bufferSize");
        if (!(this instanceof lph)) {
            return gfh.q(new ObservableFlatMap(this, g98Var, z, i, i2));
        }
        Object obj = ((lph) this).get();
        return obj == null ? I() : ObservableScalarXMap.a(obj, g98Var);
    }

    public final lki<List<T>> S0(int i) {
        fcd.b(i, "capacityHint");
        return gfh.r(new ydd(this, i));
    }

    public final <R> ocd<R> T(g98<? super T, ? extends ljb<? extends R>> g98Var) {
        return U(g98Var, false);
    }

    public final lki<List<T>> T0(Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (lki<List<T>>) R0().s(Functions.k(comparator));
    }

    public final <R> ocd<R> U(g98<? super T, ? extends ljb<? extends R>> g98Var, boolean z) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.q(new ObservableFlatMapMaybe(this, g98Var, z));
    }

    public final ocd<T> U0(fqh fqhVar) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ObservableUnsubscribeOn(this, fqhVar));
    }

    public final sk3 Y() {
        return gfh.m(new idd(this));
    }

    public final T a() {
        yo1 yo1Var = new yo1();
        subscribe(yo1Var);
        T tA = yo1Var.a();
        if (tA != null) {
            return tA;
        }
        throw new NoSuchElementException();
    }

    public final io.reactivex.rxjava3.disposables.a b(a04<? super T> a04Var, a04<? super Throwable> a04Var2) {
        return B0(a04Var, a04Var2, Functions.c);
    }

    public final io.reactivex.rxjava3.disposables.a c() {
        return B0(Functions.e(), Functions.f, Functions.c);
    }

    public final io.reactivex.rxjava3.disposables.a d(a04<? super T> a04Var) {
        return B0(a04Var, Functions.f, Functions.c);
    }

    public final T e() {
        ap1 ap1Var = new ap1();
        subscribe(ap1Var);
        T tA = ap1Var.a();
        if (tA != null) {
            return tA;
        }
        throw new NoSuchElementException();
    }

    public final <R> ocd<R> e0(g98<? super T, ? extends R> g98Var) {
        Objects.requireNonNull(g98Var, "mapper is null");
        return gfh.q(new jdd(this, g98Var));
    }

    public final <U, R> ocd<R> e1(udd<? extends U> uddVar, mk1<? super T, ? super U, ? extends R> mk1Var) {
        Objects.requireNonNull(uddVar, "other is null");
        return W0(this, uddVar, mk1Var);
    }

    public final void f(bed<? super T> bedVar) {
        Objects.requireNonNull(bedVar, "observer is null");
        qcd.a(this, bedVar);
    }

    public final <U> ocd<U> h(Class<U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return (ocd<U>) e0(Functions.c(cls));
    }

    public final ocd<T> h0(fqh fqhVar) {
        return i0(fqhVar, false, g());
    }

    public final ocd<T> i0(fqh fqhVar, boolean z, int i) {
        Objects.requireNonNull(fqhVar, "scheduler is null");
        fcd.b(i, "bufferSize");
        return gfh.q(new ObservableObserveOn(this, fqhVar, z, i));
    }

    public final <U> ocd<U> j0(Class<U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return L(Functions.h(cls)).h(cls);
    }

    public final ocd<T> k0() {
        return l0(Functions.b());
    }

    public final ocd<T> l0(vse<? super Throwable> vseVar) {
        Objects.requireNonNull(vseVar, "predicate is null");
        return gfh.q(new ldd(this, vseVar));
    }

    public final <R> ocd<R> m(zdd<? super T, ? extends R> zddVar) {
        Objects.requireNonNull(zddVar, "composer is null");
        return V0(zddVar.b(this));
    }

    public final ocd<T> m0(g98<? super Throwable, ? extends udd<? extends T>> g98Var) {
        Objects.requireNonNull(g98Var, "fallbackSupplier is null");
        return gfh.q(new mdd(this, g98Var));
    }

    public final ocd<T> n0(g98<? super Throwable, ? extends T> g98Var) {
        Objects.requireNonNull(g98Var, "itemSupplier is null");
        return gfh.q(new ndd(this, g98Var));
    }

    public final ocd<T> o0(T t) {
        Objects.requireNonNull(t, "item is null");
        return n0(Functions.i(t));
    }

    public final ocd<T> p(udd<? extends T> uddVar) {
        Objects.requireNonNull(uddVar, "other is null");
        return n(this, uddVar);
    }

    public final ocd<T> p0() {
        return gfh.q(new vcd(this));
    }

    public final ocd<T> r0(py1 py1Var) {
        Objects.requireNonNull(py1Var, "stop is null");
        return gfh.q(new ObservableRepeatUntil(this, py1Var));
    }

    public final ocd<T> s(long j, TimeUnit timeUnit) {
        return v(j, timeUnit, mqh.a(), false);
    }

    public final ocd<T> s0(g98<? super ocd<Object>, ? extends udd<?>> g98Var) {
        Objects.requireNonNull(g98Var, "handler is null");
        return gfh.q(new ObservableRepeatWhen(this, g98Var));
    }

    @Override // com.oplus.aiunit.vision.udd
    public final void subscribe(bed<? super T> bedVar) {
        Objects.requireNonNull(bedVar, "observer is null");
        try {
            bed<? super T> bedVarB = gfh.B(this, bedVar);
            Objects.requireNonNull(bedVarB, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            C0(bedVarB);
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

    public final ocd<T> t(long j, TimeUnit timeUnit, fqh fqhVar) {
        return v(j, timeUnit, fqhVar, false);
    }

    public final ix3<T> t0(int i) {
        fcd.b(i, "bufferSize");
        return ObservableReplay.h1(this, i, false);
    }

    public final ocd<T> u0(g98<? super ocd<Throwable>, ? extends udd<?>> g98Var) {
        Objects.requireNonNull(g98Var, "handler is null");
        return gfh.q(new ObservableRetryWhen(this, g98Var));
    }

    public final ocd<T> v(long j, TimeUnit timeUnit, fqh fqhVar, boolean z) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(fqhVar, "scheduler is null");
        return gfh.q(new ucd(this, j, timeUnit, fqhVar, z));
    }

    public final <R> ocd<R> v0(R r, mk1<R, ? super T, R> mk1Var) {
        Objects.requireNonNull(r, "initialValue is null");
        return w0(Functions.j(r), mk1Var);
    }

    public final ocd<T> w() {
        return x(Functions.g());
    }

    public final <R> ocd<R> w0(gxl<R> gxlVar, mk1<R, ? super T, R> mk1Var) {
        Objects.requireNonNull(gxlVar, "seedSupplier is null");
        Objects.requireNonNull(mk1Var, "accumulator is null");
        return gfh.q(new qdd(this, gxlVar, mk1Var));
    }

    public final <K> ocd<T> x(g98<? super T, K> g98Var) {
        Objects.requireNonNull(g98Var, "keySelector is null");
        return gfh.q(new wcd(this, g98Var, fcd.a()));
    }

    public final yib<T> x0() {
        return gfh.p(new rdd(this));
    }

    public final ocd<T> y(qr qrVar) {
        Objects.requireNonNull(qrVar, "onFinally is null");
        return gfh.q(new ObservableDoFinally(this, qrVar));
    }

    public final lki<T> y0() {
        return gfh.r(new sdd(this, null));
    }

    public final ocd<T> z(qr qrVar) {
        return B(Functions.e(), Functions.e(), qrVar, Functions.c);
    }

    public final ocd<T> z0(long j) {
        if (j >= 0) {
            return j == 0 ? gfh.q(this) : gfh.q(new tdd(this, j));
        }
        throw new IllegalArgumentException("count >= 0 expected but it was " + j);
    }
}
