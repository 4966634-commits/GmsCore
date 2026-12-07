package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class m4 extends k2 {
    public int b;
    public int c;

    public m4() {
        this.a = 13;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        byte[] bArr = {14, 1, (byte) this.b};
        byte[] bArr2 = {13, 1, (byte) this.c};
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(6).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put(bArr);
        byteBufferOrder.put(bArr2);
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 2;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.c;
    }

    public void e(int i) {
        this.b = i;
    }

    public String toString() {
        return "ATStrideInfo{runningStride=" + this.b + ", walkingStride=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
