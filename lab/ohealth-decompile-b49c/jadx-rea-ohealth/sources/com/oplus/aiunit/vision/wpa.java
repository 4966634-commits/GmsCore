package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class wpa extends zo9 {
    public long a;

    public wpa(long j) {
        this.a = 5000L;
        if (j >= 0) {
            this.a = j;
        }
    }

    public long a() {
        return this.a;
    }

    public String toString() {
        return "LSConnectionConfig{delayTime=" + this.a + AbstractJsonLexerKt.END_OBJ;
    }
}
