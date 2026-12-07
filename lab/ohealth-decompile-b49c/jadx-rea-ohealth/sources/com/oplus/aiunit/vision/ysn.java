package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes12.dex */
public class ysn {
    public int a;
    public int b;
    public int c;
    public jx6 d;

    public jx6 a() {
        return this.d;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.a;
    }

    public void e(jx6 jx6Var) {
        this.d = jx6Var;
    }

    public void f(int i) {
        this.c = i;
    }

    public void g(int i) {
        this.b = i;
    }

    public void h(int i) {
        this.a = i;
    }

    public String toString() {
        return "TransferConfig{mtu=" + this.a + ", maxFrameSize=" + this.b + ", interval=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
