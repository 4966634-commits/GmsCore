package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class do8 {
    public boolean a;
    public int b = 1;
    public int c = 1;

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public boolean c() {
        return this.a;
    }

    public void d(boolean z) {
        this.a = z;
    }

    public void e(int i) {
        this.b = i;
    }

    public void f(int i) {
        this.c = i;
    }

    public String toString() {
        return "HandPaintShape{mMirror=" + this.a + ", mRotations=" + this.b + ", mSpirals=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
