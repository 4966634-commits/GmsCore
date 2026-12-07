package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class pk2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public pk2(long j, long j2, long j3, long j4, long j5, long j6) {
        jse.d(j >= 0);
        jse.d(j2 >= 0);
        jse.d(j3 >= 0);
        jse.d(j4 >= 0);
        jse.d(j5 >= 0);
        jse.d(j6 >= 0);
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public long a() {
        return this.f;
    }

    public long b() {
        return this.a;
    }

    public long c() {
        return this.d;
    }

    public long d() {
        return this.c;
    }

    public long e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof pk2) {
            pk2 pk2Var = (pk2) obj;
            if (this.a == pk2Var.a && this.b == pk2Var.b && this.c == pk2Var.c && this.d == pk2Var.d && this.e == pk2Var.e && this.f == pk2Var.f) {
                return true;
            }
        }
        return false;
    }

    public long f() {
        return this.e;
    }

    public int hashCode() {
        return jcd.b(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f));
    }

    public String toString() {
        return com.google.common.base.a.c(this).c("hitCount", this.a).c("missCount", this.b).c("loadSuccessCount", this.c).c("loadExceptionCount", this.d).c("totalLoadTime", this.e).c("evictionCount", this.f).toString();
    }
}
