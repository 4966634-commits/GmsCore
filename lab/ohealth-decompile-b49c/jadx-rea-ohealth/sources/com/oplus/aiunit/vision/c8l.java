package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class c8l {
    public long a = 0;
    public String b = "";
    public int c = 0;
    public int d = -1;
    public int e = 1;
    public int f = 0;
    public int g;

    public int a() {
        return this.f;
    }

    public int b() {
        return this.g;
    }

    public long c() {
        return this.a;
    }

    public void d(int i) {
        this.f = i;
    }

    public void e(int i) {
        this.g = i;
    }

    public void f(long j) {
        this.a = j;
    }

    public void g(int i) {
        this.e = i;
    }

    public void h(int i) {
        this.c = i;
    }

    public String toString() {
        return "StepData{time=" + this.a + ", timestamp=" + this.b + ", value=" + this.c + ", offset=" + this.f + ", height=" + this.d + ", type=" + this.e + ", state=" + this.g + AbstractJsonLexerKt.END_OBJ;
    }
}
