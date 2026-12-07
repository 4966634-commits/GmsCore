package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableGroupBy$State<T, K> extends BasicIntQueueSubscription<T> implements j4f<T> {
    static final int ABANDONED = 2;
    static final int ABANDONED_HAS_SUBSCRIBER = 3;
    static final int FRESH = 0;
    static final int HAS_SUBSCRIBER = 1;
    private static final long serialVersionUID = -3852313036005250360L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final c4l<T> queue;
    final AtomicLong requested = new AtomicLong();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicReference<itl<? super T>> actual = new AtomicReference<>();
    final AtomicInteger once = new AtomicInteger();
    final AtomicBoolean evictOnce = new AtomicBoolean();

    public FlowableGroupBy$State(int i, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k, boolean z) {
        this.queue = new c4l<>(i);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k;
        this.delayError = z;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            cancelParent();
            drain();
        }
    }

    public void cancelParent() {
        if ((this.once.get() & 2) == 0 && this.evictOnce.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, itl<? super T> itlVar, boolean z3, long j, boolean z4) {
        if (this.cancelled.get()) {
            cleanupQueue(j, z4);
            return true;
        }
        if (!z) {
            return false;
        }
        if (z3) {
            if (!z2) {
                return false;
            }
            this.cancelled.lazySet(true);
            Throwable th = this.error;
            if (th != null) {
                itlVar.onError(th);
            } else {
                itlVar.onComplete();
                replenishParent(j, z4);
            }
            return true;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.clear();
            this.cancelled.lazySet(true);
            itlVar.onError(th2);
            return true;
        }
        if (!z2) {
            return false;
        }
        this.cancelled.lazySet(true);
        itlVar.onComplete();
        replenishParent(j, z4);
        return true;
    }

    public void cleanupQueue(long j, boolean z) {
        while (this.queue.poll() != null) {
            j++;
        }
        replenishParent(j, z);
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public void clear() {
        c4l<T> c4lVar = this.queue;
        while (c4lVar.poll() != null) {
            this.produced++;
        }
        tryReplenish();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    public void drainFused() {
        Throwable th;
        c4l<T> c4lVar = this.queue;
        itl<? super T> itlVar = this.actual.get();
        int iAddAndGet = 1;
        while (true) {
            if (itlVar != null) {
                if (this.cancelled.get()) {
                    return;
                }
                boolean z = this.done;
                if (z && !this.delayError && (th = this.error) != null) {
                    c4lVar.clear();
                    itlVar.onError(th);
                    return;
                }
                itlVar.onNext(null);
                if (z) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        itlVar.onError(th2);
                        return;
                    } else {
                        itlVar.onComplete();
                        return;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (itlVar == null) {
                itlVar = this.actual.get();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0012, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drainNormal() {
        c4l<T> c4lVar = this.queue;
        boolean z = this.delayError;
        itl<? super T> itlVar = this.actual.get();
        AtomicBoolean atomicBoolean = this.cancelled;
        itl<? super T> itlVar2 = itlVar;
        int iAddAndGet = 1;
        while (true) {
            if (atomicBoolean.get()) {
                cleanupQueue(0L, false);
            } else if (itlVar2 != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z2 = this.done;
                    T tPoll = c4lVar.poll();
                    boolean z3 = tPoll == null;
                    if (!checkTerminated(z2, z3, itlVar2, z, j2, !z3)) {
                        if (z3) {
                            break;
                        }
                        itlVar2.onNext(tPoll);
                        j2++;
                    }
                }
                if (j2 != j || !checkTerminated(this.done, c4lVar.isEmpty(), itlVar2, z, j2, false)) {
                    if (j2 != 0) {
                        b01.e(this.requested, j2);
                        requestParent(j2);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (itlVar2 == null) {
                itlVar2 = this.actual.get();
            }
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        if (this.queue.isEmpty()) {
            tryReplenish();
            return true;
        }
        tryReplenish();
        return false;
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public T poll() {
        T tPoll = this.queue.poll();
        if (tPoll != null) {
            this.produced++;
            return tPoll;
        }
        tryReplenish();
        return null;
    }

    public void replenishParent(long j, boolean z) {
        if (z) {
            j++;
        }
        if (j != 0) {
            requestParent(j);
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.g6f
    public int requestFusion(int i) {
        return 0;
    }

    public void requestParent(long j) {
        if ((this.once.get() & 2) == 0) {
            this.parent.requestGroup(j);
        }
    }

    @Override // com.oplus.aiunit.vision.j4f
    public void subscribe(itl<? super T> itlVar) {
        int i;
        do {
            i = this.once.get();
            if ((i & 1) != 0) {
                EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), itlVar);
                return;
            }
        } while (!this.once.compareAndSet(i, i | 1));
        itlVar.onSubscribe(this);
        this.actual.lazySet(itlVar);
        if (this.cancelled.get()) {
            this.actual.lazySet(null);
        } else {
            drain();
        }
    }

    public boolean tryAbandon() {
        return this.once.get() == 0 && this.once.compareAndSet(0, 2);
    }

    public boolean tryComplete() {
        boolean zCompareAndSet = this.evictOnce.compareAndSet(false, true);
        this.done = true;
        drain();
        return zCompareAndSet;
    }

    public void tryReplenish() {
        int i = this.produced;
        if (i != 0) {
            this.produced = 0;
            requestParent(i);
        }
    }
}
