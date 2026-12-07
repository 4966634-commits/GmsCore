package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public interface ajb<T> {
    boolean isDisposed();

    void onComplete();

    void onSuccess(T t);

    void setCancellable(it2 it2Var);

    boolean tryOnError(Throwable th);
}
