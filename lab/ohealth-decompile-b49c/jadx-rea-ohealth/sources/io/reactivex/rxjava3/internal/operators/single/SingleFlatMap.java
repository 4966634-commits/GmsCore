package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleFlatMap<T, R> extends lki<R> {
    public final lli<? extends T> i;
    public final g98<? super T, ? extends lli<? extends R>> j;

    public static final class SingleFlatMapCallback<T, R> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements eli<T>, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = 3258103020495908596L;
        final eli<? super R> downstream;
        final g98<? super T, ? extends lli<? extends R>> mapper;

        public static final class a<R> implements eli<R> {
            public final AtomicReference<io.reactivex.rxjava3.disposables.a> i;
            public final eli<? super R> j;

            public a(AtomicReference<io.reactivex.rxjava3.disposables.a> atomicReference, eli<? super R> eliVar) {
                this.i = atomicReference;
                this.j = eliVar;
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onError(Throwable th) {
                this.j.onError(th);
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
                DisposableHelper.replace(this.i, aVar);
            }

            @Override // com.oplus.aiunit.vision.eli
            public void onSuccess(R r) {
                this.j.onSuccess(r);
            }
        }

        public SingleFlatMapCallback(eli<? super R> eliVar, g98<? super T, ? extends lli<? extends R>> g98Var) {
            this.downstream = eliVar;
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
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.setOnce(this, aVar)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            try {
                lli<? extends R> lliVarApply = this.mapper.apply(t);
                Objects.requireNonNull(lliVarApply, "The single returned by the mapper is null");
                lli<? extends R> lliVar = lliVarApply;
                if (isDisposed()) {
                    return;
                }
                lliVar.a(new a(this, this.downstream));
            } catch (Throwable th) {
                u17.b(th);
                this.downstream.onError(th);
            }
        }
    }

    public SingleFlatMap(lli<? extends T> lliVar, g98<? super T, ? extends lli<? extends R>> g98Var) {
        this.j = g98Var;
        this.i = lliVar;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super R> eliVar) {
        this.i.a(new SingleFlatMapCallback(eliVar, this.j));
    }
}
