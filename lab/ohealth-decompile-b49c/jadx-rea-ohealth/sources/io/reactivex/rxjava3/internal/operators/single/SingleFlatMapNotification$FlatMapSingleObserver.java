package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class SingleFlatMapNotification$FlatMapSingleObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements eli<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 4375739915521278546L;
    final eli<? super R> downstream;
    final g98<? super Throwable, ? extends lli<? extends R>> onErrorMapper;
    final g98<? super T, ? extends lli<? extends R>> onSuccessMapper;
    io.reactivex.rxjava3.disposables.a upstream;

    public final class a implements eli<R> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
            SingleFlatMapNotification$FlatMapSingleObserver.this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(SingleFlatMapNotification$FlatMapSingleObserver.this, aVar);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(R r) {
            SingleFlatMapNotification$FlatMapSingleObserver.this.downstream.onSuccess(r);
        }
    }

    public SingleFlatMapNotification$FlatMapSingleObserver(eli<? super R> eliVar, g98<? super T, ? extends lli<? extends R>> g98Var, g98<? super Throwable, ? extends lli<? extends R>> g98Var2) {
        this.downstream = eliVar;
        this.onSuccessMapper = g98Var;
        this.onErrorMapper = g98Var2;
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

    @Override // com.oplus.aiunit.vision.eli
    public void onError(Throwable th) {
        try {
            lli<? extends R> lliVarApply = this.onErrorMapper.apply(th);
            Objects.requireNonNull(lliVarApply, "The onErrorMapper returned a null SingleSource");
            lli<? extends R> lliVar = lliVarApply;
            if (isDisposed()) {
                return;
            }
            lliVar.a(new a());
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // com.oplus.aiunit.vision.eli
    public void onSuccess(T t) {
        try {
            lli<? extends R> lliVarApply = this.onSuccessMapper.apply(t);
            Objects.requireNonNull(lliVarApply, "The onSuccessMapper returned a null SingleSource");
            lli<? extends R> lliVar = lliVarApply;
            if (isDisposed()) {
                return;
            }
            lliVar.a(new a());
        } catch (Throwable th) {
            u17.b(th);
            this.downstream.onError(th);
        }
    }
}
