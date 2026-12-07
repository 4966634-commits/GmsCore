package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class c7e {
    public int a;
    public boolean b;
    public String c;

    public c7e(int i, boolean z, String str) {
        this.a = i;
        this.b = z;
        this.c = str;
    }

    public int a() {
        return this.a;
    }

    public boolean b() {
        return this.b;
    }

    public String toString() {
        return "PairRawBean{res=" + this.a + ", repeat=" + this.b + ", tip=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
