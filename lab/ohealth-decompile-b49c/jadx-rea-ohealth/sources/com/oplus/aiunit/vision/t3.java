package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class t3 extends k2 {
    public int b;
    public int c;

    public t3(byte[] bArr, int i) {
        this.a = i;
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.c = i;
        try {
            this.b = o3q.c(ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).get());
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        return new byte[]{(byte) this.a, 1, (byte) this.b};
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public String toString() {
        return "ATMeasureUnit{unit=" + this.b + ", unitType=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
