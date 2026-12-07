package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.on8;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class ObservableMergeWithCompletable$MergeWithObserver<T> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = -4592979584110982903L;
    final bed<? super T> downstream;
    volatile boolean mainDone;
    volatile boolean otherDone;
    final AtomicReference<io.reactivex.rxjava3.disposables.a> mainDisposable = new AtomicReference<>();
    final OtherObserver otherObserver = new OtherObserver(this);
    final AtomicThrowable errors = new AtomicThrowable();

    public static final class OtherObserver extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bl3 {
        private static final long serialVersionUID = -2935427570954647017L;
        final ObservableMergeWithCompletable$MergeWithObserver<?> parent;

        public OtherObserver(ObservableMergeWithCompletable$MergeWithObserver<?> observableMergeWithCompletable$MergeWithObserver) {
            this.parent = observableMergeWithCompletable$MergeWithObserver;
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        @Override // com.oplus.aiunit.vision.bl3
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            DisposableHelper.setOnce(this, aVar);
        }
    }

    public ObservableMergeWithCompletable$MergeWithObserver(bed<? super T> bedVar) {
        this.downstream = bedVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this.mainDisposable);
        DisposableHelper.dispose(this.otherObserver);
        this.errors.tryTerminateAndReport();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.mainDisposable.get());
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        this.mainDone = true;
        if (this.otherDone) {
            on8.a(this.downstream, this, this.errors);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        DisposableHelper.dispose(this.otherObserver);
        on8.c(this.downstream, th, this, this.errors);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        on8.e(this.downstream, t, this, this.errors);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.setOnce(this.mainDisposable, aVar);
    }

    public void otherComplete() {
        this.otherDone = true;
        if (this.mainDone) {
            on8.a(this.downstream, this, this.errors);
        }
    }

    public void otherError(Throwable th) {
        DisposableHelper.dispose(this.mainDisposable);
        on8.c(this.downstream, th, this, this.errors);
    }
}
