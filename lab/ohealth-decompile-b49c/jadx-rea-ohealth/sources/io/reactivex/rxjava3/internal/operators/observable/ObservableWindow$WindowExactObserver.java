package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.aed;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.ocd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.subjects.UnicastSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class ObservableWindow$WindowExactObserver<T> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a, Runnable {
    private static final long serialVersionUID = -7481782523886138128L;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final int capacityHint;
    final long count;
    final bed<? super ocd<T>> downstream;
    long size;
    io.reactivex.rxjava3.disposables.a upstream;
    UnicastSubject<T> window;

    public ObservableWindow$WindowExactObserver(bed<? super ocd<T>> bedVar, long j, int i) {
        this.downstream = bedVar;
        this.count = j;
        this.capacityHint = i;
        lazySet(1);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true)) {
            run();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        UnicastSubject<T> unicastSubject = this.window;
        if (unicastSubject != null) {
            this.window = null;
            unicastSubject.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        UnicastSubject<T> unicastSubject = this.window;
        if (unicastSubject != null) {
            this.window = null;
            unicastSubject.onError(th);
        }
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        aed aedVar;
        UnicastSubject<T> unicastSubjectH1 = this.window;
        if (unicastSubjectH1 != null || this.cancelled.get()) {
            aedVar = null;
        } else {
            getAndIncrement();
            unicastSubjectH1 = UnicastSubject.h1(this.capacityHint, this);
            this.window = unicastSubjectH1;
            aedVar = new aed(unicastSubjectH1);
            this.downstream.onNext(aedVar);
        }
        if (unicastSubjectH1 != null) {
            unicastSubjectH1.onNext(t);
            long j = this.size + 1;
            this.size = j;
            if (j >= this.count) {
                this.size = 0L;
                this.window = null;
                unicastSubjectH1.onComplete();
            }
            if (aedVar == null || !aedVar.f1()) {
                return;
            }
            this.window = null;
            unicastSubjectH1.onComplete();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }
}
