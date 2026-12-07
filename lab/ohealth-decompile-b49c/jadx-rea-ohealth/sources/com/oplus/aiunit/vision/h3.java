package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class h3 extends p2 {
    public int e;
    public int f;
    public int g;
    public byte[] h;

    public h3(byte[] bArr) {
        super(bArr);
    }

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.e = j(byteBufferOrder.get());
            this.f = byteBufferOrder.getInt();
            this.g = byteBufferOrder.getInt();
            byte[] bArr2 = new byte[bArr.length - byteBufferOrder.position()];
            this.h = bArr2;
            byteBufferOrder.get(bArr2, 0, bArr2.length);
        } catch (Exception unused) {
        }
    }

    public int l() {
        return this.g;
    }

    public int m() {
        return this.f;
    }

    public int n() {
        return this.e;
    }

    public String toString() {
        return "ATFlashData{type=" + this.e + ", startAddress=" + this.f + ", endAddress=" + this.g + ", content=" + Arrays.toString(this.h) + AbstractJsonLexerKt.END_OBJ;
    }
}
