package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes9.dex */
public class z8n extends er0 {
    public static final long r;
    public static final long s;
    public static final long t;
    public static final long u;
    public static final long v;
    public static final long w;
    public static final long x;
    public static long y;
    public final b9n<Texture> l;
    public float m;
    public float n;
    public float o;
    public float p;
    public int q;

    static {
        long jH = er0.h("diffuseTexture");
        r = jH;
        long jH2 = er0.h("specularTexture");
        s = jH2;
        long jH3 = er0.h("bumpTexture");
        t = jH3;
        long jH4 = er0.h("normalTexture");
        u = jH4;
        long jH5 = er0.h("ambientTexture");
        v = jH5;
        long jH6 = er0.h("emissiveTexture");
        w = jH6;
        long jH7 = er0.h("reflectionTexture");
        x = jH7;
        y = jH | jH2 | jH3 | jH4 | jH5 | jH6 | jH7;
    }

    public z8n(long j) {
        super(j);
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 1.0f;
        this.p = 1.0f;
        this.q = 0;
        if (!j(j)) {
            throw new GdxRuntimeException("Invalid type specified");
        }
        this.l = new b9n<>();
    }

    public static final boolean j(long j) {
        return (j & y) != 0;
    }

    @Override // com.oplus.aiunit.vision.er0
    public int hashCode() {
        return (((((((((((super.hashCode() * 991) + this.l.hashCode()) * 991) + g3d.b(this.m)) * 991) + g3d.b(this.n)) * 991) + g3d.b(this.o)) * 991) + g3d.b(this.p)) * 991) + this.q;
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(er0 er0Var) {
        long j = this.i;
        long j2 = er0Var.i;
        if (j != j2) {
            return j < j2 ? -1 : 1;
        }
        z8n z8nVar = (z8n) er0Var;
        int iCompareTo = this.l.compareTo(z8nVar.l);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i = this.q;
        int i2 = z8nVar.q;
        if (i != i2) {
            return i - i2;
        }
        if (!mib.g(this.o, z8nVar.o)) {
            return this.o > z8nVar.o ? 1 : -1;
        }
        if (!mib.g(this.p, z8nVar.p)) {
            return this.p > z8nVar.p ? 1 : -1;
        }
        if (!mib.g(this.m, z8nVar.m)) {
            return this.m > z8nVar.m ? 1 : -1;
        }
        if (mib.g(this.n, z8nVar.n)) {
            return 0;
        }
        return this.n > z8nVar.n ? 1 : -1;
    }

    public <T extends Texture> z8n(long j, b9n<T> b9nVar) {
        this(j);
        this.l.f(b9nVar);
    }

    public <T extends Texture> z8n(long j, b9n<T> b9nVar, float f, float f2, float f3, float f4, int i) {
        this(j, b9nVar);
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = i;
    }

    public <T extends Texture> z8n(long j, b9n<T> b9nVar, float f, float f2, float f3, float f4) {
        this(j, b9nVar, f, f2, f3, f4, 0);
    }
}
