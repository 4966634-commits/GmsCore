package io.reactivex.rxjava3.internal.observers;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.functions.Functions;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ConsumerSingleObserver<T> extends AtomicReference<a> implements eli<T>, a {
    private static final long serialVersionUID = -7012088219455310787L;
    final a04<? super Throwable> onError;
    final a04<? super T> onSuccess;

    public ConsumerSingleObserver(a04<? super T> a04Var, a04<? super Throwable> a04Var2) {
        this.onSuccess = a04Var;
        this.onError = a04Var2;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != Functions.f;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            u17.b(th2);
            gfh.u(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        DisposableHelper.setOnce(this, aVar);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            u17.b(th);
            gfh.u(th);
        }
    }
}
