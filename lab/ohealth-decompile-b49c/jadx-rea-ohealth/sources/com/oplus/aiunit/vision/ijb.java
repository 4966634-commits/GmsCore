package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public interface ijb<T> {
    void onComplete();

    void onError(Throwable th);

    void onSubscribe(io.reactivex.rxjava3.disposables.a aVar);

    void onSuccess(T t);
}
