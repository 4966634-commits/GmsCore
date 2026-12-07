package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class o4 extends p2 {
    public String e;

    public o4(byte[] bArr) {
        super(bArr);
    }

    @Override // com.oplus.aiunit.vision.mu9
    public void a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.e = o3q.y(bArr);
    }

    public String toString() {
        return "ATUndefinedData{dataStr='" + this.e + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
