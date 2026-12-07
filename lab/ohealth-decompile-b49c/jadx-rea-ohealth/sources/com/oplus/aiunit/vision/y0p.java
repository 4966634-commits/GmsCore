package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class y0p {
    public String a;
    public int b;
    public String c;
    public String d;

    public String a() {
        return this.a;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.c;
    }

    public void d(String str) {
        this.a = str;
    }

    public void e(String str) {
        this.d = str;
    }

    public void f(int i) {
        this.b = i;
    }

    public void g(String str) {
        this.c = str;
    }

    public String toString() {
        return "WatchIdInfo{mBgUrl='" + this.a + "', mRoundRadius=" + this.b + ", mIdFilePath='" + this.d + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
