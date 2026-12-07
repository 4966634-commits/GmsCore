package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.i8;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class a<T, R> extends i8<T, R> {
    public final g98<? super T, ? extends R> j;

    /* renamed from: io.reactivex.rxjava3.internal.operators.maybe.a$a, reason: collision with other inner class name */
    public static final class C0638a<T, R> implements ijb<T>, io.reactivex.rxjava3.disposables.a {
        public final ijb<? super R> i;
        public final g98<? super T, ? extends R> j;
        public io.reactivex.rxjava3.disposables.a k;

        public C0638a(ijb<? super R> ijbVar, g98<? super T, ? extends R> g98Var) {
            this.i = ijbVar;
            this.j = g98Var;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            io.reactivex.rxjava3.disposables.a aVar = this.k;
            this.k = DisposableHelper.DISPOSED;
            aVar.dispose();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.k.isDisposed();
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
            if (DisposableHelper.validate(this.k, aVar)) {
                this.k = aVar;
                this.i.onSubscribe(this);
            }
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            try {
                R rApply = this.j.apply(t);
                Objects.requireNonNull(rApply, "The mapper returned a null item");
                this.i.onSuccess(rApply);
            } catch (Throwable th) {
                u17.b(th);
                this.i.onError(th);
            }
        }
    }

    public a(ljb<T> ljbVar, g98<? super T, ? extends R> g98Var) {
        super(ljbVar);
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super R> ijbVar) {
        this.i.a(new C0638a(ijbVar, this.j));
    }
}
