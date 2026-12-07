package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.ok1;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.u28;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class FlowableSequenceEqualSingle$EqualCoordinator<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a, u28 {
    private static final long serialVersionUID = -6178010334400373240L;
    final ok1<? super T, ? super T> comparer;
    final eli<? super Boolean> downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final FlowableSequenceEqual$EqualSubscriber<T> first;
    final FlowableSequenceEqual$EqualSubscriber<T> second;
    T v1;
    T v2;

    public FlowableSequenceEqualSingle$EqualCoordinator(eli<? super Boolean> eliVar, int i, ok1<? super T, ? super T> ok1Var) {
        this.downstream = eliVar;
        this.comparer = ok1Var;
        this.first = new FlowableSequenceEqual$EqualSubscriber<>(this, i);
        this.second = new FlowableSequenceEqual$EqualSubscriber<>(this, i);
    }

    public void cancelAndClear() {
        this.first.cancel();
        this.first.clear();
        this.second.cancel();
        this.second.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.first.cancel();
        this.second.cancel();
        this.errors.tryTerminateAndReport();
        if (getAndIncrement() == 0) {
            this.first.clear();
            this.second.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.u28
    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        int iAddAndGet = 1;
        do {
            sji<T> sjiVar = this.first.queue;
            sji<T> sjiVar2 = this.second.queue;
            if (sjiVar != null && sjiVar2 != null) {
                while (!isDisposed()) {
                    if (this.errors.get() != null) {
                        cancelAndClear();
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    boolean z = this.first.done;
                    T tPoll = this.v1;
                    if (tPoll == null) {
                        try {
                            tPoll = sjiVar.poll();
                            this.v1 = tPoll;
                        } catch (Throwable th) {
                            u17.b(th);
                            cancelAndClear();
                            this.errors.tryAddThrowableOrReport(th);
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                    }
                    boolean z2 = tPoll == null;
                    boolean z3 = this.second.done;
                    T tPoll2 = this.v2;
                    if (tPoll2 == null) {
                        try {
                            tPoll2 = sjiVar2.poll();
                            this.v2 = tPoll2;
                        } catch (Throwable th2) {
                            u17.b(th2);
                            cancelAndClear();
                            this.errors.tryAddThrowableOrReport(th2);
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                    }
                    boolean z4 = tPoll2 == null;
                    if (z && z3 && z2 && z4) {
                        this.downstream.onSuccess(Boolean.TRUE);
                        return;
                    }
                    if (z && z3 && z2 != z4) {
                        cancelAndClear();
                        this.downstream.onSuccess(Boolean.FALSE);
                        return;
                    }
                    if (!z2 && !z4) {
                        try {
                            if (!this.comparer.a(tPoll, tPoll2)) {
                                cancelAndClear();
                                this.downstream.onSuccess(Boolean.FALSE);
                                return;
                            } else {
                                this.v1 = null;
                                this.v2 = null;
                                this.first.request();
                                this.second.request();
                            }
                        } catch (Throwable th3) {
                            u17.b(th3);
                            cancelAndClear();
                            this.errors.tryAddThrowableOrReport(th3);
                            this.errors.tryTerminateConsumer(this.downstream);
                            return;
                        }
                    }
                }
                this.first.clear();
                this.second.clear();
                return;
            }
            if (isDisposed()) {
                this.first.clear();
                this.second.clear();
                return;
            } else if (this.errors.get() != null) {
                cancelAndClear();
                this.errors.tryTerminateConsumer(this.downstream);
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // com.oplus.aiunit.vision.u28
    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.first.get() == SubscriptionHelper.CANCELLED;
    }

    public void subscribe(j4f<? extends T> j4fVar, j4f<? extends T> j4fVar2) {
        j4fVar.subscribe(this.first);
        j4fVar2.subscribe(this.second);
    }
}
