package io.reactivex.rxjava3.internal.operators.observable;

import android.R;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.sji;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class ObservableSwitchMap$SwitchMapObserver<T, R> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
    static final ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> CANCELLED;
    private static final long serialVersionUID = -3491074160481096299L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final bed<? super R> downstream;
    final g98<? super T, ? extends udd<? extends R>> mapper;
    volatile long unique;
    io.reactivex.rxjava3.disposables.a upstream;
    final AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
    final AtomicThrowable errors = new AtomicThrowable();

    static {
        ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> observableSwitchMap$SwitchMapInnerObserver = new ObservableSwitchMap$SwitchMapInnerObserver<>(null, -1L, 1);
        CANCELLED = observableSwitchMap$SwitchMapInnerObserver;
        observableSwitchMap$SwitchMapInnerObserver.cancel();
    }

    public ObservableSwitchMap$SwitchMapObserver(bed<? super R> bedVar, g98<? super T, ? extends udd<? extends R>> g98Var, int i, boolean z) {
        this.downstream = bedVar;
        this.mapper = g98Var;
        this.bufferSize = i;
        this.delayErrors = z;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        disposeInner();
        this.errors.tryTerminateAndReport();
    }

    public void disposeInner() {
        ObservableSwitchMap$SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver = (ObservableSwitchMap$SwitchMapInnerObserver) this.active.getAndSet(CANCELLED);
        if (observableSwitchMap$SwitchMapInnerObserver != null) {
            observableSwitchMap$SwitchMapInnerObserver.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0010 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drain() {
        sji<R> sjiVar;
        R.bool boolVarPoll;
        if (getAndIncrement() != 0) {
            return;
        }
        bed<? super R> bedVar = this.downstream;
        AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> atomicReference = this.active;
        boolean z = this.delayErrors;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.done) {
                boolean z2 = atomicReference.get() == null;
                if (z) {
                    if (z2) {
                        Throwable th = this.errors.get();
                        if (th != null) {
                            bedVar.onError(th);
                            return;
                        } else {
                            bedVar.onComplete();
                            return;
                        }
                    }
                } else if (this.errors.get() != null) {
                    this.errors.tryTerminateConsumer(bedVar);
                    return;
                } else if (z2) {
                    bedVar.onComplete();
                    return;
                }
            }
            ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver = atomicReference.get();
            if (observableSwitchMap$SwitchMapInnerObserver != null && (sjiVar = observableSwitchMap$SwitchMapInnerObserver.queue) != null) {
                boolean z3 = false;
                while (!this.cancelled) {
                    if (observableSwitchMap$SwitchMapInnerObserver == atomicReference.get()) {
                        if (!z && this.errors.get() != null) {
                            this.errors.tryTerminateConsumer(bedVar);
                            return;
                        }
                        boolean z4 = observableSwitchMap$SwitchMapInnerObserver.done;
                        try {
                            boolVarPoll = sjiVar.poll();
                        } catch (Throwable th2) {
                            u17.b(th2);
                            this.errors.tryAddThrowableOrReport(th2);
                            qxe.a(atomicReference, observableSwitchMap$SwitchMapInnerObserver, null);
                            if (z) {
                                observableSwitchMap$SwitchMapInnerObserver.cancel();
                            } else {
                                disposeInner();
                                this.upstream.dispose();
                                this.done = true;
                            }
                            z3 = true;
                            boolVarPoll = null;
                        }
                        boolean z5 = boolVarPoll == null;
                        if (z4 && z5) {
                            qxe.a(atomicReference, observableSwitchMap$SwitchMapInnerObserver, null);
                        } else if (!z5) {
                            bedVar.onNext(boolVarPoll);
                        } else if (!z3) {
                            continue;
                        }
                    }
                    z3 = true;
                    if (!z3) {
                    }
                }
                return;
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    public void innerError(ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver, Throwable th) {
        if (observableSwitchMap$SwitchMapInnerObserver.index != this.unique || !this.errors.tryAddThrowable(th)) {
            gfh.u(th);
            return;
        }
        if (!this.delayErrors) {
            this.upstream.dispose();
            this.done = true;
        }
        observableSwitchMap$SwitchMapInnerObserver.done = true;
        drain();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.done || !this.errors.tryAddThrowable(th)) {
            gfh.u(th);
            return;
        }
        if (!this.delayErrors) {
            disposeInner();
        }
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver;
        long j = this.unique + 1;
        this.unique = j;
        ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver2 = this.active.get();
        if (observableSwitchMap$SwitchMapInnerObserver2 != null) {
            observableSwitchMap$SwitchMapInnerObserver2.cancel();
        }
        try {
            udd<? extends R> uddVarApply = this.mapper.apply(t);
            Objects.requireNonNull(uddVarApply, "The ObservableSource returned is null");
            udd<? extends R> uddVar = uddVarApply;
            ObservableSwitchMap$SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver3 = new ObservableSwitchMap$SwitchMapInnerObserver(this, j, this.bufferSize);
            do {
                observableSwitchMap$SwitchMapInnerObserver = this.active.get();
                if (observableSwitchMap$SwitchMapInnerObserver == CANCELLED) {
                    return;
                }
            } while (!qxe.a(this.active, observableSwitchMap$SwitchMapInnerObserver, observableSwitchMap$SwitchMapInnerObserver3));
            uddVar.subscribe(observableSwitchMap$SwitchMapInnerObserver3);
        } catch (Throwable th) {
            u17.b(th);
            this.upstream.dispose();
            onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }
}
