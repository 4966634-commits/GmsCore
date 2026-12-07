package com.oplus.aiunit.vision;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes9.dex */
public class cv6 extends yu6 {
    public final dv6 j;

    public cv6(boolean z, dv6 dv6Var) throws IOException {
        this.a = z;
        this.j = dv6Var;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(z ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
        this.b = dv6Var.T(byteBufferAllocate, 16L);
        this.c = dv6Var.W(byteBufferAllocate, 32L);
        this.d = dv6Var.W(byteBufferAllocate, 40L);
        this.e = dv6Var.T(byteBufferAllocate, 54L);
        this.f = dv6Var.T(byteBufferAllocate, 56L);
        this.g = dv6Var.T(byteBufferAllocate, 58L);
        this.h = dv6Var.T(byteBufferAllocate, 60L);
        this.i = dv6Var.T(byteBufferAllocate, 62L);
    }

    @Override // com.oplus.aiunit.vision.yu6
    public xu6 a(long j, int i) throws IOException {
        return new sm6(this.j, this, j, i);
    }

    @Override // com.oplus.aiunit.vision.yu6
    public zu6 b(long j) throws IOException {
        return new y0f(this.j, this, j);
    }

    @Override // com.oplus.aiunit.vision.yu6
    public av6 c(int i) throws IOException {
        return new vuh(this.j, this, i);
    }
}
