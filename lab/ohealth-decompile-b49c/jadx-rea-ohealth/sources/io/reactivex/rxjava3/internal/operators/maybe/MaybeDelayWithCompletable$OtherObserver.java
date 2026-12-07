package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.zib;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class MaybeDelayWithCompletable$OtherObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bl3, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 703409937383992161L;
    final ijb<? super T> downstream;
    final ljb<T> source;

    public MaybeDelayWithCompletable$OtherObserver(ijb<? super T> ijbVar, ljb<T> ljbVar) {
        this.downstream = ijbVar;
        this.source = ljbVar;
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
        this.source.a(new zib(this, this.downstream));
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }
}
