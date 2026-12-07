package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes9.dex */
public class gf3 extends er0 {
    public static final long m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;
    public static final long r;
    public static final long s;
    public static long t;
    public final ff3 l;

    static {
        long jH = er0.h("diffuseColor");
        m = jH;
        long jH2 = er0.h("specularColor");
        n = jH2;
        long jH3 = er0.h("ambientColor");
        o = jH3;
        long jH4 = er0.h("emissiveColor");
        p = jH4;
        long jH5 = er0.h("reflectionColor");
        q = jH5;
        long jH6 = er0.h("ambientLightColor");
        r = jH6;
        long jH7 = er0.h("fogColor");
        s = jH7;
        t = jH | jH3 | jH2 | jH4 | jH5 | jH6 | jH7;
    }

    public gf3(long j) {
        super(j);
        this.l = new ff3();
        if (!j(j)) {
            throw new GdxRuntimeException("Invalid type specified");
        }
    }

    public static final boolean j(long j) {
        return (j & t) != 0;
    }

    @Override // com.oplus.aiunit.vision.er0
    public int hashCode() {
        return (super.hashCode() * 953) + this.l.g();
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(er0 er0Var) {
        long j = this.i;
        long j2 = er0Var.i;
        return j != j2 ? (int) (j - j2) : ((gf3) er0Var).l.g() - this.l.g();
    }

    public gf3(long j, ff3 ff3Var) {
        this(j);
        if (ff3Var != null) {
            this.l.e(ff3Var);
        }
    }
}
