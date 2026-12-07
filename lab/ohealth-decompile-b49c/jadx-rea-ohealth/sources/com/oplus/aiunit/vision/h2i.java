package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;

/* loaded from: classes12.dex */
public final class h2i<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
    public final bed<? super T> i;
    public final boolean j;
    public io.reactivex.rxjava3.disposables.a k;
    public boolean l;
    public pl0<Object> m;
    public volatile boolean n;

    public h2i(bed<? super T> bedVar) {
        this(bedVar, false);
    }

    public void a() {
        pl0<Object> pl0Var;
        do {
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
        } while (!pl0Var.a(this.i));
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.n = true;
        this.k.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.k.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.n) {
            return;
        }
        synchronized (this) {
            try {
                if (this.n) {
                    return;
                }
                if (!this.l) {
                    this.n = true;
                    this.l = true;
                    this.i.onComplete();
                } else {
                    pl0<Object> pl0Var = this.m;
                    if (pl0Var == null) {
                        pl0Var = new pl0<>(4);
                        this.m = pl0Var;
                    }
                    pl0Var.c(NotificationLite.complete());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.n) {
            gfh.u(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.n) {
                    if (this.l) {
                        this.n = true;
                        pl0<Object> pl0Var = this.m;
                        if (pl0Var == null) {
                            pl0Var = new pl0<>(4);
                            this.m = pl0Var;
                        }
                        Object objError = NotificationLite.error(th);
                        if (this.j) {
                            pl0Var.c(objError);
                        } else {
                            pl0Var.e(objError);
                        }
                        return;
                    }
                    this.n = true;
                    this.l = true;
                    z = false;
                }
                if (z) {
                    gfh.u(th);
                } else {
                    this.i.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (this.n) {
            return;
        }
        if (t == null) {
            this.k.dispose();
            onError(ExceptionHelper.b("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.n) {
                    return;
                }
                if (!this.l) {
                    this.l = true;
                    this.i.onNext(t);
                    a();
                } else {
                    pl0<Object> pl0Var = this.m;
                    if (pl0Var == null) {
                        pl0Var = new pl0<>(4);
                        this.m = pl0Var;
                    }
                    pl0Var.c(NotificationLite.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.k, aVar)) {
            this.k = aVar;
            this.i.onSubscribe(this);
        }
    }

    public h2i(bed<? super T> bedVar, boolean z) {
        this.i = bedVar;
        this.j = z;
    }
}
