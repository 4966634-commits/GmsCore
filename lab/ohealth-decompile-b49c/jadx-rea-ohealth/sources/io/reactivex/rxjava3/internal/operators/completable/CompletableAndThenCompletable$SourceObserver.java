package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.tk3;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class CompletableAndThenCompletable$SourceObserver extends AtomicReference<a> implements bl3, a {
    private static final long serialVersionUID = -4101678820158072998L;
    final bl3 actualObserver;
    final dl3 next;

    public CompletableAndThenCompletable$SourceObserver(bl3 bl3Var, dl3 dl3Var) {
        this.actualObserver = bl3Var;
        this.next = dl3Var;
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
        this.next.a(new tk3(this, this.actualObserver));
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.actualObserver.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.actualObserver.onSubscribe(this);
        }
    }
}
