package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class rx0 extends u4l {
    public final long a;
    public final long b;
    public final long c;

    public rx0(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    @Override // com.oplus.aiunit.vision.u4l
    public long b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.u4l
    public long c() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.u4l
    public long d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u4l) {
            u4l u4lVar = (u4l) obj;
            if (this.a == u4lVar.c() && this.b == u4lVar.b() && this.c == u4lVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.c;
        return ((int) ((j3 >>> 32) ^ j3)) ^ i;
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.a + ", elapsedRealtime=" + this.b + ", uptimeMillis=" + this.c + "}";
    }
}
