package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.kq3;
import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class CompletableMergeArray$InnerCompletableObserver extends AtomicInteger implements bl3, a {
    private static final long serialVersionUID = -8360547806504310570L;
    final bl3 downstream;
    final AtomicBoolean once;
    final kq3 set;

    public CompletableMergeArray$InnerCompletableObserver(bl3 bl3Var, AtomicBoolean atomicBoolean, kq3 kq3Var, int i) {
        this.downstream = bl3Var;
        this.once = atomicBoolean;
        this.set = kq3Var;
        lazySet(i);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.set.dispose();
        this.once.set(true);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.set.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        if (decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.set.dispose();
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onError(th);
        } else {
            gfh.u(th);
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onSubscribe(a aVar) {
        this.set.a(aVar);
    }
}
