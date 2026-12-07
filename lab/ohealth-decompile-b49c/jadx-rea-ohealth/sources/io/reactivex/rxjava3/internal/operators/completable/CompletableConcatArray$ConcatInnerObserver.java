package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dl3;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class CompletableConcatArray$ConcatInnerObserver extends AtomicInteger implements bl3 {
    private static final long serialVersionUID = -7965400327305809232L;
    final bl3 downstream;
    int index;
    final SequentialDisposable sd = new SequentialDisposable();
    final dl3[] sources;

    public CompletableConcatArray$ConcatInnerObserver(bl3 bl3Var, dl3[] dl3VarArr) {
        this.downstream = bl3Var;
        this.sources = dl3VarArr;
    }

    public void next() {
        if (!this.sd.isDisposed() && getAndIncrement() == 0) {
            dl3[] dl3VarArr = this.sources;
            while (!this.sd.isDisposed()) {
                int i = this.index;
                this.index = i + 1;
                if (i == dl3VarArr.length) {
                    this.downstream.onComplete();
                    return;
                } else {
                    dl3VarArr[i].a(this);
                    if (decrementAndGet() == 0) {
                        return;
                    }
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
