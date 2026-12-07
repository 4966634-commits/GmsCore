package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class d2 {
    public long a;
    public int b;
    public int c;
    public int d;

    public void a(int i) {
        this.b = i;
    }

    public void b(int i) {
        this.c = i;
    }

    public void c(int i) {
        this.d = i;
    }

    public void d(long j) {
        this.a = j;
    }

    public String toString() {
        return "ATBloodOxygenItem{utc=" + this.a + ", bloodOxygen=" + this.b + ", heartRate=" + this.c + ", type=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }
}
