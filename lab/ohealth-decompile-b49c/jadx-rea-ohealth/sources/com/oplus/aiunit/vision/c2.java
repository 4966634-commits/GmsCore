package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class c2 extends p2 {
    public int e;
    public int f;
    public int g;
    public int h;
    public List i;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            int iJ = j(byteBufferOrder.get());
            this.a = iJ;
            if (iJ == 142) {
                this.e = k(byteBufferOrder.getShort());
                this.g = k(byteBufferOrder.getShort());
                this.i = new ArrayList();
                int i = byteBufferOrder.getInt();
                this.h = j(byteBufferOrder.get()) * 5;
                int i2 = 0;
                do {
                    d2 d2Var = new d2();
                    d2Var.c(j(byteBufferOrder.get()));
                    d2Var.a(j(byteBufferOrder.get()));
                    d2Var.b(j(byteBufferOrder.get()));
                    d2Var.d((this.h * i2) + i);
                    this.i.add(d2Var);
                    i2++;
                } while (this.b.length - byteBufferOrder.position() >= 3);
            } else {
                this.e = k(byteBufferOrder.getShort());
                this.f = k(byteBufferOrder.getShort());
                this.g = k(byteBufferOrder.getShort());
                this.i = new ArrayList();
                do {
                    d2 d2Var2 = new d2();
                    long j = byteBufferOrder.getInt();
                    int iJ2 = j(byteBufferOrder.get());
                    int iJ3 = j(byteBufferOrder.get());
                    d2Var2.d(j);
                    d2Var2.a(iJ2);
                    d2Var2.b(iJ3);
                    this.i.add(d2Var2);
                } while (this.b.length - byteBufferOrder.position() >= 6);
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATBloodOxygenData{remainCount=" + this.e + ", dataOffset=" + this.f + ", dataSize=" + this.g + ", utcOffset=" + this.h + ", bloodOxygens=" + this.i + AbstractJsonLexerKt.END_OBJ;
    }
}
