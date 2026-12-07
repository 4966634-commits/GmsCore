package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q6l;

/* loaded from: classes4.dex */
public final class tx0 extends q6l.a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final qp5 f;

    public tx0(String str, String str2, String str3, String str4, int i, qp5 qp5Var) {
        if (str == null) {
            throw new NullPointerException("Null appIdentifier");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null versionCode");
        }
        this.b = str2;
        if (str3 == null) {
            throw new NullPointerException("Null versionName");
        }
        this.c = str3;
        if (str4 == null) {
            throw new NullPointerException("Null installUuid");
        }
        this.d = str4;
        this.e = i;
        if (qp5Var == null) {
            throw new NullPointerException("Null developmentPlatformProvider");
        }
        this.f = qp5Var;
    }

    @Override // com.oplus.aiunit.vision.q6l.a
    public String a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.q6l.a
    public int c() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.q6l.a
    public qp5 d() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.q6l.a
    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q6l.a) {
            q6l.a aVar = (q6l.a) obj;
            if (this.a.equals(aVar.a()) && this.b.equals(aVar.f()) && this.c.equals(aVar.g()) && this.d.equals(aVar.e()) && this.e == aVar.c() && this.f.equals(aVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.q6l.a
    public String f() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.q6l.a
    public String g() {
        return this.c;
    }

    public int hashCode() {
        return this.f.hashCode() ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003);
    }

    public String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + this.e + ", developmentPlatformProvider=" + this.f + "}";
    }
}
