package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.util.NotificationLite;

/* loaded from: classes12.dex */
public final class i2i<T> extends r28<T> {
    public final r28<T> j;
    public boolean k;
    public pl0<Object> l;
    public volatile boolean m;

    public i2i(r28<T> r28Var) {
        this.j = r28Var;
    }

    public void C() {
        pl0<Object> pl0Var;
        while (true) {
            synchronized (this) {
                try {
                    pl0Var = this.l;
                    if (pl0Var == null) {
                        this.k = false;
                        return;
                    }
                    this.l = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            pl0Var.b(this.j);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.m) {
            return;
        }
        synchronized (this) {
            try {
                if (this.m) {
                    return;
                }
                this.m = true;
                if (!this.k) {
                    this.k = true;
                    this.j.onComplete();
                    return;
                }
                pl0<Object> pl0Var = this.l;
                if (pl0Var == null) {
                    pl0Var = new pl0<>(4);
                    this.l = pl0Var;
                }
                pl0Var.c(NotificationLite.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.m) {
            gfh.u(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.m) {
                    this.m = true;
                    if (this.k) {
                        pl0<Object> pl0Var = this.l;
                        if (pl0Var == null) {
                            pl0Var = new pl0<>(4);
                            this.l = pl0Var;
                        }
                        pl0Var.e(NotificationLite.error(th));
                        return;
                    }
                    this.k = true;
                    z = false;
                }
                if (z) {
                    gfh.u(th);
                } else {
                    this.j.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        if (this.m) {
            return;
        }
        synchronized (this) {
            try {
                if (this.m) {
                    return;
                }
                if (!this.k) {
                    this.k = true;
                    this.j.onNext(t);
                    C();
                } else {
                    pl0<Object> pl0Var = this.l;
                    if (pl0Var == null) {
                        pl0Var = new pl0<>(4);
                        this.l = pl0Var;
                    }
                    pl0Var.c(NotificationLite.next(t));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onSubscribe(ktl ktlVar) {
        boolean z = true;
        if (!this.m) {
            synchronized (this) {
                try {
                    if (!this.m) {
                        if (this.k) {
                            pl0<Object> pl0Var = this.l;
                            if (pl0Var == null) {
                                pl0Var = new pl0<>(4);
                                this.l = pl0Var;
                            }
                            pl0Var.c(NotificationLite.subscription(ktlVar));
                            return;
                        }
                        this.k = true;
                        z = false;
                    }
                } finally {
                }
            }
        }
        if (z) {
            ktlVar.cancel();
        } else {
            this.j.onSubscribe(ktlVar);
            C();
        }
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.subscribe(itlVar);
    }
}
