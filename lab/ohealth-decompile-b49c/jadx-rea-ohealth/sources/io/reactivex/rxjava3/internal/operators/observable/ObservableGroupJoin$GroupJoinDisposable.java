package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class ObservableGroupJoin$GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a, b {
    private static final long serialVersionUID = -6071216598687999801L;
    volatile boolean cancelled;
    final bed<? super R> downstream;
    final g98<? super TLeft, ? extends udd<TLeftEnd>> leftEnd;
    int leftIndex;
    final mk1<? super TLeft, ? super ocd<TRight>, ? extends R> resultSelector;
    final g98<? super TRight, ? extends udd<TRightEnd>> rightEnd;
    int rightIndex;
    static final Integer LEFT_VALUE = 1;
    static final Integer RIGHT_VALUE = 2;
    static final Integer LEFT_CLOSE = 3;
    static final Integer RIGHT_CLOSE = 4;
    final kq3 disposables = new kq3();
    final c4l<Object> queue = new c4l<>(ocd.g());
    final Map<Integer, UnicastSubject<TRight>> lefts = new LinkedHashMap();
    final Map<Integer, TRight> rights = new LinkedHashMap();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final AtomicInteger active = new AtomicInteger(2);

    public ObservableGroupJoin$GroupJoinDisposable(bed<? super R> bedVar, g98<? super TLeft, ? extends udd<TLeftEnd>> g98Var, g98<? super TRight, ? extends udd<TRightEnd>> g98Var2, mk1<? super TLeft, ? super ocd<TRight>, ? extends R> mk1Var) {
        this.downstream = bedVar;
        this.leftEnd = g98Var;
        this.rightEnd = g98Var2;
        this.resultSelector = mk1Var;
    }

    public void cancelAll() {
        this.disposables.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        cancelAll();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        c4l<?> c4lVar = this.queue;
        bed<? super R> bedVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            if (this.error.get() != null) {
                c4lVar.clear();
                cancelAll();
                errorAll(bedVar);
                return;
            }
            boolean z = this.active.get() == 0;
            Integer num = (Integer) c4lVar.poll();
            boolean z2 = num == null;
            if (z && z2) {
                Iterator<UnicastSubject<TRight>> it = this.lefts.values().iterator();
                while (it.hasNext()) {
                    it.next().onComplete();
                }
                this.lefts.clear();
                this.rights.clear();
                this.disposables.dispose();
                bedVar.onComplete();
                return;
            }
            if (z2) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                Object objPoll = c4lVar.poll();
                if (num == LEFT_VALUE) {
                    UnicastSubject unicastSubjectG1 = UnicastSubject.g1();
                    int i = this.leftIndex;
                    this.leftIndex = i + 1;
                    this.lefts.put(Integer.valueOf(i), unicastSubjectG1);
                    try {
                        udd uddVarApply = this.leftEnd.apply(objPoll);
                        Objects.requireNonNull(uddVarApply, "The leftEnd returned a null ObservableSource");
                        udd uddVar = uddVarApply;
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver = new ObservableGroupJoin$LeftRightEndObserver(this, true, i);
                        this.disposables.a(observableGroupJoin$LeftRightEndObserver);
                        uddVar.subscribe(observableGroupJoin$LeftRightEndObserver);
                        if (this.error.get() != null) {
                            c4lVar.clear();
                            cancelAll();
                            errorAll(bedVar);
                            return;
                        }
                        try {
                            R rApply = this.resultSelector.apply(objPoll, unicastSubjectG1);
                            Objects.requireNonNull(rApply, "The resultSelector returned a null value");
                            bedVar.onNext(rApply);
                            Iterator<TRight> it2 = this.rights.values().iterator();
                            while (it2.hasNext()) {
                                unicastSubjectG1.onNext(it2.next());
                            }
                        } catch (Throwable th) {
                            fail(th, bedVar, c4lVar);
                            return;
                        }
                    } catch (Throwable th2) {
                        fail(th2, bedVar, c4lVar);
                        return;
                    }
                } else if (num == RIGHT_VALUE) {
                    int i2 = this.rightIndex;
                    this.rightIndex = i2 + 1;
                    this.rights.put(Integer.valueOf(i2), objPoll);
                    try {
                        udd uddVarApply2 = this.rightEnd.apply(objPoll);
                        Objects.requireNonNull(uddVarApply2, "The rightEnd returned a null ObservableSource");
                        udd uddVar2 = uddVarApply2;
                        ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver2 = new ObservableGroupJoin$LeftRightEndObserver(this, false, i2);
                        this.disposables.a(observableGroupJoin$LeftRightEndObserver2);
                        uddVar2.subscribe(observableGroupJoin$LeftRightEndObserver2);
                        if (this.error.get() != null) {
                            c4lVar.clear();
                            cancelAll();
                            errorAll(bedVar);
                            return;
                        } else {
                            Iterator<UnicastSubject<TRight>> it3 = this.lefts.values().iterator();
                            while (it3.hasNext()) {
                                it3.next().onNext(objPoll);
                            }
                        }
                    } catch (Throwable th3) {
                        fail(th3, bedVar, c4lVar);
                        return;
                    }
                } else if (num == LEFT_CLOSE) {
                    ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver3 = (ObservableGroupJoin$LeftRightEndObserver) objPoll;
                    UnicastSubject<TRight> unicastSubjectRemove = this.lefts.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver3.index));
                    this.disposables.c(observableGroupJoin$LeftRightEndObserver3);
                    if (unicastSubjectRemove != null) {
                        unicastSubjectRemove.onComplete();
                    }
                } else {
                    ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver4 = (ObservableGroupJoin$LeftRightEndObserver) objPoll;
                    this.rights.remove(Integer.valueOf(observableGroupJoin$LeftRightEndObserver4.index));
                    this.disposables.c(observableGroupJoin$LeftRightEndObserver4);
                }
            }
        }
        c4lVar.clear();
    }

    public void errorAll(bed<?> bedVar) {
        Throwable thE = ExceptionHelper.e(this.error);
        Iterator<UnicastSubject<TRight>> it = this.lefts.values().iterator();
        while (it.hasNext()) {
            it.next().onError(thE);
        }
        this.lefts.clear();
        this.rights.clear();
        bedVar.onError(thE);
    }

    public void fail(Throwable th, bed<?> bedVar, c4l<?> c4lVar) {
        u17.b(th);
        ExceptionHelper.a(this.error, th);
        c4lVar.clear();
        cancelAll();
        errorAll(bedVar);
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.b
    public void innerClose(boolean z, ObservableGroupJoin$LeftRightEndObserver observableGroupJoin$LeftRightEndObserver) {
        synchronized (this) {
            try {
                this.queue.l(z ? LEFT_CLOSE : RIGHT_CLOSE, observableGroupJoin$LeftRightEndObserver);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.b
    public void innerCloseError(Throwable th) {
        if (ExceptionHelper.a(this.error, th)) {
            drain();
        } else {
            gfh.u(th);
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.b
    public void innerComplete(ObservableGroupJoin$LeftRightObserver observableGroupJoin$LeftRightObserver) {
        this.disposables.b(observableGroupJoin$LeftRightObserver);
        this.active.decrementAndGet();
        drain();
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.b
    public void innerError(Throwable th) {
        if (!ExceptionHelper.a(this.error, th)) {
            gfh.u(th);
        } else {
            this.active.decrementAndGet();
            drain();
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.b
    public void innerValue(boolean z, Object obj) {
        synchronized (this) {
            try {
                this.queue.l(z ? LEFT_VALUE : RIGHT_VALUE, obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        drain();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled;
    }
}
