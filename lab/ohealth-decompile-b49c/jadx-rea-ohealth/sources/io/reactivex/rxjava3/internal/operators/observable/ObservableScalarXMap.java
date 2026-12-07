package io.reactivex.rxjava3.internal.operators.observable;

import android.R;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c6f;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.gxl;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class ObservableScalarXMap {

    public static final class ScalarDisposable<T> extends AtomicInteger implements c6f<T>, Runnable {
        static final int FUSED = 1;
        static final int ON_COMPLETE = 3;
        static final int ON_NEXT = 2;
        static final int START = 0;
        private static final long serialVersionUID = 3880992722410194083L;
        final bed<? super T> observer;
        final T value;

        public ScalarDisposable(bed<? super T> bedVar, T t) {
            this.observer = bedVar;
            this.value = t;
        }

        @Override // com.oplus.aiunit.vision.sji
        public void clear() {
            lazySet(3);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            set(3);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == 3;
        }

        @Override // com.oplus.aiunit.vision.sji
        public boolean isEmpty() {
            return get() != 1;
        }

        @Override // com.oplus.aiunit.vision.sji
        public boolean offer(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // com.oplus.aiunit.vision.sji
        public T poll() {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.value;
        }

        @Override // com.oplus.aiunit.vision.g6f
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.observer.onNext(this.value);
                if (get() == 2) {
                    lazySet(3);
                    this.observer.onComplete();
                }
            }
        }

        public boolean offer(T t, T t2) {
            throw new UnsupportedOperationException("Should not be called!");
        }
    }

    public static final class a<T, R> extends ocd<R> {
        public final T i;
        public final g98<? super T, ? extends udd<? extends R>> j;

        public a(T t, g98<? super T, ? extends udd<? extends R>> g98Var) {
            this.i = t;
            this.j = g98Var;
        }

        @Override // com.oplus.aiunit.vision.ocd
        public void C0(bed<? super R> bedVar) {
            try {
                udd<? extends R> uddVarApply = this.j.apply(this.i);
                Objects.requireNonNull(uddVarApply, "The mapper returned a null ObservableSource");
                udd<? extends R> uddVar = uddVarApply;
                if (!(uddVar instanceof gxl)) {
                    uddVar.subscribe(bedVar);
                    return;
                }
                try {
                    Object obj = ((gxl) uddVar).get();
                    if (obj == null) {
                        EmptyDisposable.complete(bedVar);
                        return;
                    }
                    ScalarDisposable scalarDisposable = new ScalarDisposable(bedVar, obj);
                    bedVar.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                } catch (Throwable th) {
                    u17.b(th);
                    EmptyDisposable.error(th, bedVar);
                }
            } catch (Throwable th2) {
                u17.b(th2);
                EmptyDisposable.error(th2, bedVar);
            }
        }
    }

    public static <T, U> ocd<U> a(T t, g98<? super T, ? extends udd<? extends U>> g98Var) {
        return gfh.q(new a(t, g98Var));
    }

    public static <T, R> boolean b(udd<T> uddVar, bed<? super R> bedVar, g98<? super T, ? extends udd<? extends R>> g98Var) {
        if (!(uddVar instanceof gxl)) {
            return false;
        }
        try {
            R.attr attrVar = (Object) ((gxl) uddVar).get();
            if (attrVar == null) {
                EmptyDisposable.complete(bedVar);
                return true;
            }
            try {
                udd<? extends R> uddVarApply = g98Var.apply(attrVar);
                Objects.requireNonNull(uddVarApply, "The mapper returned a null ObservableSource");
                udd<? extends R> uddVar2 = uddVarApply;
                if (uddVar2 instanceof gxl) {
                    try {
                        Object obj = ((gxl) uddVar2).get();
                        if (obj == null) {
                            EmptyDisposable.complete(bedVar);
                            return true;
                        }
                        ScalarDisposable scalarDisposable = new ScalarDisposable(bedVar, obj);
                        bedVar.onSubscribe(scalarDisposable);
                        scalarDisposable.run();
                    } catch (Throwable th) {
                        u17.b(th);
                        EmptyDisposable.error(th, bedVar);
                        return true;
                    }
                } else {
                    uddVar2.subscribe(bedVar);
                }
                return true;
            } catch (Throwable th2) {
                u17.b(th2);
                EmptyDisposable.error(th2, bedVar);
                return true;
            }
        } catch (Throwable th3) {
            u17.b(th3);
            EmptyDisposable.error(th3, bedVar);
            return true;
        }
    }
}
