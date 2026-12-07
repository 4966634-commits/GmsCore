package com.oplus.aiunit.vision;

import com.google.common.hash.HashCode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes4.dex */
public abstract class p8 extends b8 {
    public final ByteBuffer a;
    public final int b;
    public final int c;

    public p8(int i) {
        this(i, i);
    }

    @Override // com.oplus.aiunit.vision.ap8
    public final HashCode c() {
        k();
        nha.b(this.a);
        if (this.a.remaining() > 0) {
            n(this.a);
            ByteBuffer byteBuffer = this.a;
            nha.c(byteBuffer, byteBuffer.limit());
        }
        return j();
    }

    @Override // com.oplus.aiunit.vision.b8, com.oplus.aiunit.vision.ap8
    public final ap8 f(byte[] bArr, int i, int i2) {
        return o(ByteBuffer.wrap(bArr, i, i2).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // com.oplus.aiunit.vision.ap8
    public final ap8 g(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        try {
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            return o(byteBuffer);
        } finally {
            byteBuffer.order(byteOrderOrder);
        }
    }

    @Override // com.oplus.aiunit.vision.b8
    public final ap8 i(char c) {
        this.a.putChar(c);
        l();
        return this;
    }

    public abstract HashCode j();

    public final void k() {
        nha.b(this.a);
        while (this.a.remaining() >= this.c) {
            m(this.a);
        }
        this.a.compact();
    }

    public final void l() {
        if (this.a.remaining() < 8) {
            k();
        }
    }

    public abstract void m(ByteBuffer byteBuffer);

    public abstract void n(ByteBuffer byteBuffer);

    public final ap8 o(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.a.remaining()) {
            this.a.put(byteBuffer);
            l();
            return this;
        }
        int iPosition = this.b - this.a.position();
        for (int i = 0; i < iPosition; i++) {
            this.a.put(byteBuffer.get());
        }
        k();
        while (byteBuffer.remaining() >= this.c) {
            m(byteBuffer);
        }
        this.a.put(byteBuffer);
        return this;
    }

    public p8(int i, int i2) {
        jse.d(i2 % i == 0);
        this.a = ByteBuffer.allocate(i2 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.b = i2;
        this.c = i;
    }

    @Override // com.oplus.aiunit.vision.txe
    public final ap8 putInt(int i) {
        this.a.putInt(i);
        l();
        return this;
    }

    @Override // com.oplus.aiunit.vision.txe
    public final ap8 putLong(long j) {
        this.a.putLong(j);
        l();
        return this;
    }
}
