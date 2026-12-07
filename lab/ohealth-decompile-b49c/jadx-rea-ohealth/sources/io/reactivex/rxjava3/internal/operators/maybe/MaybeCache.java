package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.qxe;
import com.oplus.aiunit.vision.yib;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class MaybeCache<T> extends yib<T> implements ijb<T> {
    public static final CacheDisposable[] m = new CacheDisposable[0];
    public static final CacheDisposable[] n = new CacheDisposable[0];
    public final AtomicReference<ljb<T>> i;
    public final AtomicReference<CacheDisposable<T>[]> j;
    public T k;
    public Throwable l;

    public static final class CacheDisposable<T> extends AtomicReference<MaybeCache<T>> implements io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -5791853038359966195L;
        final ijb<? super T> downstream;

        public CacheDisposable(ijb<? super T> ijbVar, MaybeCache<T> maybeCache) {
            super(maybeCache);
            this.downstream = ijbVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            MaybeCache<T> andSet = getAndSet(null);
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
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(ijbVar, this);
        ijbVar.onSubscribe(cacheDisposable);
        if (r(cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                s(cacheDisposable);
                return;
            }
            ljb<T> andSet = this.i.getAndSet(null);
            if (andSet != null) {
                andSet.a(this);
                return;
            }
            return;
        }
        if (cacheDisposable.isDisposed()) {
            return;
        }
        Throwable th = this.l;
        if (th != null) {
            ijbVar.onError(th);
            return;
        }
        T t = this.k;
        if (t != null) {
            ijbVar.onSuccess(t);
        } else {
            ijbVar.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        for (CacheDisposable<T> cacheDisposable : this.j.getAndSet(n)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onComplete();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        this.l = th;
        for (CacheDisposable<T> cacheDisposable : this.j.getAndSet(n)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.k = t;
        for (CacheDisposable<T> cacheDisposable : this.j.getAndSet(n)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onSuccess(t);
            }
        }
    }

    public boolean r(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.j.get();
            if (cacheDisposableArr == n) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!qxe.a(this.j, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    public void s(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.j.get();
            int length = cacheDisposableArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (cacheDisposableArr[i] == cacheDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                cacheDisposableArr2 = m;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i);
                System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr3, i, (length - i) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!qxe.a(this.j, cacheDisposableArr, cacheDisposableArr2));
    }
}
