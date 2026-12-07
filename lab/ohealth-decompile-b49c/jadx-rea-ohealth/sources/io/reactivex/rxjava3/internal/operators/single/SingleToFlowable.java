package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;

/* loaded from: classes12.dex */
public final class SingleToFlowable<T> extends f28<T> {
    public final lli<? extends T> j;

    public static final class SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements eli<T> {
        private static final long serialVersionUID = 187782011903685568L;
        a upstream;

        public SingleToFlowableObserver(itl<? super T> itlVar) {
            super(itlVar);
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(a aVar) {
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public SingleToFlowable(lli<? extends T> lliVar) {
        this.j = lliVar;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.a(new SingleToFlowableObserver(itlVar));
    }
}
