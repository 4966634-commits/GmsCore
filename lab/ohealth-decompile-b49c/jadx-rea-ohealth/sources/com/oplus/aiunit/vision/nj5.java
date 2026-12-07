package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class nj5 {
    public final c5f<?> a;
    public final int b;
    public final int c;

    public nj5(Class<?> cls, int i, int i2) {
        this((c5f<?>) c5f.b(cls), i, i2);
    }

    public static nj5 a(Class<?> cls) {
        return new nj5(cls, 0, 2);
    }

    public static String b(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    @Deprecated
    public static nj5 h(Class<?> cls) {
        return new nj5(cls, 0, 0);
    }

    public static nj5 i(c5f<?> c5fVar) {
        return new nj5(c5fVar, 0, 1);
    }

    public static nj5 j(Class<?> cls) {
        return new nj5(cls, 0, 1);
    }

    public static nj5 k(c5f<?> c5fVar) {
        return new nj5(c5fVar, 1, 0);
    }

    public static nj5 l(Class<?> cls) {
        return new nj5(cls, 1, 0);
    }

    public static nj5 m(c5f<?> c5fVar) {
        return new nj5(c5fVar, 1, 1);
    }

    public static nj5 n(Class<?> cls) {
        return new nj5(cls, 1, 1);
    }

    public static nj5 o(Class<?> cls) {
        return new nj5(cls, 2, 0);
    }

    public c5f<?> c() {
        return this.a;
    }

    public boolean d() {
        return this.c == 2;
    }

    public boolean e() {
        return this.c == 0;
    }

    public boolean equals(Object obj) {
        if (obj instanceof nj5) {
            nj5 nj5Var = (nj5) obj;
            if (this.a.equals(nj5Var.a) && this.b == nj5Var.b && this.c == nj5Var.c) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        return this.b == 1;
    }

    public boolean g() {
        return this.b == 2;
    }

    public int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(b(this.c));
        sb.append("}");
        return sb.toString();
    }

    public nj5(c5f<?> c5fVar, int i, int i2) {
        this.a = (c5f) kse.c(c5fVar, "Null dependency anInterface.");
        this.b = i;
        this.c = i2;
    }
}
