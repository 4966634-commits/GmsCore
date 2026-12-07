package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.ok1;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class ObservableSequenceEqual$EqualCoordinator<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final ok1<? super T, ? super T> comparer;
    final bed<? super Boolean> downstream;
    final udd<? extends T> first;
    final e<T>[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final udd<? extends T> second;
    T v1;
    T v2;

    public ObservableSequenceEqual$EqualCoordinator(bed<? super Boolean> bedVar, int i, udd<? extends T> uddVar, udd<? extends T> uddVar2, ok1<? super T, ? super T> ok1Var) {
        this.downstream = bedVar;
        this.first = uddVar;
        this.second = uddVar2;
        this.comparer = ok1Var;
        this.observers = new e[]{new e<>(this, 0, i), new e<>(this, 1, i)};
    }

    public void cancel(c4l<T> c4lVar, c4l<T> c4lVar2) {
        this.cancelled = true;
        c4lVar.clear();
        c4lVar2.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.resources.dispose();
        if (getAndIncrement() == 0) {
            e<T>[] eVarArr = this.observers;
            eVarArr[0].j.clear();
            eVarArr[1].j.clear();
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() != 0) {
            return;
        }
        e<T>[] eVarArr = this.observers;
        e<T> eVar = eVarArr[0];
        c4l<T> c4lVar = eVar.j;
        e<T> eVar2 = eVarArr[1];
        c4l<T> c4lVar2 = eVar2.j;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z = eVar.l;
            if (z && (th2 = eVar.m) != null) {
                cancel(c4lVar, c4lVar2);
                this.downstream.onError(th2);
                return;
            }
            boolean z2 = eVar2.l;
            if (z2 && (th = eVar2.m) != null) {
                cancel(c4lVar, c4lVar2);
                this.downstream.onError(th);
                return;
            }
            if (this.v1 == null) {
                this.v1 = c4lVar.poll();
            }
            boolean z3 = this.v1 == null;
            if (this.v2 == null) {
                this.v2 = c4lVar2.poll();
            }
            T t = this.v2;
            boolean z4 = t == null;
            if (z && z2 && z3 && z4) {
                this.downstream.onNext(Boolean.TRUE);
                this.downstream.onComplete();
                return;
            }
            if (z && z2 && z3 != z4) {
                cancel(c4lVar, c4lVar2);
                this.downstream.onNext(Boolean.FALSE);
                this.downstream.onComplete();
                return;
            }
            if (!z3 && !z4) {
                try {
                    if (!this.comparer.a(this.v1, t)) {
                        cancel(c4lVar, c4lVar2);
                        this.downstream.onNext(Boolean.FALSE);
                        this.downstream.onComplete();
                        return;
                    }
                    this.v1 = null;
                    this.v2 = null;
                } catch (Throwable th3) {
                    u17.b(th3);
                    cancel(c4lVar, c4lVar2);
                    this.downstream.onError(th3);
                    return;
                }
            }
            if (z3 || z4) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
        c4lVar.clear();
        c4lVar2.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled;
    }

    public boolean setDisposable(io.reactivex.rxjava3.disposables.a aVar, int i) {
        return this.resources.setResource(i, aVar);
    }

    public void subscribe() {
        e<T>[] eVarArr = this.observers;
        this.first.subscribe(eVarArr[0]);
        this.second.subscribe(eVarArr[1]);
    }
}
