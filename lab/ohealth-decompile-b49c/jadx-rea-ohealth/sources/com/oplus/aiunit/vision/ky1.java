package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.adapter.rxjava3.HttpException;

/* loaded from: classes6.dex */
public final class ky1<T> extends ocd<T> {
    public final ocd<f1h<T>> i;

    public static class a<R> implements bed<f1h<R>> {
        public final bed<? super R> i;
        public boolean j;

        public a(bed<? super R> bedVar) {
            this.i = bedVar;
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(f1h<R> f1hVar) {
            if (f1hVar.f()) {
                this.i.onNext(f1hVar.a());
                return;
            }
            this.j = true;
            HttpException httpException = new HttpException(f1hVar);
            try {
                this.i.onError(httpException);
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(new CompositeException(httpException, th));
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.j) {
                return;
            }
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (!this.j) {
                this.i.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            gfh.u(assertionError);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.i.onSubscribe(aVar);
        }
    }

    public ky1(ocd<f1h<T>> ocdVar) {
        this.i = ocdVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(bedVar));
    }
}
