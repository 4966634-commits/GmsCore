package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.hc6;

/* loaded from: classes12.dex */
public final class h<T, B> extends hc6<B> {
    public final ObservableWindowBoundary$WindowBoundaryMainObserver<T, B> j;
    public boolean k;

    public h(ObservableWindowBoundary$WindowBoundaryMainObserver<T, B> observableWindowBoundary$WindowBoundaryMainObserver) {
        this.j = observableWindowBoundary$WindowBoundaryMainObserver;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.j.innerComplete();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.k) {
            gfh.u(th);
        } else {
            this.k = true;
            this.j.innerError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(B b) {
        if (this.k) {
            return;
        }
        this.j.innerNext();
    }
}
