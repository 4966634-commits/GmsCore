package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.xki;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleFlatMapMaybe$FlatMapSingleObserver<T, R> extends AtomicReference<a> implements eli<T>, a {
    private static final long serialVersionUID = -5843758257109742742L;
    final ijb<? super R> downstream;
    final g98<? super T, ? extends ljb<? extends R>> mapper;

    public SingleFlatMapMaybe$FlatMapSingleObserver(ijb<? super R> ijbVar, g98<? super T, ? extends ljb<? extends R>> g98Var) {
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

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        try {
            ljb<? extends R> ljbVarApply = this.mapper.apply(t);
            Objects.requireNonNull(ljbVarApply, "The mapper returned a null MaybeSource");
            ljb<? extends R> ljbVar = ljbVarApply;
            if (isDisposed()) {
                return;
            }
            ljbVar.a(new xki(this, this.downstream));
        } catch (Throwable th) {
            u17.b(th);
            onError(th);
        }
    }
}
