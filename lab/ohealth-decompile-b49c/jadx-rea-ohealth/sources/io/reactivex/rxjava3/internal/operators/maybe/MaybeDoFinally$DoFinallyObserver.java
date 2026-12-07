package io.reactivex.rxjava3.internal.operators.maybe;

import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.ijb;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class MaybeDoFinally$DoFinallyObserver<T> extends AtomicInteger implements ijb<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 4109457741734051389L;
    final ijb<? super T> downstream;
    final qr onFinally;
    io.reactivex.rxjava3.disposables.a upstream;

    public MaybeDoFinally$DoFinallyObserver(ijb<? super T> ijbVar, qr qrVar) {
        this.downstream = ijbVar;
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

    @Override // com.oplus.aiunit.vision.ijb
    public void onComplete() {
        this.downstream.onComplete();
        runFinally();
    }

    @Override // com.oplus.aiunit.vision.ijb
    public void onError(Throwable th) {
        this.downstream.onError(th);
        runFinally();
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
        this.downstream.onSuccess(t);
        runFinally();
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
