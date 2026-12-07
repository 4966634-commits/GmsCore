package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class bw4 {
    public final int a;
    public final int b;

    public bw4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bw4)) {
            return false;
        }
        bw4 bw4Var = (bw4) obj;
        return this.a == bw4Var.a && this.b == bw4Var.b;
    }

    public final int hashCode() {
        return this.b ^ this.a;
    }

    public final String toString() {
        return this.a + "(" + this.b + ')';
    }
}
