package io.grpc.binder.internal;

import java.net.SocketAddress;

/* loaded from: classes12.dex */
public final class BoundClientAddress extends SocketAddress {
    private static final long serialVersionUID = 0;
    private final int uid;

    public BoundClientAddress(int i) {
        this.uid = i;
    }

    public boolean equals(Object obj) {
        return (obj instanceof BoundClientAddress) && this.uid == ((BoundClientAddress) obj).uid;
    }

    public int hashCode() {
        return this.uid;
    }

    public String toString() {
        return "BoundClientAddress[" + this.uid + "]";
    }
}
