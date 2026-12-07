package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class m28<T> extends f28<T> {
    public final udd<T> j;

    public static final class a<T> implements bed<T>, ktl {
        public final itl<? super T> i;
        public io.reactivex.rxjava3.disposables.a j;

        public a(itl<? super T> itlVar) {
            this.i = itlVar;
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void cancel() {
            this.j.dispose();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.i.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.j = aVar;
            this.i.onSubscribe(this);
        }

        @Override // com.oplus.aiunit.vision.ktl
        public void request(long j) {
        }
    }

    public m28(udd<T> uddVar) {
        this.j = uddVar;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.subscribe(new a(itlVar));
    }
}
