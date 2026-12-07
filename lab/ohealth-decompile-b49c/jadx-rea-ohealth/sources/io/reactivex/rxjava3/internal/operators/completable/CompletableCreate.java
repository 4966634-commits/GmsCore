package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.cl3;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.it2;
import com.oplus.aiunit.vision.sk3;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.vk3;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.CancellableDisposable;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class CompletableCreate extends sk3 {
    public final cl3 i;

    public static final class Emitter extends AtomicReference<a> implements vk3, a {
        private static final long serialVersionUID = -2467358622224974244L;
        final bl3 downstream;

        public Emitter(bl3 bl3Var) {
            this.downstream = bl3Var;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return DisposableHelper.isDisposed(get());
        }

        @Override // com.oplus.aiunit.vision.vk3
        public void onComplete() {
            a andSet;
            a aVar = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (aVar == disposableHelper || (andSet = getAndSet(disposableHelper)) == disposableHelper) {
                return;
            }
            try {
                this.downstream.onComplete();
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            gfh.u(th);
        }

        @Override // com.oplus.aiunit.vision.vk3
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

        @Override // com.oplus.aiunit.vision.vk3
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

    public CompletableCreate(cl3 cl3Var) {
        this.i = cl3Var;
    }

    @Override // com.oplus.aiunit.vision.sk3
    public void j(bl3 bl3Var) {
        Emitter emitter = new Emitter(bl3Var);
        bl3Var.onSubscribe(emitter);
        try {
            this.i.a(emitter);
        } catch (Throwable th) {
            u17.b(th);
            emitter.onError(th);
        }
    }
}
