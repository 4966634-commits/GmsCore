package io.reactivex.rxjava3.internal.operators.completable;

import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.kq3;
import io.reactivex.rxjava3.disposables.a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class CompletableMergeIterable$MergeCompletableObserver extends AtomicBoolean implements bl3, a {
    private static final long serialVersionUID = -7730517613164279224L;
    final bl3 downstream;
    final kq3 set;
    final AtomicInteger wip;

    public CompletableMergeIterable$MergeCompletableObserver(bl3 bl3Var, kq3 kq3Var, AtomicInteger atomicInteger) {
        this.downstream = bl3Var;
        this.set = kq3Var;
        this.wip = atomicInteger;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        this.set.dispose();
        set(true);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.set.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onComplete() {
        if (this.wip.decrementAndGet() == 0) {
            this.downstream.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.bl3
    public void onError(Throwable th) {
        this.set.dispose();
        if (compareAndSet(false, true)) {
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
