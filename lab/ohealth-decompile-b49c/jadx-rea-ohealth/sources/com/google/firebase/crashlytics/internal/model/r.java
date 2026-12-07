package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* loaded from: classes4.dex */
public final class r extends CrashlyticsReport.e.d.a.b.AbstractC0238e {
    public final String a;
    public final int b;
    public final List<CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b> c;

    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a {
        public String a;
        public Integer b;
        public List<CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b> c;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e a() {
            String str = "";
            if (this.a == null) {
                str = " name";
            }
            if (this.b == null) {
                str = str + " importance";
            }
            if (this.c == null) {
                str = str + " frames";
            }
            if (str.isEmpty()) {
                return new r(this.a, this.b.intValue(), this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a b(List<CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a c(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a
        public CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e
    @NonNull
    public List<CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b> b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e
    public int c() {
        return this.b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0238e
    @NonNull
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b.AbstractC0238e) {
            CrashlyticsReport.e.d.a.b.AbstractC0238e abstractC0238e = (CrashlyticsReport.e.d.a.b.AbstractC0238e) obj;
            if (this.a.equals(abstractC0238e.d()) && this.b == abstractC0238e.c() && this.c.equals(abstractC0238e.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + "}";
    }

    public r(String str, int i, List<CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b> list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }
}
