package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.pji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableScanSeed$ScanSeedSubscriber<T, R> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -1776795561228106469L;
    final mk1<R, ? super T, R> accumulator;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final itl<? super R> downstream;
    Throwable error;
    final int limit;
    final int prefetch;
    final pji<R> queue;
    final AtomicLong requested;
    ktl upstream;
    R value;

    public FlowableScanSeed$ScanSeedSubscriber(itl<? super R> itlVar, mk1<R, ? super T, R> mk1Var, R r, int i) {
        this.downstream = itlVar;
        this.accumulator = mk1Var;
        this.value = r;
        this.prefetch = i;
        this.limit = i - (i >> 2);
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i);
        this.queue = spscArrayQueue;
        spscArrayQueue.offer(r);
        this.requested = new AtomicLong();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super R> itlVar = this.downstream;
        pji<R> pjiVar = this.queue;
        int i = this.limit;
        int i2 = this.consumed;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (j2 != j) {
                if (this.cancelled) {
                    pjiVar.clear();
                    return;
                }
                boolean z = this.done;
                if (z && (th = this.error) != null) {
                    pjiVar.clear();
                    itlVar.onError(th);
                    return;
                }
                R rPoll = pjiVar.poll();
                boolean z2 = rPoll == null;
                if (z && z2) {
                    itlVar.onComplete();
                    return;
                }
                if (z2) {
                    break;
                }
                itlVar.onNext(rPoll);
                j2++;
                i2++;
                if (i2 == i) {
                    this.upstream.request(i);
                    i2 = 0;
                }
            }
            if (j2 == j && this.done) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    pjiVar.clear();
                    itlVar.onError(th2);
                    return;
                } else if (pjiVar.isEmpty()) {
                    itlVar.onComplete();
                    return;
                }
            }
            if (j2 != 0) {
                b01.e(this.requested, j2);
            }
            this.consumed = i2;
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.done) {
            gfh.u(th);
            return;
        }
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        try {
            R rApply = this.accumulator.apply(this.value, t);
            Objects.requireNonNull(rApply, "The accumulator returned a null value");
            this.value = rApply;
            this.queue.offer(rApply);
            drain();
        } catch (Throwable th) {
            u17.b(th);
            this.upstream.cancel();
            onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.validate(this.upstream, ktlVar)) {
            this.upstream = ktlVar;
            this.downstream.onSubscribe(this);
            ktlVar.request(this.prefetch - 1);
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
