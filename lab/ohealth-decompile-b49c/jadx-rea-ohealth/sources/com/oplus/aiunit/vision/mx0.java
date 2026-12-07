package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class mx0 extends m1b {
    public final long a;

    public mx0(long j) {
        this.a = j;
    }

    @Override // com.oplus.aiunit.vision.m1b
    public long c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof m1b) && this.a == ((m1b) obj).c();
    }

    public int hashCode() {
        long j = this.a;
        return ((int) (j ^ (j >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.a + "}";
    }
}
