package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class h2 {
    public long a;
    public int b;
    public int c;
    public int d;
    public long e;
    public long f;

    public void a(int i) {
        this.d = i;
    }

    public void b(long j) {
        this.f = j;
    }

    public void c(int i) {
        this.c = i;
    }

    public void d(int i) {
        this.b = i;
    }

    public void e(long j) {
        this.e = j;
    }

    public void f(long j) {
        this.a = j;
    }

    public String toString() {
        return "ATBuriedPointItem{utc=" + this.a + ", menuCode=" + this.b + ", eventCode=" + this.c + ", count=" + this.d + ", startUtc=" + this.e + ", endUtc=" + this.f + AbstractJsonLexerKt.END_OBJ;
    }
}
