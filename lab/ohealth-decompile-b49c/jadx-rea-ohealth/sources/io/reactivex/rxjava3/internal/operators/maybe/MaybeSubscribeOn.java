package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.i8;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class MaybeSubscribeOn<T> extends i8<T, T> {
    public final fqh j;

    public static final class SubscribeOnMaybeObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 8571289934935992137L;
        final ijb<? super T> downstream;
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnMaybeObserver(ijb<? super T> ijbVar) {
            this.downstream = ijbVar;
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

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.downstream.onSuccess(t);
        }
    }

    public static final class a<T> implements Runnable {
        public final ijb<? super T> i;
        public final ljb<T> j;

        public a(ijb<? super T> ijbVar, ljb<T> ljbVar) {
            this.i = ijbVar;
            this.j = ljbVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.j.a(this.i);
        }
    }

    public MaybeSubscribeOn(ljb<T> ljbVar, fqh fqhVar) {
        super(ljbVar);
        this.j = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        SubscribeOnMaybeObserver subscribeOnMaybeObserver = new SubscribeOnMaybeObserver(ijbVar);
        ijbVar.onSubscribe(subscribeOnMaybeObserver);
        subscribeOnMaybeObserver.task.replace(this.j.scheduleDirect(new a(subscribeOnMaybeObserver, this.i)));
    }
}
