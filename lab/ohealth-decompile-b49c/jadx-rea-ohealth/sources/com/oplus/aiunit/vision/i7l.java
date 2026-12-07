package com.oplus.aiunit.vision;

import com.google.common.base.a;
import com.heytap.health.dataShare.StravaActivity;
import io.grpc.Status;

/* loaded from: classes12.dex */
public class i7l<T> {
    public final Status a;
    public final T b;

    public i7l(Status status, T t) {
        this.a = status;
        this.b = t;
    }

    public static <T> i7l<T> a(Status status) {
        i7l<T> i7lVar = new i7l<>((Status) jse.t(status, "status"), null);
        jse.m(!status.p(), "cannot use OK status: %s", status);
        return i7lVar;
    }

    public static <T> i7l<T> b(T t) {
        return new i7l<>(null, t);
    }

    public Status c() {
        Status status = this.a;
        return status == null ? Status.e : status;
    }

    public T d() {
        if (this.a == null) {
            return this.b;
        }
        throw new IllegalStateException("No value present.");
    }

    public boolean e() {
        return this.a == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i7l)) {
            return false;
        }
        i7l i7lVar = (i7l) obj;
        if (e() != i7lVar.e()) {
            return false;
        }
        return e() ? jcd.a(this.b, i7lVar.b) : jcd.a(this.a, i7lVar.a);
    }

    public int hashCode() {
        return jcd.b(this.a, this.b);
    }

    public String toString() {
        a.b bVarC = com.google.common.base.a.c(this);
        Status status = this.a;
        if (status == null) {
            bVarC.d("value", this.b);
        } else {
            bVarC.d(StravaActivity.ERROR, status);
        }
        return bVarC.toString();
    }
}
