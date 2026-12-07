package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.qxe;
import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleCache<T> extends lki<T> implements eli<T> {
    public static final CacheDisposable[] n = new CacheDisposable[0];
    public static final CacheDisposable[] o = new CacheDisposable[0];
    public final lli<? extends T> i;
    public final AtomicInteger j = new AtomicInteger();
    public final AtomicReference<CacheDisposable<T>[]> k = new AtomicReference<>(n);
    public T l;
    public Throwable m;

    public static final class CacheDisposable<T> extends AtomicBoolean implements a {
        private static final long serialVersionUID = 7514387411091976596L;
        final eli<? super T> downstream;
        final SingleCache<T> parent;

        public CacheDisposable(eli<? super T> eliVar, SingleCache<T> singleCache) {
            this.downstream = eliVar;
            this.parent = singleCache;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.G(this);
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get();
        }
    }

    public SingleCache(lli<? extends T> lliVar) {
        this.i = lliVar;
    }

    public boolean F(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.k.get();
            if (cacheDisposableArr == o) {
                return false;
            }
            int length = cacheDisposableArr.length;
            cacheDisposableArr2 = new CacheDisposable[length + 1];
            System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr2, 0, length);
            cacheDisposableArr2[length] = cacheDisposable;
        } while (!qxe.a(this.k, cacheDisposableArr, cacheDisposableArr2));
        return true;
    }

    public void G(CacheDisposable<T> cacheDisposable) {
        CacheDisposable<T>[] cacheDisposableArr;
        CacheDisposable[] cacheDisposableArr2;
        do {
            cacheDisposableArr = this.k.get();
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
                cacheDisposableArr2 = n;
            } else {
                CacheDisposable[] cacheDisposableArr3 = new CacheDisposable[length - 1];
                System.arraycopy(cacheDisposableArr, 0, cacheDisposableArr3, 0, i);
                System.arraycopy(cacheDisposableArr, i + 1, cacheDisposableArr3, i, (length - i) - 1);
                cacheDisposableArr2 = cacheDisposableArr3;
            }
        } while (!qxe.a(this.k, cacheDisposableArr, cacheDisposableArr2));
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        this.m = th;
        for (CacheDisposable<T> cacheDisposable : this.k.getAndSet(o)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onError(th);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.l = t;
        for (CacheDisposable<T> cacheDisposable : this.k.getAndSet(o)) {
            if (!cacheDisposable.isDisposed()) {
                cacheDisposable.downstream.onSuccess(t);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        CacheDisposable<T> cacheDisposable = new CacheDisposable<>(eliVar, this);
        eliVar.onSubscribe(cacheDisposable);
        if (F(cacheDisposable)) {
            if (cacheDisposable.isDisposed()) {
                G(cacheDisposable);
            }
            if (this.j.getAndIncrement() == 0) {
                this.i.a(this);
                return;
            }
            return;
        }
        Throwable th = this.m;
        if (th != null) {
            eliVar.onError(th);
        } else {
            eliVar.onSuccess(this.l);
        }
    }
}
