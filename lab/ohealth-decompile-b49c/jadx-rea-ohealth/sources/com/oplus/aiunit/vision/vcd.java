package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.EmptyComponent;

/* loaded from: classes12.dex */
public final class vcd<T> extends k8<T, T> {

    public static final class a<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public bed<? super T> i;
        public io.reactivex.rxjava3.disposables.a j;

        public a(bed<? super T> bedVar) {
            this.i = bedVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            io.reactivex.rxjava3.disposables.a aVar = this.j;
            this.j = EmptyComponent.INSTANCE;
            this.i = EmptyComponent.asObserver();
            aVar.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.j.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            bed<? super T> bedVar = this.i;
            this.j = EmptyComponent.INSTANCE;
            this.i = EmptyComponent.asObserver();
            bedVar.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            bed<? super T> bedVar = this.i;
            this.j = EmptyComponent.INSTANCE;
            this.i = EmptyComponent.asObserver();
            bedVar.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.i.onNext(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.j, aVar)) {
                this.j = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public vcd(udd<T> uddVar) {
        super(uddVar);
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        this.i.subscribe(new a(bedVar));
    }
}
