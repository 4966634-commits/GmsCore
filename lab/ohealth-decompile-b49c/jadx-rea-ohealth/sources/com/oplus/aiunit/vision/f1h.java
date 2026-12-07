package com.oplus.aiunit.vision;

import java.util.Objects;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public final class f1h<T> {
    public final Response a;
    public final T b;
    public final ResponseBody c;

    public f1h(Response response, T t, ResponseBody responseBody) {
        this.a = response;
        this.b = t;
        this.c = responseBody;
    }

    public static <T> f1h<T> c(ResponseBody responseBody, Response response) {
        Objects.requireNonNull(responseBody, "body == null");
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new f1h<>(response, null, responseBody);
    }

    public static <T> f1h<T> h(T t, Response response) {
        Objects.requireNonNull(response, "rawResponse == null");
        if (response.isSuccessful()) {
            return new f1h<>(response, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public T a() {
        return this.b;
    }

    public int b() {
        return this.a.code();
    }

    public ResponseBody d() {
        return this.c;
    }

    public Headers e() {
        return this.a.headers();
    }

    public boolean f() {
        return this.a.isSuccessful();
    }

    public String g() {
        return this.a.message();
    }

    public String toString() {
        return this.a.toString();
    }
}
