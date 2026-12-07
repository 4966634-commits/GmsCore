package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
abstract class ObservableSampleTimed$SampleTimedObserver<T> extends AtomicReference<T> implements bed<T>, io.reactivex.rxjava3.disposables.a, Runnable {
    private static final long serialVersionUID = -3517602651313910099L;
    final bed<? super T> downstream;
    final long period;
    final fqh scheduler;
    final AtomicReference<io.reactivex.rxjava3.disposables.a> timer = new AtomicReference<>();
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.a upstream;

    public ObservableSampleTimed$SampleTimedObserver(bed<? super T> bedVar, long j, TimeUnit timeUnit, fqh fqhVar) {
        this.downstream = bedVar;
        this.period = j;
        this.unit = timeUnit;
        this.scheduler = fqhVar;
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        cancelTimer();
        this.upstream.dispose();
    }

    public void emit() {
        T andSet = getAndSet(null);
        if (andSet != null) {
            this.downstream.onNext(andSet);
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        cancelTimer();
        complete();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        cancelTimer();
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        lazySet(t);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
            fqh fqhVar = this.scheduler;
            long j = this.period;
            DisposableHelper.replace(this.timer, fqhVar.schedulePeriodicallyDirect(this, j, j, this.unit));
        }
    }
}
