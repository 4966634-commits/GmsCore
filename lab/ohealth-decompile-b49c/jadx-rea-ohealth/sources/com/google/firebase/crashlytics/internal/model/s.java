package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes4.dex */
public final class s extends CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a {
        public Long a;
        public String b;
        public String c;
        public Long d;
        public Integer e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b a() {
            String str = "";
            if (this.a == null) {
                str = " pc";
            }
            if (this.b == null) {
                str = str + " symbol";
            }
            if (this.d == null) {
                str = str + " offset";
            }
            if (this.e == null) {
                str = str + " importance";
            }
            if (str.isEmpty()) {
                return new s(this.a.longValue(), this.b, this.c, this.d.longValue(), this.e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a b(String str) {
            this.c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a c(int i) {
            this.e = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a d(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a e(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            this.b = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b
    @Nullable
    public String b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b
    public int c() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b
    public long d() {
        return this.d;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b
    public long e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b) {
            CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b abstractC0240b = (CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b) obj;
            if (this.a == abstractC0240b.e() && this.b.equals(abstractC0240b.f()) && ((str = this.c) != null ? str.equals(abstractC0240b.b()) : abstractC0240b.b() == null) && this.d == abstractC0240b.d() && this.e == abstractC0240b.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b
    @NonNull
    public String f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.d;
        return this.e ^ ((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "Frame{pc=" + this.a + ", symbol=" + this.b + ", file=" + this.c + ", offset=" + this.d + ", importance=" + this.e + "}";
    }

    public s(long j, String str, @Nullable String str2, long j2, int i) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i;
    }
}
