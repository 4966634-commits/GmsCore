package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleDelayWithSingle$OtherObserver<T, U> extends AtomicReference<a> implements eli<U>, a {
    private static final long serialVersionUID = -8565274649390031272L;
    final eli<? super T> downstream;
    final lli<T> source;

    public SingleDelayWithSingle$OtherObserver(eli<? super T> eliVar, lli<T> lliVar) {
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

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(U u) {
        this.source.a(new a3h(this, this.downstream));
    }
}
