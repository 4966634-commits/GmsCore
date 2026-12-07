package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c4l;
import com.oplus.aiunit.vision.fqh;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
final class ObservableTakeLastTimed$TakeLastTimedObserver<T> extends AtomicBoolean implements bed<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    final bed<? super T> downstream;
    Throwable error;
    final c4l<Object> queue;
    final fqh scheduler;
    final long time;
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.a upstream;

    public ObservableTakeLastTimed$TakeLastTimedObserver(bed<? super T> bedVar, long j, long j2, TimeUnit timeUnit, fqh fqhVar, int i, boolean z) {
        this.downstream = bedVar;
        this.count = j;
        this.time = j2;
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
        if (compareAndSet(false, true)) {
            this.queue.clear();
        }
    }

    public void drain() {
        Throwable th;
        if (compareAndSet(false, true)) {
            bed<? super T> bedVar = this.downstream;
            c4l<Object> c4lVar = this.queue;
            boolean z = this.delayError;
            long jNow = this.scheduler.now(this.unit) - this.time;
            while (!this.cancelled) {
                if (!z && (th = this.error) != null) {
                    c4lVar.clear();
                    bedVar.onError(th);
                    return;
                }
                Object objPoll = c4lVar.poll();
                if (objPoll == null) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        bedVar.onError(th2);
                        return;
                    } else {
                        bedVar.onComplete();
                        return;
                    }
                }
                Object objPoll2 = c4lVar.poll();
                if (((Long) objPoll).longValue() >= jNow) {
                    bedVar.onNext(objPoll2);
                }
            }
            c4lVar.clear();
        }
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.error = th;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        c4l<Object> c4lVar = this.queue;
        long jNow = this.scheduler.now(this.unit);
        long j = this.time;
        long j2 = this.count;
        boolean z = j2 == Long.MAX_VALUE;
        c4lVar.l(Long.valueOf(jNow), t);
        while (!c4lVar.isEmpty()) {
            if (((Long) c4lVar.peek()).longValue() > jNow - j && (z || (c4lVar.n() >> 1) <= j2)) {
                return;
            }
            c4lVar.poll();
            c4lVar.poll();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }
}
