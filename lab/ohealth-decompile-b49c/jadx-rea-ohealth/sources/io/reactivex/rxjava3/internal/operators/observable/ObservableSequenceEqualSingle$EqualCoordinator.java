package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.ok1;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.ArrayCompositeDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class ObservableSequenceEqualSingle$EqualCoordinator<T> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = -6178010334400373240L;
    volatile boolean cancelled;
    final ok1<? super T, ? super T> comparer;
    final eli<? super Boolean> downstream;
    final udd<? extends T> first;
    final f<T>[] observers;
    final ArrayCompositeDisposable resources = new ArrayCompositeDisposable(2);
    final udd<? extends T> second;
    T v1;
    T v2;

    public ObservableSequenceEqualSingle$EqualCoordinator(eli<? super Boolean> eliVar, int i, udd<? extends T> uddVar, udd<? extends T> uddVar2, ok1<? super T, ? super T> ok1Var) {
        this.downstream = eliVar;
        this.first = uddVar;
        this.second = uddVar2;
        this.comparer = ok1Var;
        this.observers = new f[]{new f<>(this, 0, i), new f<>(this, 1, i)};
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
            f<T>[] fVarArr = this.observers;
            fVarArr[0].j.clear();
            fVarArr[1].j.clear();
        }
    }

    public void drain() {
        Throwable th;
        Throwable th2;
        if (getAndIncrement() != 0) {
            return;
        }
        f<T>[] fVarArr = this.observers;
        f<T> fVar = fVarArr[0];
        c4l<T> c4lVar = fVar.j;
        f<T> fVar2 = fVarArr[1];
        c4l<T> c4lVar2 = fVar2.j;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z = fVar.l;
            if (z && (th2 = fVar.m) != null) {
                cancel(c4lVar, c4lVar2);
                this.downstream.onError(th2);
                return;
            }
            boolean z2 = fVar2.l;
            if (z2 && (th = fVar2.m) != null) {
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
                this.downstream.onSuccess(Boolean.TRUE);
                return;
            }
            if (z && z2 && z3 != z4) {
                cancel(c4lVar, c4lVar2);
                this.downstream.onSuccess(Boolean.FALSE);
                return;
            }
            if (!z3 && !z4) {
                try {
                    if (!this.comparer.a(this.v1, t)) {
                        cancel(c4lVar, c4lVar2);
                        this.downstream.onSuccess(Boolean.FALSE);
                        return;
                    } else {
                        this.v1 = null;
                        this.v2 = null;
                    }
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
        f<T>[] fVarArr = this.observers;
        this.first.subscribe(fVarArr[0]);
        this.second.subscribe(fVarArr[1]);
    }
}
