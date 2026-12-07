package com.oplus.aiunit.vision;

import android.content.Context;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class ch0 {
    public int a;
    public boolean b;

    public static ch0 a(Context context) {
        ch0 ch0Var = new ch0();
        ch0Var.b = ml0.j();
        ch0Var.a = c(context);
        return ch0Var;
    }

    public static int c(Context context) {
        if (c0f.b(context)) {
            return 1;
        }
        if (c0f.g(context)) {
            return 4;
        }
        if (c0f.h(context)) {
            return 2;
        }
        if (c0f.d(context)) {
            return 8;
        }
        return c0f.f(context) ? 16 : Integer.MIN_VALUE;
    }

    public int b() {
        return this.a;
    }

    public boolean d() {
        return this.b;
    }

    public String toString() {
        return "AppEnv{process=" + this.a + ", debugType=" + this.b + AbstractJsonLexerKt.END_OBJ + "  " + super.toString();
    }
}
