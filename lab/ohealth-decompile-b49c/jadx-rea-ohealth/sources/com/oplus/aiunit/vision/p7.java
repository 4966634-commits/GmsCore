package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes4.dex */
public abstract class p7 extends b8 {
    public final ByteBuffer a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    @Override // com.oplus.aiunit.vision.b8, com.oplus.aiunit.vision.ap8
    public ap8 f(byte[] bArr, int i, int i2) {
        jse.x(i, i + i2, bArr.length);
        n(bArr, i, i2);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ap8
    public ap8 g(ByteBuffer byteBuffer) {
        l(byteBuffer);
        return this;
    }

    @Override // com.oplus.aiunit.vision.b8, com.oplus.aiunit.vision.txe
    /* renamed from: h */
    public ap8 d(byte[] bArr) {
        jse.s(bArr);
        m(bArr);
        return this;
    }

    @Override // com.oplus.aiunit.vision.b8
    public ap8 i(char c) {
        this.a.putChar(c);
        return j(2);
    }

    public final ap8 j(int i) {
        try {
            n(this.a.array(), 0, i);
            return this;
        } finally {
            nha.a(this.a);
        }
    }

    public abstract void k(byte b);

    public void l(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            n(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            nha.c(byteBuffer, byteBuffer.limit());
        } else {
            for (int iRemaining = byteBuffer.remaining(); iRemaining > 0; iRemaining--) {
                k(byteBuffer.get());
            }
        }
    }

    public void m(byte[] bArr) {
        n(bArr, 0, bArr.length);
    }

    public abstract void n(byte[] bArr, int i, int i2);

    @Override // com.oplus.aiunit.vision.txe
    public ap8 putInt(int i) {
        this.a.putInt(i);
        return j(4);
    }

    @Override // com.oplus.aiunit.vision.txe
    public ap8 putLong(long j) {
        this.a.putLong(j);
        return j(8);
    }
}
