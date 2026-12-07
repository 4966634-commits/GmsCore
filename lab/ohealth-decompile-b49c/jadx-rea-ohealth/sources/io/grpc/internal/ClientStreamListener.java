package io.grpc.internal;

import io.grpc.Status;

/* loaded from: classes12.dex */
public interface ClientStreamListener extends d0 {

    public enum RpcProgress {
        PROCESSED,
        REFUSED,
        DROPPED,
        MISCARRIED
    }

    void b(io.grpc.g gVar);

    void d(Status status, RpcProgress rpcProgress, io.grpc.g gVar);
}
