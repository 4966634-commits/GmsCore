package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableTakeLastTimed$TakeLastTimedSubscriber<T> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    volatile boolean done;
    final itl<? super T> downstream;
    Throwable error;
    final c4l<Object> queue;
    final AtomicLong requested = new AtomicLong();
    final fqh scheduler;
    final long time;
    final TimeUnit unit;
    ktl upstream;

    public FlowableTakeLastTimed$TakeLastTimedSubscriber(itl<? super T> itlVar, long j, long j2, TimeUnit timeUnit, fqh fqhVar, int i, boolean z) {
        this.downstream = itlVar;
        this.count = j;
        this.time = j2;
        this.unit = timeUnit;
        this.scheduler = fqhVar;
        this.queue = new c4l<>(i);
        this.delayError = z;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public boolean checkTerminated(boolean z, itl<? super T> itlVar, boolean z2) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        }
        if (z2) {
            if (!z) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                itlVar.onError(th);
            } else {
                itlVar.onComplete();
            }
            return true;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.clear();
            itlVar.onError(th2);
            return true;
        }
        if (!z) {
            return false;
        }
        itlVar.onComplete();
        return true;
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super T> itlVar = this.downstream;
        c4l<Object> c4lVar = this.queue;
        boolean z = this.delayError;
        int iAddAndGet = 1;
        do {
            if (this.done) {
                if (checkTerminated(c4lVar.isEmpty(), itlVar, z)) {
                    return;
                }
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (checkTerminated(c4lVar.peek() == null, itlVar, z)) {
                        return;
                    }
                    if (j != j2) {
                        c4lVar.poll();
                        itlVar.onNext(c4lVar.poll());
                        j2++;
                    } else if (j2 != 0) {
                        b01.e(this.requested, j2);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        trim(this.scheduler.now(this.unit), this.queue);
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.delayError) {
            trim(this.scheduler.now(this.unit), this.queue);
        }
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        c4l<Object> c4lVar = this.queue;
        long jNow = this.scheduler.now(this.unit);
        c4lVar.l(Long.valueOf(jNow), t);
        trim(jNow, c4lVar);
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

    public void trim(long j, c4l<Object> c4lVar) {
        long j2 = this.time;
        long j3 = this.count;
        boolean z = j3 == Long.MAX_VALUE;
        while (!c4lVar.isEmpty()) {
            if (((Long) c4lVar.peek()).longValue() >= j - j2 && (z || (c4lVar.n() >> 1) <= j3)) {
                return;
            }
            c4lVar.poll();
            c4lVar.poll();
        }
    }
}
