package com.oplus.aiunit.vision;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class jwc<T> {
    public static final jwc<Object> b = new jwc<>(null);
    public final Object a;

    public jwc(Object obj) {
        this.a = obj;
    }

    public static <T> jwc<T> a() {
        return (jwc<T>) b;
    }

    public static <T> jwc<T> b(Throwable th) {
        Objects.requireNonNull(th, "error is null");
        return new jwc<>(NotificationLite.error(th));
    }

    public static <T> jwc<T> c(T t) {
        Objects.requireNonNull(t, "value is null");
        return new jwc<>(t);
    }

    public Throwable d() {
        Object obj = this.a;
        if (NotificationLite.isError(obj)) {
            return NotificationLite.getError(obj);
        }
        return null;
    }

    public boolean e() {
        return NotificationLite.isError(this.a);
    }

    public boolean equals(Object obj) {
        if (obj instanceof jwc) {
            return Objects.equals(this.a, ((jwc) obj).a);
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.isError(obj)) {
            return "OnErrorNotification[" + NotificationLite.getError(obj) + "]";
        }
        return "OnNextNotification[" + this.a + "]";
    }
}
