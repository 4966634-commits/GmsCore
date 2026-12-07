package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes2.dex */
public class tt9 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e = d();

    public tt9(String str, String str2, String str3, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
    }

    public static tt9 a(String str, String str2, String str3, int i) {
        return new tt9(str, str2, str3, i);
    }

    public int b(int i) {
        return "?".equals(this.c) ? i : Integer.parseInt(this.c);
    }

    public int c() {
        return this.d;
    }

    public final int d() {
        return Objects.hash(this.a, this.b, this.c, Integer.valueOf(this.e));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt9)) {
            return false;
        }
        tt9 tt9Var = (tt9) obj;
        return this.e == tt9Var.e && Objects.equals(this.a, tt9Var.a) && Objects.equals(this.b, tt9Var.b) && Objects.equals(this.c, tt9Var.c);
    }

    public int hashCode() {
        return this.e;
    }

    public String toString() {
        return "oaf:" + this.a + "#" + this.b + "#" + this.c;
    }
}
