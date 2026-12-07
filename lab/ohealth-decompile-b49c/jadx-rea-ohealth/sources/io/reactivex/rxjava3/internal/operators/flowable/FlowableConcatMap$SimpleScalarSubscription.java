package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.ktl;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
final class FlowableConcatMap$SimpleScalarSubscription<T> extends AtomicBoolean implements ktl {
    private static final long serialVersionUID = -7606889335172043256L;
    final itl<? super T> downstream;
    final T value;

    public FlowableConcatMap$SimpleScalarSubscription(T t, itl<? super T> itlVar) {
        this.value = t;
        this.downstream = itlVar;
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void cancel() {
    }

    @Override // com.oplus.aiunit.vision.ktl
    public void request(long j) {
        if (j <= 0 || !compareAndSet(false, true)) {
            return;
        }
        itl<? super T> itlVar = this.downstream;
        itlVar.onNext(this.value);
        itlVar.onComplete();
    }
}
