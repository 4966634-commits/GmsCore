package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.ib1;
import java.util.Collections;

/* loaded from: classes9.dex */
public class ftn {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;

    @Nullable
    public ib1<PointF, PointF> f;

    @Nullable
    public ib1<?, PointF> g;

    @Nullable
    public ib1<pph, pph> h;

    @Nullable
    public ib1<Float, Float> i;

    @Nullable
    public ib1<Integer, Integer> j;

    @Nullable
    public sy7 k;

    @Nullable
    public sy7 l;

    @Nullable
    public ib1<?, Float> m;

    @Nullable
    public ib1<?, Float> n;
    public final boolean o;

    public ftn(ie0 ie0Var) {
        this.f = ie0Var.c() == null ? null : ie0Var.c().a();
        this.g = ie0Var.f() == null ? null : ie0Var.f().a();
        this.h = ie0Var.h() == null ? null : ie0Var.h().a();
        this.i = ie0Var.g() == null ? null : ie0Var.g().a();
        this.k = ie0Var.i() == null ? null : ie0Var.i().a();
        this.o = ie0Var.l();
        if (this.k != null) {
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
        this.l = ie0Var.j() == null ? null : ie0Var.j().a();
        if (ie0Var.e() != null) {
            this.j = ie0Var.e().a();
        }
        if (ie0Var.k() != null) {
            this.m = ie0Var.k().a();
        } else {
            this.m = null;
        }
        if (ie0Var.d() != null) {
            this.n = ie0Var.d().a();
        } else {
            this.n = null;
        }
    }

    public void a(com.airbnb.lottie.model.layer.a aVar) {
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

    public void b(ib1.b bVar) {
        ib1<Integer, Integer> ib1Var = this.j;
        if (ib1Var != null) {
            ib1Var.a(bVar);
        }
        ib1<?, Float> ib1Var2 = this.m;
        if (ib1Var2 != null) {
            ib1Var2.a(bVar);
        }
        ib1<?, Float> ib1Var3 = this.n;
        if (ib1Var3 != null) {
            ib1Var3.a(bVar);
        }
        ib1<PointF, PointF> ib1Var4 = this.f;
        if (ib1Var4 != null) {
            ib1Var4.a(bVar);
        }
        ib1<?, PointF> ib1Var5 = this.g;
        if (ib1Var5 != null) {
            ib1Var5.a(bVar);
        }
        ib1<pph, pph> ib1Var6 = this.h;
        if (ib1Var6 != null) {
            ib1Var6.a(bVar);
        }
        ib1<Float, Float> ib1Var7 = this.i;
        if (ib1Var7 != null) {
            ib1Var7.a(bVar);
        }
        sy7 sy7Var = this.k;
        if (sy7Var != null) {
            sy7Var.a(bVar);
        }
        sy7 sy7Var2 = this.l;
        if (sy7Var2 != null) {
            sy7Var2.a(bVar);
        }
    }

    public <T> boolean c(T t, @Nullable y5b<T> y5bVar) {
        if (t == p5b.f) {
            ib1<PointF, PointF> ib1Var = this.f;
            if (ib1Var == null) {
                this.f = new sao(y5bVar, new PointF());
                return true;
            }
            ib1Var.o(y5bVar);
            return true;
        }
        if (t == p5b.g) {
            ib1<?, PointF> ib1Var2 = this.g;
            if (ib1Var2 == null) {
                this.g = new sao(y5bVar, new PointF());
                return true;
            }
            ib1Var2.o(y5bVar);
            return true;
        }
        if (t == p5b.h) {
            ib1<?, PointF> ib1Var3 = this.g;
            if (ib1Var3 instanceof yuj) {
                ((yuj) ib1Var3).s(y5bVar);
                return true;
            }
        }
        if (t == p5b.i) {
            ib1<?, PointF> ib1Var4 = this.g;
            if (ib1Var4 instanceof yuj) {
                ((yuj) ib1Var4).t(y5bVar);
                return true;
            }
        }
        if (t == p5b.o) {
            ib1<pph, pph> ib1Var5 = this.h;
            if (ib1Var5 == null) {
                this.h = new sao(y5bVar, new pph());
                return true;
            }
            ib1Var5.o(y5bVar);
            return true;
        }
        if (t == p5b.p) {
            ib1<Float, Float> ib1Var6 = this.i;
            if (ib1Var6 == null) {
                this.i = new sao(y5bVar, Float.valueOf(0.0f));
                return true;
            }
            ib1Var6.o(y5bVar);
            return true;
        }
        if (t == p5b.c) {
            ib1<Integer, Integer> ib1Var7 = this.j;
            if (ib1Var7 == null) {
                this.j = new sao(y5bVar, 100);
                return true;
            }
            ib1Var7.o(y5bVar);
            return true;
        }
        if (t == p5b.C) {
            ib1<?, Float> ib1Var8 = this.m;
            if (ib1Var8 == null) {
                this.m = new sao(y5bVar, Float.valueOf(100.0f));
                return true;
            }
            ib1Var8.o(y5bVar);
            return true;
        }
        if (t == p5b.D) {
            ib1<?, Float> ib1Var9 = this.n;
            if (ib1Var9 == null) {
                this.n = new sao(y5bVar, Float.valueOf(100.0f));
                return true;
            }
            ib1Var9.o(y5bVar);
            return true;
        }
        if (t == p5b.q) {
            if (this.k == null) {
                this.k = new sy7(Collections.singletonList(new hla(Float.valueOf(0.0f))));
            }
            this.k.o(y5bVar);
            return true;
        }
        if (t != p5b.r) {
            return false;
        }
        if (this.l == null) {
            this.l = new sy7(Collections.singletonList(new hla(Float.valueOf(0.0f))));
        }
        this.l.o(y5bVar);
        return true;
    }

    public final void d() {
        for (int i = 0; i < 9; i++) {
            this.e[i] = 0.0f;
        }
    }

    @Nullable
    public ib1<?, Float> e() {
        return this.n;
    }

    public Matrix f() {
        PointF pointFH;
        pph pphVarH;
        PointF pointFH2;
        this.a.reset();
        ib1<?, PointF> ib1Var = this.g;
        if (ib1Var != null && (pointFH2 = ib1Var.h()) != null) {
            float f = pointFH2.x;
            if (f != 0.0f || pointFH2.y != 0.0f) {
                this.a.preTranslate(f, pointFH2.y);
            }
        }
        if (!this.o) {
            ib1<Float, Float> ib1Var2 = this.i;
            if (ib1Var2 != null) {
                float fFloatValue = ib1Var2 instanceof sao ? ib1Var2.h().floatValue() : ((sy7) ib1Var2).q();
                if (fFloatValue != 0.0f) {
                    this.a.preRotate(fFloatValue);
                }
            }
        } else if (ib1Var != null) {
            float f2 = ib1Var.f();
            PointF pointFH3 = ib1Var.h();
            float f3 = pointFH3.x;
            float f4 = pointFH3.y;
            ib1Var.n(1.0E-4f + f2);
            PointF pointFH4 = ib1Var.h();
            ib1Var.n(f2);
            this.a.preRotate((float) Math.toDegrees(Math.atan2(pointFH4.y - f4, pointFH4.x - f3)));
        }
        if (this.k != null) {
            float fCos = this.l == null ? 0.0f : (float) Math.cos(Math.toRadians((-r3.q()) + 90.0f));
            float fSin = this.l == null ? 1.0f : (float) Math.sin(Math.toRadians((-r5.q()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(r0.q()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f5 = -fSin;
            fArr[3] = f5;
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
            fArr3[1] = f5;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.d.setValues(fArr3);
            this.c.preConcat(this.b);
            this.d.preConcat(this.c);
            this.a.preConcat(this.d);
        }
        ib1<pph, pph> ib1Var3 = this.h;
        if (ib1Var3 != null && (pphVarH = ib1Var3.h()) != null && (pphVarH.b() != 1.0f || pphVarH.c() != 1.0f)) {
            this.a.preScale(pphVarH.b(), pphVarH.c());
        }
        ib1<PointF, PointF> ib1Var4 = this.f;
        if (ib1Var4 != null && (pointFH = ib1Var4.h()) != null) {
            float f6 = pointFH.x;
            if (f6 != 0.0f || pointFH.y != 0.0f) {
                this.a.preTranslate(-f6, -pointFH.y);
            }
        }
        return this.a;
    }

    public Matrix g(float f) {
        ib1<?, PointF> ib1Var = this.g;
        PointF pointFH = ib1Var == null ? null : ib1Var.h();
        ib1<pph, pph> ib1Var2 = this.h;
        pph pphVarH = ib1Var2 == null ? null : ib1Var2.h();
        this.a.reset();
        if (pointFH != null) {
            this.a.preTranslate(pointFH.x * f, pointFH.y * f);
        }
        if (pphVarH != null) {
            double d = f;
            this.a.preScale((float) Math.pow(pphVarH.b(), d), (float) Math.pow(pphVarH.c(), d));
        }
        ib1<Float, Float> ib1Var3 = this.i;
        if (ib1Var3 != null) {
            float fFloatValue = ib1Var3.h().floatValue();
            ib1<PointF, PointF> ib1Var4 = this.f;
            PointF pointFH2 = ib1Var4 != null ? ib1Var4.h() : null;
            this.a.preRotate(fFloatValue * f, pointFH2 == null ? 0.0f : pointFH2.x, pointFH2 != null ? pointFH2.y : 0.0f);
        }
        return this.a;
    }

    @Nullable
    public ib1<?, Integer> h() {
        return this.j;
    }

    @Nullable
    public ib1<?, Float> i() {
        return this.m;
    }

    public void j(float f) {
        ib1<Integer, Integer> ib1Var = this.j;
        if (ib1Var != null) {
            ib1Var.n(f);
        }
        ib1<?, Float> ib1Var2 = this.m;
        if (ib1Var2 != null) {
            ib1Var2.n(f);
        }
        ib1<?, Float> ib1Var3 = this.n;
        if (ib1Var3 != null) {
            ib1Var3.n(f);
        }
        ib1<PointF, PointF> ib1Var4 = this.f;
        if (ib1Var4 != null) {
            ib1Var4.n(f);
        }
        ib1<?, PointF> ib1Var5 = this.g;
        if (ib1Var5 != null) {
            ib1Var5.n(f);
        }
        ib1<pph, pph> ib1Var6 = this.h;
        if (ib1Var6 != null) {
            ib1Var6.n(f);
        }
        ib1<Float, Float> ib1Var7 = this.i;
        if (ib1Var7 != null) {
            ib1Var7.n(f);
        }
        sy7 sy7Var = this.k;
        if (sy7Var != null) {
            sy7Var.n(f);
        }
        sy7 sy7Var2 = this.l;
        if (sy7Var2 != null) {
            sy7Var2.n(f);
        }
    }
}
