package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ktl;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableZip$ZipCoordinator<T, R> extends AtomicInteger implements ktl {
    private static final long serialVersionUID = -2434867452883857743L;
    volatile boolean cancelled;
    final Object[] current;
    final boolean delayErrors;
    final itl<? super R> downstream;
    final AtomicThrowable errors;
    final AtomicLong requested;
    final FlowableZip$ZipSubscriber<T, R>[] subscribers;
    final g98<? super Object[], ? extends R> zipper;

    public FlowableZip$ZipCoordinator(itl<? super R> itlVar, g98<? super Object[], ? extends R> g98Var, int i, int i2, boolean z) {
        this.downstream = itlVar;
        this.zipper = g98Var;
        this.delayErrors = z;
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = new FlowableZip$ZipSubscriber[i];
        for (int i3 = 0; i3 < i; i3++) {
            flowableZip$ZipSubscriberArr[i3] = new FlowableZip$ZipSubscriber<>(this, i2);
        }
        this.current = new Object[i];
        this.subscribers = flowableZip$ZipSubscriberArr;
        this.requested = new AtomicLong();
        this.errors = new AtomicThrowable();
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
    }

    public void cancelAll() {
        for (FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber : this.subscribers) {
            flowableZip$ZipSubscriber.cancel();
        }
    }

    public void drain() {
        long j;
        T tPoll;
        T tPoll2;
        if (getAndIncrement() != 0) {
            return;
        }
        itl<? super R> itlVar = this.downstream;
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = this.subscribers;
        int length = flowableZip$ZipSubscriberArr.length;
        Object[] objArr = this.current;
        int iAddAndGet = 1;
        do {
            long j2 = this.requested.get();
            long j3 = 0;
            while (true) {
                if (j2 == j3) {
                    j = 0;
                    break;
                }
                if (this.cancelled) {
                    return;
                }
                if (!this.delayErrors && this.errors.get() != null) {
                    cancelAll();
                    this.errors.tryTerminateConsumer(itlVar);
                    return;
                }
                boolean z = false;
                for (int i = 0; i < length; i++) {
                    FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber = flowableZip$ZipSubscriberArr[i];
                    if (objArr[i] == null) {
                        boolean z2 = flowableZip$ZipSubscriber.done;
                        sji<T> sjiVar = flowableZip$ZipSubscriber.queue;
                        if (sjiVar != null) {
                            try {
                                tPoll2 = sjiVar.poll();
                            } catch (Throwable th) {
                                u17.b(th);
                                this.errors.tryAddThrowableOrReport(th);
                                if (!this.delayErrors) {
                                    cancelAll();
                                    this.errors.tryTerminateConsumer(itlVar);
                                    return;
                                } else {
                                    tPoll2 = null;
                                    z2 = true;
                                }
                            }
                        } else {
                            tPoll2 = null;
                        }
                        boolean z3 = tPoll2 == null;
                        if (z2 && z3) {
                            cancelAll();
                            this.errors.tryTerminateConsumer(itlVar);
                            return;
                        } else if (z3) {
                            z = true;
                        } else {
                            objArr[i] = tPoll2;
                        }
                    }
                }
                j = 0;
                if (z) {
                    break;
                }
                try {
                    R rApply = this.zipper.apply(objArr.clone());
                    Objects.requireNonNull(rApply, "The zipper returned a null value");
                    itlVar.onNext(rApply);
                    j3++;
                    Arrays.fill(objArr, (Object) null);
                } catch (Throwable th2) {
                    u17.b(th2);
                    cancelAll();
                    this.errors.tryAddThrowableOrReport(th2);
                    this.errors.tryTerminateConsumer(itlVar);
                    return;
                }
            }
            if (j2 == j3) {
                if (this.cancelled) {
                    return;
                }
                if (!this.delayErrors && this.errors.get() != null) {
                    cancelAll();
                    this.errors.tryTerminateConsumer(itlVar);
                    return;
                }
                for (int i2 = 0; i2 < length; i2++) {
                    FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber2 = flowableZip$ZipSubscriberArr[i2];
                    if (objArr[i2] == null) {
                        boolean z4 = flowableZip$ZipSubscriber2.done;
                        sji<T> sjiVar2 = flowableZip$ZipSubscriber2.queue;
                        if (sjiVar2 != null) {
                            try {
                                tPoll = sjiVar2.poll();
                            } catch (Throwable th3) {
                                u17.b(th3);
                                this.errors.tryAddThrowableOrReport(th3);
                                if (!this.delayErrors) {
                                    cancelAll();
                                    this.errors.tryTerminateConsumer(itlVar);
                                    return;
                                } else {
                                    tPoll = null;
                                    z4 = true;
                                }
                            }
                        } else {
                            tPoll = null;
                        }
                        boolean z5 = tPoll == null;
                        if (z4 && z5) {
                            cancelAll();
                            this.errors.tryTerminateConsumer(itlVar);
                            return;
                        } else if (!z5) {
                            objArr[i2] = tPoll;
                        }
                    }
                }
            }
            if (j3 != j) {
                for (FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber3 : flowableZip$ZipSubscriberArr) {
                    flowableZip$ZipSubscriber3.request(j3);
                }
                if (j2 != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j3);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public void error(FlowableZip$ZipSubscriber<T, R> flowableZip$ZipSubscriber, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            flowableZip$ZipSubscriber.done = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            b01.a(this.requested, j);
            drain();
        }
    }

    public void subscribe(j4f<? extends T>[] j4fVarArr, int i) {
        FlowableZip$ZipSubscriber<T, R>[] flowableZip$ZipSubscriberArr = this.subscribers;
        for (int i2 = 0; i2 < i && !this.cancelled; i2++) {
            if (!this.delayErrors && this.errors.get() != null) {
                return;
            }
            j4fVarArr[i2].subscribe(flowableZip$ZipSubscriberArr[i2]);
        }
    }
}
