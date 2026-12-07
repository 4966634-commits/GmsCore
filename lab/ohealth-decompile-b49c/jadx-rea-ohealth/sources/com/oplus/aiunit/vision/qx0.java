package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h0i;

/* loaded from: classes9.dex */
public final class qx0 extends h0i {
    public final eun a;
    public final String b;
    public final b07<?> c;
    public final ltn<?, byte[]> d;
    public final hx6 e;

    public static final class b extends h0i.a {
        public eun a;
        public String b;
        public b07<?> c;
        public ltn<?, byte[]> d;
        public hx6 e;

        @Override // com.oplus.aiunit.vision.h0i.a
        public h0i a() {
            String str = "";
            if (this.a == null) {
                str = " transportContext";
            }
            if (this.b == null) {
                str = str + " transportName";
            }
            if (this.c == null) {
                str = str + " event";
            }
            if (this.d == null) {
                str = str + " transformer";
            }
            if (this.e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new qx0(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.oplus.aiunit.vision.h0i.a
        public h0i.a b(hx6 hx6Var) {
            if (hx6Var == null) {
                throw new NullPointerException("Null encoding");
            }
            this.e = hx6Var;
            return this;
        }

        @Override // com.oplus.aiunit.vision.h0i.a
        public h0i.a c(b07<?> b07Var) {
            if (b07Var == null) {
                throw new NullPointerException("Null event");
            }
            this.c = b07Var;
            return this;
        }

        @Override // com.oplus.aiunit.vision.h0i.a
        public h0i.a d(ltn<?, byte[]> ltnVar) {
            if (ltnVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.d = ltnVar;
            return this;
        }

        @Override // com.oplus.aiunit.vision.h0i.a
        public h0i.a e(eun eunVar) {
            if (eunVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.a = eunVar;
            return this;
        }

        @Override // com.oplus.aiunit.vision.h0i.a
        public h0i.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.b = str;
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.h0i
    public hx6 b() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.h0i
    public b07<?> c() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.h0i
    public ltn<?, byte[]> e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h0i) {
            h0i h0iVar = (h0i) obj;
            if (this.a.equals(h0iVar.f()) && this.b.equals(h0iVar.g()) && this.c.equals(h0iVar.c()) && this.d.equals(h0iVar.e()) && this.e.equals(h0iVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.h0i
    public eun f() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.h0i
    public String g() {
        return this.b;
    }

    public int hashCode() {
        return this.e.hashCode() ^ ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + "}";
    }

    public qx0(eun eunVar, String str, b07<?> b07Var, ltn<?, byte[]> ltnVar, hx6 hx6Var) {
        this.a = eunVar;
        this.b = str;
        this.c = b07Var;
        this.d = ltnVar;
        this.e = hx6Var;
    }
}
