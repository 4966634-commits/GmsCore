package com.oplus.aiunit.vision;

import io.grpc.ConnectivityState;
import io.grpc.Status;

/* loaded from: classes12.dex */
public final class az3 {
    public final ConnectivityState a;
    public final Status b;

    public az3(ConnectivityState connectivityState, Status status) {
        this.a = (ConnectivityState) jse.t(connectivityState, "state is null");
        this.b = (Status) jse.t(status, "status is null");
    }

    public static az3 a(ConnectivityState connectivityState) {
        jse.e(connectivityState != ConnectivityState.TRANSIENT_FAILURE, "state is TRANSIENT_ERROR. Use forError() instead");
        return new az3(connectivityState, Status.e);
    }

    public static az3 b(Status status) {
        jse.e(!status.p(), "The error status must not be OK");
        return new az3(ConnectivityState.TRANSIENT_FAILURE, status);
    }

    public ConnectivityState c() {
        return this.a;
    }

    public Status d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof az3)) {
            return false;
        }
        az3 az3Var = (az3) obj;
        return this.a.equals(az3Var.a) && this.b.equals(az3Var.b);
    }

    public int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    public String toString() {
        if (this.b.p()) {
            return this.a.toString();
        }
        return this.a + "(" + this.b + ")";
    }
}
