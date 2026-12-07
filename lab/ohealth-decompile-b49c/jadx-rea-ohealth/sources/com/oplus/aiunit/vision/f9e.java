package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public abstract class f9e<ReqT, RespT> extends io.grpc.a<ReqT, RespT> {
    @Override // io.grpc.a
    public void b() {
        f().b();
    }

    @Override // io.grpc.a
    public void c(int i) {
        f().c(i);
    }

    public abstract io.grpc.a<?, ?> f();

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", f()).toString();
    }
}
