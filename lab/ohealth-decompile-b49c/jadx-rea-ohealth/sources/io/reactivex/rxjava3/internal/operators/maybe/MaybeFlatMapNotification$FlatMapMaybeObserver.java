package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class MaybeFlatMapNotification$FlatMapMaybeObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 4375739915521278546L;
    final ijb<? super R> downstream;
    final gxl<? extends ljb<? extends R>> onCompleteSupplier;
    final g98<? super Throwable, ? extends ljb<? extends R>> onErrorMapper;
    final g98<? super T, ? extends ljb<? extends R>> onSuccessMapper;
    io.reactivex.rxjava3.disposables.a upstream;

    public final class a implements ijb<R> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            MaybeFlatMapNotification$FlatMapMaybeObserver.this.downstream.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            MaybeFlatMapNotification$FlatMapMaybeObserver.this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(MaybeFlatMapNotification$FlatMapMaybeObserver.this, aVar);
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(R r) {
            MaybeFlatMapNotification$FlatMapMaybeObserver.this.downstream.onSuccess(r);
        }
    }

    public MaybeFlatMapNotification$FlatMapMaybeObserver(ijb<? super R> ijbVar, g98<? super T, ? extends ljb<? extends R>> g98Var, g98<? super Throwable, ? extends ljb<? extends R>> g98Var2, gxl<? extends ljb<? extends R>> gxlVar) {
        this.downstream = ijbVar;
        this.onSuccessMapper = g98Var;
        this.onErrorMapper = g98Var2;
        this.onCompleteSupplier = gxlVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this);
        this.upstream.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        try {
            ljb<? extends R> ljbVar = this.onCompleteSupplier.get();
            Objects.requireNonNull(ljbVar, "The onCompleteSupplier returned a null MaybeSource");
            ljb<? extends R> ljbVar2 = ljbVar;
            if (isDisposed()) {
                return;
            }
            ljbVar2.a(new a());
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        try {
            ljb<? extends R> ljbVarApply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(ljbVarApply, "The onErrorMapper returned a null MaybeSource");
            ljb<? extends R> ljbVar = ljbVarApply;
            if (isDisposed()) {
                return;
            }
            ljbVar.a(new a());
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        try {
            ljb<? extends R> ljbVarApply = this.onSuccessMapper.apply(t);
            Objects.requireNonNull(ljbVarApply, "The onSuccessMapper returned a null MaybeSource");
            ljb<? extends R> ljbVar = ljbVarApply;
            if (isDisposed()) {
                return;
            }
            ljbVar.a(new a());
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }
}
