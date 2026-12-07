package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class ddd<T> extends k8<T, T> {
    public final vse<? super T> j;

    public static final class a<T> extends fi1<T, T> {
        public final vse<? super T> n;

        public a(bed<? super T> bedVar, vse<? super T> vseVar) {
            super(bedVar);
            this.n = vseVar;
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.m != 0) {
                this.i.onNext(null);
                return;
            }
            try {
                if (this.n.test(t)) {
                    this.i.onNext(t);
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() throws Throwable {
            T tPoll;
            do {
                tPoll = this.k.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.n.test(tPoll));
            return tPoll;
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public ddd(udd<T> uddVar, vse<? super T> vseVar) {
        super(uddVar);
        this.j = vseVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(bedVar, this.j));
    }
}
