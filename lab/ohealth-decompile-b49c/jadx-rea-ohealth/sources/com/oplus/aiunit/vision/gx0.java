package com.oplus.aiunit.vision;

import java.util.List;

/* loaded from: classes4.dex */
public final class gx0 extends u19 {
    public final String a;
    public final List<String> b;

    public gx0(String str, List<String> list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.b = list;
    }

    @Override // com.oplus.aiunit.vision.u19
    public List<String> b() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.u19
    public String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u19) {
            u19 u19Var = (u19) obj;
            if (this.a.equals(u19Var.c()) && this.b.equals(u19Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.a + ", usedDates=" + this.b + "}";
    }
}
