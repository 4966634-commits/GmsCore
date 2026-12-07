package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.c6f;
import com.oplus.aiunit.vision.g7a;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.InnerQueuedObserver;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class ObservableConcatMapEager$ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a, g7a<R> {
    private static final long serialVersionUID = 8080567949447303262L;
    int activeCount;
    volatile boolean cancelled;
    InnerQueuedObserver<R> current;
    volatile boolean done;
    final bed<? super R> downstream;
    final ErrorMode errorMode;
    final g98<? super T, ? extends udd<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;
    sji<T> queue;
    int sourceMode;
    io.reactivex.rxjava3.disposables.a upstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();

    public ObservableConcatMapEager$ConcatMapEagerMainObserver(bed<? super R> bedVar, g98<? super T, ? extends udd<? extends R>> g98Var, int i, int i2, ErrorMode errorMode) {
        this.downstream = bedVar;
        this.mapper = g98Var;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        this.errors.tryTerminateAndReport();
        drainAndDispose();
    }

    public void disposeAll() {
        InnerQueuedObserver<R> innerQueuedObserver = this.current;
        if (innerQueuedObserver != null) {
            innerQueuedObserver.dispose();
        }
        while (true) {
            InnerQueuedObserver<R> innerQueuedObserverPoll = this.observers.poll();
            if (innerQueuedObserverPoll == null) {
                return;
            } else {
                innerQueuedObserverPoll.dispose();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.g7a
    public void drain() {
        R rPoll;
        boolean z;
        if (getAndIncrement() != 0) {
            return;
        }
        sji<T> sjiVar = this.queue;
        ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.observers;
        bed<? super R> bedVar = this.downstream;
        ErrorMode errorMode = this.errorMode;
        int iAddAndGet = 1;
        while (true) {
            int i = this.activeCount;
            while (i != this.maxConcurrency) {
                if (this.cancelled) {
                    sjiVar.clear();
                    disposeAll();
                    return;
                }
                if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                    sjiVar.clear();
                    disposeAll();
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                try {
                    T tPoll = sjiVar.poll();
                    if (tPoll == null) {
                        break;
                    }
                    udd<? extends R> uddVarApply = this.mapper.apply(tPoll);
                    Objects.requireNonNull(uddVarApply, "The mapper returned a null ObservableSource");
                    udd<? extends R> uddVar = uddVarApply;
                    InnerQueuedObserver<R> innerQueuedObserver = new InnerQueuedObserver<>(this, this.prefetch);
                    arrayDeque.offer(innerQueuedObserver);
                    uddVar.subscribe(innerQueuedObserver);
                    i++;
                } catch (Throwable th) {
                    u17.b(th);
                    this.upstream.dispose();
                    sjiVar.clear();
                    disposeAll();
                    this.errors.tryAddThrowableOrReport(th);
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
            }
            this.activeCount = i;
            if (this.cancelled) {
                sjiVar.clear();
                disposeAll();
                return;
            }
            if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                sjiVar.clear();
                disposeAll();
                this.errors.tryTerminateConsumer(this.downstream);
                return;
            }
            InnerQueuedObserver<R> innerQueuedObserver2 = this.current;
            if (innerQueuedObserver2 == null) {
                if (errorMode == ErrorMode.BOUNDARY && this.errors.get() != null) {
                    sjiVar.clear();
                    disposeAll();
                    this.errors.tryTerminateConsumer(bedVar);
                    return;
                }
                boolean z2 = this.done;
                InnerQueuedObserver<R> innerQueuedObserverPoll = arrayDeque.poll();
                boolean z3 = innerQueuedObserverPoll == null;
                if (z2 && z3) {
                    if (this.errors.get() == null) {
                        bedVar.onComplete();
                        return;
                    }
                    sjiVar.clear();
                    disposeAll();
                    this.errors.tryTerminateConsumer(bedVar);
                    return;
                }
                if (!z3) {
                    this.current = innerQueuedObserverPoll;
                }
                innerQueuedObserver2 = innerQueuedObserverPoll;
            }
            if (innerQueuedObserver2 != null) {
                sji<R> sjiVarQueue = innerQueuedObserver2.queue();
                while (!this.cancelled) {
                    boolean zIsDone = innerQueuedObserver2.isDone();
                    if (errorMode == ErrorMode.IMMEDIATE && this.errors.get() != null) {
                        sjiVar.clear();
                        disposeAll();
                        this.errors.tryTerminateConsumer(bedVar);
                        return;
                    }
                    try {
                        rPoll = sjiVarQueue.poll();
                        z = rPoll == null;
                    } catch (Throwable th2) {
                        u17.b(th2);
                        this.errors.tryAddThrowableOrReport(th2);
                        this.current = null;
                        this.activeCount--;
                    }
                    if (zIsDone && z) {
                        this.current = null;
                        this.activeCount--;
                    } else if (!z) {
                        bedVar.onNext(rPoll);
                    }
                }
                sjiVar.clear();
                disposeAll();
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void drainAndDispose() {
        if (getAndIncrement() == 0) {
            do {
                this.queue.clear();
                disposeAll();
            } while (decrementAndGet() != 0);
        }
    }

    @Override // com.oplus.aiunit.vision.g7a
    public void innerComplete(InnerQueuedObserver<R> innerQueuedObserver) {
        innerQueuedObserver.setDone();
        drain();
    }

    @Override // com.oplus.aiunit.vision.g7a
    public void innerError(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.upstream.dispose();
            }
            innerQueuedObserver.setDone();
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.g7a
    public void innerNext(InnerQueuedObserver<R> innerQueuedObserver, R r) {
        innerQueuedObserver.queue().offer(r);
        drain();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            drain();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (this.sourceMode == 0) {
            this.queue.offer(t);
        }
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            if (aVar instanceof c6f) {
                c6f c6fVar = (c6f) aVar;
                int iRequestFusion = c6fVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.sourceMode = iRequestFusion;
                    this.queue = c6fVar;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                }
                if (iRequestFusion == 2) {
                    this.sourceMode = iRequestFusion;
                    this.queue = c6fVar;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new c4l(this.prefetch);
            this.downstream.onSubscribe(this);
        }
    }
}
