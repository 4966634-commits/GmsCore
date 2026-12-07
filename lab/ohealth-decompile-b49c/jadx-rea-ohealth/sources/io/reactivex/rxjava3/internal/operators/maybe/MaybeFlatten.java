package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.i8;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class MaybeFlatten<T, R> extends i8<T, R> {
    public final g98<? super T, ? extends ljb<? extends R>> j;

    public static final class FlatMapMaybeObserver<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 4375739915521278546L;
        final ijb<? super R> downstream;
        final g98<? super T, ? extends ljb<? extends R>> mapper;
        io.reactivex.rxjava3.disposables.a upstream;

        public final class a implements ijb<R> {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onComplete() {
                FlatMapMaybeObserver.this.downstream.onComplete();
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.downstream.onError(th);
            }

            @Override // com.oplus.aiunit.vision.ijb
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
                DisposableHelper.setOnce(FlatMapMaybeObserver.this, aVar);
            }

            @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
            public void onSuccess(R r) {
                FlatMapMaybeObserver.this.downstream.onSuccess(r);
            }
        }

        public FlatMapMaybeObserver(ijb<? super R> ijbVar, g98<? super T, ? extends ljb<? extends R>> g98Var) {
            this.downstream = ijbVar;
            this.mapper = g98Var;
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
            this.downstream.onComplete();
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            this.downstream.onError(th);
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
                ljb<? extends R> ljbVarApply = this.mapper.apply(t);
                Objects.requireNonNull(ljbVarApply, "The mapper returned a null MaybeSource");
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

    public MaybeFlatten(ljb<T> ljbVar, g98<? super T, ? extends ljb<? extends R>> g98Var) {
        super(ljbVar);
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super R> ijbVar) {
        this.i.a(new FlatMapMaybeObserver(ijbVar, this.j));
    }
}
