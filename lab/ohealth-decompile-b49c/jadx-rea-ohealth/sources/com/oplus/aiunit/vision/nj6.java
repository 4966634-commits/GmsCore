package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class nj6 {
    public String a;
    public String b;
    public String c;

    public nj6(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String toString() {
        return "DownloadInfo{url='" + this.a + "', parentPath='" + this.b + "', filePath='" + this.c + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
