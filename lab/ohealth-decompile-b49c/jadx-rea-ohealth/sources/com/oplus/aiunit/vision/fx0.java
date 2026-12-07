package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.p07;

/* loaded from: classes9.dex */
public final class fx0 extends p07 {
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public static final class b extends p07.a {
        public Long a;
        public Integer b;
        public Integer c;
        public Long d;
        public Integer e;

        @Override // com.oplus.aiunit.vision.p07.a
        public p07 a() {
            String str = "";
            if (this.a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.b == null) {
                str = str + " loadBatchSize";
            }
            if (this.c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new fx0(this.a.longValue(), this.b.intValue(), this.c.intValue(), this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.p07.a
        public p07.a b(int i) {
            this.c = Integer.valueOf(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.p07.a
        public p07.a c(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // com.oplus.aiunit.vision.p07.a
        public p07.a d(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.p07.a
        public p07.a e(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // com.oplus.aiunit.vision.p07.a
        public p07.a f(long j) {
            this.a = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.p07
    public int b() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.p07
    public long c() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.p07
    public int d() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.p07
    public int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p07) {
            p07 p07Var = (p07) obj;
            if (this.b == p07Var.f() && this.c == p07Var.d() && this.d == p07Var.b() && this.e == p07Var.c() && this.f == p07Var.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.p07
    public long f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.b + ", loadBatchSize=" + this.c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    public fx0(long j, int i, int i2, long j2, int i3) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }
}
