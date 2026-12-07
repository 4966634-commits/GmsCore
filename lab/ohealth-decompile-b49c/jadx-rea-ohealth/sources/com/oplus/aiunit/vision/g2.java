package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class g2 extends p2 {
    public int e;
    public int f;
    public int g;
    public List h;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            ByteBuffer byteBufferOrder = byteBufferWrap.order(byteOrder);
            this.a = j(byteBufferOrder.get());
            this.e = k(byteBufferOrder.getShort());
            this.f = k(byteBufferOrder.getShort());
            this.g = k(byteBufferOrder.getShort());
            int length = bArr.length - byteBufferOrder.position();
            byte[] bArr2 = new byte[length];
            byteBufferOrder.get(bArr2, 0, length);
            ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr2).order(byteOrder);
            this.h = new ArrayList();
            do {
                long j = byteBufferOrder2.getInt();
                int iK = k(byteBufferOrder2.getShort());
                int iK2 = k(byteBufferOrder2.getShort());
                h2 h2Var = new h2();
                h2Var.f(j);
                h2Var.c(iK2);
                h2Var.d(iK);
                this.h.add(h2Var);
            } while (length - byteBufferOrder2.position() > 8);
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATBuriedPointData{remainCount=" + this.e + ", dataOffset=" + this.f + ", dataSize=" + this.g + ", items=" + this.h + AbstractJsonLexerKt.END_OBJ;
    }
}
