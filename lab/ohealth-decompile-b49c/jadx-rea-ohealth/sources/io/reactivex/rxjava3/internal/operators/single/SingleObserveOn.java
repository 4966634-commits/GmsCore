package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleObserveOn<T> extends lki<T> {
    public final lli<T> i;
    public final fqh j;

    public static final class ObserveOnSingleObserver<T> extends AtomicReference<a> implements eli<T>, a, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        final eli<? super T> downstream;
        Throwable error;
        final fqh scheduler;
        T value;

        public ObserveOnSingleObserver(eli<? super T> eliVar, fqh fqhVar) {
            this.downstream = eliVar;
            this.scheduler = fqhVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(a aVar) {
            if (DisposableHelper.setOnce(this, aVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.value = t;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.downstream.onError(th);
            } else {
                this.downstream.onSuccess(this.value);
            }
        }
    }

    public SingleObserveOn(lli<T> lliVar, fqh fqhVar) {
        this.i = lliVar;
        this.j = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        this.i.a(new ObserveOnSingleObserver(eliVar, this.j));
    }
}
