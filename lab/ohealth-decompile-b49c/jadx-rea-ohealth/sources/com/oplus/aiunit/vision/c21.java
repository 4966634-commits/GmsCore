package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes8.dex */
public class c21 {
    public int a;
    public int b;

    public c21(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static c21 a(int i, int i2) {
        return new c21(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c21 c21Var = (c21) obj;
            if (this.a == c21Var.a && this.b == c21Var.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b));
    }
}
