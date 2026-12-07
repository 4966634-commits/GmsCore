package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class s4 extends k2 {
    public int b;

    public s4(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.a = 2;
        this.b = o3q.c(bArr[0]);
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
        return "ATVibrationIntensity{level=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
