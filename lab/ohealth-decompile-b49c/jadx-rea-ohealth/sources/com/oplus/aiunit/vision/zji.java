package com.oplus.aiunit.vision;

import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class zji {
    public String a;
    public String b;
    public int c;
    public int d;
    public int e;

    public String a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.d;
    }

    public String e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zji zjiVar = (zji) obj;
            if (this.c == zjiVar.c && this.d == zjiVar.d && this.e == zjiVar.e && Objects.equals(this.a, zjiVar.a) && Objects.equals(this.b, zjiVar.b)) {
                return true;
            }
        }
        return false;
    }

    public void f(String str) {
        this.b = str;
    }

    public void g(int i) {
        this.c = i;
    }

    public void h(int i) {
        this.e = i;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e));
    }

    public void i(int i) {
        this.d = i;
    }

    public void j(String str) {
        this.a = str;
    }

    public String toString() {
        return "SimpleWatchFaceBean{wfUnique='" + this.a + "', previewUrl='" + this.b + "', radius=" + this.c + ", screen_width=" + this.d + ", screen_height=" + this.e + AbstractJsonLexerKt.END_OBJ;
    }
}
