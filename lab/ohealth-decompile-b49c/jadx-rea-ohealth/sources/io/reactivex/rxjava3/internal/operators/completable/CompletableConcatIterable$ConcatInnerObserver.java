package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dl3;
import com.oplus.aiunit.vision.u17;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class CompletableConcatIterable$ConcatInnerObserver extends AtomicInteger implements bl3 {
    private static final long serialVersionUID = -7965400327305809232L;
    final bl3 downstream;
    final SequentialDisposable sd = new SequentialDisposable();
    final Iterator<? extends dl3> sources;

    public CompletableConcatIterable$ConcatInnerObserver(bl3 bl3Var, Iterator<? extends dl3> it) {
        this.downstream = bl3Var;
        this.sources = it;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            Iterator<? extends dl3> it = this.sources;
            while (!this.sd.isDisposed()) {
                try {
                    if (!it.hasNext()) {
                        this.downstream.onComplete();
                        return;
                    }
                    try {
                        dl3 next = it.next();
                        Objects.requireNonNull(next, "The CompletableSource returned is null");
                        next.a(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
                    } catch (Throwable th) {
                        u17.b(th);
                        this.downstream.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    u17.b(th2);
                    this.downstream.onError(th2);
                    return;
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        next();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        this.sd.replace(aVar);
    }
}
