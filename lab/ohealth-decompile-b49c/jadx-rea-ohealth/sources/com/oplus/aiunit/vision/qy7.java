package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class qy7 extends er0 {
    public static final long m = er0.h("shininess");
    public static final long n = er0.h("alphaTest");
    public float l;

    public qy7(long j, float f) {
        super(j);
        this.l = f;
    }

    @Override // com.oplus.aiunit.vision.er0
    public int hashCode() {
        return (super.hashCode() * 977) + g3d.b(this.l);
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(er0 er0Var) {
        long j = this.i;
        long j2 = er0Var.i;
        if (j != j2) {
            return (int) (j - j2);
        }
        float f = ((qy7) er0Var).l;
        if (mib.g(this.l, f)) {
            return 0;
        }
        return this.l < f ? -1 : 1;
    }
}
