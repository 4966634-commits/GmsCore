package io.reactivex.rxjava3.internal.operators.mixed;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.lli;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleFlatMapObservable<T, R> extends ocd<R> {
    public final lli<T> i;
    public final g98<? super T, ? extends udd<? extends R>> j;

    public static final class FlatMapObserver<T, R> extends AtomicReference<a> implements bed<R>, eli<T>, a {
        private static final long serialVersionUID = -8948264376121066672L;
        final bed<? super R> downstream;
        final g98<? super T, ? extends udd<? extends R>> mapper;

        public FlatMapObserver(bed<? super R> bedVar, g98<? super T, ? extends udd<? extends R>> g98Var) {
            this.downstream = bedVar;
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

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(a aVar) {
            DisposableHelper.replace(this, aVar);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            try {
                udd<? extends R> uddVarApply = this.mapper.apply(t);
                Objects.requireNonNull(uddVarApply, "The mapper returned a null Publisher");
                udd<? extends R> uddVar = uddVarApply;
                if (isDisposed()) {
                    return;
                }
                uddVar.subscribe(this);
            } catch (Throwable th) {
                u17.b(th);
                this.downstream.onError(th);
            }
        }
    }

    public SingleFlatMapObservable(lli<T> lliVar, g98<? super T, ? extends udd<? extends R>> g98Var) {
        this.i = lliVar;
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super R> bedVar) {
        FlatMapObserver flatMapObserver = new FlatMapObserver(bedVar, this.j);
        bedVar.onSubscribe(flatMapObserver);
        this.i.a(flatMapObserver);
    }
}
