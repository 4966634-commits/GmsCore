package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.jc6;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableDebounce$DebounceSubscriber<T, U> extends AtomicLong implements v28<T>, ktl {
    private static final long serialVersionUID = 6725975399620862591L;
    final g98<? super T, ? extends j4f<U>> debounceSelector;
    final AtomicReference<io.reactivex.rxjava3.disposables.a> debouncer = new AtomicReference<>();
    boolean done;
    final itl<? super T> downstream;
    volatile long index;
    ktl upstream;

    public static final class a<T, U> extends jc6<U> {
        public final FlowableDebounce$DebounceSubscriber<T, U> j;
        public final long k;
        public final T l;
        public boolean m;
        public final AtomicBoolean n = new AtomicBoolean();

        public a(FlowableDebounce$DebounceSubscriber<T, U> flowableDebounce$DebounceSubscriber, long j, T t) {
            this.j = flowableDebounce$DebounceSubscriber;
            this.k = j;
            this.l = t;
        }

        public void c() {
            if (this.n.compareAndSet(false, true)) {
                this.j.emit(this.k, this.l);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            c();
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (this.m) {
                gfh.u(th);
            } else {
                this.m = true;
                this.j.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(U u) {
            if (this.m) {
                return;
            }
            this.m = true;
            a();
            c();
        }
    }

    public FlowableDebounce$DebounceSubscriber(itl<? super T> itlVar, g98<? super T, ? extends j4f<U>> g98Var) {
        this.downstream = itlVar;
        this.debounceSelector = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this.debouncer);
    }

    public void emit(long j, T t) {
        if (j == this.index) {
            if (get() != 0) {
                this.downstream.onNext(t);
                b01.e(this, 1L);
            } else {
                cancel();
                this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        io.reactivex.rxjava3.disposables.a aVar = this.debouncer.get();
        if (DisposableHelper.isDisposed(aVar)) {
            return;
        }
        a aVar2 = (a) aVar;
        if (aVar2 != null) {
            aVar2.c();
        }
        DisposableHelper.dispose(this.debouncer);
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        DisposableHelper.dispose(this.debouncer);
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        long j = this.index + 1;
        this.index = j;
        io.reactivex.rxjava3.disposables.a aVar = this.debouncer.get();
        if (aVar != null) {
            aVar.dispose();
        }
        try {
            j4f<U> j4fVarApply = this.debounceSelector.apply(t);
            Objects.requireNonNull(j4fVarApply, "The publisher supplied is null");
            j4f<U> j4fVar = j4fVarApply;
            a aVar2 = new a(this, j, t);
            if (qxe.a(this.debouncer, aVar, aVar2)) {
                j4fVar.subscribe(aVar2);
            }
        } catch (Throwable th) {
            u17.b(th);
            cancel();
            this.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
            ktlVar.request(Long.MAX_VALUE);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this, j);
        }
    }
}
