package io.reactivex.rxjava3.internal.operators.observable;

import com.oplus.aiunit.vision.bed;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* loaded from: classes12.dex */
final class ObservableTakeLast$TakeLastObserver<T> extends ArrayDeque<T> implements bed<T>, io.reactivex.rxjava3.disposables.a {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    final bed<? super T> downstream;
    io.reactivex.rxjava3.disposables.a upstream;

    public ObservableTakeLast$TakeLastObserver(bed<? super T> bedVar, int i) {
        this.downstream = bedVar;
        this.count = i;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        bed<? super T> bedVar = this.downstream;
        while (!this.cancelled) {
            T tPoll = poll();
            if (tPoll == null) {
                bedVar.onComplete();
                return;
            }
            bedVar.onNext(tPoll);
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (this.count == size()) {
            poll();
        }
        offer(t);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        if (DisposableHelper.validate(this.upstream, aVar)) {
            this.upstream = aVar;
            this.downstream.onSubscribe(this);
        }
    }
}
