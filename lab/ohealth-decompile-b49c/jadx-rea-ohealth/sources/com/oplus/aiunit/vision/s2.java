package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class s2 extends p2 {
    public int e;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.a = j(byteBufferOrder.get());
            this.e = j(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    public boolean l() {
        return this.e == 1;
    }

    public String toString() {
        return "ATDialInfoResp{respStatus=" + this.e + AbstractJsonLexerKt.END_OBJ;
    }
}
