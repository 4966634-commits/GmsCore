package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.jc6;

/* loaded from: classes12.dex */
public final class e<T, B> extends jc6<B> {
    public final FlowableWindowBoundary$WindowBoundaryMainSubscriber<T, B> j;
    public boolean k;

    public e(FlowableWindowBoundary$WindowBoundaryMainSubscriber<T, B> flowableWindowBoundary$WindowBoundaryMainSubscriber) {
        this.j = flowableWindowBoundary$WindowBoundaryMainSubscriber;
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onComplete() {
        if (this.k) {
            return;
        }
        this.k = true;
        this.j.innerComplete();
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onError(Throwable th) {
        if (this.k) {
            gfh.u(th);
        } else {
            this.k = true;
            this.j.innerError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.itl
    public void onNext(B b) {
        if (this.k) {
            return;
        }
        this.j.innerNext();
    }
}
