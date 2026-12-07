package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class do1 extends er0 {
    public static final long p = er0.h("blended");
    public boolean l;
    public int m;
    public int n;
    public float o;

    public do1() {
        this(null);
    }

    @Override // com.oplus.aiunit.vision.er0
    public int hashCode() {
        return (((((((super.hashCode() * 947) + (this.l ? 1 : 0)) * 947) + this.m) * 947) + this.n) * 947) + g3d.b(this.o);
    }

    @Override // java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public int compareTo(er0 er0Var) {
        long j = this.i;
        long j2 = er0Var.i;
        if (j != j2) {
            return (int) (j - j2);
        }
        do1 do1Var = (do1) er0Var;
        boolean z = this.l;
        if (z != do1Var.l) {
            return z ? 1 : -1;
        }
        int i = this.m;
        int i2 = do1Var.m;
        if (i != i2) {
            return i - i2;
        }
        int i3 = this.n;
        int i4 = do1Var.n;
        if (i3 != i4) {
            return i3 - i4;
        }
        if (mib.g(this.o, do1Var.o)) {
            return 0;
        }
        return this.o < do1Var.o ? 1 : -1;
    }

    public do1(boolean z, int i, int i2, float f) {
        super(p);
        this.l = z;
        this.m = i;
        this.n = i2;
        this.o = f;
    }

    public do1(int i, int i2, float f) {
        this(true, i, i2, f);
    }

    public do1(do1 do1Var) {
        this(do1Var == null || do1Var.l, do1Var == null ? 770 : do1Var.m, do1Var == null ? 771 : do1Var.n, do1Var == null ? 1.0f : do1Var.o);
    }
}
