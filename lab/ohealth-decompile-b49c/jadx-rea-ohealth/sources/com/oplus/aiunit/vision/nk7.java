package com.oplus.aiunit.vision;

import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes8.dex */
public class nk7 {
    public final int a;
    public int b = -1;
    public int c = -1;

    public nk7(int i) {
        this.a = i;
    }

    public static nk7 a(int i) {
        return new nk7(i);
    }

    public static nk7 b(int i, int i2, int i3) {
        nk7 nk7Var = new nk7(i);
        nk7Var.f(i2);
        nk7Var.e(i3);
        return nk7Var;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.b;
    }

    public void e(int i) {
        this.c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            nk7 nk7Var = (nk7) obj;
            if (this.a == nk7Var.a && this.b == nk7Var.b && this.c == nk7Var.c) {
                return true;
            }
        }
        return false;
    }

    public void f(int i) {
        this.b = i;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FetchRequest{dataType=");
        sb.append(rck.a(this.a));
        sb.append(", startTime=");
        int i = this.b;
        sb.append(i == -1 ? "UNSET" : yfn.a(i * 1000));
        sb.append(", endTime=");
        int i2 = this.c;
        sb.append(i2 != -1 ? yfn.a(i2 * 1000) : "UNSET");
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }
}
