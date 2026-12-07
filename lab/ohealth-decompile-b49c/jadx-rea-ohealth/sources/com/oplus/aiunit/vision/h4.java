package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class h4 {
    public int a;
    public long b;
    public long c;
    public int d;

    public h4(int i) {
        this.a = i;
    }

    public void a(int i) {
        this.d = i;
    }

    public void b(long j) {
        this.c = j;
    }

    public void c(long j) {
        this.b = j;
    }

    public String toString() {
        return "ATSleepReportItem{state=" + this.a + ", startTime=" + this.b + ", endTime=" + this.c + ", duration=" + this.d + AbstractJsonLexerKt.END_OBJ;
    }
}
