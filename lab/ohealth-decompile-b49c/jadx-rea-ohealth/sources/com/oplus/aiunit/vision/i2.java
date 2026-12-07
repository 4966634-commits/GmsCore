package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class i2 extends p2 {
    public int e;
    public List f;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        int iK;
        int iK2;
        int i;
        int i2;
        int i3;
        int i4;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            ByteBuffer byteBufferOrder = byteBufferWrap.order(byteOrder);
            this.a = j(byteBufferOrder.get());
            this.e = j(byteBufferOrder.get());
            int length = bArr.length - byteBufferOrder.position();
            byte[] bArr2 = new byte[length];
            byteBufferOrder.get(bArr2, 0, length);
            ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr2).order(byteOrder);
            this.f = new ArrayList();
            do {
                int i5 = this.e;
                if (i5 == 0) {
                    iK = k(byteBufferOrder2.getShort());
                    iK2 = k(byteBufferOrder2.getShort());
                    i4 = 0;
                    i3 = 0;
                    i2 = byteBufferOrder2.getInt();
                    i = 0;
                } else {
                    if (1 == i5) {
                        iK = k(byteBufferOrder2.getShort());
                        iK2 = k(byteBufferOrder2.getShort());
                        i = byteBufferOrder2.getInt();
                        i2 = 0;
                    } else if (2 == i5) {
                        iK = k(byteBufferOrder2.getShort());
                        iK2 = k(byteBufferOrder2.getShort());
                        i = byteBufferOrder2.getInt();
                        int i6 = byteBufferOrder2.getInt();
                        i3 = byteBufferOrder2.getInt();
                        i4 = i6;
                        i2 = 0;
                    } else {
                        iK = 0;
                        iK2 = 0;
                        i = 0;
                        i2 = 0;
                    }
                    i4 = i2;
                    i3 = i4;
                }
                h2 h2Var = new h2();
                h2Var.c(iK2);
                h2Var.d(iK);
                h2Var.a(i);
                h2Var.e(i4);
                h2Var.b(i3);
                h2Var.f(i2);
                this.f.add(h2Var);
            } while (length - byteBufferOrder2.position() >= l());
        } catch (Exception unused) {
        }
    }

    public final int l() {
        return this.e == 2 ? 16 : 8;
    }

    public String toString() {
        return "ATBuriedPointSummary{type=" + this.e + ", items=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
