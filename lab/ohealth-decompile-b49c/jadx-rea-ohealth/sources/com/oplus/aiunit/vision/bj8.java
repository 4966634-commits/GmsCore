package com.oplus.aiunit.vision;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class bj8 implements hl6, jb1.b, ala {

    @NonNull
    public final String a;
    public final boolean b;
    public final com.oplus.anim.model.layer.a c;
    public final LongSparseArray<LinearGradient> d = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> e = new LongSparseArray<>();
    public final Path f;
    public final Paint g;
    public final RectF h;
    public final List<lae> i;
    public final GradientType j;
    public final jb1<ti8, ti8> k;
    public final jb1<Integer, Integer> l;
    public final jb1<PointF, PointF> m;
    public final jb1<PointF, PointF> n;

    @Nullable
    public jb1<ColorFilter, ColorFilter> o;

    @Nullable
    public rao p;
    public final EffectiveAnimationDrawable q;
    public final int r;

    @Nullable
    public jb1<Float, Float> s;
    public float t;

    @Nullable
    public ul6 u;

    public bj8(EffectiveAnimationDrawable effectiveAnimationDrawable, et6 et6Var, com.oplus.anim.model.layer.a aVar, zi8 zi8Var) {
        Path path = new Path();
        this.f = path;
        this.g = new tpa(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = aVar;
        this.a = zi8Var.f();
        this.b = zi8Var.i();
        this.q = effectiveAnimationDrawable;
        this.j = zi8Var.e();
        path.setFillType(zi8Var.c());
        this.r = (int) (et6Var.d() / 32.0f);
        jb1<ti8, ti8> jb1VarA = zi8Var.d().a();
        this.k = jb1VarA;
        jb1VarA.a(this);
        aVar.i(jb1VarA);
        jb1<Integer, Integer> jb1VarA2 = zi8Var.g().a();
        this.l = jb1VarA2;
        jb1VarA2.a(this);
        aVar.i(jb1VarA2);
        jb1<PointF, PointF> jb1VarA3 = zi8Var.h().a();
        this.m = jb1VarA3;
        jb1VarA3.a(this);
        aVar.i(jb1VarA3);
        jb1<PointF, PointF> jb1VarA4 = zi8Var.b().a();
        this.n = jb1VarA4;
        jb1VarA4.a(this);
        aVar.i(jb1VarA4);
        if (aVar.v() != null) {
            jb1<Float, Float> jb1VarA5 = aVar.v().a().a();
            this.s = jb1VarA5;
            jb1VarA5.a(this);
            aVar.i(this.s);
        }
        if (aVar.x() != null) {
            this.u = new ul6(this, aVar, aVar.x());
        }
    }

    private int[] b(int[] iArr) {
        rao raoVar = this.p;
        if (raoVar != null) {
            Integer[] numArr = (Integer[]) raoVar.h();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    private int i() {
        int iRound = Math.round(this.m.f() * this.r);
        int iRound2 = Math.round(this.n.f() * this.r);
        int iRound3 = Math.round(this.k.f() * this.r);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient j() {
        long jI = i();
        LinearGradient linearGradient = this.d.get(jI);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.m.h();
        PointF pointFH2 = this.n.h();
        ti8 ti8VarH = this.k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, b(ti8VarH.c()), ti8VarH.d(), Shader.TileMode.CLAMP);
        this.d.put(jI, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient k() {
        long jI = i();
        RadialGradient radialGradient = this.e.get(jI);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.m.h();
        PointF pointFH2 = this.n.h();
        ti8 ti8VarH = this.k.h();
        int[] iArrB = b(ti8VarH.c());
        float[] fArrD = ti8VarH.d();
        float f = pointFH.x;
        float f2 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f, pointFH2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrB, fArrD, Shader.TileMode.CLAMP);
        this.e.put(jI, radialGradient2);
        return radialGradient2;
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(this.i.get(i).getPath(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.b) {
            return;
        }
        ima.a("GradientFillContent#draw");
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(this.i.get(i2).getPath(), matrix);
        }
        this.f.computeBounds(this.h, false);
        Shader shaderJ = this.j == GradientType.LINEAR ? j() : k();
        shaderJ.setLocalMatrix(matrix);
        this.g.setShader(shaderJ);
        jb1<ColorFilter, ColorFilter> jb1Var = this.o;
        if (jb1Var != null) {
            this.g.setColorFilter(jb1Var.h());
        }
        jb1<Float, Float> jb1Var2 = this.s;
        if (jb1Var2 != null) {
            float fFloatValue = jb1Var2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.g.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                this.g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        ul6 ul6Var = this.u;
        if (ul6Var != null) {
            ul6Var.a(this.g);
        }
        this.g.setAlpha(eac.c((int) ((((i / 255.0f) * this.l.h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f, this.g);
        ima.b("GradientFillContent#draw");
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        this.q.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
        for (int i = 0; i < list2.size(); i++) {
            r54 r54Var = list2.get(i);
            if (r54Var instanceof lae) {
                this.i.add((lae) r54Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        ul6 ul6Var;
        ul6 ul6Var2;
        ul6 ul6Var3;
        ul6 ul6Var4;
        ul6 ul6Var5;
        if (t == tt6.d) {
            this.l.n(uu6Var);
            return;
        }
        if (t == tt6.K) {
            jb1<ColorFilter, ColorFilter> jb1Var = this.o;
            if (jb1Var != null) {
                this.c.F(jb1Var);
            }
            if (uu6Var == null) {
                this.o = null;
                return;
            }
            rao raoVar = new rao(uu6Var);
            this.o = raoVar;
            raoVar.a(this);
            this.c.i(this.o);
            return;
        }
        if (t == tt6.L) {
            rao raoVar2 = this.p;
            if (raoVar2 != null) {
                this.c.F(raoVar2);
            }
            if (uu6Var == null) {
                this.p = null;
                return;
            }
            this.d.clear();
            this.e.clear();
            rao raoVar3 = new rao(uu6Var);
            this.p = raoVar3;
            raoVar3.a(this);
            this.c.i(this.p);
            return;
        }
        if (t == tt6.j) {
            jb1<Float, Float> jb1Var2 = this.s;
            if (jb1Var2 != null) {
                jb1Var2.n(uu6Var);
                return;
            }
            rao raoVar4 = new rao(uu6Var);
            this.s = raoVar4;
            raoVar4.a(this);
            this.c.i(this.s);
            return;
        }
        if (t == tt6.e && (ul6Var5 = this.u) != null) {
            ul6Var5.b(uu6Var);
            return;
        }
        if (t == tt6.G && (ul6Var4 = this.u) != null) {
            ul6Var4.f(uu6Var);
            return;
        }
        if (t == tt6.H && (ul6Var3 = this.u) != null) {
            ul6Var3.c(uu6Var);
            return;
        }
        if (t == tt6.I && (ul6Var2 = this.u) != null) {
            ul6Var2.e(uu6Var);
        } else {
            if (t != tt6.J || (ul6Var = this.u) == null) {
                return;
            }
            ul6Var.g(uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        eac.k(wkaVar, i, list, wkaVar2, this);
    }
}
