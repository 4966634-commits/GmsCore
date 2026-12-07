package com.oplus.aiunit.vision;

import java.util.Objects;

/* loaded from: classes2.dex */
public class cd7 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e = d();

    public cd7(String str, String str2, String str3, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
    }

    public static cd7 a(String str, String str2, String str3, int i) {
        return new cd7(str, str2, str3, i);
    }

    public String b(String str) {
        String str2 = this.c;
        return str2 == null ? str : str2;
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
        if (!(obj instanceof cd7)) {
            return false;
        }
        cd7 cd7Var = (cd7) obj;
        return this.e == cd7Var.e && Objects.equals(this.a, cd7Var.a) && Objects.equals(this.b, cd7Var.b) && Objects.equals(this.c, cd7Var.c);
    }

    public int hashCode() {
        return this.e;
    }

    public String toString() {
        return "oaf:" + this.a + "#" + this.b + "#" + this.c;
    }
}
