package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class u2 extends p2 {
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
            this.g = new ArrayList();
            for (int i = 0; i < this.f; i++) {
                this.g.add(i, Integer.valueOf(j(byteBufferOrder.get())));
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATDialStyleData{index=" + this.e + ", len=" + this.f + ", dialStyles=" + this.g + AbstractJsonLexerKt.END_OBJ;
    }
}
