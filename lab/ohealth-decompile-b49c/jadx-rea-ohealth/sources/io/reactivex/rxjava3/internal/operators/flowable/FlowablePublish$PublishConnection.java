package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.h6f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.v28;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.queue.SpscArrayQueue;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowablePublish$PublishConnection<T> extends AtomicInteger implements v28<T>, io.reactivex.rxjava3.disposables.a {
    static final FlowablePublish$InnerSubscription[] EMPTY = new FlowablePublish$InnerSubscription[0];
    static final FlowablePublish$InnerSubscription[] TERMINATED = new FlowablePublish$InnerSubscription[0];
    private static final long serialVersionUID = -1672047311619175801L;
    final int bufferSize;
    int consumed;
    final AtomicReference<FlowablePublish$PublishConnection<T>> current;
    volatile boolean done;
    Throwable error;
    volatile sji<T> queue;
    int sourceMode;
    final AtomicReference<ktl> upstream = new AtomicReference<>();
    final AtomicBoolean connect = new AtomicBoolean();
    final AtomicReference<FlowablePublish$InnerSubscription<T>[]> subscribers = new AtomicReference<>(EMPTY);

    public FlowablePublish$PublishConnection(AtomicReference<FlowablePublish$PublishConnection<T>> atomicReference, int i) {
        this.current = atomicReference;
        this.bufferSize = i;
    }

    public boolean add(FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription) {
        FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr;
        FlowablePublish$InnerSubscription[] flowablePublish$InnerSubscriptionArr2;
        do {
            flowablePublish$InnerSubscriptionArr = this.subscribers.get();
            if (flowablePublish$InnerSubscriptionArr == TERMINATED) {
                return false;
            }
            int length = flowablePublish$InnerSubscriptionArr.length;
            flowablePublish$InnerSubscriptionArr2 = new FlowablePublish$InnerSubscription[length + 1];
            System.arraycopy(flowablePublish$InnerSubscriptionArr, 0, flowablePublish$InnerSubscriptionArr2, 0, length);
            flowablePublish$InnerSubscriptionArr2[length] = flowablePublish$InnerSubscription;
        } while (!qxe.a(this.subscribers, flowablePublish$InnerSubscriptionArr, flowablePublish$InnerSubscriptionArr2));
        return true;
    }

    public boolean checkTerminated(boolean z, boolean z2) {
        if (!z || !z2) {
            return false;
        }
        Throwable th = this.error;
        if (th != null) {
            signalError(th);
            return true;
        }
        for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription : this.subscribers.getAndSet(TERMINATED)) {
            if (!flowablePublish$InnerSubscription.isCancelled()) {
                flowablePublish$InnerSubscription.downstream.onComplete();
            }
        }
        return true;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.subscribers.getAndSet(TERMINATED);
        qxe.a(this.current, this, null);
        SubscriptionHelper.cancel(this.upstream);
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        sji<T> sjiVar = this.queue;
        int i = this.consumed;
        int i2 = this.bufferSize;
        int i3 = i2 - (i2 >> 2);
        boolean z = this.sourceMode != 1;
        sji<T> sjiVar2 = sjiVar;
        int i4 = i;
        int iAddAndGet = 1;
        while (true) {
            if (sjiVar2 != null) {
                FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr = this.subscribers.get();
                long jMin = Long.MAX_VALUE;
                boolean z2 = false;
                for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription : flowablePublish$InnerSubscriptionArr) {
                    long j = flowablePublish$InnerSubscription.get();
                    if (j != Long.MIN_VALUE) {
                        jMin = Math.min(j - flowablePublish$InnerSubscription.emitted, jMin);
                        z2 = true;
                    }
                }
                if (!z2) {
                    jMin = 0;
                }
                for (long j2 = 0; jMin != j2; j2 = 0) {
                    boolean z3 = this.done;
                    try {
                        T tPoll = sjiVar2.poll();
                        boolean z4 = tPoll == null;
                        if (checkTerminated(z3, z4)) {
                            return;
                        }
                        if (z4) {
                            break;
                        }
                        for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription2 : flowablePublish$InnerSubscriptionArr) {
                            if (!flowablePublish$InnerSubscription2.isCancelled()) {
                                flowablePublish$InnerSubscription2.downstream.onNext(tPoll);
                                flowablePublish$InnerSubscription2.emitted++;
                            }
                        }
                        if (z && (i4 = i4 + 1) == i3) {
                            this.upstream.get().request(i3);
                            i4 = 0;
                        }
                        jMin--;
                        if (flowablePublish$InnerSubscriptionArr != this.subscribers.get()) {
                            break;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        this.upstream.get().cancel();
                        sjiVar2.clear();
                        this.done = true;
                        signalError(th);
                        return;
                    }
                }
                if (checkTerminated(this.done, sjiVar2.isEmpty())) {
                    return;
                }
            }
            this.consumed = i4;
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (sjiVar2 == null) {
                sjiVar2 = this.queue;
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.subscribers.get() == TERMINATED;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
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
        if (this.sourceMode != 0 || this.queue.offer(t)) {
            drain();
        } else {
            onError(new MissingBackpressureException("Prefetch queue is full?!"));
        }
    }

    @Override // com.oplus.aiunit.vision.v28, com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        if (SubscriptionHelper.setOnce(this.upstream, ktlVar)) {
            if (ktlVar instanceof h6f) {
                h6f h6fVar = (h6f) ktlVar;
                int iRequestFusion = h6fVar.requestFusion(7);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = h6fVar;
                    this.done = true;
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = h6fVar;
                    ktlVar.request(this.bufferSize);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.bufferSize);
            ktlVar.request(this.bufferSize);
        }
    }

    public void remove(FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription) {
        FlowablePublish$InnerSubscription<T>[] flowablePublish$InnerSubscriptionArr;
        FlowablePublish$InnerSubscription[] flowablePublish$InnerSubscriptionArr2;
        do {
            flowablePublish$InnerSubscriptionArr = this.subscribers.get();
            int length = flowablePublish$InnerSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (flowablePublish$InnerSubscriptionArr[i] == flowablePublish$InnerSubscription) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                flowablePublish$InnerSubscriptionArr2 = EMPTY;
            } else {
                FlowablePublish$InnerSubscription[] flowablePublish$InnerSubscriptionArr3 = new FlowablePublish$InnerSubscription[length - 1];
                System.arraycopy(flowablePublish$InnerSubscriptionArr, 0, flowablePublish$InnerSubscriptionArr3, 0, i);
                System.arraycopy(flowablePublish$InnerSubscriptionArr, i + 1, flowablePublish$InnerSubscriptionArr3, i, (length - i) - 1);
                flowablePublish$InnerSubscriptionArr2 = flowablePublish$InnerSubscriptionArr3;
            }
        } while (!qxe.a(this.subscribers, flowablePublish$InnerSubscriptionArr, flowablePublish$InnerSubscriptionArr2));
    }

    public void signalError(Throwable th) {
        for (FlowablePublish$InnerSubscription<T> flowablePublish$InnerSubscription : this.subscribers.getAndSet(TERMINATED)) {
            if (!flowablePublish$InnerSubscription.isCancelled()) {
                flowablePublish$InnerSubscription.downstream.onError(th);
            }
        }
    }
}
