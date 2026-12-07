package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class e2 extends k2 {
    public boolean b;

    public e2(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.a = 32;
        try {
            boolean z = true;
            if (o3q.c(ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).get()) != 1) {
                z = false;
            }
            this.b = z;
        } catch (Exception unused) {
        }
    }

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        return new byte[]{(byte) this.a, 1, this.b ? (byte) 1 : (byte) 0};
    }

    @Override // com.oplus.aiunit.vision.k2
    public int b() {
        return 1;
    }

    public String toString() {
        return "ATBloodOxygenMonitor{enable=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
