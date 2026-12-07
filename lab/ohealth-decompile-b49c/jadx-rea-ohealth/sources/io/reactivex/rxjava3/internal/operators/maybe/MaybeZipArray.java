package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.ljb;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.yib;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.operators.maybe.a;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class MaybeZipArray<T, R> extends yib<R> {
    public final ljb<? extends T>[] i;
    public final g98<? super Object[], ? extends R> j;

    public static final class ZipCoordinator<T, R> extends AtomicInteger implements io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -5556924161382950569L;
        final ijb<? super R> downstream;
        final ZipMaybeObserver<T>[] observers;
        Object[] values;
        final g98<? super Object[], ? extends R> zipper;

        public ZipCoordinator(ijb<? super R> ijbVar, int i, g98<? super Object[], ? extends R> g98Var) {
            super(i);
            this.downstream = ijbVar;
            this.zipper = g98Var;
            ZipMaybeObserver<T>[] zipMaybeObserverArr = new ZipMaybeObserver[i];
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2] = new ZipMaybeObserver<>(this, i2);
            }
            this.observers = zipMaybeObserverArr;
            this.values = new Object[i];
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (ZipMaybeObserver<T> zipMaybeObserver : this.observers) {
                    zipMaybeObserver.dispose();
                }
                this.values = null;
            }
        }

        public void disposeExcept(int i) {
            ZipMaybeObserver<T>[] zipMaybeObserverArr = this.observers;
            int length = zipMaybeObserverArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                zipMaybeObserverArr[i2].dispose();
            }
            while (true) {
                i++;
                if (i >= length) {
                    return;
                } else {
                    zipMaybeObserverArr[i].dispose();
                }
            }
        }

        public void innerComplete(int i) {
            if (getAndSet(0) > 0) {
                disposeExcept(i);
                this.values = null;
                this.downstream.onComplete();
            }
        }

        public void innerError(Throwable th, int i) {
            if (getAndSet(0) <= 0) {
                gfh.u(th);
                return;
            }
            disposeExcept(i);
            this.values = null;
            this.downstream.onError(th);
        }

        public void innerSuccess(T t, int i) {
            Object[] objArr = this.values;
            if (objArr != null) {
                objArr[i] = t;
            }
            if (decrementAndGet() == 0) {
                try {
                    R rApply = this.zipper.apply(objArr);
                    Objects.requireNonNull(rApply, "The zipper returned a null value");
                    this.values = null;
                    this.downstream.onSuccess(rApply);
                } catch (Throwable th) {
                    u17.b(th);
                    this.values = null;
                    this.downstream.onError(th);
                }
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    public static final class ZipMaybeObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements ijb<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        final int index;
        final ZipCoordinator<T, ?> parent;

        public ZipMaybeObserver(ZipCoordinator<T, ?> zipCoordinator, int i) {
            this.parent = zipCoordinator;
            this.index = i;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onComplete() {
            this.parent.innerComplete(this.index);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onError(Throwable th) {
            this.parent.innerError(th, this.index);
        }

        @Override // com.oplus.aiunit.vision.ijb
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }

        @Override // com.oplus.aiunit.vision.ijb, com.oplus.aiunit.vision.eli
        public void onSuccess(T t) {
            this.parent.innerSuccess(t, this.index);
        }
    }

    public final class a implements g98<T, R> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.g98
        public R apply(T t) throws Throwable {
            R rApply = MaybeZipArray.this.j.apply(new Object[]{t});
            Objects.requireNonNull(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    public MaybeZipArray(ljb<? extends T>[] ljbVarArr, g98<? super Object[], ? extends R> g98Var) {
        this.i = ljbVarArr;
        this.j = g98Var;
    }

    @Override // com.oplus.aiunit.vision.yib
    public void m(ijb<? super R> ijbVar) {
        ljb<? extends T>[] ljbVarArr = this.i;
        int length = ljbVarArr.length;
        if (length == 1) {
            ljbVarArr[0].a(new a.C0638a(ijbVar, new a()));
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(ijbVar, length, this.j);
        ijbVar.onSubscribe(zipCoordinator);
        for (int i = 0; i < length && !zipCoordinator.isDisposed(); i++) {
            ljb<? extends T> ljbVar = ljbVarArr[i];
            if (ljbVar == null) {
                zipCoordinator.innerError(new NullPointerException("One of the sources is null"), i);
                return;
            }
            ljbVar.a(zipCoordinator.observers[i]);
        }
    }
}
