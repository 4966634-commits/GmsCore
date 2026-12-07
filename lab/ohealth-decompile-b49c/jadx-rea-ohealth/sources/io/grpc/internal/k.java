package io.grpc.internal;

import com.heytap.health.dataShare.StravaActivity;
import com.oplus.aiunit.vision.awc;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.p8a;
import com.oplus.aiunit.vision.p93;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;

/* loaded from: classes12.dex */
public final class k extends awc {
    public boolean b;
    public final Status c;
    public final ClientStreamListener.RpcProgress d;
    public final p93[] e;

    public k(Status status, p93[] p93VarArr) {
        this(status, ClientStreamListener.RpcProgress.PROCESSED, p93VarArr);
    }

    @Override // com.oplus.aiunit.vision.awc, com.oplus.aiunit.vision.o93
    public void h(p8a p8aVar) {
        p8aVar.b(StravaActivity.ERROR, this.c).b("progress", this.d);
    }

    @Override // com.oplus.aiunit.vision.awc, com.oplus.aiunit.vision.o93
    public void n(ClientStreamListener clientStreamListener) {
        jse.z(!this.b, "already started");
        this.b = true;
        for (p93 p93Var : this.e) {
            p93Var.i(this.c);
        }
        clientStreamListener.d(this.c, this.d, new io.grpc.g());
    }

    public k(Status status, ClientStreamListener.RpcProgress rpcProgress, p93[] p93VarArr) {
        jse.e(!status.p(), "error must not be OK");
        this.c = status;
        this.d = rpcProgress;
        this.e = p93VarArr;
    }
}
