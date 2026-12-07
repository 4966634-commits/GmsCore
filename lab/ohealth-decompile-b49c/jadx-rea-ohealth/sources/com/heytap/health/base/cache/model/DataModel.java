package com.heytap.health.base.cache.model;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes8.dex */
public class DataModel<T> {
    T data;
    long timestamp;

    public DataModel(long j, T t) {
        this.timestamp = j;
        this.data = t;
    }

    public T getData() {
        return this.data;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }
}
