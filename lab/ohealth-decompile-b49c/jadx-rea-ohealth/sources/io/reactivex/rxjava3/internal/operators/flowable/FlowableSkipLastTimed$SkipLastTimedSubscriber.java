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
final class FlowableSkipLastTimed$SkipLastTimedSubscriber<T> extends AtomicInteger implements v28<T>, ktl {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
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

    public FlowableSkipLastTimed$SkipLastTimedSubscriber(itl<? super T> itlVar, long j, TimeUnit timeUnit, fqh fqhVar, int i, boolean z) {
        this.downstream = itlVar;
        this.time = j;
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

    public boolean checkTerminated(boolean z, boolean z2, itl<? super T> itlVar, boolean z3) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (z3) {
            if (!z2) {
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
        if (!z2) {
            return false;
        }
        itlVar.onComplete();
        return true;
    }

    public void drain() {
        long j;
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super T> itlVar = this.downstream;
        c4l<Object> c4lVar = this.queue;
        boolean z = this.delayError;
        TimeUnit timeUnit = this.unit;
        fqh fqhVar = this.scheduler;
        long j2 = this.time;
        int iAddAndGet = 1;
        do {
            long j3 = this.requested.get();
            long j4 = 0;
            while (true) {
                if (j4 == j3) {
                    j = 0;
                    break;
                }
                boolean z2 = this.done;
                Long l = (Long) c4lVar.peek();
                boolean z3 = l == null;
                boolean z4 = (z3 || l.longValue() <= fqhVar.now(timeUnit) - j2) ? z3 : true;
                j = 0;
                if (checkTerminated(z2, z4, itlVar, z)) {
                    return;
                }
                if (z4) {
                    break;
                }
                c4lVar.poll();
                itlVar.onNext(c4lVar.poll());
                j4++;
            }
            if (j4 != j) {
                b01.e(this.requested, j4);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.queue.l(Long.valueOf(this.scheduler.now(this.unit)), t);
        drain();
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
