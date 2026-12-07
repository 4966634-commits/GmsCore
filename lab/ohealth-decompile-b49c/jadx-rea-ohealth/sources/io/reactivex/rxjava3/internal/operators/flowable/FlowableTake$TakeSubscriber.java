package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableTake$TakeSubscriber<T> extends AtomicLong implements v28<T>, ktl {
    private static final long serialVersionUID = 2288246011222124525L;
    final itl<? super T> downstream;
    long remaining;
    ktl upstream;

    public FlowableTake$TakeSubscriber(itl<? super T> itlVar, long j) {
        this.downstream = itlVar;
        this.remaining = j;
        lazySet(j);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.remaining > 0) {
            this.remaining = 0L;
            this.downstream.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.remaining <= 0) {
            gfh.u(th);
        } else {
            this.remaining = 0L;
            this.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        long j = this.remaining;
        if (j > 0) {
            long j2 = j - 1;
            this.remaining = j2;
            this.downstream.onNext(t);
            if (j2 == 0) {
                this.upstream.cancel();
                this.downstream.onComplete();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            if (this.remaining == 0) {
                ktlVar.cancel();
                EmptySubscription.complete(this.downstream);
            } else {
                this.upstream = ktlVar;
                this.downstream.onSubscribe(this);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        long j2;
        long jMin;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if (j2 == 0) {
                    return;
                } else {
                    jMin = Math.min(j2, j);
                }
            } while (!compareAndSet(j2, j2 - jMin));
            this.upstream.request(jMin);
        }
    }
}
