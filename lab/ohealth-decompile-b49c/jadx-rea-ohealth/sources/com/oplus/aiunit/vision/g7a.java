package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.observers.InnerQueuedObserver;

/* loaded from: classes12.dex */
public interface g7a<T> {
    void drain();

    void innerComplete(InnerQueuedObserver<T> innerQueuedObserver);

    void innerError(InnerQueuedObserver<T> innerQueuedObserver, Throwable th);

    void innerNext(InnerQueuedObserver<T> innerQueuedObserver, T t);
}
