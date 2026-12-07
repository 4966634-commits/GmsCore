package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.itl;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.u17;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class FlowableOnBackpressureReduceWith$BackpressureReduceWithSubscriber<T, R> extends AbstractBackpressureThrottlingSubscriber<T, R> {
    private static final long serialVersionUID = 8255923705960622424L;
    final mk1<R, ? super T, R> reducer;
    final gxl<R> supplier;

    public FlowableOnBackpressureReduceWith$BackpressureReduceWithSubscriber(itl<? super R> itlVar, gxl<R> gxlVar, mk1<R, ? super T, R> mk1Var) {
        super(itlVar);
        this.reducer = mk1Var;
        this.supplier = gxlVar;
    }

    @Override // io.reactivex.rxjava3.internal.operators.flowable.AbstractBackpressureThrottlingSubscriber, com.oplus.aiunit.vision.itl
    public void onNext(T t) {
        R andSet = this.current.get();
        if (andSet != null) {
            andSet = this.current.getAndSet(null);
        }
        try {
            if (andSet == null) {
                AtomicReference<R> atomicReference = this.current;
                mk1<R, ? super T, R> mk1Var = this.reducer;
                R r = this.supplier.get();
                Objects.requireNonNull(r, "The supplier returned a null value");
                Object objApply = mk1Var.apply(r, t);
                Objects.requireNonNull(objApply, "The reducer returned a null value");
                atomicReference.lazySet(objApply);
            } else {
                AtomicReference<R> atomicReference2 = this.current;
                Object objApply2 = this.reducer.apply(andSet, t);
                Objects.requireNonNull(objApply2, "The reducer returned a null value");
                atomicReference2.lazySet(objApply2);
            }
            drain();
        } catch (Throwable th) {
            u17.b(th);
            this.upstream.cancel();
            onError(th);
        }
    }
}
