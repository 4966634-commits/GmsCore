package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* loaded from: classes6.dex */
public final class u2h<T> extends ocd<o2h<T>> {
    public final ocd<f1h<T>> i;

    public static class a<R> implements bed<f1h<R>> {
        public final bed<? super o2h<R>> i;

        public a(bed<? super o2h<R>> bedVar) {
            this.i = bedVar;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(f1h<R> f1hVar) {
            this.i.onNext(o2h.b(f1hVar));
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            try {
                this.i.onNext(o2h.a(th));
                this.i.onComplete();
            } catch (Throwable th2) {
                try {
                    this.i.onError(th2);
                } catch (Throwable th3) {
                    u17.b(th3);
                    gfh.u(new CompositeException(th2, th3));
                }
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.i.onSubscribe(aVar);
        }
    }

    public u2h(ocd<f1h<T>> ocdVar) {
        this.i = ocdVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super o2h<T>> bedVar) {
        this.i.subscribe(new a(bedVar));
    }
}
