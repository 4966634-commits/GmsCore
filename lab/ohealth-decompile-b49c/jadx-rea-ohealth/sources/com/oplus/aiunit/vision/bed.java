package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public interface bed<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t);

    void onSubscribe(io.reactivex.rxjava3.disposables.a aVar);
}
