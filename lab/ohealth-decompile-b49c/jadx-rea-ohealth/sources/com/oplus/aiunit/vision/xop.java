package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class xop {
    public String a;
    public String b;
    public String c;
    public int d;

    public String a() {
        return this.a;
    }

    public void b(String str) {
        this.a = str;
    }

    public void c(int i) {
        this.d = i;
    }

    public void d(String str) {
        this.b = str;
    }

    public void e(String str) {
        this.c = str;
    }

    public String toString() {
        return "WfXmlConfigBean{mFileName='" + this.a + "', mVersion='" + this.b + "', mWfUnique='" + this.c + "', mFileType=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }
}
