package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.i07;
import java.util.Map;

/* loaded from: classes9.dex */
public final class ex0 extends i07 {
    public final String a;
    public final Integer b;
    public final kw6 c;
    public final long d;
    public final long e;
    public final Map<String, String> f;

    public static final class b extends i07.a {
        public String a;
        public Integer b;
        public kw6 c;
        public Long d;
        public Long e;
        public Map<String, String> f;

        @Override // com.oplus.aiunit.vision.i07.a
        public i07 d() {
            String str = "";
            if (this.a == null) {
                str = " transportName";
            }
            if (this.c == null) {
                str = str + " encodedPayload";
            }
            if (this.d == null) {
                str = str + " eventMillis";
            }
            if (this.e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new ex0(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.i07.a
        public Map<String, String> e() {
            Map<String, String> map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // com.oplus.aiunit.vision.i07.a
        public i07.a f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f = map;
            return this;
        }

        @Override // com.oplus.aiunit.vision.i07.a
        public i07.a g(Integer num) {
            this.b = num;
            return this;
        }

        @Override // com.oplus.aiunit.vision.i07.a
        public i07.a h(kw6 kw6Var) {
            if (kw6Var == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.c = kw6Var;
            return this;
        }

        @Override // com.oplus.aiunit.vision.i07.a
        public i07.a i(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // com.oplus.aiunit.vision.i07.a
        public i07.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.a = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.i07.a
        public i07.a k(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.i07
    public Map<String, String> c() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.i07
    @Nullable
    public Integer d() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.i07
    public kw6 e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i07) {
            i07 i07Var = (i07) obj;
            if (this.a.equals(i07Var.j()) && ((num = this.b) != null ? num.equals(i07Var.d()) : i07Var.d() == null) && this.c.equals(i07Var.e()) && this.d == i07Var.f() && this.e == i07Var.k() && this.f.equals(i07Var.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.i07
    public long f() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return this.f.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    @Override // com.oplus.aiunit.vision.i07
    public String j() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.i07
    public long k() {
        return this.e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }

    public ex0(String str, @Nullable Integer num, kw6 kw6Var, long j, long j2, Map<String, String> map) {
        this.a = str;
        this.b = num;
        this.c = kw6Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }
}
