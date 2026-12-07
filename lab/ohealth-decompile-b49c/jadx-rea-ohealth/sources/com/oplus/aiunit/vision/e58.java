package com.oplus.aiunit.vision;

import io.grpc.MethodDescriptor;

/* loaded from: classes12.dex */
public abstract class e58 extends n8b {
    public final n8b a;

    public e58(n8b n8bVar) {
        this.a = n8bVar;
    }

    @Override // com.oplus.aiunit.vision.f43
    public String a() {
        return this.a.a();
    }

    @Override // com.oplus.aiunit.vision.f43
    public <RequestT, ResponseT> io.grpc.a<RequestT, ResponseT> c(MethodDescriptor<RequestT, ResponseT> methodDescriptor, ro2 ro2Var) {
        return this.a.c(methodDescriptor, ro2Var);
    }

    @Override // com.oplus.aiunit.vision.n8b
    public n8b h() {
        return this.a.h();
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", this.a).toString();
    }
}
