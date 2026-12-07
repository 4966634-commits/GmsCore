package com.heytap.health.settings.watch.warranty;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes11.dex */
public class ApiResponse<T> {
    public int code;
    private T data;
    public String msg;

    public T getData() {
        return this.data;
    }

    public boolean isSuccess() {
        return this.code == 200;
    }
}
