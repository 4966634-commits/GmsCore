package io.reactivex.rxjava3.internal.operators.mixed;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class CompletableAndThenObservable$AndThenObservableObserver<R> extends AtomicReference<a> implements bed<R>, bl3, a {
    private static final long serialVersionUID = -8948264376121066672L;
    final bed<? super R> downstream;
    udd<? extends R> other;

    public CompletableAndThenObservable$AndThenObservableObserver(bed<? super R> bedVar, udd<? extends R> uddVar) {
        this.other = uddVar;
        this.downstream = bedVar;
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
        udd<? extends R> uddVar = this.other;
        if (uddVar == null) {
            this.downstream.onComplete();
        } else {
            this.other = null;
            uddVar.subscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(a aVar) {
        DisposableHelper.replace(this, aVar);
    }
}
