package io.reactivex.rxjava3.internal.observers;

import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.c6f;
import com.oplus.aiunit.vision.d6f;
import com.oplus.aiunit.vision.g7a;
import com.oplus.aiunit.vision.sji;
import io.reactivex.rxjava3.disposables.a;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<a> implements bed<T>, a {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final g7a<T> parent;
    final int prefetch;
    sji<T> queue;

    public InnerQueuedObserver(g7a<T> g7aVar, int i) {
        this.parent = g7aVar;
        this.prefetch = i;
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onComplete() {
        this.parent.innerComplete(this);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onNext(T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        } else {
            this.parent.drain();
        }
    }

    @Override // com.oplus.aiunit.vision.bed
    public void onSubscribe(a aVar) {
        if (DisposableHelper.setOnce(this, aVar)) {
            if (aVar instanceof c6f) {
                c6f c6fVar = (c6f) aVar;
                int iRequestFusion = c6fVar.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = c6fVar;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = c6fVar;
                    return;
                }
            }
            this.queue = d6f.a(-this.prefetch);
        }
    }

    public sji<T> queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}
