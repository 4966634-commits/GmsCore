package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.hjb;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.kq3;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class MaybeMergeArray$MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements ijb<T> {
    private static final long serialVersionUID = -660395290758764731L;
    volatile boolean cancelled;
    long consumed;
    final itl<? super T> downstream;
    boolean outputFused;
    final hjb<Object> queue;
    final int sourceCount;
    final kq3 set = new kq3();
    final AtomicLong requested = new AtomicLong();
    final AtomicThrowable errors = new AtomicThrowable();

    public MaybeMergeArray$MergeMaybeObserver(itl<? super T> itlVar, int i, hjb<Object> hjbVar) {
        this.downstream = itlVar;
        this.sourceCount = i;
        this.queue = hjbVar;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.set.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public void clear() {
        this.queue.clear();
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
        itl<? super T> itlVar = this.downstream;
        hjb<Object> hjbVar = this.queue;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            Throwable th = this.errors.get();
            if (th != null) {
                hjbVar.clear();
                itlVar.onError(th);
                return;
            }
            boolean z = hjbVar.producerIndex() == this.sourceCount;
            if (!hjbVar.isEmpty()) {
                itlVar.onNext(null);
            }
            if (z) {
                itlVar.onComplete();
                return;
            } else {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        hjbVar.clear();
    }

    public void drainNormal() {
        itl<? super T> itlVar = this.downstream;
        hjb<Object> hjbVar = this.queue;
        long j = this.consumed;
        int iAddAndGet = 1;
        do {
            long j2 = this.requested.get();
            while (j != j2) {
                if (this.cancelled) {
                    hjbVar.clear();
                    return;
                }
                if (this.errors.get() != null) {
                    hjbVar.clear();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                } else {
                    if (hjbVar.consumerIndex() == this.sourceCount) {
                        itlVar.onComplete();
                        return;
                    }
                    Object objPoll = hjbVar.poll();
                    if (objPoll == null) {
                        break;
                    } else if (objPoll != NotificationLite.COMPLETE) {
                        itlVar.onNext(objPoll);
                        j++;
                    }
                }
            }
            if (j == j2) {
                if (this.errors.get() != null) {
                    hjbVar.clear();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                } else {
                    while (hjbVar.peek() == NotificationLite.COMPLETE) {
                        hjbVar.drop();
                    }
                    if (hjbVar.consumerIndex() == this.sourceCount) {
                        itlVar.onComplete();
                        return;
                    }
                }
            }
            this.consumed = j;
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public boolean isCancelled() {
        return this.cancelled;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        this.queue.offer(NotificationLite.COMPLETE);
        drain();
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.set.dispose();
            this.queue.offer(NotificationLite.COMPLETE);
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        this.set.a(aVar);
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.queue.offer(t);
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public T poll() {
        T t;
        do {
            t = (T) this.queue.poll();
        } while (t == NotificationLite.COMPLETE);
        return t;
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
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }
}
