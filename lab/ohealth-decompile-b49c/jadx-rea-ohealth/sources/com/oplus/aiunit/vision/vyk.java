package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class vyk {
    public long a;
    public double b;
    public double c;
    public int d;
    public double e;

    public vyk(long j, double d, double d2) {
        this.a = j;
        this.b = d;
        this.c = d2;
    }

    public double a() {
        return this.c;
    }

    public double b() {
        return this.b;
    }

    public double c() {
        return this.e;
    }

    public long d() {
        return this.a;
    }

    public int e() {
        return this.d;
    }

    public void f(double d) {
        this.c = d;
    }

    public void g(double d) {
        this.b = d;
    }

    public void h(double d) {
        this.e = d;
    }

    public void i(long j) {
        this.a = j;
    }

    public void j(int i) {
        this.d = i;
    }

    public String toString() {
        return "SportsDisplayData{step=" + this.a + ", distance=" + this.b + ", calories=" + this.c + ", goal=" + this.d + ", duration= " + this.e + AbstractJsonLexerKt.END_OBJ;
    }

    public vyk(long j, double d, double d2, int i, double d3) {
        this.a = j;
        this.b = d;
        this.c = d2;
        this.d = i;
        this.e = d3;
    }
}
