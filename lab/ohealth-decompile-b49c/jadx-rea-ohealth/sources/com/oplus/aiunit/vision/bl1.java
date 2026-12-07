package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class bl1 {
    public static final bl1 b = a().b(true).a();
    public final int a;

    public static final class b {
        public int a;

        public bl1 a() {
            return new bl1(this.a);
        }

        public b b(boolean z) {
            return c(1, z);
        }

        public final b c(int i, boolean z) {
            if (z) {
                this.a = i | this.a;
                return this;
            }
            this.a = (~i) & this.a;
            return this;
        }

        public b(int i) {
            this.a = i;
        }
    }

    public static b a() {
        return new b(0);
    }

    public int b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && bl1.class == obj.getClass() && this.a == ((bl1) obj).a;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        return "BindServiceFlags{" + Integer.toHexString(this.a) + "}";
    }

    public bl1(int i) {
        this.a = i;
    }
}
