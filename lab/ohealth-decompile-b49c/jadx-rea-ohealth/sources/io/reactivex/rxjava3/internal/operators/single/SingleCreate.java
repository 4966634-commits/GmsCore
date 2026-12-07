package io.reactivex.rxjava3.internal.operators.single;

import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.gli;
import com.oplus.aiunit.vision.it2;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.vki;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class SingleCreate<T> extends lki<T> {
    public final gli<T> i;

    public static final class Emitter<T> extends AtomicReference<a> implements vki<T>, a {
        private static final long serialVersionUID = -2467358622224974244L;
        final eli<? super T> downstream;

        public Emitter(eli<? super T> eliVar) {
            this.downstream = eliVar;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // com.oplus.aiunit.vision.vki
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            gfh.u(th);
        }

        @Override // com.oplus.aiunit.vision.vki
        public void onSuccess(T t) {
            a andSet;
            a aVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
                return;
            }
            try {
                if (t == null) {
                    this.downstream.onError(ExceptionHelper.b("onSuccess called with a null value."));
                } else {
                    this.downstream.onSuccess(t);
                }
                if (andSet != null) {
                    andSet.dispose();
                }
            } catch (Throwable th) {
                if (andSet != null) {
                    andSet.dispose();
                }
                throw th;
            }
        }

        @Override // com.oplus.aiunit.vision.vki
        public void setCancellable(it2 it2Var) {
            setDisposable(new CancellableDisposable(it2Var));
        }

        public void setDisposable(a aVar) {
            DisposableHelper.set(this, aVar);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", Emitter.class.getSimpleName(), super.toString());
        }

        @Override // com.oplus.aiunit.vision.vki
        public boolean tryOnError(Throwable th) {
            a andSet;
            if (th == null) {
                th = ExceptionHelper.b("onError called with a null Throwable.");
            }
            a aVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
                return false;
            }
            try {
                this.downstream.onError(th);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    public SingleCreate(gli<T> gliVar) {
        this.i = gliVar;
    }

    @Override // com.oplus.aiunit.vision.lki
    public void x(eli<? super T> eliVar) {
        Emitter emitter = new Emitter(eliVar);
        eliVar.onSubscribe(emitter);
        try {
            this.i.a(emitter);
        } catch (Throwable th) {
            u17.b(th);
            emitter.onError(th);
        }
    }
}
