package com.google.firebase.crashlytics.internal.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.List;

/* loaded from: classes4.dex */
public final class n extends CrashlyticsReport.e.d.a.b {
    public final List<CrashlyticsReport.e.d.a.b.AbstractC0238e> a;
    public final CrashlyticsReport.e.d.a.b.c b;
    public final CrashlyticsReport.a c;
    public final CrashlyticsReport.e.d.a.b.AbstractC0236d d;
    public final List<CrashlyticsReport.e.d.a.b.AbstractC0232a> e;

    public static final class b extends CrashlyticsReport.e.d.a.b.AbstractC0234b {
        public List<CrashlyticsReport.e.d.a.b.AbstractC0238e> a;
        public CrashlyticsReport.e.d.a.b.c b;
        public CrashlyticsReport.a c;
        public CrashlyticsReport.e.d.a.b.AbstractC0236d d;
        public List<CrashlyticsReport.e.d.a.b.AbstractC0232a> e;

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0234b
        public CrashlyticsReport.e.d.a.b a() {
            String str = "";
            if (this.d == null) {
                str = " signal";
            }
            if (this.e == null) {
                str = str + " binaries";
            }
            if (str.isEmpty()) {
                return new n(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0234b
        public CrashlyticsReport.e.d.a.b.AbstractC0234b b(CrashlyticsReport.a aVar) {
            this.c = aVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0234b
        public CrashlyticsReport.e.d.a.b.AbstractC0234b c(List<CrashlyticsReport.e.d.a.b.AbstractC0232a> list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.e = list;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0234b
        public CrashlyticsReport.e.d.a.b.AbstractC0234b d(CrashlyticsReport.e.d.a.b.c cVar) {
            this.b = cVar;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0234b
        public CrashlyticsReport.e.d.a.b.AbstractC0234b e(CrashlyticsReport.e.d.a.b.AbstractC0236d abstractC0236d) {
            if (abstractC0236d == null) {
                throw new NullPointerException("Null signal");
            }
            this.d = abstractC0236d;
            return this;
        }

        @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b.AbstractC0234b
        public CrashlyticsReport.e.d.a.b.AbstractC0234b f(List<CrashlyticsReport.e.d.a.b.AbstractC0238e> list) {
            this.a = list;
            return this;
        }
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    @Nullable
    public CrashlyticsReport.a b() {
        return this.c;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    @NonNull
    public List<CrashlyticsReport.e.d.a.b.AbstractC0232a> c() {
        return this.e;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    @Nullable
    public CrashlyticsReport.e.d.a.b.c d() {
        return this.b;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    @NonNull
    public CrashlyticsReport.e.d.a.b.AbstractC0236d e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CrashlyticsReport.e.d.a.b) {
            CrashlyticsReport.e.d.a.b bVar = (CrashlyticsReport.e.d.a.b) obj;
            List<CrashlyticsReport.e.d.a.b.AbstractC0238e> list = this.a;
            if (list != null ? list.equals(bVar.f()) : bVar.f() == null) {
                CrashlyticsReport.e.d.a.b.c cVar = this.b;
                if (cVar != null ? cVar.equals(bVar.d()) : bVar.d() == null) {
                    CrashlyticsReport.a aVar = this.c;
                    if (aVar != null ? aVar.equals(bVar.b()) : bVar.b() == null) {
                        if (this.d.equals(bVar.e()) && this.e.equals(bVar.c())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.firebase.crashlytics.internal.model.CrashlyticsReport.e.d.a.b
    @Nullable
    public List<CrashlyticsReport.e.d.a.b.AbstractC0238e> f() {
        return this.a;
    }

    public int hashCode() {
        List<CrashlyticsReport.e.d.a.b.AbstractC0238e> list = this.a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        CrashlyticsReport.e.d.a.b.c cVar = this.b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * 1000003;
        CrashlyticsReport.a aVar = this.c;
        return this.e.hashCode() ^ ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", signal=" + this.d + ", binaries=" + this.e + "}";
    }

    public n(@Nullable List<CrashlyticsReport.e.d.a.b.AbstractC0238e> list, @Nullable CrashlyticsReport.e.d.a.b.c cVar, @Nullable CrashlyticsReport.a aVar, CrashlyticsReport.e.d.a.b.AbstractC0236d abstractC0236d, List<CrashlyticsReport.e.d.a.b.AbstractC0232a> list2) {
        this.a = list;
        this.b = cVar;
        this.c = aVar;
        this.d = abstractC0236d;
        this.e = list2;
    }
}
