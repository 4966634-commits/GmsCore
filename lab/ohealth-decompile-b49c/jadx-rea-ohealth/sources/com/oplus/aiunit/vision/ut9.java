package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class ut9 {
    public final int a;
    public final String b;
    public final int c;
    public final int d = c();

    public ut9(int i, String str, int i2) {
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    public static ut9 a(int i, String str, int i2) {
        return new ut9(i, str, i2);
    }

    public int b(int i) {
        return "?".equals(this.b) ? i : Integer.parseInt(this.b);
    }

    public final int c() {
        return (this.a * 31) + this.b.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut9)) {
            return false;
        }
        ut9 ut9Var = (ut9) obj;
        if (this.a != ut9Var.a) {
            return false;
        }
        return this.b.equals(ut9Var.b);
    }

    public int hashCode() {
        return this.d;
    }

    public String toString() {
        return "olink:" + this.a + "#" + this.b;
    }
}
