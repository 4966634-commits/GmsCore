package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.mk1;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleFlatMapBiSelector$FlatMapBiMainObserver$InnerObserver<T, U, R> extends AtomicReference<a> implements eli<U> {
    private static final long serialVersionUID = -2897979525538174559L;
    final eli<? super R> downstream;
    final mk1<? super T, ? super U, ? extends R> resultSelector;
    T value;

    public SingleFlatMapBiSelector$FlatMapBiMainObserver$InnerObserver(eli<? super R> eliVar, mk1<? super T, ? super U, ? extends R> mk1Var) {
        this.downstream = eliVar;
        this.resultSelector = mk1Var;
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        DisposableHelper.setOnce(this, aVar);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(U u) {
        T t = this.value;
        this.value = null;
        try {
            R rApply = this.resultSelector.apply(t, u);
            Objects.requireNonNull(rApply, "The resultSelector returned a null value");
            this.downstream.onSuccess(rApply);
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }
}
