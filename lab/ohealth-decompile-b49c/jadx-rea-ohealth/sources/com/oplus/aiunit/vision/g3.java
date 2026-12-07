package com.oplus.aiunit.vision;

import java.io.File;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class g3 extends zpa {
    public File b;

    @Override // com.oplus.aiunit.vision.nu9
    public byte[] a() {
        return new byte[0];
    }

    public File b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.nu9
    public int getCmd() {
        this.a = 65535;
        return 65535;
    }

    @Override // com.oplus.aiunit.vision.mr9
    public String toString() {
        return "ATFileSetting{file=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
