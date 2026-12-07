package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class j2 extends p2 {
    public long e;
    public int f;
    public long g;
    public int h;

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
            this.g = byteBufferOrder.getInt();
            this.h = j(byteBufferOrder.get());
        } catch (Exception unused) {
        }
    }

    public String toString() {
        return "ATChargeRecordData{startUtc=" + this.e + ", oldBattery=" + this.f + ", endUtc=" + this.g + ", currentBattery=" + this.h + AbstractJsonLexerKt.END_OBJ;
    }
}
