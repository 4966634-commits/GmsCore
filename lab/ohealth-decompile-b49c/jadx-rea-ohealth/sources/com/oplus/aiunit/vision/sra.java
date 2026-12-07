package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class sra {
    public Class<?> a;
    public String b;
    public boolean c;

    public sra(Class<?> cls) {
        this.a = cls;
    }

    public String a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public Class<?> c() {
        return this.a;
    }

    public String toString() {
        return "LaunchPageBean{targetClass=" + this.a + ", pKey='" + this.b + "', pValue=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
