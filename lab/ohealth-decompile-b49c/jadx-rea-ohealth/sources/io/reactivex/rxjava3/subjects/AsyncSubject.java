package io.reactivex.rxjava3.subjects;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.etl;
import com.oplus.aiunit.vision.gfh;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;

/* loaded from: classes12.dex */
public final class AsyncSubject<T> extends etl<T> {

    public static final class AsyncDisposable<T> extends DeferredScalarDisposable<T> {
        private static final long serialVersionUID = 5629876084736248016L;
        final AsyncSubject<T> parent;

        public AsyncDisposable(bed<? super T> bedVar, AsyncSubject<T> asyncSubject) {
            super(bedVar);
        }

        @Override // io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable, io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable, io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (super.tryDispose()) {
                throw null;
            }
        }

        public void onComplete() {
            if (isDisposed()) {
                return;
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th) {
            if (isDisposed()) {
                gfh.u(th);
            } else {
                this.downstream.onError(th);
            }
        }
    }
}
