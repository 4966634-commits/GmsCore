package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.Collection;

/* loaded from: classes12.dex */
public final class ydd<T, U extends Collection<? super T>> extends lki<U> {
    public final udd<T> i;
    public final gxl<U> j;

    public static final class a<T, U extends Collection<? super T>> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final eli<? super U> i;
        public U j;
        public io.reactivex.rxjava3.disposables.a k;

        public a(eli<? super U> eliVar, U u) {
            this.i = eliVar;
            this.j = u;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.k.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            U u = this.j;
            this.j = null;
            this.i.onSuccess(u);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.j = null;
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            this.j.add(t);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.k, aVar)) {
                this.k = aVar;
                this.i.onSubscribe(this);
            }
        }
    }

    public ydd(udd<T> uddVar, int i) {
        this.i = uddVar;
        this.j = Functions.d(i);
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super U> eliVar) {
        try {
            this.i.subscribe(new a(eliVar, (Collection) ExceptionHelper.c(this.j.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            u17.b(th);
            EmptyDisposable.error(th, eliVar);
        }
    }
}
