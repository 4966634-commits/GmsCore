package io.grpc.internal;

import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d0;

/* loaded from: classes12.dex */
public abstract class m implements ClientStreamListener {
    @Override // io.grpc.internal.d0
    public void a(d0.a aVar) {
        e().a(aVar);
    }

    @Override // io.grpc.internal.ClientStreamListener
    public void b(io.grpc.g gVar) {
        e().b(gVar);
    }

    @Override // io.grpc.internal.d0
    public void c() {
        e().c();
    }

    @Override // io.grpc.internal.ClientStreamListener
    public void d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
        e().d(status, rpcProgress, gVar);
    }

    public abstract ClientStreamListener e();

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", e()).toString();
    }
}
