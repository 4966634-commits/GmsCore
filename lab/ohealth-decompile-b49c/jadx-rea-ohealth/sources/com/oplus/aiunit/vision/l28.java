package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class l28<T> extends x7<T, T> {
    public final vse<? super T> k;

    public static final class a<T> extends ei1<T, T> {
        public final vse<? super T> n;

        public a(cr3<? super T> cr3Var, vse<? super T> vseVar) {
            super(cr3Var);
            this.n = vseVar;
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.j.request(1L);
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            h6f<T> h6fVar = this.k;
            vse<? super T> vseVar = this.n;
            while (true) {
                T tPoll = h6fVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (vseVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.m == 2) {
                    h6fVar.request(1L);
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
            if (this.m != 0) {
                return this.i.tryOnNext(null);
            }
            try {
                return this.n.test(t) && this.i.tryOnNext(t);
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T> extends gi1<T, T> implements cr3<T> {
        public final vse<? super T> n;

        public b(itl<? super T> itlVar, vse<? super T> vseVar) {
            super(itlVar);
            this.n = vseVar;
        }

        @Override // com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            if (tryOnNext(t)) {
                return;
            }
            this.j.request(1L);
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            h6f<T> h6fVar = this.k;
            vse<? super T> vseVar = this.n;
            while (true) {
                T tPoll = h6fVar.poll();
                if (tPoll == null) {
                    return null;
                }
                if (vseVar.test(tPoll)) {
                    return tPoll;
                }
                if (this.m == 2) {
                    h6fVar.request(1L);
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
            if (this.m != 0) {
                this.i.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.n.test(t);
                if (zTest) {
                    this.i.onNext(t);
                }
                return zTest;
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public l28(f28<T> f28Var, vse<? super T> vseVar) {
        super(f28Var);
        this.k = vseVar;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        if (itlVar instanceof cr3) {
            this.j.w(new a((cr3) itlVar, this.k));
        } else {
            this.j.w(new b(itlVar, this.k));
        }
    }
}
