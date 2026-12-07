package io.reactivex.rxjava3.internal.observers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.fc6;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.functions.Functions;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
abstract class AbstractDisposableAutoRelease extends AtomicReference<a> implements a {
    private static final long serialVersionUID = 8924480688481408726L;
    final AtomicReference<fc6> composite;
    final qr onComplete;
    final a04<? super Throwable> onError;

    public AbstractDisposableAutoRelease(fc6 fc6Var, a04<? super Throwable> a04Var, qr qrVar) {
        this.onError = a04Var;
        this.onComplete = qrVar;
        this.composite = new AtomicReference<>(fc6Var);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final void dispose() {
        DisposableHelper.dispose(this);
        removeSelf();
    }

    public final boolean hasCustomOnError() {
        return this.onError != Functions.f;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public final void onComplete() {
        a aVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (aVar != disposableHelper) {
            lazySet(disposableHelper);
            try {
                this.onComplete.run();
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
        }
        removeSelf();
    }

    public final void onError(Throwable th) {
        a aVar = get();
        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
        if (aVar != disposableHelper) {
            lazySet(disposableHelper);
            try {
                this.onError.accept(th);
            } catch (Throwable th2) {
                u17.b(th2);
                gfh.u(new CompositeException(th, th2));
            }
        } else {
            gfh.u(th);
        }
        removeSelf();
    }

    public final void onSubscribe(a aVar) {
        DisposableHelper.setOnce(this, aVar);
    }

    public final void removeSelf() {
        fc6 andSet = this.composite.getAndSet(null);
        if (andSet != null) {
            andSet.b(this);
        }
    }
}
