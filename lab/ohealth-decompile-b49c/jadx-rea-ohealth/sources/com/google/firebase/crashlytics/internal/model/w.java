package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;

/* loaded from: classes4.dex */
public final class w extends CrashlyticsReport.e.d.AbstractC0244e {
    public final CrashlyticsReport.e.d.AbstractC0244e.b a;
    public final String b;
    public final String c;
    public final long d;

    public static final class b extends CrashlyticsReport.e.d.AbstractC0244e.a {
        public CrashlyticsReport.e.d.AbstractC0244e.b a;
        public String b;
        public String c;
        public Long d;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e.a
        public CrashlyticsReport.e.d.AbstractC0244e a() {
            String str = "";
            if (this.a == null) {
                str = " rolloutVariant";
            }
            if (this.b == null) {
                str = str + " parameterKey";
            }
            if (this.c == null) {
                str = str + " parameterValue";
            }
            if (this.d == null) {
                str = str + " templateVersion";
            }
            if (str.isEmpty()) {
                return new w(this.a, this.b, this.c, this.d.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e.a
        public CrashlyticsReport.e.d.AbstractC0244e.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterKey");
            }
            this.b = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e.a
        public CrashlyticsReport.e.d.AbstractC0244e.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null parameterValue");
            }
            this.c = str;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e.a
        public CrashlyticsReport.e.d.AbstractC0244e.a d(CrashlyticsReport.e.d.AbstractC0244e.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null rolloutVariant");
            }
            this.a = bVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e.a
        public CrashlyticsReport.e.d.AbstractC0244e.a e(long j) {
            this.d = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e
    @NonNull
    public String b() {
        return this.b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e
    @NonNull
    public String c() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e
    @NonNull
    public CrashlyticsReport.e.d.AbstractC0244e.b d() {
        return this.a;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.AbstractC0244e
    @NonNull
    public long e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.AbstractC0244e) {
            CrashlyticsReport.e.d.AbstractC0244e abstractC0244e = (CrashlyticsReport.e.d.AbstractC0244e) obj;
            if (this.a.equals(abstractC0244e.d()) && this.b.equals(abstractC0244e.b()) && this.c.equals(abstractC0244e.c()) && this.d == abstractC0244e.e()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        return ((int) (j ^ (j >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "RolloutAssignment{rolloutVariant=" + this.a + ", parameterKey=" + this.b + ", parameterValue=" + this.c + ", templateVersion=" + this.d + "}";
    }

    public w(CrashlyticsReport.e.d.AbstractC0244e.b bVar, String str, String str2, long j) {
        this.a = bVar;
        this.b = str;
        this.c = str2;
        this.d = j;
    }
}
