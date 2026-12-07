package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class MaybeFlatMapCompletable$FlatMapCompletableObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T>, bl3, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = -2177128922851101253L;
    final bl3 downstream;
    final g98<? super T, ? extends dl3> mapper;

    public MaybeFlatMapCompletable$FlatMapCompletableObserver(bl3 bl3Var, g98<? super T, ? extends dl3> g98Var) {
        this.downstream = bl3Var;
        this.mapper = g98Var;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.replace(this, aVar);
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        try {
            dl3 dl3VarApply = this.mapper.apply(t);
            Objects.requireNonNull(dl3VarApply, "The mapper returned a null CompletableSource");
            dl3 dl3Var = dl3VarApply;
            if (isDisposed()) {
                return;
            }
            dl3Var.a(this);
        } catch (Throwable th) {
            u17.b(th);
            onError(th);
        }
    }
}
