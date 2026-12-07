package com.oplus.aiunit.vision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes9.dex */
public class uuh extends av6 {
    public uuh(dv6 dv6Var, yu6 yu6Var, int i) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(yu6Var.a ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.a = dv6Var.f0(byteBufferAllocate, yu6Var.d + (i * yu6Var.g) + 28);
    }
}
