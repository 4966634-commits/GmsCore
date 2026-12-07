package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableTakeLast$TakeLastSubscriber<T> extends ArrayDeque<T> implements v28<T>, ktl {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    volatile boolean done;
    final itl<? super T> downstream;
    ktl upstream;
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger wip = new AtomicInteger();

    public FlowableTakeLast$TakeLastSubscriber(itl<? super T> itlVar, int i) {
        this.downstream = itlVar;
        this.count = i;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    public void drain() {
        if (this.wip.getAndIncrement() == 0) {
            itl<? super T> itlVar = this.downstream;
            long jE = this.requested.get();
            while (!this.cancelled) {
                if (this.done) {
                    long j = 0;
                    while (j != jE) {
                        if (this.cancelled) {
                            return;
                        }
                        T tPoll = poll();
                        if (tPoll == null) {
                            itlVar.onComplete();
                            return;
                        } else {
                            itlVar.onNext(tPoll);
                            j++;
                        }
                    }
                    if (isEmpty()) {
                        itlVar.onComplete();
                        return;
                    } else if (j != 0) {
                        jE = b01.e(this.requested, j);
                    }
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.count == size()) {
            poll();
        }
        offer(t);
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
            b01.a(this.requested, j);
            drain();
        }
    }
}
