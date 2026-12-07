package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public interface itl<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(ktl ktlVar);
}
