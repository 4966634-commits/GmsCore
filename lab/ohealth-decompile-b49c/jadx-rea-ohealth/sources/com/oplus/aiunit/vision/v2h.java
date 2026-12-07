package com.oplus.aiunit.vision;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes.dex */
public class v2h {
    public final float a;
    public final float b;

    public v2h(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(v2h v2hVar, v2h v2hVar2, v2h v2hVar3) {
        float f = v2hVar2.a;
        float f2 = v2hVar2.b;
        return ((v2hVar3.a - f) * (v2hVar.b - f2)) - ((v2hVar3.b - f2) * (v2hVar.a - f));
    }

    public static float b(v2h v2hVar, v2h v2hVar2) {
        return nib.a(v2hVar.a, v2hVar.b, v2hVar2.a, v2hVar2.b);
    }

    public static void e(v2h[] v2hVarArr) {
        v2h v2hVar;
        v2h v2hVar2;
        v2h v2hVar3;
        float fB = b(v2hVarArr[0], v2hVarArr[1]);
        float fB2 = b(v2hVarArr[1], v2hVarArr[2]);
        float fB3 = b(v2hVarArr[0], v2hVarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            v2hVar = v2hVarArr[0];
            v2hVar2 = v2hVarArr[1];
            v2hVar3 = v2hVarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            v2hVar = v2hVarArr[2];
            v2hVar2 = v2hVarArr[0];
            v2hVar3 = v2hVarArr[1];
        } else {
            v2hVar = v2hVarArr[1];
            v2hVar2 = v2hVarArr[0];
            v2hVar3 = v2hVarArr[2];
        }
        if (a(v2hVar2, v2hVar, v2hVar3) < 0.0f) {
            v2h v2hVar4 = v2hVar3;
            v2hVar3 = v2hVar2;
            v2hVar2 = v2hVar4;
        }
        v2hVarArr[0] = v2hVar2;
        v2hVarArr[1] = v2hVar;
        v2hVarArr[2] = v2hVar3;
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v2h) {
            v2h v2hVar = (v2h) obj;
            if (this.a == v2hVar.a && this.b == v2hVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "(" + this.a + AbstractJsonLexerKt.COMMA + this.b + ')';
    }
}
