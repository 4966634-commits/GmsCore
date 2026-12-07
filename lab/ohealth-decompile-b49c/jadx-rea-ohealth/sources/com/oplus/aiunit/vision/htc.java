package com.oplus.aiunit.vision;

import com.badlogic.gdx.graphics.Texture;

/* loaded from: classes9.dex */
public class htc {
    public static final ff3 x = new ff3();
    public Texture a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float[] q;
    public int r;
    public final ff3 s;
    public float t;
    public float u;
    public float v;
    public float w;

    public htc(e9n e9nVar, int i, int i2, int i3, int i4) {
        this.q = new float[180];
        this.s = new ff3(ff3.e);
        this.t = -1.0f;
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = -1.0f;
        if (e9nVar == null) {
            throw new IllegalArgumentException("region cannot be null.");
        }
        int iC = (e9nVar.c() - i) - i2;
        int iB = (e9nVar.b() - i3) - i4;
        e9n[] e9nVarArr = new e9n[9];
        if (i3 > 0) {
            if (i > 0) {
                e9nVarArr[0] = new e9n(e9nVar, 0, 0, i, i3);
            }
            if (iC > 0) {
                e9nVarArr[1] = new e9n(e9nVar, i, 0, iC, i3);
            }
            if (i2 > 0) {
                e9nVarArr[2] = new e9n(e9nVar, i + iC, 0, i2, i3);
            }
        }
        if (iB > 0) {
            if (i > 0) {
                e9nVarArr[3] = new e9n(e9nVar, 0, i3, i, iB);
            }
            if (iC > 0) {
                e9nVarArr[4] = new e9n(e9nVar, i, i3, iC, iB);
            }
            if (i2 > 0) {
                e9nVarArr[5] = new e9n(e9nVar, i + iC, i3, i2, iB);
            }
        }
        if (i4 > 0) {
            if (i > 0) {
                e9nVarArr[6] = new e9n(e9nVar, 0, i3 + iB, i, i4);
            }
            if (iC > 0) {
                e9nVarArr[7] = new e9n(e9nVar, i, i3 + iB, iC, i4);
            }
            if (i2 > 0) {
                e9nVarArr[8] = new e9n(e9nVar, i + iC, i3 + iB, i2, i4);
            }
        }
        if (i == 0 && iC == 0) {
            e9nVarArr[1] = e9nVarArr[2];
            e9nVarArr[4] = e9nVarArr[5];
            e9nVarArr[7] = e9nVarArr[8];
            e9nVarArr[2] = null;
            e9nVarArr[5] = null;
            e9nVarArr[8] = null;
        }
        if (i3 == 0 && iB == 0) {
            e9nVarArr[3] = e9nVarArr[6];
            e9nVarArr[4] = e9nVarArr[7];
            e9nVarArr[5] = e9nVarArr[8];
            e9nVarArr[6] = null;
            e9nVarArr[7] = null;
            e9nVarArr[8] = null;
        }
        l(e9nVarArr);
    }

    public final int a(e9n e9nVar, boolean z, boolean z2) {
        Texture texture = this.a;
        if (texture == null) {
            this.a = e9nVar.f();
        } else if (texture != e9nVar.f()) {
            throw new IllegalArgumentException("All regions must be from the same texture.");
        }
        float f = e9nVar.b;
        float f2 = e9nVar.e;
        float f3 = e9nVar.d;
        float f4 = e9nVar.c;
        Texture.TextureFilter textureFilterH = this.a.h();
        Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
        if (textureFilterH == textureFilter || this.a.n() == textureFilter) {
            if (z) {
                float fD = 0.5f / this.a.D();
                f += fD;
                f3 -= fD;
            }
            if (z2) {
                float fA = 0.5f / this.a.A();
                f2 -= fA;
                f4 += fA;
            }
        }
        float[] fArr = this.q;
        int i = this.r;
        fArr[i + 3] = f;
        fArr[i + 4] = f2;
        fArr[i + 8] = f;
        fArr[i + 9] = f4;
        fArr[i + 13] = f3;
        fArr[i + 14] = f4;
        fArr[i + 18] = f3;
        fArr[i + 19] = f2;
        this.r = i + 20;
        return i;
    }

    public float b() {
        return this.p;
    }

    public float c() {
        return this.k;
    }

    public float d() {
        float f = this.w;
        return f == -1.0f ? b() : f;
    }

    public float e() {
        float f = this.t;
        return f == -1.0f ? c() : f;
    }

    public float f() {
        float f = this.u;
        return f == -1.0f ? h() : f;
    }

    public float g() {
        float f = this.v;
        return f == -1.0f ? i() : f;
    }

    public float h() {
        return this.l;
    }

    public float i() {
        return this.o;
    }

    public float j() {
        return this.o + this.n + this.p;
    }

    public float k() {
        return this.k + this.m + this.l;
    }

