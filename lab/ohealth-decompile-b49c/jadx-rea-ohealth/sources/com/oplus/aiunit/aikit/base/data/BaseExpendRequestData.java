package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;
import org.jetbrains.annotations.Nullable;

@Keep
/* loaded from: classes7.dex */
public class BaseExpendRequestData<T> {

    @Nullable
    private T request;

    public BaseExpendRequestData(@Nullable T t) {
        this.request = t;
    }

    @Nullable
    public final T getRequest() {
        return this.request;
    }

    public final void setRequest(@Nullable T t) {
        this.request = t;
    }
}
