package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.ejb;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class MaybeFlatMapSingle$FlatMapMaybeObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 4827726964688405508L;
    final ijb<? super R> downstream;
    final g98<? super T, ? extends lli<? extends R>> mapper;

    public MaybeFlatMapSingle$FlatMapMaybeObserver(ijb<? super R> ijbVar, g98<? super T, ? extends lli<? extends R>> g98Var) {
        this.downstream = ijbVar;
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
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        try {
            lli<? extends R> lliVarApply = this.mapper.apply(t);
            Objects.requireNonNull(lliVarApply, "The mapper returned a null SingleSource");
            lli<? extends R> lliVar = lliVarApply;
            if (isDisposed()) {
                return;
            }
            lliVar.a(new ejb(this, this.downstream));
        } catch (Throwable th) {
            u17.b(th);
            onError(th);
        }
    }
}
