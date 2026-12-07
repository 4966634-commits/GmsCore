package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;

/* loaded from: classes12.dex */
final class FlowableDoFinally$DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements v28<T> {
    private static final long serialVersionUID = 4109457741734051389L;
    final itl<? super T> downstream;
    final qr onFinally;
    h6f<T> qs;
    boolean syncFused;
    ktl upstream;

    public FlowableDoFinally$DoFinallySubscriber(itl<? super T> itlVar, qr qrVar) {
        this.downstream = itlVar;
        this.onFinally = qrVar;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.upstream.cancel();
        runFinally();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public void clear() {
        this.qs.clear();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return this.qs.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            if (ktlVar instanceof h6f) {
                this.qs = (h6f) ktlVar;
            }
            this.downstream.onSubscribe(this);
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public T poll() throws Throwable {
        T tPoll = this.qs.poll();
        if (tPoll == null && this.syncFused) {
            runFinally();
        }
        return tPoll;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void request(long j) {
        this.upstream.request(j);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.g6f
    public int requestFusion(int i) {
        h6f<T> h6fVar = this.qs;
        if (h6fVar == null || (i & 4) != 0) {
            return 0;
        }
        int iRequestFusion = h6fVar.requestFusion(i);
        if (iRequestFusion != 0) {
            this.syncFused = iRequestFusion == 1;
        }
        return iRequestFusion;
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
        }
    }
}
