package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class CompletableResumeNext$ResumeNextObserver extends AtomicReference<a> implements bl3, a {
    private static final long serialVersionUID = 5018523762564524046L;
    final bl3 downstream;
    final g98<? super Throwable, ? extends dl3> errorMapper;
    boolean once;

    public CompletableResumeNext$ResumeNextObserver(bl3 bl3Var, g98<? super Throwable, ? extends dl3> g98Var) {
        this.downstream = bl3Var;
        this.errorMapper = g98Var;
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
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        if (this.once) {
            this.downstream.onError(th);
            return;
        }
        this.once = true;
        try {
            dl3 dl3VarApply = this.errorMapper.apply(th);
            Objects.requireNonNull(dl3VarApply, "The errorMapper returned a null CompletableSource");
            dl3VarApply.a(this);
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        DisposableHelper.replace(this, aVar);
    }
}
