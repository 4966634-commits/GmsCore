package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes2.dex */
public class dd7 {
    public final int a;
    public final String b;
    public final int c = c();

    public dd7(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public static dd7 a(int i, String str) {
        return new dd7(i, str);
    }

    public String b(String str) {
        String str2 = this.b;
        return str2 == null ? str : str2;
    }

    public int c() {
        return Objects.hash(Integer.valueOf(this.a), this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd7)) {
            return false;
        }
        dd7 dd7Var = (dd7) obj;
        return this.a == dd7Var.a && Objects.equals(this.b, dd7Var.b);
    }

    public int hashCode() {
        return this.c;
    }

    public String toString() {
        return "olink:" + this.a + "#" + this.b;
    }
}
