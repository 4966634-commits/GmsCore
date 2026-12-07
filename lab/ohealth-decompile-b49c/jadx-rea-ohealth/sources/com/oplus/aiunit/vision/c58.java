package com.oplus.aiunit.vision;

import io.grpc.Status;

/* loaded from: classes12.dex */
public abstract class c58 extends oxa {
    @Override // com.oplus.aiunit.vision.oxa
    public boolean b() {
        return g().b();
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void c(Status status) {
        g().c(status);
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void e() {
        g().e();
    }

    public abstract oxa g();

    public String toString() {
        return com.google.common.base.a.c(this).d("delegate", g()).toString();
    }
}
