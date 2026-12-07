package io.reactivex.rxjava3.subjects;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.qxe;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleSubject<T> extends lki<T> implements eli<T> {
    public static final SingleDisposable[] m = new SingleDisposable[0];
    public static final SingleDisposable[] n = new SingleDisposable[0];
    public T k;
    public Throwable l;
    public final AtomicBoolean j = new AtomicBoolean();
    public final AtomicReference<SingleDisposable<T>[]> i = new AtomicReference<>(m);

    public static final class SingleDisposable<T> extends AtomicReference<SingleSubject<T>> implements a {
        private static final long serialVersionUID = -7650903191002190468L;
        final eli<? super T> downstream;

        public SingleDisposable(eli<? super T> eliVar, SingleSubject<T> singleSubject) {
            this.downstream = eliVar;
            lazySet(singleSubject);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            SingleSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.G(this);
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == null;
        }
    }

    public boolean F(SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = this.i.get();
            if (singleDisposableArr == n) {
                return false;
            }
            int length = singleDisposableArr.length;
            singleDisposableArr2 = new SingleDisposable[length + 1];
            System.arraycopy(singleDisposableArr, 0, singleDisposableArr2, 0, length);
            singleDisposableArr2[length] = singleDisposable;
        } while (!qxe.a(this.i, singleDisposableArr, singleDisposableArr2));
        return true;
    }

    public void G(SingleDisposable<T> singleDisposable) {
        SingleDisposable<T>[] singleDisposableArr;
        SingleDisposable[] singleDisposableArr2;
        do {
            singleDisposableArr = this.i.get();
            int length = singleDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (singleDisposableArr[i] == singleDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                singleDisposableArr2 = m;
            } else {
                SingleDisposable[] singleDisposableArr3 = new SingleDisposable[length - 1];
                System.arraycopy(singleDisposableArr, 0, singleDisposableArr3, 0, i);
                System.arraycopy(singleDisposableArr, i + 1, singleDisposableArr3, i, (length - i) - 1);
                singleDisposableArr2 = singleDisposableArr3;
            }
        } while (!qxe.a(this.i, singleDisposableArr, singleDisposableArr2));
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        if (!this.j.compareAndSet(false, true)) {
            gfh.u(th);
            return;
        }
        this.l = th;
        for (SingleDisposable<T> singleDisposable : this.i.getAndSet(n)) {
            singleDisposable.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        if (this.i.get() == n) {
            aVar.dispose();
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        ExceptionHelper.c(t, "onSuccess called with a null value.");
        if (this.j.compareAndSet(false, true)) {
            this.k = t;
            for (SingleDisposable<T> singleDisposable : this.i.getAndSet(n)) {
                singleDisposable.downstream.onSuccess(t);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        SingleDisposable<T> singleDisposable = new SingleDisposable<>(eliVar, this);
        eliVar.onSubscribe(singleDisposable);
        if (F(singleDisposable)) {
            if (singleDisposable.isDisposed()) {
                G(singleDisposable);
            }
        } else {
            Throwable th = this.l;
            if (th != null) {
                eliVar.onError(th);
            } else {
                eliVar.onSuccess(this.k);
            }
        }
    }
}