    public final void l(e9n[] e9nVarArr) {
        e9n e9nVar = e9nVarArr[6];
        if (e9nVar != null) {
            this.b = a(e9nVar, false, false);
            this.k = e9nVarArr[6].c();
            this.p = e9nVarArr[6].b();
        } else {
            this.b = -1;
        }
        e9n e9nVar2 = e9nVarArr[7];
        if (e9nVar2 != null) {
            this.c = a(e9nVar2, (e9nVarArr[6] == null && e9nVarArr[8] == null) ? false : true, false);
            this.m = Math.max(this.m, e9nVarArr[7].c());
            this.p = Math.max(this.p, e9nVarArr[7].b());
        } else {
            this.c = -1;
        }
        e9n e9nVar3 = e9nVarArr[8];
        if (e9nVar3 != null) {
            this.d = a(e9nVar3, false, false);
            this.l = Math.max(this.l, e9nVarArr[8].c());
            this.p = Math.max(this.p, e9nVarArr[8].b());
        } else {
            this.d = -1;
        }
        e9n e9nVar4 = e9nVarArr[3];
        if (e9nVar4 != null) {
            this.e = a(e9nVar4, false, (e9nVarArr[0] == null && e9nVarArr[6] == null) ? false : true);
            this.k = Math.max(this.k, e9nVarArr[3].c());
            this.n = Math.max(this.n, e9nVarArr[3].b());
        } else {
            this.e = -1;
        }
        e9n e9nVar5 = e9nVarArr[4];
        if (e9nVar5 != null) {
            this.f = a(e9nVar5, (e9nVarArr[3] == null && e9nVarArr[5] == null) ? false : true, (e9nVarArr[1] == null && e9nVarArr[7] == null) ? false : true);
            this.m = Math.max(this.m, e9nVarArr[4].c());
            this.n = Math.max(this.n, e9nVarArr[4].b());
        } else {
            this.f = -1;
        }
        e9n e9nVar6 = e9nVarArr[5];
        if (e9nVar6 != null) {
            this.g = a(e9nVar6, false, (e9nVarArr[2] == null && e9nVarArr[8] == null) ? false : true);
            this.l = Math.max(this.l, e9nVarArr[5].c());
            this.n = Math.max(this.n, e9nVarArr[5].b());
        } else {
            this.g = -1;
        }
        e9n e9nVar7 = e9nVarArr[0];
        if (e9nVar7 != null) {
            this.h = a(e9nVar7, false, false);
            this.k = Math.max(this.k, e9nVarArr[0].c());
            this.o = Math.max(this.o, e9nVarArr[0].b());
        } else {
            this.h = -1;
        }
        e9n e9nVar8 = e9nVarArr[1];
        if (e9nVar8 != null) {
            this.i = a(e9nVar8, (e9nVarArr[0] == null && e9nVarArr[2] == null) ? false : true, false);
            this.m = Math.max(this.m, e9nVarArr[1].c());
            this.o = Math.max(this.o, e9nVarArr[1].b());
        } else {
            this.i = -1;
        }
        e9n e9nVar9 = e9nVarArr[2];
        if (e9nVar9 != null) {
            this.j = a(e9nVar9, false, false);
            this.l = Math.max(this.l, e9nVarArr[2].c());
            this.o = Math.max(this.o, e9nVarArr[2].b());
        } else {
            this.j = -1;
        }
        int i = this.r;
        float[] fArr = this.q;
        if (i < fArr.length) {
            float[] fArr2 = new float[i];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.q = fArr2;
        }
    }

    public void m(float f, float f2) {
        this.k *= f;
        this.l *= f;
        this.o *= f2;
        this.p *= f2;
        this.m *= f;
        this.n *= f2;
        float f3 = this.t;
        if (f3 != -1.0f) {
            this.t = f3 * f;
        }
        float f4 = this.u;
        if (f4 != -1.0f) {
            this.u = f4 * f;
        }
        float f5 = this.v;
        if (f5 != -1.0f) {
            this.v = f5 * f2;
        }
        float f6 = this.w;
        if (f6 != -1.0f) {
            this.w = f6 * f2;
        }
    }

    public void n(float f, float f2, float f3, float f4) {
        this.t = f;
        this.u = f2;
        this.v = f3;
        this.w = f4;
    }

    public htc(e9n e9nVar) {
        this.q = new float[180];
        this.s = new ff3(ff3.e);
        this.t = -1.0f;
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = -1.0f;
        l(new e9n[]{null, null, null, null, e9nVar, null, null, null, null});
    }

    public htc(htc htcVar, ff3 ff3Var) {
        this.q = new float[180];
        ff3 ff3Var2 = new ff3(ff3.e);
        this.s = ff3Var2;
        this.t = -1.0f;
        this.u = -1.0f;
        this.v = -1.0f;
        this.w = -1.0f;
        this.a = htcVar.a;
        this.b = htcVar.b;
        this.c = htcVar.c;
        this.d = htcVar.d;
        this.e = htcVar.e;
        this.f = htcVar.f;
        this.g = htcVar.g;
        this.h = htcVar.h;
        this.i = htcVar.i;
        this.j = htcVar.j;
        this.k = htcVar.k;
        this.l = htcVar.l;
        this.m = htcVar.m;
        this.n = htcVar.n;
        this.o = htcVar.o;
        this.p = htcVar.p;
        this.t = htcVar.t;
        this.v = htcVar.v;
        this.w = htcVar.w;
        this.u = htcVar.u;
        float[] fArr = new float[htcVar.q.length];
        this.q = fArr;
        float[] fArr2 = htcVar.q;
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        this.r = htcVar.r;
        ff3Var2.e(ff3Var);
    }
}
