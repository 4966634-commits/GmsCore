package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.sca;

/* loaded from: classes4.dex */
public final class ix0 extends sca {
    public final String a;
    public final long b;
    public final long c;

    public static final class b extends sca.a {
        public String a;
        public Long b;
        public Long c;

        @Override // com.oplus.aiunit.vision.sca.a
        public sca a() {
            String str = "";
            if (this.a == null) {
                str = " token";
            }
            if (this.b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new ix0(this.a, this.b.longValue(), this.c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.sca.a
        public sca.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.a = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.sca.a
        public sca.a c(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @Override // com.oplus.aiunit.vision.sca.a
        public sca.a d(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.sca
    @NonNull
    public String b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.sca
    @NonNull
    public long c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.sca
    @NonNull
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof sca) {
            sca scaVar = (sca) obj;
            if (this.a.equals(scaVar.b()) && this.b == scaVar.d() && this.c == scaVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        long j2 = this.c;
        return ((int) (j2 ^ (j2 >>> 32))) ^ ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003);
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.a + ", tokenExpirationTimestamp=" + this.b + ", tokenCreationTimestamp=" + this.c + "}";
    }

    public ix0(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }
}
