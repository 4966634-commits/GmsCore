package io.reactivex.rxjava3.internal.observers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class CallbackCompletableObserver extends AtomicReference<a> implements bl3, a, a04<Throwable> {
    private static final long serialVersionUID = -4361286194466301354L;
    final qr onComplete;
    final a04<? super Throwable> onError;

    public CallbackCompletableObserver(qr qrVar) {
        this.onError = this;
        this.onComplete = qrVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        try {
            this.onComplete.run();
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            u17.b(th2);
            gfh.u(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        DisposableHelper.setOnce(this, aVar);
    }

    @Override // com.oplus.aiunit.vision.a04
    public void accept(Throwable th) {
        gfh.u(new OnErrorNotImplementedException(th));
    }

    public CallbackCompletableObserver(a04<? super Throwable> a04Var, qr qrVar) {
        this.onError = a04Var;
        this.onComplete = qrVar;
    }
}
