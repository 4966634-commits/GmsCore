package io.reactivex.rxjava3.internal.subscribers;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.on8;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public class StrictSubscriber<T> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final itl<? super T> downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<ktl> upstream = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(itl<? super T> itlVar) {
        this.downstream = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.done) {
            return;
        }
        SubscriptionHelper.cancel(this.upstream);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.done = true;
        on8.b(this.downstream, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.done = true;
        on8.d(this.downstream, th, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        on8.f(this.downstream, t, this, this.error);
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, ktlVar);
        } else {
            ktlVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (j > 0) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j));
    }
}
