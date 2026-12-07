package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class u4 extends p2 {
    public int e;
    public int f;
    public List g;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = j(byteBufferOrder.get());
            this.f = j(byteBufferOrder.get());
            if (j(byteBufferOrder.get()) > 0) {
                this.g = new ArrayList();
                do {
                    v4 v4Var = new v4();
                    v4Var.a(j(byteBufferOrder.get()));
                    v4Var.c(byteBufferOrder.get());
                    v4Var.b(j(byteBufferOrder.get()));
                    this.g.add(v4Var);
                } while (this.b.length - byteBufferOrder.position() >= 6);
            }
        } catch (Exception unused) {
        }
    }

    public byte[] l(boolean z) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(20).order(ByteOrder.BIG_ENDIAN);
        byteBufferOrder.put((byte) this.a);
        byteBufferOrder.put((byte) this.e);
        byteBufferOrder.put((byte) this.f);
        byteBufferOrder.put(z ? (byte) 1 : (byte) 0);
        return Arrays.copyOf(byteBufferOrder.array(), byteBufferOrder.position());
    }

    public String toString() {
        return "ATWorkStateData{type=" + this.e + ", state=" + this.f + ", items=" + this.g + AbstractJsonLexerKt.END_OBJ;
    }
}
