package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.u17;
import com.oplus.aiunit.vision.udd;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.operators.observable.ObservableTimeoutTimed;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
final class ObservableTimeout$TimeoutFallbackObserver<T> extends AtomicReference<io.reactivex.rxjava3.disposables.a> implements bed<T>, io.reactivex.rxjava3.disposables.a, g {
    private static final long serialVersionUID = -7508389464265974549L;
    final bed<? super T> downstream;
    udd<? extends T> fallback;
    final g98<? super T, ? extends udd<?>> itemTimeoutIndicator;
    final SequentialDisposable task = new SequentialDisposable();
    final AtomicLong index = new AtomicLong();
    final AtomicReference<io.reactivex.rxjava3.disposables.a> upstream = new AtomicReference<>();

    public ObservableTimeout$TimeoutFallbackObserver(bed<? super T> bedVar, g98<? super T, ? extends udd<?>> g98Var, udd<? extends T> uddVar) {
        this.downstream = bedVar;
        this.itemTimeoutIndicator = g98Var;
        this.fallback = uddVar;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
        this.task.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        if (this.index.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
            this.task.dispose();
            this.downstream.onComplete();
            this.task.dispose();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        if (this.index.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
            gfh.u(th);
            return;
        }
        this.task.dispose();
        this.downstream.onError(th);
        this.task.dispose();
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        long j = this.index.get();
        if (j != Long.MAX_VALUE) {
            long j2 = 1 + j;
            if (this.index.compareAndSet(j, j2)) {
                io.reactivex.rxjava3.disposables.a aVar = this.task.get();
                if (aVar != null) {
                    aVar.dispose();
                }
                this.downstream.onNext(t);
                try {
                    udd<?> uddVarApply = this.itemTimeoutIndicator.apply(t);
                    Objects.requireNonNull(uddVarApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                    udd<?> uddVar = uddVarApply;
                    ObservableTimeout$TimeoutConsumer observableTimeout$TimeoutConsumer = new ObservableTimeout$TimeoutConsumer(j2, this);
                    if (this.task.replace(observableTimeout$TimeoutConsumer)) {
                        uddVar.subscribe(observableTimeout$TimeoutConsumer);
                    }
                } catch (Throwable th) {
                    u17.b(th);
                    this.upstream.get().dispose();
                    this.index.getAndSet(Long.MAX_VALUE);
                    this.downstream.onError(th);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        DisposableHelper.setOnce(this.upstream, aVar);
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.ObservableTimeoutTimed.b
    public void onTimeout(long j) {
        if (this.index.compareAndSet(j, Long.MAX_VALUE)) {
            DisposableHelper.dispose(this.upstream);
            udd<? extends T> uddVar = this.fallback;
            this.fallback = null;
            uddVar.subscribe(new ObservableTimeoutTimed.a(this.downstream, this));
        }
    }

    @Override // io.reactivex.rxjava3.internal.operators.observable.g
    public void onTimeoutError(long j, Throwable th) {
        if (!this.index.compareAndSet(j, Long.MAX_VALUE)) {
            gfh.u(th);
        } else {
            DisposableHelper.dispose(this);
            this.downstream.onError(th);
        }
    }

    public void startFirstTimeout(udd<?> uddVar) {
        if (uddVar != null) {
            ObservableTimeout$TimeoutConsumer observableTimeout$TimeoutConsumer = new ObservableTimeout$TimeoutConsumer(0L, this);
            if (this.task.replace(observableTimeout$TimeoutConsumer)) {
                uddVar.subscribe(observableTimeout$TimeoutConsumer);
            }
        }
    }
}
