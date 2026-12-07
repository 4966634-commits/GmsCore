package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
final class ObservableSkipLastTimed$SkipLastTimedObserver<T> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final bed<? super T> downstream;
    Throwable error;
    final c4l<Object> queue;
    final fqh scheduler;
    final long time;
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.a upstream;

    public ObservableSkipLastTimed$SkipLastTimedObserver(bed<? super T> bedVar, long j, TimeUnit timeUnit, fqh fqhVar, int i, boolean z) {
        this.downstream = bedVar;
        this.time = j;
        this.unit = timeUnit;
        this.scheduler = fqhVar;
        this.queue = new c4l<>(i);
        this.delayError = z;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        bed<? super T> bedVar = this.downstream;
        c4l<Object> c4lVar = this.queue;
        boolean z = this.delayError;
        TimeUnit timeUnit = this.unit;
        fqh fqhVar = this.scheduler;
        long j = this.time;
        int iAddAndGet = 1;
        while (!this.cancelled) {
            boolean z2 = this.done;
            Long l = (Long) c4lVar.peek();
            boolean z3 = l == null;
            long jNow = fqhVar.now(timeUnit);
            if (!z3 && l.longValue() > jNow - j) {
                z3 = true;
            }
            if (z2) {
                if (!z) {
                    Throwable th = this.error;
                    if (th != null) {
                        this.queue.clear();
                        bedVar.onError(th);
                        return;
                    } else if (z3) {
                        bedVar.onComplete();
                        return;
                    }
                } else if (z3) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        bedVar.onError(th2);
                        return;
                    } else {
                        bedVar.onComplete();
                        return;
                    }
                }
            }
            if (z3) {
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                c4lVar.poll();
                bedVar.onNext(c4lVar.poll());
            }
        }
        this.queue.clear();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        this.queue.l(Long.valueOf(this.scheduler.now(this.unit)), t);
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }
}
