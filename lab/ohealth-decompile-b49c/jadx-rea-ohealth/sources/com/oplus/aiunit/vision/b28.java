package com.oplus.aiunit.vision;

/* loaded from: classes12.dex */
public final class b28 {
    public final int a;
    public long b;
    public long c;
    public volatile boolean d;

    public b28(int i) {
        this.a = i;
    }

    public static final long d(long j, long j2) {
        return j - j2 < 0 ? j2 : j;
    }

    public synchronized boolean a(long j) {
        long jD = d(this.c, j);
        this.c = jD;
        if (this.b - jD >= this.a || !this.d) {
            return false;
        }
        this.d = false;
        return true;
    }

    public boolean b() {
        return this.d;
    }

    public synchronized boolean c(long j) {
        long j2 = this.b + j;
        this.b = j2;
        if (j2 - this.c < this.a || this.d) {
            return false;
        }
        this.d = true;
        return true;
    }
}
