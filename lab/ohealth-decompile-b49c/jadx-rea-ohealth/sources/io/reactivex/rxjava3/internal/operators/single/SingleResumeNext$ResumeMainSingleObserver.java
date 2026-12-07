package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.a3h;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleResumeNext$ResumeMainSingleObserver<T> extends AtomicReference<a> implements eli<T>, a {
    private static final long serialVersionUID = -5314538511045349925L;
    final eli<? super T> downstream;
    final g98<? super Throwable, ? extends lli<? extends T>> nextFunction;

    public SingleResumeNext$ResumeMainSingleObserver(eli<? super T> eliVar, g98<? super Throwable, ? extends lli<? extends T>> g98Var) {
        this.downstream = eliVar;
        this.nextFunction = g98Var;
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
        try {
            lli<? extends T> lliVarApply = this.nextFunction.apply(th);
            Objects.requireNonNull(lliVarApply, "The nextFunction returned a null SingleSource.");
            lliVarApply.a(new a3h(this, this.downstream));
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
