package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleSubscribeOn<T> extends lki<T> {
    public final lli<? extends T> i;
    public final fqh j;

    public static final class SubscribeOnObserver<T> extends AtomicReference<a> implements eli<T>, a, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final eli<? super T> downstream;
        final lli<? extends T> source;
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnObserver(eli<? super T> eliVar, lli<? extends T> lliVar) {
            this.downstream = eliVar;
            this.source = lliVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
            this.task.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.a(this);
        }
    }

    public SingleSubscribeOn(lli<? extends T> lliVar, fqh fqhVar) {
        this.i = lliVar;
        this.j = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(eliVar, this.i);
        eliVar.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.j.scheduleDirect(subscribeOnObserver));
    }
}
