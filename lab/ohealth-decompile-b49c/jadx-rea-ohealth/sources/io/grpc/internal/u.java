package io.grpc.internal;

import com.oplus.aiunit.vision.kfa;
import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.n8b;
import com.oplus.aiunit.vision.ro2;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.e;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class u extends n8b implements kfa<Object> {
    public static final Logger j = Logger.getLogger(u.class.getName());
    public o a;
    public final lfa b;
    public final String c;
    public final g d;
    public final Executor e;
    public final ScheduledExecutorService f;
    public volatile boolean g;
    public final d h;
    public final e.InterfaceC0615e i;

    @Override // com.oplus.aiunit.vision.f43
    public String a() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.pfa
    public lfa b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.f43
    public <RequestT, ResponseT> io.grpc.a<RequestT, ResponseT> c(MethodDescriptor<RequestT, ResponseT> methodDescriptor, ro2 ro2Var) {
        return new e(methodDescriptor, ro2Var.e() == null ? this.e : ro2Var.e(), ro2Var, this.i, this.f, this.h, null);
    }

    @Override // com.oplus.aiunit.vision.n8b
    public n8b h() {
        this.g = true;
        this.d.g(Status.t.r("OobChannel.shutdown() called"));
        return this;
    }

    public o i() {
        return this.a;
    }

    public String toString() {
        return com.google.common.base.a.c(this).c("logId", this.b.d()).d("authority", this.c).toString();
    }
}
