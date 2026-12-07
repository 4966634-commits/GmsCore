package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class idd<T> extends sk3 {
    public final udd<T> i;

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final bl3 i;
        public io.reactivex.rxjava3.disposables.a j;

        public a(bl3 bl3Var) {
            this.i = bl3Var;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.j.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.j.isDisposed();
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
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            this.j = aVar;
            this.i.onSubscribe(this);
        }
    }

    public idd(udd<T> uddVar) {
        this.i = uddVar;
    }

    @Override // com.oplus.aiunit.vision.sk3
    public void j(bl3 bl3Var) {
        this.i.subscribe(new a(bl3Var));
    }
}
