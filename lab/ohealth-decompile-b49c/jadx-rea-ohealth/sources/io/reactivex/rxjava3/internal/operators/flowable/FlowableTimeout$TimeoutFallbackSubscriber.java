package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import com.oplus.aiunit.vision.w28;
import com.oplus.aiunit.vision.x28;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableTimeout$TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements v28<T>, w28 {
    private static final long serialVersionUID = 3764492702657003550L;
    long consumed;
    final itl<? super T> downstream;
    j4f<? extends T> fallback;
    final AtomicLong index;
    final g98<? super T, ? extends j4f<?>> itemTimeoutIndicator;
    final SequentialDisposable task;
    final AtomicReference<ktl> upstream;

    public FlowableTimeout$TimeoutFallbackSubscriber(itl<? super T> itlVar, g98<? super T, ? extends j4f<?>> g98Var, j4f<? extends T> j4fVar) {
        super(true);
        this.downstream = itlVar;
        this.itemTimeoutIndicator = g98Var;
        this.task = new SequentialDisposable();
        this.upstream = new AtomicReference<>();
        this.fallback = j4fVar;
        this.index = new AtomicLong();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter, com.oplus.aiunit.vision.ktl
    public void cancel() {
        super.cancel();
        this.task.dispose();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.task.dispose();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            gfh.u(th);
            return;
        }
        this.task.dispose();
        this.downstream.onError(th);
        this.task.dispose();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = j + 1;
            if (this.index.compareAndSet(j, j2)) {
                io.reactivex.rxjava3.disposables.a aVar = this.task.get();
                if (aVar != null) {
                    aVar.dispose();
                }
                this.consumed++;
                this.downstream.onNext(t);
                try {
                    j4f<?> j4fVarApply = this.itemTimeoutIndicator.apply(t);
                    Objects.requireNonNull(j4fVarApply, "The itemTimeoutIndicator returned a null Publisher.");
                    j4f<?> j4fVar = j4fVarApply;
                    FlowableTimeout$TimeoutConsumer flowableTimeout$TimeoutConsumer = new FlowableTimeout$TimeoutConsumer(j2, this);
                    if (this.task.replace(flowableTimeout$TimeoutConsumer)) {
                        j4fVar.subscribe(flowableTimeout$TimeoutConsumer);
                    }
                } catch (Throwable th) {
                    u17.b(th);
                    this.upstream.get().cancel();
                    this.index.getAndSet(Long.MAX_VALUE);
                    this.downstream.onError(th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.setOnce(this.upstream, ktlVar)) {
            setSubscription(ktlVar);
        }
    }

    @Override // com.oplus.aiunit.vision.y28
    public void onTimeout(long j) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            SubscriptionHelper.cancel(this.upstream);
            j4f<? extends T> j4fVar = this.fallback;
            this.fallback = null;
            long j2 = this.consumed;
            if (j2 != 0) {
                produced(j2);
            }
            j4fVar.subscribe(new x28(this.downstream, this));
        }
    }

    @Override // com.oplus.aiunit.vision.w28
    public void onTimeoutError(long j, Throwable th) {
        if (!this.index.compareAndSet(j, Long.MAX_VALUE)) {
            gfh.u(th);
        } else {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(th);
        }
    }

    public void startFirstTimeout(j4f<?> j4fVar) {
        if (j4fVar != null) {
            FlowableTimeout$TimeoutConsumer flowableTimeout$TimeoutConsumer = new FlowableTimeout$TimeoutConsumer(0L, this);
            if (this.task.replace(flowableTimeout$TimeoutConsumer)) {
                j4fVar.subscribe(flowableTimeout$TimeoutConsumer);
            }
        }
    }
}
