package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.cr3;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableWithLatestFrom$WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements cr3<T>, ktl {
    private static final long serialVersionUID = -312246233408980075L;
    final mk1<? super T, ? super U, ? extends R> combiner;
    final itl<? super R> downstream;
    final AtomicReference<ktl> upstream = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<ktl> other = new AtomicReference<>();

    public FlowableWithLatestFrom$WithLatestFromSubscriber(itl<? super R> itlVar, mk1<? super T, ? super U, ? extends R> mk1Var) {
        this.downstream = itlVar;
        this.combiner = mk1Var;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (tryOnNext(t)) {
            return;
        }
        this.upstream.get().request(1L);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, ktlVar);
    }

    public void otherError(Throwable th) {
        SubscriptionHelper.cancel(this.upstream);
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
    }

    public boolean setOther(ktl ktlVar) {
        return SubscriptionHelper.setOnce(this.other, ktlVar);
    }

    @Override // com.oplus.aiunit.vision.cr3
    public boolean tryOnNext(T t) {
        U u = get();
        if (u != null) {
            try {
                R rApply = this.combiner.apply(t, u);
                Objects.requireNonNull(rApply, "The combiner returned a null value");
                this.downstream.onNext(rApply);
                return true;
            } catch (Throwable th) {
                u17.b(th);
                cancel();
                this.downstream.onError(th);
            }
        }
        return false;
    }
}
