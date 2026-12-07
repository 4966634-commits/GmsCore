package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.ok1;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class ObservableRetryBiPredicate$RetryBiObserver<T> extends AtomicInteger implements bed<T> {
    private static final long serialVersionUID = -7098360935104053232L;
    final bed<? super T> downstream;
    final ok1<? super Integer, ? super Throwable> predicate;
    int retries;
    final udd<? extends T> source;
    final SequentialDisposable upstream;

    public ObservableRetryBiPredicate$RetryBiObserver(bed<? super T> bedVar, ok1<? super Integer, ? super Throwable> ok1Var, SequentialDisposable sequentialDisposable, udd<? extends T> uddVar) {
        this.downstream = bedVar;
        this.upstream = sequentialDisposable;
        this.source = uddVar;
        this.predicate = ok1Var;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        try {
            ok1<? super Integer, ? super Throwable> ok1Var = this.predicate;
            int i = this.retries + 1;
            this.retries = i;
            if (ok1Var.a(Integer.valueOf(i), th)) {
                subscribeNext();
            } else {
                this.downstream.onError(th);
            }
        } catch (Throwable th2) {
            u17.b(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        this.upstream.replace(aVar);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int iAddAndGet = 1;
            while (!this.upstream.isDisposed()) {
                this.source.subscribe(this);
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }
}
