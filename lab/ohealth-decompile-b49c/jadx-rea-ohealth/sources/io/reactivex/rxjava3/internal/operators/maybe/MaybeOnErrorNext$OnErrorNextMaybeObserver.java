package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class MaybeOnErrorNext$OnErrorNextMaybeObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 2026620218879969836L;
    final ijb<? super T> downstream;
    final g98<? super Throwable, ? extends ljb<? extends T>> resumeFunction;

    public static final class a<T> implements ijb<T> {
        public final ijb<? super T> i;
        public final AtomicReference<io.reactivex.rxjava3.disposables.a> j;

        public a(ijb<? super T> ijbVar, AtomicReference<io.reactivex.rxjava3.disposables.a> atomicReference) {
            this.i = ijbVar;
            this.j = atomicReference;
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            this.i.onError(th);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this.j, aVar);
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.i.onSuccess(t);
        }
    }

    public MaybeOnErrorNext$OnErrorNextMaybeObserver(ijb<? super T> ijbVar, g98<? super Throwable, ? extends ljb<? extends T>> g98Var) {
        this.downstream = ijbVar;
        this.resumeFunction = g98Var;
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
        try {
            ljb<? extends T> ljbVarApply = this.resumeFunction.apply(th);
            Objects.requireNonNull(ljbVarApply, "The resumeFunction returned a null MaybeSource");
            ljb<? extends T> ljbVar = ljbVarApply;
            DisposableHelper.replace(this, null);
            ljbVar.a(new a(this.downstream, this));
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
