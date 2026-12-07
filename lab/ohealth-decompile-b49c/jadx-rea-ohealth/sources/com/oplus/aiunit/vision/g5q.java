package com.oplus.aiunit.vision;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class g5q {
    public String a;
    public byte[] b;
    public int c;
    public List d;
    public s3q e;
    public File f;

    public File a() {
        return this.f;
    }

    public void b(int i) {
        this.c = i;
    }

    public void c(s3q s3qVar) {
        this.e = s3qVar;
    }

    public void d(File file) {
        this.f = file;
    }

    public void e(String str) {
        this.a = str;
    }

    public void f(byte[] bArr) {
        this.b = bArr;
    }

    public byte[] g() {
        return this.b;
    }

    public int h() {
        return this.c;
    }

    public s3q i() {
        return this.e;
    }

    public String toString() {
        return "IPushMessage{pushMacAddress='" + this.a + "', pushData=" + Arrays.toString(this.b) + ", pushType=" + this.c + ", pushValues=" + this.d + ", ancsMsg=" + this.e + ", file=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
