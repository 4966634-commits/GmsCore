package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class wcd<T, K> extends k8<T, T> {
    public final g98<? super T, K> j;
    public final ok1<? super K, ? super K> k;

    public static final class a<T, K> extends fi1<T, T> {
        public final g98<? super T, K> n;
        public final ok1<? super K, ? super K> o;
        public K p;
        public boolean q;

        public a(bed<? super T> bedVar, g98<? super T, K> g98Var, ok1<? super K, ? super K> ok1Var) {
            super(bedVar);
            this.n = g98Var;
            this.o = ok1Var;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.l) {
                return;
            }
            if (this.m != 0) {
                this.i.onNext(t);
                return;
            }
            try {
                K kApply = this.n.apply(t);
                if (this.q) {
                    boolean zA = this.o.a(this.p, kApply);
                    this.p = kApply;
                    if (zA) {
                        return;
                    }
                } else {
                    this.q = true;
                    this.p = kApply;
                }
                this.i.onNext(t);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            while (true) {
                T tPoll = this.k.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.n.apply(tPoll);
                if (!this.q) {
                    this.q = true;
                    this.p = kApply;
                    return tPoll;
                }
                if (!this.o.a(this.p, kApply)) {
                    this.p = kApply;
                    return tPoll;
                }
                this.p = kApply;
            }
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public wcd(udd<T> uddVar, g98<? super T, K> g98Var, ok1<? super K, ? super K> ok1Var) {
        super(uddVar);
        this.j = g98Var;
        this.k = ok1Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(bedVar, this.j, this.k));
    }
}
