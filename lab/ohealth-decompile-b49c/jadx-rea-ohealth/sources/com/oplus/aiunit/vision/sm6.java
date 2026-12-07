package com.oplus.aiunit.vision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes9.dex */
public class sm6 extends xu6 {
    public sm6(dv6 dv6Var, yu6 yu6Var, long j, int i) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(yu6Var.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        long j2 = j + (i * 16);
        this.a = dv6Var.W(byteBufferAllocate, j2);
        this.b = dv6Var.W(byteBufferAllocate, j2 + 8);
    }
}
