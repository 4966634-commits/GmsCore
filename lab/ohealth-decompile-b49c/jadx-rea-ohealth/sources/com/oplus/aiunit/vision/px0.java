package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class px0 extends a5h {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public px0(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            throw new NullPointerException("Null rolloutId");
        }
        this.b = str;
        if (str2 == null) {
            throw new NullPointerException("Null parameterKey");
        }
        this.c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null parameterValue");
        }
        this.d = str3;
        if (str4 == null) {
            throw new NullPointerException("Null variantId");
        }
        this.e = str4;
        this.f = j;
    }

    @Override // com.oplus.aiunit.vision.a5h
    public String c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.a5h
    public String d() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.a5h
    public String e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a5h) {
            a5h a5hVar = (a5h) obj;
            if (this.b.equals(a5hVar.e()) && this.c.equals(a5hVar.c()) && this.d.equals(a5hVar.d()) && this.e.equals(a5hVar.g()) && this.f == a5hVar.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.a5h
    public long f() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.a5h
    public String g() {
        return this.e;
    }

    public int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        long j = this.f;
        return ((int) (j ^ (j >>> 32))) ^ iHashCode;
    }

    public String toString() {
        return "RolloutAssignment{rolloutId=" + this.b + ", parameterKey=" + this.c + ", parameterValue=" + this.d + ", variantId=" + this.e + ", templateVersion=" + this.f + "}";
    }
}
