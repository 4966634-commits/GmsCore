package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.pji;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
abstract class ObservableWindowTimed$AbstractWindowObserver<T> extends AtomicInteger implements bed<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 5724293814035355511L;
    final int bufferSize;
    volatile boolean done;
    final bed<? super ocd<T>> downstream;
    long emitted;
    Throwable error;
    final long timespan;
    final TimeUnit unit;
    io.reactivex.rxjava3.disposables.a upstream;
    volatile boolean upstreamCancelled;
    final pji<Object> queue = new MpscLinkedQueue();
    final AtomicBoolean downstreamCancelled = new AtomicBoolean();
    final AtomicInteger windowCount = new AtomicInteger(1);

    public ObservableWindowTimed$AbstractWindowObserver(bed<? super ocd<T>> bedVar, long j, TimeUnit timeUnit, int i) {
        this.downstream = bedVar;
        this.timespan = j;
        this.unit = timeUnit;
        this.bufferSize = i;
    }

    public abstract void cleanupResources();

    public abstract void createFirstWindow();

    @Override // io.reactivex.rxjava3.disposables.a
    public final void dispose() {
        if (this.downstreamCancelled.compareAndSet(false, true)) {
            windowDone();
        }
    }

    public abstract void drain();

    @Override // io.reactivex.rxjava3.disposables.a
    public final boolean isDisposed() {
        return this.downstreamCancelled.get();
    }

    @Override // com.oplus.aiunit.vision.bed
    public final void onComplete() {
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public final void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public final void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    @Override // com.oplus.aiunit.vision.bed
    public final void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
            createFirstWindow();
        }
    }

    public final void windowDone() {
        if (this.windowCount.decrementAndGet() == 0) {
            cleanupResources();
            this.upstream.dispose();
            this.upstreamCancelled = true;
            drain();
        }
    }
}
