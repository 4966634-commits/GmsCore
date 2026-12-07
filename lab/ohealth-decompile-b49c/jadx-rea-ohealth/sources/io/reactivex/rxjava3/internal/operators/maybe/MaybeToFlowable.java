package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ljb;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;

/* loaded from: classes12.dex */
public final class MaybeToFlowable<T> extends f28<T> {
    public final ljb<T> j;

    public static final class MaybeToFlowableSubscriber<T> extends DeferredScalarSubscription<T> implements ijb<T> {
        private static final long serialVersionUID = 7603343402964826922L;
        io.reactivex.rxjava3.disposables.a upstream;

        public MaybeToFlowableSubscriber(itl<? super T> itlVar) {
            super(itlVar);
        }

        @Override // io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription, io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription, com.oplus.aiunit.vision.ktl
        public void cancel() {
            super.cancel();
            this.upstream.dispose();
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
            if (DisposableHelper.validate(this.upstream, aVar)) {
                this.upstream = aVar;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            complete(t);
        }
    }

    public MaybeToFlowable(ljb<T> ljbVar) {
        this.j = ljbVar;
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.a(new MaybeToFlowableSubscriber(itlVar));
    }
}
