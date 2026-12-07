package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pl0;
import io.reactivex.rxjava3.internal.util.NotificationLite;

/* loaded from: classes12.dex */
public final class j2i<T> extends etl<T> implements pl0.a<Object> {
    public final etl<T> i;
    public boolean j;
    public pl0<Object> k;
    public volatile boolean l;

    public j2i(etl<T> etlVar) {
        this.i = etlVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(bedVar);
    }

    public void g1() {
        pl0<Object> pl0Var;
        while (true) {
            synchronized (this) {
                try {
                    pl0Var = this.k;
                    if (pl0Var == null) {
                        this.j = false;
                        return;
                    }
                    this.k = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            pl0Var.d(this);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.l) {
            return;
        }
        synchronized (this) {
            try {
                if (this.l) {
                    return;
                }
                this.l = true;
                if (!this.j) {
                    this.j = true;
                    this.i.onComplete();
                    return;
                }
                pl0<Object> pl0Var = this.k;
                if (pl0Var == null) {
                    pl0Var = new pl0<>(4);
                    this.k = pl0Var;
                }
                pl0Var.c(NotificationLite.complete());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.l) {
            gfh.u(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.l) {
                    this.l = true;
                    if (this.j) {
                        pl0<Object> pl0Var = this.k;
                        if (pl0Var == null) {
                            pl0Var = new pl0<>(4);
                            this.k = pl0Var;
                        }
                        pl0Var.e(NotificationLite.error(th));
                        return;
                    }
                    this.j = true;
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
        if (this.l) {
            return;
        }
        synchronized (this) {
            try {
                if (this.l) {
                    return;
                }
                if (!this.j) {
                    this.j = true;
                    this.i.onNext(t);
                    g1();
                } else {
                    pl0<Object> pl0Var = this.k;
                    if (pl0Var == null) {
                        pl0Var = new pl0<>(4);
                        this.k = pl0Var;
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
        boolean z = true;
        if (!this.l) {
            synchronized (this) {
                try {
                    if (!this.l) {
                        if (this.j) {
                            pl0<Object> pl0Var = this.k;
                            if (pl0Var == null) {
                                pl0Var = new pl0<>(4);
                                this.k = pl0Var;
                            }
                            pl0Var.c(NotificationLite.disposable(aVar));
                            return;
                        }
                        this.j = true;
                        z = false;
                    }
                } finally {
                }
            }
        }
        if (z) {
            aVar.dispose();
        } else {
            this.i.onSubscribe(aVar);
            g1();
        }
    }

    @Override // com.oplus.aiunit.vision.pl0.a, com.oplus.aiunit.vision.vse
    public boolean test(Object obj) {
        return NotificationLite.acceptFull(obj, this.i);
    }
}
