package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class k4 extends p2 {
    public long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public List j;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = byteBufferOrder.getInt();
            this.f = j(byteBufferOrder.get());
            this.g = k(byteBufferOrder.getShort());
            this.h = k(byteBufferOrder.getShort());
            this.i = k(byteBufferOrder.getShort());
            this.j = new ArrayList();
            do {
                this.j.add(Integer.valueOf(byteBufferOrder.getInt()));
            } while (this.b.length - byteBufferOrder.position() >= 4);
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATStepRecordData{utc=" + this.e + ", frequency=" + this.f + ", remainCount=" + this.g + ", dataOffset=" + this.h + ", dataSize=" + this.i + ", steps=" + this.j + AbstractJsonLexerKt.END_OBJ;
    }
}
