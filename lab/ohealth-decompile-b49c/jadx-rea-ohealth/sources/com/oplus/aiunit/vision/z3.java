package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class z3 extends p2 {
    public int e;
    public int f;
    public int g;

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        try {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
            this.f = o3q.c(byteBufferOrder.get());
            this.g = o3q.c(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.p2
    public int f() {
        return this.f;
    }

    public String toString() {
        return "ATPairConfirmRequest{cmdVersion=" + this.e + ", cmd=" + this.f + ", status=" + this.g + AbstractJsonLexerKt.END_OBJ;
    }
}
