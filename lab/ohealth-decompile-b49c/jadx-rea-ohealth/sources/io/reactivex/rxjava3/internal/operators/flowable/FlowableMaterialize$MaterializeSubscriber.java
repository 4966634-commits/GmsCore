package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.jwc;
import io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber;

/* loaded from: classes12.dex */
final class FlowableMaterialize$MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, jwc<T>> {
    private static final long serialVersionUID = -3740826063558713822L;

    public FlowableMaterialize$MaterializeSubscriber(itl<? super jwc<T>> itlVar) {
        super(itlVar);
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onComplete() {
        complete(jwc.a());
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        complete(jwc.b(th));
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber, com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(jwc.c(t));
    }

    @Override // io.reactivex.rxjava3.internal.subscribers.SinglePostCompleteSubscriber
    public void onDrop(jwc<T> jwcVar) {
        if (jwcVar.e()) {
            gfh.u(jwcVar.d());
        }
    }
}
