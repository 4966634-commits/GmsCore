package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class qop extends rh1 {
    public int c;

    public qop(int i, int i2, int i3) {
        super(i, i2);
        this.c = i3;
    }

    public int c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.rh1
    public String toString() {
        return "WfProcessNotify{status=" + this.a + ", commandId=" + this.b + ", process=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
