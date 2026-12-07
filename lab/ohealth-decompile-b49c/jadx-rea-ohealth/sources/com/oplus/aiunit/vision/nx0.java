package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public final class nx0 extends iee {
    public final long a;
    public final eun b;
    public final i07 c;

    public nx0(long j, eun eunVar, i07 i07Var) {
        this.a = j;
        if (eunVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.b = eunVar;
        if (i07Var == null) {
            throw new NullPointerException("Null event");
        }
        this.c = i07Var;
    }

    @Override // com.oplus.aiunit.vision.iee
    public i07 b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.iee
    public long c() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.iee
    public eun d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof iee) {
            iee ieeVar = (iee) obj;
            if (this.a == ieeVar.c() && this.b.equals(ieeVar.d()) && this.c.equals(ieeVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j = this.a;
        return this.c.hashCode() ^ ((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.a + ", transportContext=" + this.b + ", event=" + this.c + "}";
    }
}
