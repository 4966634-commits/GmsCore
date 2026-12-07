package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.sk3;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class CompletableSubscribeOn extends sk3 {
    public final dl3 i;
    public final fqh j;

    public static final class SubscribeOnObserver extends AtomicReference<a> implements bl3, a, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final bl3 downstream;
        final dl3 source;
        final SequentialDisposable task = new SequentialDisposable();

        public SubscribeOnObserver(bl3 bl3Var, dl3 dl3Var) {
            this.downstream = bl3Var;
            this.source = dl3Var;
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

        @Override // com.oplus.aiunit.vision.bl3
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onSubscribe(a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.a(this);
        }
    }

    public CompletableSubscribeOn(dl3 dl3Var, fqh fqhVar) {
        this.i = dl3Var;
        this.j = fqhVar;
    }

    @Override // com.oplus.aiunit.vision.sk3
    public void j(bl3 bl3Var) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(bl3Var, this.i);
        bl3Var.onSubscribe(subscribeOnObserver);
        subscribeOnObserver.task.replace(this.j.scheduleDirect(subscribeOnObserver));
    }
}
