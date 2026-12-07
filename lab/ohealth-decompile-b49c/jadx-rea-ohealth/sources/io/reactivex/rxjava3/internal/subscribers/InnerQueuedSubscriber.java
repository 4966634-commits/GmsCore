package io.reactivex.rxjava3.internal.subscribers;

import com.oplus.aiunit.vision.d6f;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.h7a;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<ktl> implements v28<T>, ktl {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final h7a<T> parent;
    final int prefetch;
    long produced;
    volatile sji<T> queue;

    public InnerQueuedSubscriber(h7a<T> h7aVar, int i) {
        this.parent = h7aVar;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        } else {
            this.parent.drain();
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.setOnce(this, ktlVar)) {
            if (ktlVar instanceof h6f) {
                h6f h6fVar = (h6f) ktlVar;
                int iRequestFusion = h6fVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = h6fVar;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = h6fVar;
                    d6f.f(ktlVar, this.prefetch);
                    return;
                }
            }
            this.queue = d6f.a(this.prefetch);
            d6f.f(ktlVar, this.prefetch);
        }
    }

    public sji<T> queue() {
        return this.queue;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 < this.limit) {
                this.produced = j2;
            } else {
                this.produced = 0L;
                get().request(j2);
            }
        }
    }

    public void setDone() {
        this.done = true;
    }
}
