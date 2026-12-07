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
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class cj8 implements il6, ib1.b, bla {

    @NonNull
    public final String a;
    public final boolean b;
    public final com.airbnb.lottie.model.layer.a c;
    public final LongSparseArray<LinearGradient> d = new LongSparseArray<>();
    public final LongSparseArray<RadialGradient> e = new LongSparseArray<>();
    public final Path f;
    public final Paint g;
    public final RectF h;
    public final List<mae> i;
    public final GradientType j;
    public final ib1<ui8, ui8> k;
    public final ib1<Integer, Integer> l;
    public final ib1<PointF, PointF> m;
    public final ib1<PointF, PointF> n;

    @Nullable
    public ib1<ColorFilter, ColorFilter> o;

    @Nullable
    public sao p;
    public final LottieDrawable q;
    public final int r;

    @Nullable
    public ib1<Float, Float> s;
    public float t;

    @Nullable
    public vl6 u;

    public cj8(LottieDrawable lottieDrawable, x3b x3bVar, com.airbnb.lottie.model.layer.a aVar, aj8 aj8Var) {
        Path path = new Path();
        this.f = path;
        this.g = new upa(1);
        this.h = new RectF();
        this.i = new ArrayList();
        this.t = 0.0f;
        this.c = aVar;
        this.a = aj8Var.f();
        this.b = aj8Var.i();
        this.q = lottieDrawable;
        this.j = aj8Var.e();
        path.setFillType(aj8Var.c());
        this.r = (int) (x3bVar.d() / 32.0f);
        ib1<ui8, ui8> ib1VarA = aj8Var.d().a();
        this.k = ib1VarA;
        ib1VarA.a(this);
        aVar.i(ib1VarA);
        ib1<Integer, Integer> ib1VarA2 = aj8Var.g().a();
        this.l = ib1VarA2;
        ib1VarA2.a(this);
        aVar.i(ib1VarA2);
        ib1<PointF, PointF> ib1VarA3 = aj8Var.h().a();
        this.m = ib1VarA3;
        ib1VarA3.a(this);
        aVar.i(ib1VarA3);
        ib1<PointF, PointF> ib1VarA4 = aj8Var.b().a();
        this.n = ib1VarA4;
        ib1VarA4.a(this);
        aVar.i(ib1VarA4);
        if (aVar.w() != null) {
            sy7 sy7VarA = aVar.w().a().a();
            this.s = sy7VarA;
            sy7VarA.a(this);
            aVar.i(this.s);
        }
        if (aVar.y() != null) {
            this.u = new vl6(this, aVar, aVar.y());
        }
    }

    private int[] b(int[] iArr) {
        sao saoVar = this.p;
        if (saoVar != null) {
            Integer[] numArr = (Integer[]) saoVar.h();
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
        ui8 ui8VarH = this.k.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, b(ui8VarH.d()), ui8VarH.e(), Shader.TileMode.CLAMP);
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
        ui8 ui8VarH = this.k.h();
        int[] iArrB = b(ui8VarH.d());
        float[] fArrE = ui8VarH.e();
        float f = pointFH.x;
        float f2 = pointFH.y;
        float fHypot = (float) Math.hypot(pointFH2.x - f, pointFH2.y - f2);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f, f2, fHypot, iArrB, fArrE, Shader.TileMode.CLAMP);
        this.e.put(jI, radialGradient2);
        return radialGradient2;
    }

    @Override // com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.f.reset();
        for (int i = 0; i < this.i.size(); i++) {
            this.f.addPath(this.i.get(i).getPath(), matrix);
        }
        this.f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.oplus.aiunit.vision.il6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.b) {
            return;
        }
        if (vma.g()) {
            vma.b("GradientFillContent#draw");
        }
        this.f.reset();
        for (int i2 = 0; i2 < this.i.size(); i2++) {
            this.f.addPath(this.i.get(i2).getPath(), matrix);
        }
        this.f.computeBounds(this.h, false);
        Shader shaderJ = this.j == GradientType.LINEAR ? j() : k();
        shaderJ.setLocalMatrix(matrix);
        this.g.setShader(shaderJ);
        ib1<ColorFilter, ColorFilter> ib1Var = this.o;
        if (ib1Var != null) {
            this.g.setColorFilter(ib1Var.h());
        }
        ib1<Float, Float> ib1Var2 = this.s;
        if (ib1Var2 != null) {
            float fFloatValue = ib1Var2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.g.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                this.g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        int iIntValue = (int) ((((i / 255.0f) * this.l.h().intValue()) / 100.0f) * 255.0f);
        this.g.setAlpha(fac.c(iIntValue, 0, 255));
        vl6 vl6Var = this.u;
        if (vl6Var != null) {
            vl6Var.a(this.g, matrix, t9o.l(i, iIntValue));
        }
        canvas.drawPath(this.f, this.g);
        if (vma.g()) {
            vma.c("GradientFillContent#draw");
        }
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        this.q.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
        for (int i = 0; i < list2.size(); i++) {
            s54 s54Var = list2.get(i);
            if (s54Var instanceof mae) {
                this.i.add((mae) s54Var);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        fac.k(xkaVar, i, list, xkaVar2, this);
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        vl6 vl6Var;
        vl6 vl6Var2;
        vl6 vl6Var3;
        vl6 vl6Var4;
        vl6 vl6Var5;
        if (t == p5b.d) {
            this.l.o(y5bVar);
            return;
        }
        if (t == p5b.K) {
            ib1<ColorFilter, ColorFilter> ib1Var = this.o;
            if (ib1Var != null) {
                this.c.G(ib1Var);
            }
            if (y5bVar == null) {
                this.o = null;
                return;
            }
            sao saoVar = new sao(y5bVar);
            this.o = saoVar;
            saoVar.a(this);
            this.c.i(this.o);
            return;
        }
        if (t == p5b.L) {
            sao saoVar2 = this.p;
            if (saoVar2 != null) {
                this.c.G(saoVar2);
            }
            if (y5bVar == null) {
                this.p = null;
                return;
            }
            this.d.clear();
            this.e.clear();
            sao saoVar3 = new sao(y5bVar);
            this.p = saoVar3;
            saoVar3.a(this);
            this.c.i(this.p);
            return;
        }
        if (t == p5b.j) {
            ib1<Float, Float> ib1Var2 = this.s;
            if (ib1Var2 != null) {
                ib1Var2.o(y5bVar);
                return;
            }
            sao saoVar4 = new sao(y5bVar);
            this.s = saoVar4;
            saoVar4.a(this);
            this.c.i(this.s);
            return;
        }
        if (t == p5b.e && (vl6Var5 = this.u) != null) {
            vl6Var5.b(y5bVar);
            return;
        }
        if (t == p5b.G && (vl6Var4 = this.u) != null) {
            vl6Var4.f(y5bVar);
            return;
        }
        if (t == p5b.H && (vl6Var3 = this.u) != null) {
            vl6Var3.c(y5bVar);
            return;
        }
        if (t == p5b.I && (vl6Var2 = this.u) != null) {
            vl6Var2.e(y5bVar);
        } else {
            if (t != p5b.J || (vl6Var = this.u) == null) {
                return;
            }
            vl6Var.g(y5bVar);
        }
    }
}
