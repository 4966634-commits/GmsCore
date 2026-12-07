package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.oplus.aiunit.vision.a1b;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class kx0 extends a1b {
    public final long a;
    public final Integer b;
    public final long c;
    public final byte[] d;
    public final String e;
    public final long f;
    public final NetworkConnectionInfo g;

    public static final class b extends a1b.a {
        public Long a;
        public Integer b;
        public Long c;
        public byte[] d;
        public String e;
        public Long f;
        public NetworkConnectionInfo g;

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b a() {
            String str = "";
            if (this.a == null) {
                str = " eventTimeMs";
            }
            if (this.c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new kx0(this.a.longValue(), this.b, this.c.longValue(), this.d, this.e, this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b.a b(@Nullable Integer num) {
            this.b = num;
            return this;
        }

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b.a c(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b.a d(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b.a e(@Nullable NetworkConnectionInfo networkConnectionInfo) {
            this.g = networkConnectionInfo;
            return this;
        }

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b.a f(@Nullable byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b.a g(@Nullable String str) {
            this.e = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.a1b.a
        public a1b.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.a1b
    @Nullable
    public Integer b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.a1b
    public long c() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.a1b
    public long d() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.a1b
    @Nullable
    public NetworkConnectionInfo e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        NetworkConnectionInfo networkConnectionInfo;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a1b) {
            a1b a1bVar = (a1b) obj;
            if (this.a == a1bVar.c() && ((num = this.b) != null ? num.equals(a1bVar.b()) : a1bVar.b() == null) && this.c == a1bVar.d()) {
                if (Arrays.equals(this.d, a1bVar instanceof kx0 ? ((kx0) a1bVar).d : a1bVar.f()) && ((str = this.e) != null ? str.equals(a1bVar.g()) : a1bVar.g() == null) && this.f == a1bVar.h() && ((networkConnectionInfo = this.g) != null ? networkConnectionInfo.equals(a1bVar.e()) : a1bVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a1b
    @Nullable
    public byte[] f() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.a1b
    @Nullable
    public String g() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.a1b
    public long h() {
        return this.f;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.g;
        return i2 ^ (networkConnectionInfo != null ? networkConnectionInfo.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", eventUptimeMs=" + this.c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    public kx0(long j, @Nullable Integer num, long j2, @Nullable byte[] bArr, @Nullable String str, long j3, @Nullable NetworkConnectionInfo networkConnectionInfo) {
        this.a = j;
        this.b = num;
        this.c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = networkConnectionInfo;
    }
}
