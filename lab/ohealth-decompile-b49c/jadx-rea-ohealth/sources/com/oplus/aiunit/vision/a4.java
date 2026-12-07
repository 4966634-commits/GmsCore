package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class a4 extends p2 {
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
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = k(byteBufferOrder.getShort());
            this.f = k(byteBufferOrder.getShort());
            this.g = k(byteBufferOrder.getShort());
            this.h = new ArrayList();
            do {
                long j = byteBufferOrder.getInt();
                int iJ = j(byteBufferOrder.get());
                int iJ2 = j(byteBufferOrder.get());
                d2 d2Var = new d2();
                d2Var.d(j);
                d2Var.a(iJ);
                d2Var.b(iJ2);
                this.h.add(d2Var);
            } while (this.b.length - byteBufferOrder.position() >= 6);
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATRestingHeartRate{remainCount=" + this.e + ", dataOffset=" + this.f + ", dataSize=" + this.g + ", heartRates=" + this.h + AbstractJsonLexerKt.END_OBJ;
    }
}
