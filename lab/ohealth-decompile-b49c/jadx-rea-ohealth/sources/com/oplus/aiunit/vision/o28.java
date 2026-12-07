package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes12.dex */
public final class o28<T, U> extends x7<T, U> {
    public final g98<? super T, ? extends U> k;

    public static final class a<T, U> extends ei1<T, U> {
        public final g98<? super T, ? extends U> n;

        public a(cr3<? super U> cr3Var, g98<? super T, ? extends U> g98Var) {
            super(cr3Var);
            this.n = g98Var;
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
                U uApply = this.n.apply(t);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                this.i.onNext(uApply);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // com.oplus.aiunit.vision.sji
        public U poll() throws Throwable {
            T tPoll = this.k.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.n.apply(tPoll);
            Objects.requireNonNull(uApply, "The mapper function returned a null value.");
            return uApply;
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            return d(i);
        }

        @Override // com.oplus.aiunit.vision.cr3
        public boolean tryOnNext(T t) {
            if (this.l) {
                return true;
            }
            if (this.m != 0) {
                this.i.tryOnNext(null);
                return true;
            }
            try {
                U uApply = this.n.apply(t);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                return this.i.tryOnNext(uApply);
            } catch (Throwable th) {
                c(th);
                return true;
            }
        }
    }

    public static final class b<T, U> extends gi1<T, U> {
        public final g98<? super T, ? extends U> n;

        public b(itl<? super U> itlVar, g98<? super T, ? extends U> g98Var) {
            super(itlVar);
            this.n = g98Var;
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
                U uApply = this.n.apply(t);
                Objects.requireNonNull(uApply, "The mapper function returned a null value.");
                this.i.onNext(uApply);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // com.oplus.aiunit.vision.sji
        public U poll() throws Throwable {
            T tPoll = this.k.poll();
            if (tPoll == null) {
                return null;
            }
            U uApply = this.n.apply(tPoll);
            Objects.requireNonNull(uApply, "The mapper function returned a null value.");
            return uApply;
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public o28(f28<T> f28Var, g98<? super T, ? extends U> g98Var) {
        super(f28Var);
        this.k = g98Var;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super U> itlVar) {
        if (itlVar instanceof cr3) {
            this.j.w(new a((cr3) itlVar, this.k));
        } else {
            this.j.w(new b(itlVar, this.k));
        }
    }
}
