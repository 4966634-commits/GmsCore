package io.reactivex.rxjava3.internal.operators.parallel;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.pji;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;

/* loaded from: classes12.dex */
final class ParallelJoin$JoinSubscription<T> extends ParallelJoin$JoinSubscriptionBase<T> {
    private static final long serialVersionUID = 6312374661811000451L;

    public ParallelJoin$JoinSubscription(itl<? super T> itlVar, int i, int i2) {
        super(itlVar, i, i2);
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0060, code lost:
    
        if (r12 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0062, code lost:
    
        if (r15 == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        r3.onComplete();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0067, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
    
        if (r15 == false) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drainLoop() {
        boolean z;
        long j;
        T tPoll;
        ParallelJoin$JoinInnerSubscriber<T>[] parallelJoin$JoinInnerSubscriberArr = this.subscribers;
        int length = parallelJoin$JoinInnerSubscriberArr.length;
        itl<? super T> itlVar = this.downstream;
        int iAddAndGet = 1;
        do {
            long j2 = this.requested.get();
            long j3 = 0;
            while (true) {
                z = false;
                if (j3 == j2) {
                    j = 0;
                    break;
                }
                if (!this.cancelled) {
                    Throwable th = this.errors.get();
                    if (th == null) {
                        boolean z2 = this.done.get() == 0;
                        int i = 0;
                        boolean z3 = true;
                        while (true) {
                            if (i >= parallelJoin$JoinInnerSubscriberArr.length) {
                                break;
                            }
                            ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber = parallelJoin$JoinInnerSubscriberArr[i];
                            j = 0;
                            pji<T> pjiVar = parallelJoin$JoinInnerSubscriber.queue;
                            if (pjiVar != null && (tPoll = pjiVar.poll()) != null) {
                                itlVar.onNext(tPoll);
                                parallelJoin$JoinInnerSubscriber.requestOne();
                                j3++;
                                if (j3 == j2) {
                                    break;
                                } else {
                                    z3 = false;
                                }
                            }
                            i++;
                        }
                    } else {
                        cleanup();
                        itlVar.onError(th);
                        return;
                    }
                } else {
                    cleanup();
                    return;
                }
            }
            if (j3 == j2) {
                if (this.cancelled) {
                    cleanup();
                    return;
                }
                Throwable th2 = this.errors.get();
                if (th2 != null) {
                    cleanup();
                    itlVar.onError(th2);
                    return;
                }
                boolean z4 = this.done.get() == 0;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        pji<T> pjiVar2 = parallelJoin$JoinInnerSubscriberArr[i2].queue;
                        if (pjiVar2 != null && !pjiVar2.isEmpty()) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
                if (z4 && z) {
                    itlVar.onComplete();
                    return;
                }
            }
            if (j3 != j) {
                b01.e(this.requested, j3);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onComplete() {
        this.done.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onError(Throwable th) {
        if (this.errors.compareAndSet(null, th)) {
            cancelAll();
            drain();
        } else if (th != this.errors.get()) {
            gfh.u(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.parallel.ParallelJoin$JoinSubscriptionBase
    public void onNext(ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber, T t) {
        if (get() == 0 && compareAndSet(0, 1)) {
            if (this.requested.get() != 0) {
                this.downstream.onNext(t);
                if (this.requested.get() != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                parallelJoin$JoinInnerSubscriber.request(1L);
            } else if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t)) {
                cancelAll();
                MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                if (this.errors.compareAndSet(null, missingBackpressureException)) {
                    this.downstream.onError(missingBackpressureException);
                    return;
                } else {
                    gfh.u(missingBackpressureException);
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else if (!parallelJoin$JoinInnerSubscriber.getQueue().offer(t)) {
            cancelAll();
            onError(new MissingBackpressureException("Queue full?!"));
            return;
        } else if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }
}
