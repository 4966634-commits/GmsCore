package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.u17;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableOnBackpressureReduce$BackpressureReduceSubscriber<T> extends AbstractBackpressureThrottlingSubscriber<T, T> {
    private static final long serialVersionUID = 821363947659780367L;
    final mk1<T, T, T> reducer;

    public FlowableOnBackpressureReduce$BackpressureReduceSubscriber(itl<? super T> itlVar, mk1<T, T, T> mk1Var) {
        super(itlVar);
        this.reducer = mk1Var;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.AbstractBackpressureThrottlingSubscriber, com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        Object andSet = this.current.get();
        if (andSet != null) {
            andSet = this.current.getAndSet(null);
        }
        if (andSet == null) {
            this.current.lazySet(t);
        } else {
            try {
                AtomicReference<R> atomicReference = this.current;
                Object objApply = this.reducer.apply(andSet, t);
                Objects.requireNonNull(objApply, "The reducer returned a null value");
                atomicReference.lazySet(objApply);
            } catch (Throwable th) {
                u17.b(th);
                this.upstream.cancel();
                onError(th);
                return;
            }
        }
        drain();
    }
}
