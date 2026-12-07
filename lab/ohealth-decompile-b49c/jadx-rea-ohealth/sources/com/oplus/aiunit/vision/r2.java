package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class r2 extends p2 {
    public int e;
    public String f;
    public int g;
    public String h;
    public String i;
    public int j;

    public r2() {
        super(null);
    }

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = j(byteBufferOrder.get());
            int iJ = j(byteBufferOrder.get());
            byte[] bArr2 = new byte[iJ];
            byteBufferOrder.get(bArr2, 0, iJ);
            this.f = o3q.F(bArr2);
            this.g = j(byteBufferOrder.get());
            int iJ2 = j(byteBufferOrder.get());
            byte[] bArr3 = new byte[iJ2];
            byteBufferOrder.get(bArr3, 0, iJ2);
            this.h = o3q.F(bArr3);
            int iJ3 = j(byteBufferOrder.get());
            byte[] bArr4 = new byte[iJ3];
            byteBufferOrder.get(bArr4, 0, iJ3);
            this.i = o3q.F(bArr4);
            this.j = j(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATDialInfo{index=" + this.e + ", id='" + this.f + "', type=" + this.g + ", name='" + this.h + "', backgroundName='" + this.i + "', styleId=" + this.j + AbstractJsonLexerKt.END_OBJ;
    }
}
