package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class FlowableBuffer$PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -5616169793639412593L;
    C buffer;
    final gxl<C> bufferSupplier;
    boolean done;
    final itl<? super C> downstream;
    int index;
    final int size;
    final int skip;
    ktl upstream;

    public FlowableBuffer$PublisherBufferSkipSubscriber(itl<? super C> itlVar, int i, int i2, gxl<C> gxlVar) {
        this.downstream = itlVar;
        this.size = i;
        this.skip = i2;
        this.bufferSupplier = gxlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.upstream.cancel();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        C c = this.buffer;
        this.buffer = null;
        if (c != null) {
            this.downstream.onNext(c);
        }
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.done) {
            gfh.u(th);
            return;
        }
        this.done = true;
        this.buffer = null;
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        C c = this.buffer;
        int i = this.index;
        int i2 = i + 1;
        if (i == 0) {
            try {
                C c2 = this.bufferSupplier.get();
                Objects.requireNonNull(c2, "The bufferSupplier returned a null buffer");
                c = c2;
                this.buffer = c;
            } catch (Throwable th) {
                u17.b(th);
                cancel();
                onError(th);
                return;
            }
        }
        if (c != null) {
            c.add(t);
            if (c.size() == this.size) {
                this.buffer = null;
                this.downstream.onNext(c);
            }
        }
        if (i2 == this.skip) {
            i2 = 0;
        }
        this.index = i2;
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            if (get() != 0 || !compareAndSet(0, 1)) {
                this.upstream.request(b01.d(this.skip, j));
                return;
            }
            this.upstream.request(b01.c(b01.d(j, this.size), b01.d(this.skip - this.size, j - 1)));
        }
    }
}
