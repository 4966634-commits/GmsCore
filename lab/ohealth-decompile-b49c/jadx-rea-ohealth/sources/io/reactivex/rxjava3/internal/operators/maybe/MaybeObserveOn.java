package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.i8;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class MaybeObserveOn<T> extends i8<T, T> {
    public final fqh j;

    public static final class ObserveOnMaybeObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T>, io.reactivex.rxjava3.disposables.a, Runnable {
        private static final long serialVersionUID = 8571289934935992137L;
        final ijb<? super T> downstream;
        Throwable error;
        final fqh scheduler;
        T value;

        public ObserveOnMaybeObserver(ijb<? super T> ijbVar, fqh fqhVar) {
            this.downstream = ijbVar;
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

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            this.error = th;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.setOnce(this, aVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.value = t;
            DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.error;
            if (th != null) {
                this.error = null;
                this.downstream.onError(th);
                return;
            }
            T t = this.value;
            if (t == null) {
                this.downstream.onComplete();
            } else {
                this.value = null;
                this.downstream.onSuccess(t);
            }
        }
    }

    public MaybeObserveOn(ljb<T> ljbVar, fqh fqhVar) {
        super(ljbVar);
        this.j = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super T> ijbVar) {
        this.i.a(new ObserveOnMaybeObserver(ijbVar, this.j));
    }
}
