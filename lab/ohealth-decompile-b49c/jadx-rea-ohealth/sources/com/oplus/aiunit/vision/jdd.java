package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes12.dex */
public final class jdd<T, U> extends k8<T, U> {
    public final g98<? super T, ? extends U> j;

    public static final class a<T, U> extends fi1<T, U> {
        public final g98<? super T, ? extends U> n;

        public a(bed<? super U> bedVar, g98<? super T, ? extends U> g98Var) {
            super(bedVar);
            this.n = g98Var;
        }

        @Override // com.oplus.aiunit.vision.bed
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

    public jdd(udd<T> uddVar, g98<? super T, ? extends U> g98Var) {
        super(uddVar);
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super U> bedVar) {
        this.i.subscribe(new a(bedVar, this.j));
    }
}
