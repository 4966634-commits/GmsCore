package io.grpc.internal;

import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.lx3;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.s;

/* loaded from: classes12.dex */
public abstract class n implements lx3 {
    public abstract lx3 a();

    @Override // com.oplus.aiunit.vision.pfa
    public lfa b() {
        return a().b();
    }

    @Override // io.grpc.internal.s
    public Runnable d(s.a aVar) {
        return a().d(aVar);
    }

    @Override // io.grpc.internal.s
    public void e(Status status) {
        a().e(status);
    }

    @Override // com.oplus.aiunit.vision.t93
    public o93 f(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, p93[] p93VarArr) {
        return a().f(methodDescriptor, gVar, ro2Var, p93VarArr);
    }

    @Override // io.grpc.internal.s
    public void g(Status status) {
        a().g(status);
    }

    @Override // com.oplus.aiunit.vision.lx3
    public fr0 getAttributes() {
        return a().getAttributes();
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", a()).toString();
    }
}
