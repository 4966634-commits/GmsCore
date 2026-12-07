package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public interface vki<T> {
    void onError(Throwable th);

    void onSuccess(T t);

    void setCancellable(it2 it2Var);

    boolean tryOnError(Throwable th);
}
