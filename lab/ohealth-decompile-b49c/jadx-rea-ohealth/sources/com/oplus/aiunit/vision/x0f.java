package com.oplus.aiunit.vision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes9.dex */
public class x0f extends zu6 {
    public x0f(dv6 dv6Var, yu6 yu6Var, long j) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(yu6Var.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = yu6Var.c + (j * yu6Var.e);
        this.a = dv6Var.f0(byteBufferAllocate, j2);
        this.b = dv6Var.f0(byteBufferAllocate, 4 + j2);
        this.c = dv6Var.f0(byteBufferAllocate, 8 + j2);
        this.d = dv6Var.f0(byteBufferAllocate, j2 + 20);
    }
}
