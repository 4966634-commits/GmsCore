package com.oplus.aiunit.vision;

/* loaded from: classes9.dex */
public class om1 {
    public static final ff3 j = new ff3(1.0f, 1.0f, 1.0f, 1.0f);
    public final mm1 a;
    public boolean b;
    public final bn0<wf8> c = new bn0<>(1);
    public final k38<wf8> d = new a();
    public final ff3 e = new ff3(1.0f, 1.0f, 1.0f, 1.0f);
    public float[][] f;
    public int[] g;
    public gda[] h;
    public int[] i;

    public class a extends k38<wf8> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.gre
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public wf8 d() {
            return new wf8();
        }
    }

    public om1(mm1 mm1Var, boolean z) {
        this.a = mm1Var;
        this.b = z;
        int i = mm1Var.j.j;
        if (i == 0) {
            throw new IllegalArgumentException("The specified font must contain at least one texture page.");
        }
        this.f = new float[i][];
        this.g = new int[i];
        if (i > 1) {
            gda[] gdaVarArr = new gda[i];
            this.h = gdaVarArr;
            int length = gdaVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                this.h[i2] = new gda();
            }
        }
        this.i = new int[i];
    }

    public void a(boolean z) {
        this.b = z;
    }
}
