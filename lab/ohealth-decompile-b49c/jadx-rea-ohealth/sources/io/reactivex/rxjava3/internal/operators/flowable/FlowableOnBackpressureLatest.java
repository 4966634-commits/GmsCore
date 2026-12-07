package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.f28;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.x7;

/* loaded from: classes12.dex */
public final class FlowableOnBackpressureLatest<T> extends x7<T, T> {

    public static final class BackpressureLatestSubscriber<T> extends AbstractBackpressureThrottlingSubscriber<T, T> {
        private static final long serialVersionUID = 163080509307634843L;

        public BackpressureLatestSubscriber(itl<? super T> itlVar) {
            super(itlVar);
        }

        @Override // io.reactivex.rxjava3.internal.operators.flowable.AbstractBackpressureThrottlingSubscriber, com.oplus.aiunit.vision.itl
        public void onNext(T t) {
            this.current.lazySet(t);
            drain();
        }
    }

    public FlowableOnBackpressureLatest(f28<T> f28Var) {
        super(f28Var);
    }

    @Override // com.oplus.aiunit.vision.f28
    public void x(itl<? super T> itlVar) {
        this.j.w(new BackpressureLatestSubscriber(itlVar));
    }
}
