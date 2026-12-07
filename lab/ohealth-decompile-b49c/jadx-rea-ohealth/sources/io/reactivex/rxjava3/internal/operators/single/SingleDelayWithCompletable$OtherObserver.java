package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.lli;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleDelayWithCompletable$OtherObserver<T> extends AtomicReference<a> implements bl3, a {
    private static final long serialVersionUID = -8565274649390031272L;
    final eli<? super T> downstream;
    final lli<T> source;

    public SingleDelayWithCompletable$OtherObserver(eli<? super T> eliVar, lli<T> lliVar) {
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

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        this.source.a(new a3h(this, this.downstream));
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }
}
