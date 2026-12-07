package com.oplus.aiunit.vision;

/* loaded from: classes4.dex */
public final class jx0 extends hta {
    public final String a;
    public final String b;

    public jx0(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.b = str2;
    }

    @Override // com.oplus.aiunit.vision.hta
    public String b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.hta
    public String c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hta) {
            hta htaVar = (hta) obj;
            if (this.a.equals(htaVar.b()) && this.b.equals(htaVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.a + ", version=" + this.b + "}";
    }
}
