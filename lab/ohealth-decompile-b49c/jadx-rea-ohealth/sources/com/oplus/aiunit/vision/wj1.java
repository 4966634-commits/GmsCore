package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pl0;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes12.dex */
public final class wj1<T> extends etl<T> {
    public static final a[] p = new a[0];
    public static final a[] q = new a[0];
    public final AtomicReference<Object> i;
    public final AtomicReference<a<T>[]> j;
    public final ReadWriteLock k;
    public final Lock l;
    public final Lock m;
    public final AtomicReference<Throwable> n;
    public long o;

    public static final class a<T> implements io.reactivex.rxjava3.disposables.a, pl0.a<Object> {
        public final bed<? super T> i;
        public final wj1<T> j;
        public boolean k;
        public boolean l;
        public pl0<Object> m;
        public boolean n;
        public volatile boolean o;
        public long p;

        public a(bed<? super T> bedVar, wj1<T> wj1Var) {
            this.i = bedVar;
            this.j = wj1Var;
        }

        public void a() {
            if (this.o) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.o) {
                        return;
                    }
                    if (this.k) {
                        return;
                    }
                    wj1<T> wj1Var = this.j;
                    Lock lock = wj1Var.l;
                    lock.lock();
                    this.p = wj1Var.o;
                    Object obj = wj1Var.i.get();
                    lock.unlock();
                    this.l = obj != null;
                    this.k = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b() {
            pl0<Object> pl0Var;
            while (!this.o) {
                synchronized (this) {
                    try {
                        pl0Var = this.m;
                        if (pl0Var == null) {
                            this.l = false;
                            return;
                        }
                        this.m = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                pl0Var.d(this);
            }
        }

        public void c(Object obj, long j) {
            if (this.o) {
                return;
            }
            if (!this.n) {
                synchronized (this) {
                    try {
                        if (this.o) {
                            return;
                        }
                        if (this.p == j) {
                            return;
                        }
                        if (this.l) {
                            pl0<Object> pl0Var = this.m;
                            if (pl0Var == null) {
                                pl0Var = new pl0<>(4);
                                this.m = pl0Var;
                            }
                            pl0Var.c(obj);
                            return;
                        }
                        this.k = true;
                        this.n = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.o) {
                return;
            }
            this.o = true;
            this.j.j1(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.o;
        }

        @Override // com.oplus.aiunit.vision.pl0.a, com.oplus.aiunit.vision.vse
        public boolean test(Object obj) {
            return this.o || NotificationLite.accept(obj, this.i);
        }
    }

    public wj1(T t) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.k = reentrantReadWriteLock;
        this.l = reentrantReadWriteLock.readLock();
        this.m = reentrantReadWriteLock.writeLock();
        this.j = new AtomicReference<>(p);
        this.i = new AtomicReference<>(t);
        this.n = new AtomicReference<>();
    }

    public static <T> wj1<T> h1() {
        return new wj1<>(null);
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        a<T> aVar = new a<>(bedVar, this);
        bedVar.onSubscribe(aVar);
        if (g1(aVar)) {
            if (aVar.o) {
                j1(aVar);
                return;
            } else {
                aVar.a();
                return;
            }
        }
        Throwable th = this.n.get();
        if (th == ExceptionHelper.a) {
            bedVar.onComplete();
        } else {
            bedVar.onError(th);
        }
    }

    public boolean g1(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.j.get();
            if (aVarArr == q) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!qxe.a(this.j, aVarArr, aVarArr2));
        return true;
    }

    public T i1() {
        Object obj = this.i.get();
        if (NotificationLite.isComplete(obj) || NotificationLite.isError(obj)) {
            return null;
        }
        return (T) NotificationLite.getValue(obj);
    }

    public void j1(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.j.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == aVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = p;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!qxe.a(this.j, aVarArr, aVarArr2));
    }

    public void k1(Object obj) {
        this.m.lock();
        this.o++;
        this.i.lazySet(obj);
        this.m.unlock();
    }

    public a<T>[] l1(Object obj) {
        k1(obj);
        return this.j.getAndSet(q);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (qxe.a(this.n, null, ExceptionHelper.a)) {
            Object objComplete = NotificationLite.complete();
            for (a<T> aVar : l1(objComplete)) {
                aVar.c(objComplete, this.o);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        ExceptionHelper.c(th, "onError called with a null Throwable.");
        if (!qxe.a(this.n, null, th)) {
            gfh.u(th);
            return;
        }
        Object objError = NotificationLite.error(th);
        for (a<T> aVar : l1(objError)) {
            aVar.c(objError, this.o);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        ExceptionHelper.c(t, "onNext called with a null value.");
        if (this.n.get() != null) {
            return;
        }
        Object next = NotificationLite.next(t);
        k1(next);
        for (a<T> aVar : this.j.get()) {
            aVar.c(next, this.o);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (this.n.get() != null) {
            aVar.dispose();
        }
    }
}
