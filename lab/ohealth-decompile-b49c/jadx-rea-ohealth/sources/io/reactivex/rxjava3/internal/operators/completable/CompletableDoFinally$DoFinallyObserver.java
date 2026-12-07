package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class CompletableDoFinally$DoFinallyObserver extends AtomicInteger implements bl3, a {
    private static final long serialVersionUID = 4109457741734051389L;
    final bl3 downstream;
    final qr onFinally;
    a upstream;

    public CompletableDoFinally$DoFinallyObserver(bl3 bl3Var, qr qrVar) {
        this.downstream = bl3Var;
        this.onFinally = qrVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.upstream.dispose();
        runFinally();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }

    public void runFinally() {
        if (compareAndSet(0, 1)) {
            try {
                this.onFinally.run();
            } catch (Throwable th) {
                u17.b(th);
                gfh.u(th);
            }
        }
    }
}
