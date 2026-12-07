package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class v4 {
    public int a;
    public long b;
    public int c;

    public void a(int i) {
        this.a = i;
    }

    public void b(int i) {
        this.c = i;
    }

    public void c(long j) {
        this.b = j;
    }

    public String toString() {
        return "ATWorkingItem{action=" + this.a + ", utc=" + this.b + ", flag=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
