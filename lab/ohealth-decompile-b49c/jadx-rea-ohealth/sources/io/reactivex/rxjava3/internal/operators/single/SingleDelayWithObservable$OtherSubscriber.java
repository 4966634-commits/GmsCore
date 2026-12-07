package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleDelayWithObservable$OtherSubscriber<T, U> extends AtomicReference<a> implements bed<U>, a {
    private static final long serialVersionUID = -8565274649390031272L;
    boolean done;
    final eli<? super T> downstream;
    final lli<T> source;

    public SingleDelayWithObservable$OtherSubscriber(eli<? super T> eliVar, lli<T> lliVar) {
        this.downstream = eliVar;
        this.source = lliVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        this.source.a(new a3h(this, this.downstream));
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.done) {
            gfh.u(th);
        } else {
            this.done = true;
            this.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(U u) {
        get().dispose();
        onComplete();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }
}
