package com.oplus.aiunit.vision;

import java.util.Objects;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public final class w87 {
    public final bw4 a;
    public final bw4 b;
    public final fr7 c;

    public w87(bw4 bw4Var, bw4 bw4Var2, fr7 fr7Var) {
        this.a = bw4Var;
        this.b = bw4Var2;
        this.c = fr7Var;
    }

    public fr7 a() {
        return this.c;
    }

    public bw4 b() {
        return this.a;
    }

    public bw4 c() {
        return this.b;
    }

    public boolean d() {
        return this.b == null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w87)) {
            return false;
        }
        w87 w87Var = (w87) obj;
        return Objects.equals(this.a, w87Var.a) && Objects.equals(this.b, w87Var.b) && Objects.equals(this.c, w87Var.c);
    }

    public int hashCode() {
        return Objects.hashCode(this.c) ^ (Objects.hashCode(this.a) ^ Objects.hashCode(this.b));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[ ");
        sb.append(this.a);
        sb.append(" , ");
        sb.append(this.b);
        sb.append(" : ");
        fr7 fr7Var = this.c;
        sb.append(fr7Var == null ? AbstractJsonLexerKt.NULL : Integer.valueOf(fr7Var.c()));
        sb.append(" ]");
        return sb.toString();
    }
}
