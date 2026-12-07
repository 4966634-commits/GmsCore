package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.q6l;

/* loaded from: classes4.dex */
public final class sx0 extends q6l {
    public final q6l.a a;
    public final q6l.c b;
    public final q6l.b c;

    public sx0(q6l.a aVar, q6l.c cVar, q6l.b bVar) {
        if (aVar == null) {
            throw new NullPointerException("Null appData");
        }
        this.a = aVar;
        if (cVar == null) {
            throw new NullPointerException("Null osData");
        }
        this.b = cVar;
        if (bVar == null) {
            throw new NullPointerException("Null deviceData");
        }
        this.c = bVar;
    }

    @Override // com.oplus.aiunit.vision.q6l
    public q6l.a a() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.q6l
    public q6l.b c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.q6l
    public q6l.c d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q6l) {
            q6l q6lVar = (q6l) obj;
            if (this.a.equals(q6lVar.a()) && this.b.equals(q6lVar.d()) && this.c.equals(q6lVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
