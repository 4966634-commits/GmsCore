package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.b01;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.j4f;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
final class FlowableCombineLatest$CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
    private static final long serialVersionUID = -5082275438355852221L;
    volatile boolean cancelled;
    final g98<? super Object[], ? extends R> combiner;
    int completedSources;
    final boolean delayErrors;
    volatile boolean done;
    final itl<? super R> downstream;
    final AtomicThrowable error;
    final Object[] latest;
    int nonEmptySources;
    boolean outputFused;
    final c4l<Object> queue;
    final AtomicLong requested;
    final FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] subscribers;

    public FlowableCombineLatest$CombineLatestCoordinator(itl<? super R> itlVar, g98<? super Object[], ? extends R> g98Var, int i, int i2, boolean z) {
        this.downstream = itlVar;
        this.combiner = g98Var;
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = new FlowableCombineLatest$CombineLatestInnerSubscriber[i];
        for (int i3 = 0; i3 < i; i3++) {
            flowableCombineLatest$CombineLatestInnerSubscriberArr[i3] = new FlowableCombineLatest$CombineLatestInnerSubscriber<>(this, i3, i2);
        }
        this.subscribers = flowableCombineLatest$CombineLatestInnerSubscriberArr;
        this.latest = new Object[i];
        this.queue = new c4l<>(i2);
        this.requested = new AtomicLong();
        this.error = new AtomicThrowable();
        this.delayErrors = z;
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
    public void cancel() {
        this.cancelled = true;
        cancelAll();
        drain();
    }

    public void cancelAll() {
        for (FlowableCombineLatest$CombineLatestInnerSubscriber<T> flowableCombineLatest$CombineLatestInnerSubscriber : this.subscribers) {
            flowableCombineLatest$CombineLatestInnerSubscriber.cancel();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, itl<?> itlVar, c4l<?> c4lVar) {
        if (this.cancelled) {
            cancelAll();
            c4lVar.clear();
            this.error.tryTerminateAndReport();
            return true;
        }
        if (!z) {
            return false;
        }
        if (this.delayErrors) {
            if (!z2) {
                return false;
            }
            cancelAll();
            this.error.tryTerminateConsumer(itlVar);
            return true;
        }
        Throwable thE = ExceptionHelper.e(this.error);
        if (thE != null && thE != ExceptionHelper.a) {
            cancelAll();
            c4lVar.clear();
            itlVar.onError(thE);
            return true;
        }
        if (!z2) {
            return false;
        }
        cancelAll();
        itlVar.onComplete();
        return true;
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
            drainOutput();
        } else {
            drainAsync();
        }
    }

    public void drainAsync() {
        itl<? super R> itlVar = this.downstream;
        c4l<?> c4lVar = this.queue;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (j2 != j) {
                boolean z = this.done;
                Object objPoll = c4lVar.poll();
                boolean z2 = objPoll == null;
                if (checkTerminated(z, z2, itlVar, c4lVar)) {
                    return;
                }
                if (z2) {
                    break;
                }
                try {
                    R rApply = this.combiner.apply((Object[]) c4lVar.poll());
                    Objects.requireNonNull(rApply, "The combiner returned a null value");
                    itlVar.onNext(rApply);
                    ((FlowableCombineLatest$CombineLatestInnerSubscriber) objPoll).requestOne();
                    j2++;
                } catch (Throwable th) {
                    u17.b(th);
                    cancelAll();
                    ExceptionHelper.a(this.error, th);
                    itlVar.onError(ExceptionHelper.e(this.error));
                    return;
                }
            }
            if (j2 == j && checkTerminated(this.done, c4lVar.isEmpty(), itlVar, c4lVar)) {
                return;
            }
            if (j2 != 0 && j != Long.MAX_VALUE) {
                this.requested.addAndGet(-j2);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    public void drainOutput() {
        itl<? super R> itlVar = this.downstream;
        c4l<Object> c4lVar = this.queue;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            Throwable th = this.error.get();
            if (th != null) {
                c4lVar.clear();
                itlVar.onError(th);
                return;
            }
            boolean z = this.done;
            boolean zIsEmpty = c4lVar.isEmpty();
            if (!zIsEmpty) {
                itlVar.onNext(null);
            }
            if (z && zIsEmpty) {
                itlVar.onComplete();
                return;
            } else {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        c4lVar.clear();
    }

    public void innerComplete(int i) {
        int i2;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                if (objArr[i] != null && (i2 = this.completedSources + 1) != objArr.length) {
                    this.completedSources = i2;
                } else {
                    this.done = true;
                    drain();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void innerError(int i, Throwable th) {
        if (!ExceptionHelper.a(this.error, th)) {
            gfh.u(th);
        } else {
            if (this.delayErrors) {
                innerComplete(i);
                return;
            }
            cancelAll();
            this.done = true;
            drain();
        }
    }

    public void innerValue(int i, T t) {
        boolean z;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                int i2 = this.nonEmptySources;
                if (objArr[i] == null) {
                    i2++;
                    this.nonEmptySources = i2;
                }
                objArr[i] = t;
                if (objArr.length == i2) {
                    this.queue.l(this.subscribers[i], objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.subscribers[i].requestOne();
        } else {
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    @Override // io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.sji
    public R poll() throws Throwable {
        Object objPoll = this.queue.poll();
        if (objPoll == null) {
            return null;
        }
        R rApply = this.combiner.apply((Object[]) this.queue.poll());
        Objects.requireNonNull(rApply, "The combiner returned a null value");
        ((FlowableCombineLatest$CombineLatestInnerSubscriber) objPoll).requestOne();
        return rApply;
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
        if ((i & 4) != 0) {
            return 0;
        }
        int i2 = i & 2;
        this.outputFused = i2 != 0;
        return i2;
    }

    public void subscribe(j4f<? extends T>[] j4fVarArr, int i) {
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = this.subscribers;
        for (int i2 = 0; i2 < i && !this.done && !this.cancelled; i2++) {
            j4fVarArr[i2].subscribe(flowableCombineLatest$CombineLatestInnerSubscriberArr[i2]);
        }
    }
}
