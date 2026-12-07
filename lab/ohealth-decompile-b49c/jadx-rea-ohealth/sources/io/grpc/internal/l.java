package io.grpc.internal;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.t93;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;

/* loaded from: classes12.dex */
public class l implements t93 {
    public final Status a;
    public final ClientStreamListener.RpcProgress b;

    public l(Status status, ClientStreamListener.RpcProgress rpcProgress) {
        jse.e(!status.p(), "error must not be OK");
        this.a = status;
        this.b = rpcProgress;
    }

    @Override // com.oplus.aiunit.vision.pfa
    public lfa b() {
        throw new UnsupportedOperationException("Not a real transport");
    }

    @Override // com.oplus.aiunit.vision.t93
    public o93 f(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, p93[] p93VarArr) {
        return new k(this.a, this.b, p93VarArr);
    }
}
