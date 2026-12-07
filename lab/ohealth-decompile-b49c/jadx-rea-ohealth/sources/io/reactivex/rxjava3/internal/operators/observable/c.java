package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.lph;
import com.oplus.aiunit.vision.ocd;
import io.reactivex.rxjava3.internal.operators.observable.ObservableScalarXMap;

/* loaded from: classes12.dex */
public final class c<T> extends ocd<T> implements lph<T> {
    public final T i;

    public c(T t) {
        this.i = t;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super T> bedVar) {
        ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(bedVar, this.i);
        bedVar.onSubscribe(scalarDisposable);
        scalarDisposable.run();
    }

    @Override // com.oplus.aiunit.vision.lph, com.oplus.aiunit.vision.gxl
    public T get() {
        return this.i;
    }
}
