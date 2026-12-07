package io.reactivex.rxjava3.subjects;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.yib;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class MaybeSubject<T> extends yib<T> implements ijb<T> {
    public static final MaybeDisposable[] m = new MaybeDisposable[0];
    public static final MaybeDisposable[] n = new MaybeDisposable[0];
    public T k;
    public Throwable l;
    public final AtomicBoolean j = new AtomicBoolean();
    public final AtomicReference<MaybeDisposable<T>[]> i = new AtomicReference<>(m);

    public static final class MaybeDisposable<T> extends AtomicReference<MaybeSubject<T>> implements a {
        private static final long serialVersionUID = -7650903191002190468L;
        final ijb<? super T> downstream;

        public MaybeDisposable(ijb<? super T> ijbVar, MaybeSubject<T> maybeSubject) {
            this.downstream = ijbVar;
            lazySet(maybeSubject);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            MaybeSubject<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.s(this);
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == null;
        }
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        MaybeDisposable<T> maybeDisposable = new MaybeDisposable<>(ijbVar, this);
        ijbVar.onSubscribe(maybeDisposable);
        if (r(maybeDisposable)) {
            if (maybeDisposable.isDisposed()) {
                s(maybeDisposable);
                return;
            }
            return;
        }
        Throwable th = this.l;
        if (th != null) {
            ijbVar.onError(th);
            return;
        }
        T t = this.k;
        if (t == null) {
            ijbVar.onComplete();
        } else {
            ijbVar.onSuccess(t);
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        if (this.j.compareAndSet(false, true)) {
            for (MaybeDisposable<T> maybeDisposable : this.i.getAndSet(n)) {
                maybeDisposable.downstream.onComplete();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        if (!this.j.compareAndSet(false, true)) {
            gfh.u(th);
            return;
        }
        this.l = th;
        for (MaybeDisposable<T> maybeDisposable : this.i.getAndSet(n)) {
            maybeDisposable.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(a aVar) {
        if (this.i.get() == n) {
            aVar.dispose();
        }
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        ExceptionHelper.c(t, "onSuccess called with a null value.");
        if (this.j.compareAndSet(false, true)) {
            this.k = t;
            for (MaybeDisposable<T> maybeDisposable : this.i.getAndSet(n)) {
                maybeDisposable.downstream.onSuccess(t);
            }
        }
    }

    public boolean r(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.i.get();
            if (maybeDisposableArr == n) {
                return false;
            }
            int length = maybeDisposableArr.length;
            maybeDisposableArr2 = new MaybeDisposable[length + 1];
            System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr2, 0, length);
            maybeDisposableArr2[length] = maybeDisposable;
        } while (!qxe.a(this.i, maybeDisposableArr, maybeDisposableArr2));
        return true;
    }

    public void s(MaybeDisposable<T> maybeDisposable) {
        MaybeDisposable<T>[] maybeDisposableArr;
        MaybeDisposable[] maybeDisposableArr2;
        do {
            maybeDisposableArr = this.i.get();
            int length = maybeDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (maybeDisposableArr[i] == maybeDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                maybeDisposableArr2 = m;
            } else {
                MaybeDisposable[] maybeDisposableArr3 = new MaybeDisposable[length - 1];
                System.arraycopy(maybeDisposableArr, 0, maybeDisposableArr3, 0, i);
                System.arraycopy(maybeDisposableArr, i + 1, maybeDisposableArr3, i, (length - i) - 1);
                maybeDisposableArr2 = maybeDisposableArr3;
            }
        } while (!qxe.a(this.i, maybeDisposableArr, maybeDisposableArr2));
    }
}
