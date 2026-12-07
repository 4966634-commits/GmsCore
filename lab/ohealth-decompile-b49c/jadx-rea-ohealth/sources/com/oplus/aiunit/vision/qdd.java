package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class qdd<T, R> extends k8<T, R> {
    public final mk1<R, ? super T, R> j;
    public final gxl<R> k;

    public static final class a<T, R> implements bed<T>, io.reactivex.rxjava3.disposables.a {
        public final bed<? super R> i;
        public final mk1<R, ? super T, R> j;
        public R k;
        public io.reactivex.rxjava3.disposables.a l;
        public boolean m;

        public a(bed<? super R> bedVar, mk1<R, ? super T, R> mk1Var, R r) {
            this.i = bedVar;
            this.j = mk1Var;
            this.k = r;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            this.l.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.l.isDisposed();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.i.onComplete();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            if (this.m) {
                gfh.u(th);
            } else {
                this.m = true;
                this.i.onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            try {
                R rApply = this.j.apply(this.k, t);
                Objects.requireNonNull(rApply, "The accumulator returned a null value");
                this.k = rApply;
                this.i.onNext(rApply);
            } catch (Throwable th) {
                u17.b(th);
                this.l.dispose();
                onError(th);
            }
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            if (DisposableHelper.validate(this.l, aVar)) {
                this.l = aVar;
                this.i.onSubscribe(this);
                this.i.onNext(this.k);
            }
        }
    }

    public qdd(udd<T> uddVar, gxl<R> gxlVar, mk1<R, ? super T, R> mk1Var) {
        super(uddVar);
        this.j = mk1Var;
        this.k = gxlVar;
    }

    @Override // com.oplus.aiunit.vision.ocd
    public void C0(bed<? super R> bedVar) {
        try {
            R r = this.k.get();
            Objects.requireNonNull(r, "The seed supplied is null");
            this.i.subscribe(new a(bedVar, this.j, r));
        } catch (Throwable th) {
            u17.b(th);
            EmptyDisposable.error(th, bedVar);
        }
    }
}
