package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public class bqa extends zo9 {
    public boolean a = false;
    public int b = 3;
    public boolean c = false;

    public int a() {
        return this.b;
    }

    public boolean b() {
        return this.c;
    }

    public boolean c() {
        return this.a;
    }

    public void d(boolean z) {
        this.c = z;
    }

    public void e(boolean z) {
        this.a = z;
    }

    public void f(int i) {
        this.b = i;
    }

    public String toString() {
        return "LSOtaProfilesConfig{fullDebugPermission=" + this.a + ", reconnectCount=" + this.b + ", disableReconnect=" + this.c + AbstractJsonLexerKt.END_OBJ;
    }
}
