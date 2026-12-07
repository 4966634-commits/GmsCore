package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;
import java.util.Collections;

/* loaded from: classes7.dex */
public class etn {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;

    @Nullable
    public jb1<PointF, PointF> f;

    @Nullable
    public jb1<?, PointF> g;

    @Nullable
    public jb1<oph, oph> h;

    @Nullable
    public jb1<Float, Float> i;

    @Nullable
    public jb1<Integer, Integer> j;

    @Nullable
    public ry7 k;

    @Nullable
    public ry7 l;

    @Nullable
    public jb1<?, Float> m;

    @Nullable
    public jb1<?, Float> n;

    public etn(he0 he0Var) {
        this.f = he0Var.c() == null ? null : he0Var.c().a();
        this.g = he0Var.f() == null ? null : he0Var.f().a();
        this.h = he0Var.h() == null ? null : he0Var.h().a();
        this.i = he0Var.g() == null ? null : he0Var.g().a();
        ry7 ry7Var = he0Var.i() == null ? null : (ry7) he0Var.i().a();
        this.k = ry7Var;
        if (ry7Var != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        this.l = he0Var.j() == null ? null : (ry7) he0Var.j().a();
        if (he0Var.e() != null) {
            this.j = he0Var.e().a();
        }
        if (he0Var.k() != null) {
            this.m = he0Var.k().a();
        } else {
            this.m = null;
        }
        if (he0Var.d() != null) {
            this.n = he0Var.d().a();
        } else {
            this.n = null;
        }
    }

    public void a(com.oplus.anim.model.layer.a aVar) {
        aVar.i(this.j);
        aVar.i(this.m);
        aVar.i(this.n);
        aVar.i(this.f);
        aVar.i(this.g);
        aVar.i(this.h);
        aVar.i(this.i);
        aVar.i(this.k);
        aVar.i(this.l);
    }

    public void b(jb1.b bVar) {
        jb1<Integer, Integer> jb1Var = this.j;
        if (jb1Var != null) {
            jb1Var.a(bVar);
        }
        jb1<?, Float> jb1Var2 = this.m;
        if (jb1Var2 != null) {
            jb1Var2.a(bVar);
        }
        jb1<?, Float> jb1Var3 = this.n;
        if (jb1Var3 != null) {
            jb1Var3.a(bVar);
        }
        jb1<PointF, PointF> jb1Var4 = this.f;
        if (jb1Var4 != null) {
            jb1Var4.a(bVar);
        }
        jb1<?, PointF> jb1Var5 = this.g;
        if (jb1Var5 != null) {
            jb1Var5.a(bVar);
        }
        jb1<oph, oph> jb1Var6 = this.h;
        if (jb1Var6 != null) {
            jb1Var6.a(bVar);
        }
        jb1<Float, Float> jb1Var7 = this.i;
        if (jb1Var7 != null) {
            jb1Var7.a(bVar);
        }
        ry7 ry7Var = this.k;
        if (ry7Var != null) {
            ry7Var.a(bVar);
        }
        ry7 ry7Var2 = this.l;
        if (ry7Var2 != null) {
            ry7Var2.a(bVar);
        }
    }

    public <T> boolean c(T t, @Nullable uu6<T> uu6Var) {
        if (t == tt6.f) {
            jb1<PointF, PointF> jb1Var = this.f;
            if (jb1Var == null) {
                this.f = new rao(uu6Var, new PointF());
                return true;
            }
            jb1Var.n(uu6Var);
            return true;
        }
        if (t == tt6.g) {
            jb1<?, PointF> jb1Var2 = this.g;
            if (jb1Var2 == null) {
                this.g = new rao(uu6Var, new PointF());
                return true;
            }
            jb1Var2.n(uu6Var);
            return true;
        }
        if (t == tt6.h) {
            jb1<?, PointF> jb1Var3 = this.g;
            if (jb1Var3 instanceof xuj) {
                ((xuj) jb1Var3).r(uu6Var);
                return true;
            }
        }
        if (t == tt6.i) {
            jb1<?, PointF> jb1Var4 = this.g;
            if (jb1Var4 instanceof xuj) {
                ((xuj) jb1Var4).s(uu6Var);
                return true;
            }
        }
        if (t == tt6.o) {
            jb1<oph, oph> jb1Var5 = this.h;
            if (jb1Var5 == null) {
                this.h = new rao(uu6Var, new oph());
                return true;
            }
            jb1Var5.n(uu6Var);
            return true;
        }
        if (t == tt6.p) {
            jb1<Float, Float> jb1Var6 = this.i;
            if (jb1Var6 == null) {
                this.i = new rao(uu6Var, Float.valueOf(0.0f));
                return true;
            }
            jb1Var6.n(uu6Var);
            return true;
        }
        if (t == tt6.c) {
            jb1<Integer, Integer> jb1Var7 = this.j;
            if (jb1Var7 == null) {
                this.j = new rao(uu6Var, 100);
                return true;
            }
            jb1Var7.n(uu6Var);
            return true;
        }
        if (t == tt6.C) {
            jb1<?, Float> jb1Var8 = this.m;
            if (jb1Var8 == null) {
                this.m = new rao(uu6Var, Float.valueOf(100.0f));
                return true;
            }
            jb1Var8.n(uu6Var);
            return true;
        }
        if (t == tt6.D) {
            jb1<?, Float> jb1Var9 = this.n;
            if (jb1Var9 == null) {
                this.n = new rao(uu6Var, Float.valueOf(100.0f));
                return true;
            }
            jb1Var9.n(uu6Var);
            return true;
        }
        if (t == tt6.q) {
            if (this.k == null) {
                this.k = new ry7(Collections.singletonList(new gla(Float.valueOf(0.0f))));
            }
            this.k.n(uu6Var);
            return true;
        }
        if (t != tt6.r) {
            return false;
        }
        if (this.l == null) {
            this.l = new ry7(Collections.singletonList(new gla(Float.valueOf(0.0f))));
        }
        this.l.n(uu6Var);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    @Nullable
    public jb1<?, Float> e() {
        return this.n;
    }

    public Matrix f() {
        PointF pointFH;
        PointF pointFH2;
        this.a.reset();
        jb1<?, PointF> jb1Var = this.g;
        if (jb1Var != null && (pointFH2 = jb1Var.h()) != null) {
            float f = pointFH2.x;
            if (f != 0.0f || pointFH2.y != 0.0f) {
                this.a.preTranslate(f, pointFH2.y);
            }
        }
        jb1<Float, Float> jb1Var2 = this.i;
        if (jb1Var2 != null) {
            float fFloatValue = jb1Var2 instanceof rao ? jb1Var2.h().floatValue() : ((ry7) jb1Var2).p();
            if (fFloatValue != 0.0f) {
                this.a.preRotate(fFloatValue);
            }
        }
        if (this.k != null) {
            float fCos = this.l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.p()) + 90.0f));
            float fSin = this.l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.p()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f2 = -fSin;
            fArr[3] = f2;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.b.setValues(fArr);
            d();
            float[] fArr2 = this.e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.c.setValues(fArr2);
            d();
            float[] fArr3 = this.e;
            fArr3[0] = fCos;
            fArr3[1] = f2;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.d.setValues(fArr3);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            this.a.preConcat(this.d);
        }
        jb1<oph, oph> jb1Var3 = this.h;
        if (jb1Var3 != null) {
            oph ophVarH = jb1Var3.h();
            if (ophVarH.b() != 1.0f || ophVarH.c() != 1.0f) {
                this.a.preScale(ophVarH.b(), ophVarH.c());
            }
        }
        jb1<PointF, PointF> jb1Var4 = this.f;
        if (jb1Var4 != null && (pointFH = jb1Var4.h()) != null) {
            float f3 = pointFH.x;
            if (f3 != 0.0f || pointFH.y != 0.0f) {
                this.a.preTranslate(-f3, -pointFH.y);
            }
        }
        return this.a;
    }

    public Matrix g(float f) {
        jb1<?, PointF> jb1Var = this.g;
        PointF pointFH = jb1Var == null ? null : jb1Var.h();
        jb1<oph, oph> jb1Var2 = this.h;
        oph ophVarH = jb1Var2 == null ? null : jb1Var2.h();
        this.a.reset();
        if (pointFH != null) {
            this.a.preTranslate(pointFH.x * f, pointFH.y * f);
        }
        if (ophVarH != null) {
            double d = f;
            this.a.preScale((float) Math.pow(ophVarH.b(), d), (float) Math.pow(ophVarH.c(), d));
        }
        jb1<Float, Float> jb1Var3 = this.i;
        if (jb1Var3 != null) {
            float fFloatValue = jb1Var3.h().floatValue();
            jb1<PointF, PointF> jb1Var4 = this.f;
            PointF pointFH2 = jb1Var4 != null ? jb1Var4.h() : null;
            this.a.preRotate(fFloatValue * f, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.a;
    }

    @Nullable
    public jb1<?, Integer> h() {
        return this.j;
    }

    @Nullable
    public jb1<?, Float> i() {
        return this.m;
    }

    public void j(float f) {
        jb1<Integer, Integer> jb1Var = this.j;
        if (jb1Var != null) {
            jb1Var.m(f);
        }
        jb1<?, Float> jb1Var2 = this.m;
        if (jb1Var2 != null) {
            jb1Var2.m(f);
        }
        jb1<?, Float> jb1Var3 = this.n;
        if (jb1Var3 != null) {
            jb1Var3.m(f);
        }
        jb1<PointF, PointF> jb1Var4 = this.f;
        if (jb1Var4 != null) {
            jb1Var4.m(f);
        }
        jb1<?, PointF> jb1Var5 = this.g;
        if (jb1Var5 != null) {
            jb1Var5.m(f);
        }
        jb1<oph, oph> jb1Var6 = this.h;
        if (jb1Var6 != null) {
            jb1Var6.m(f);
        }
        jb1<Float, Float> jb1Var7 = this.i;
        if (jb1Var7 != null) {
            jb1Var7.m(f);
        }
        ry7 ry7Var = this.k;
        if (ry7Var != null) {
            ry7Var.m(f);
        }
        ry7 ry7Var2 = this.l;
        if (ry7Var2 != null) {
            ry7Var2.m(f);
        }
    }
}
