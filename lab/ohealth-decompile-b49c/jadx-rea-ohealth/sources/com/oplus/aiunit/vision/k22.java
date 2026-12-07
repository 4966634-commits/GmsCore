package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class k22 {
    public int a;
    public int b;
    public int c;
    public boolean d;

    public k22(int i) {
        this(i, -1);
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.a == 4;
    }

    public void f(boolean z) {
        this.d = z;
    }

    public void g(int i) {
        this.b = i;
    }

    public void h(int i) {
        this.c = i;
    }

    public void i(int i) {
        this.a = i;
    }

    public String toString() {
        return "BtnStatusBean{status=" + this.a + ", name='" + this.b + "', process=" + this.c + ", enable=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }

    public k22(int i, int i2) {
        this(i, i2, 0);
    }

    public k22(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = !e();
    }
}
