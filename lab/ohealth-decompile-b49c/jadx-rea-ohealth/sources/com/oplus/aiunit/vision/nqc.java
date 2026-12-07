package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes8.dex */
public class nqc {
    public int a;
    public int b;
    public int c;

    public nqc(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nqc nqcVar = (nqc) obj;
            if (this.a == nqcVar.a && this.b == nqcVar.b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public String toString() {
        return "UIScreenSize{W-Dp=" + this.a + ", H-Dp=" + this.b + ", SW-Dp=" + this.c + "}";
    }
}
