package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.subscribers.InnerQueuedSubscriber;

/* loaded from: classes12.dex */
public interface h7a<T> {
    void drain();

    void innerComplete(InnerQueuedSubscriber<T> innerQueuedSubscriber);

    void innerError(InnerQueuedSubscriber<T> innerQueuedSubscriber, Throwable th);

    void innerNext(InnerQueuedSubscriber<T> innerQueuedSubscriber, T t);
}
