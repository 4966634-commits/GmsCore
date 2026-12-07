package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;

/* loaded from: classes12.dex */
public final class i28<T> extends x7<T, T> {
    public final a04<? super T> k;
    public final a04<? super Throwable> l;
    public final qr m;
    public final qr n;

    public static final class a<T> extends ei1<T, T> {
        public final a04<? super T> n;
        public final a04<? super Throwable> o;
        public final qr p;
        public final qr q;

        public a(cr3<? super T> cr3Var, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, qr qrVar2) {
            super(cr3Var);
            this.n = a04Var;
            this.o = a04Var2;
            this.p = qrVar;
            this.q = qrVar2;
        }

        @Override // com.oplus.aiunit.vision.ei1, com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (this.l) {
                return;
            }
            try {
                this.p.run();
                this.l = true;
                this.i.onComplete();
                try {
                    this.q.run();
                } catch (Throwable th) {
                    u17.b(th);
                    gfh.u(th);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // com.oplus.aiunit.vision.ei1, com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (this.l) {
                gfh.u(th);
                return;
            }
            this.l = true;
            try {
                this.o.accept(th);
                this.i.onError(th);
            } catch (Throwable th2) {
                u17.b(th2);
                this.i.onError(new CompositeException(th, th2));
            }
            try {
                this.q.run();
            } catch (Throwable th3) {
                u17.b(th3);
                gfh.u(th3);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            if (this.l) {
                return;
            }
            if (this.m != 0) {
                this.i.onNext(null);
                return;
            }
            try {
                this.n.accept(t);
                this.i.onNext(t);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() throws Exception {
            CompositeException compositeException;
            try {
                T tPoll = this.k.poll();
                if (tPoll == null) {
                    if (this.m == 1) {
                        this.p.run();
                        this.q.run();
                    }
                    return tPoll;
                }
                try {
                    this.n.accept(tPoll);
                    this.q.run();
                    return tPoll;
                } catch (Throwable th) {
                    try {
                        u17.b(th);
                        try {
                            this.o.accept(th);
                            throw ExceptionHelper.f(th);
                        } finally {
                        }
                    } catch (Throwable th2) {
                        this.q.run();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                u17.b(th3);
                try {
                    this.o.accept(th3);
                    throw ExceptionHelper.f(th3);
                } finally {
                }
            }
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            return d(i);
        }

        @Override // com.oplus.aiunit.vision.cr3
        public boolean tryOnNext(T t) {
            if (this.l) {
                return false;
            }
            try {
                this.n.accept(t);
                return this.i.tryOnNext(t);
            } catch (Throwable th) {
                c(th);
                return false;
            }
        }
    }

    public static final class b<T> extends gi1<T, T> {
        public final a04<? super T> n;
        public final a04<? super Throwable> o;
        public final qr p;
        public final qr q;

        public b(itl<? super T> itlVar, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, qr qrVar2) {
            super(itlVar);
            this.n = a04Var;
            this.o = a04Var2;
            this.p = qrVar;
            this.q = qrVar2;
        }

        @Override // com.oplus.aiunit.vision.gi1, com.oplus.aiunit.vision.itl
        public void onComplete() {
            if (this.l) {
                return;
            }
            try {
                this.p.run();
                this.l = true;
                this.i.onComplete();
                try {
                    this.q.run();
                } catch (Throwable th) {
                    u17.b(th);
                    gfh.u(th);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // com.oplus.aiunit.vision.gi1, com.oplus.aiunit.vision.itl
        public void onError(Throwable th) {
            if (this.l) {
                gfh.u(th);
                return;
            }
            this.l = true;
            try {
                this.o.accept(th);
                this.i.onError(th);
            } catch (Throwable th2) {
                u17.b(th2);
                this.i.onError(new CompositeException(th, th2));
            }
            try {
                this.q.run();
            } catch (Throwable th3) {
                u17.b(th3);
                gfh.u(th3);
            }
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            if (this.l) {
                return;
            }
            if (this.m != 0) {
                this.i.onNext(null);
                return;
            }
            try {
                this.n.accept(t);
                this.i.onNext(t);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() throws Exception {
            CompositeException compositeException;
            try {
                T tPoll = this.k.poll();
                if (tPoll == null) {
                    if (this.m == 1) {
                        this.p.run();
                        this.q.run();
                    }
                    return tPoll;
                }
                try {
                    this.n.accept(tPoll);
                    this.q.run();
                    return tPoll;
                } catch (Throwable th) {
                    try {
                        u17.b(th);
                        try {
                            this.o.accept(th);
                            throw ExceptionHelper.f(th);
                        } finally {
                        }
                    } catch (Throwable th2) {
                        this.q.run();
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                u17.b(th3);
                try {
                    this.o.accept(th3);
                    throw ExceptionHelper.f(th3);
                } finally {
                }
            }
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public i28(f28<T> f28Var, a04<? super T> a04Var, a04<? super Throwable> a04Var2, qr qrVar, qr qrVar2) {
        super(f28Var);
        this.k = a04Var;
        this.l = a04Var2;
        this.m = qrVar;
        this.n = qrVar2;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        if (itlVar instanceof cr3) {
            this.j.w(new a((cr3) itlVar, this.k, this.l, this.m, this.n));
        } else {
            this.j.w(new b(itlVar, this.k, this.l, this.m, this.n));
        }
    }
}
