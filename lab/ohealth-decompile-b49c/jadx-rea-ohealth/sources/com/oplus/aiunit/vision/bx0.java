package com.oplus.aiunit.vision;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* loaded from: classes4.dex */
public final class bx0 extends va4 {
    public final CrashlyticsReport a;
    public final String b;
    public final File c;

    public bx0(CrashlyticsReport crashlyticsReport, String str, File file) {
        if (crashlyticsReport == null) {
            throw new NullPointerException("Null report");
        }
        this.a = crashlyticsReport;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.b = str;
        if (file == null) {
            throw new NullPointerException("Null reportFile");
        }
        this.c = file;
    }

    @Override // com.oplus.aiunit.vision.va4
    public CrashlyticsReport b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.va4
    public File c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.va4
    public String d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof va4) {
            va4 va4Var = (va4) obj;
            if (this.a.equals(va4Var.b()) && this.b.equals(va4Var.d()) && this.c.equals(va4Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.a + ", sessionId=" + this.b + ", reportFile=" + this.c + "}";
    }
}
