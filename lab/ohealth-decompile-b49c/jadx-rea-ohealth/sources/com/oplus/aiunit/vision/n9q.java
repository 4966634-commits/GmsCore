package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class n9q {
    public String a;
    public mr9 b;
    public jgd c;

    public String a() {
        return this.a;
    }

    public mr9 b() {
        return this.b;
    }

    public jgd c() {
        return this.c;
    }

    public String toString() {
        return "IPushSettingCmd{deviceMac='" + this.a + "', setting=" + this.b + ", listener=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }

    public void a(jgd jgdVar) {
        this.c = jgdVar;
    }
}
