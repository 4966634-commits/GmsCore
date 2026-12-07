package com.oplus.aiunit.vision;

import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class yop {
    public Map<String, String> a;
    public String b;
    public String c;
    public int d;

    public Map<String, String> a() {
        return this.a;
    }

    public void b(int i) {
        this.d = i;
    }

    public void c(Map<String, String> map) {
        this.a = map;
    }

    public void d(String str) {
        this.b = str;
    }

    public void e(String str) {
        this.c = str;
    }

    public String toString() {
        return "WfXmlConfigBean{mPkgFileNames='" + this.a + "', mVersion='" + this.b + "', mWfUnique='" + this.c + "', mFileType=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }
}
