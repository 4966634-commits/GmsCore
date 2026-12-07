package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class l4 extends p2 {
    public List e;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            this.e = new ArrayList();
            int i = 0;
            this.a = j(bArr[0]);
            int length = bArr.length - 1;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 1, bArr2, 0, length);
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr2).order(ByteOrder.BIG_ENDIAN);
            do {
                byte[] bArr3 = new byte[4];
                byteBufferOrder.get(bArr3, 1, 3);
                int iC = c(bArr3, ByteOrder.BIG_ENDIAN);
                int i2 = byteBufferOrder.getInt();
                int iK = k(byteBufferOrder.getShort());
                int i3 = byteBufferOrder.getInt();
                int iK2 = k(byteBufferOrder.getShort());
                int iK3 = k(byteBufferOrder.getShort());
                int iJ = j(byteBufferOrder.get());
                int iJ2 = j(byteBufferOrder.get());
                i += 19;
                j4 j4Var = new j4();
                j4Var.c(this.a);
                long j = i2;
                j4Var.j(j);
                j4Var.g(e(j));
                j4Var.i(iC);
                j4Var.b(o3q.u(i3));
                j4Var.f(iK2);
                j4Var.e(o3q.v((short) iK));
                j4Var.d(iK3);
                j4Var.h(iJ);
                j4Var.a((float) ((iJ2 * 0.01d) + 1.6d));
                this.e.add(j4Var);
            } while (length - i > 0);
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATStepSummary{, steps=" + this.e + ", cmd=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
