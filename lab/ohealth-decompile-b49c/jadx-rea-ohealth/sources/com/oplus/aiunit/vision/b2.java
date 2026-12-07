package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class b2 {
    public byte[] a;
    public int b;
    public float c;
    public int d;

    public b2(byte[] bArr) {
        float fD;
        this.a = bArr;
        this.b = -1;
        this.c = -1.0f;
        this.d = 0;
        if (bArr == null || bArr.length <= 6) {
            return;
        }
        byte b = bArr[6];
        this.b = b & 255;
        if ((b & 2) == 2) {
            this.d = o3q.c(bArr[7]);
            fD = 0.0f;
        } else {
            fD = o3q.D(new byte[]{bArr[7], bArr[8]}) / 1000.0f;
        }
        this.c = fD;
    }

    public String toString() {
        return "ATBatteryInfo{srcData=" + o3q.y(this.a) + ", flag=" + this.b + ", voltage=" + this.c + ", battery=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }
}
