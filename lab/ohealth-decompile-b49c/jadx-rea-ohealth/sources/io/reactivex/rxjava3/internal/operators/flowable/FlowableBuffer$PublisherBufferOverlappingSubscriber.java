package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.d6f;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.py1;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableBuffer$PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements v28<T>, ktl, py1 {
    private static final long serialVersionUID = -7370244972039324525L;
    final gxl<C> bufferSupplier;
    volatile boolean cancelled;
    boolean done;
    final itl<? super C> downstream;
    int index;
    long produced;
    final int size;
    final int skip;
    ktl upstream;
    final AtomicBoolean once = new AtomicBoolean();
    final ArrayDeque<C> buffers = new ArrayDeque<>();

    public FlowableBuffer$PublisherBufferOverlappingSubscriber(itl<? super C> itlVar, int i, int i2, gxl<C> gxlVar) {
        this.downstream = itlVar;
        this.size = i;
        this.skip = i2;
        this.bufferSupplier = gxlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    @Override // com.oplus.aiunit.vision.py1
    public boolean getAsBoolean() {
        return this.cancelled;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        long j = this.produced;
        if (j != 0) {
            b01.e(this, j);
        }
        d6f.c(this.downstream, this.buffers, this, this);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.done) {
            gfh.u(th);
            return;
        }
        this.done = true;
        this.buffers.clear();
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        ArrayDeque<C> arrayDeque = this.buffers;
        int i = this.index;
        int i2 = i + 1;
        if (i == 0) {
            try {
                C c = this.bufferSupplier.get();
                Objects.requireNonNull(c, "The bufferSupplier returned a null buffer");
                arrayDeque.offer(c);
            } catch (Throwable th) {
                u17.b(th);
                cancel();
                onError(th);
                return;
            }
        }
        Collection collection = (Collection) arrayDeque.peek();
        if (collection.size() + 1 == this.size) {
            arrayDeque.poll();
            collection.add(t);
            this.produced++;
            this.downstream.onNext(collection);
        }
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).add(t);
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
        if (!SubscriptionHelper.validate(j) || d6f.e(j, this.downstream, this.buffers, this, this)) {
            return;
        }
        if (this.once.get() || !this.once.compareAndSet(false, true)) {
            this.upstream.request(b01.d(this.skip, j));
        } else {
            this.upstream.request(b01.c(this.size, b01.d(this.skip, j - 1)));
        }
    }
}
