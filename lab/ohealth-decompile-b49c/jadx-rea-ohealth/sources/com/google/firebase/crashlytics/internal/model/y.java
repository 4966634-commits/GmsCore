package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* loaded from: classes4.dex */
public final class y extends CrashlyticsReport.e.d.f {
    public final List<CrashlyticsReport.e.d.AbstractC0244e> a;

    public static final class b extends CrashlyticsReport.e.d.f.a {
        public List<CrashlyticsReport.e.d.AbstractC0244e> a;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.f.a
        public CrashlyticsReport.e.d.f a() {
            String str = "";
            if (this.a == null) {
                str = " rolloutAssignments";
            }
            if (str.isEmpty()) {
                return new y(this.a);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.f.a
        public CrashlyticsReport.e.d.f.a b(List<CrashlyticsReport.e.d.AbstractC0244e> list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.a = list;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.f
    @NonNull
    public List<CrashlyticsReport.e.d.AbstractC0244e> b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.f) {
            return this.a.equals(((CrashlyticsReport.e.d.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.a + "}";
    }

    public y(List<CrashlyticsReport.e.d.AbstractC0244e> list) {
        this.a = list;
    }
}
