package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.oplus.aiunit.vision.l1b;
import java.util.List;

/* loaded from: classes9.dex */
public final class lx0 extends l1b {
    public final long a;
    public final long b;
    public final ClientInfo c;
    public final Integer d;
    public final String e;
    public final List<a1b> f;
    public final QosTier g;

    public static final class b extends l1b.a {
        public Long a;
        public Long b;
        public ClientInfo c;
        public Integer d;
        public String e;
        public List<a1b> f;
        public QosTier g;

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b a() {
            String str = "";
            if (this.a == null) {
                str = " requestTimeMs";
            }
            if (this.b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new lx0(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b.a b(@Nullable ClientInfo clientInfo) {
            this.c = clientInfo;
            return this;
        }

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b.a c(@Nullable List<a1b> list) {
            this.f = list;
            return this;
        }

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b.a d(@Nullable Integer num) {
            this.d = num;
            return this;
        }

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b.a e(@Nullable String str) {
            this.e = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b.a f(@Nullable QosTier qosTier) {
            this.g = qosTier;
            return this;
        }

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b.a g(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // com.oplus.aiunit.vision.l1b.a
        public l1b.a h(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.l1b
    @Nullable
    public ClientInfo b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.l1b
    @Nullable
    public List<a1b> c() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.l1b
    @Nullable
    public Integer d() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.l1b
    @Nullable
    public String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List<a1b> list;
        QosTier qosTier;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l1b) {
            l1b l1bVar = (l1b) obj;
            if (this.a == l1bVar.g() && this.b == l1bVar.h() && ((clientInfo = this.c) != null ? clientInfo.equals(l1bVar.b()) : l1bVar.b() == null) && ((num = this.d) != null ? num.equals(l1bVar.d()) : l1bVar.d() == null) && ((str = this.e) != null ? str.equals(l1bVar.e()) : l1bVar.e() == null) && ((list = this.f) != null ? list.equals(l1bVar.c()) : l1bVar.c() == null) && ((qosTier = this.g) != null ? qosTier.equals(l1bVar.f()) : l1bVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.l1b
    @Nullable
    public QosTier f() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.l1b
    public long g() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.l1b
    public long h() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        ClientInfo clientInfo = this.c;
        int iHashCode = (i ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<a1b> list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }

    public lx0(long j, long j2, @Nullable ClientInfo clientInfo, @Nullable Integer num, @Nullable String str, @Nullable List<a1b> list, @Nullable QosTier qosTier) {
        this.a = j;
        this.b = j2;
        this.c = clientInfo;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = qosTier;
    }
}
