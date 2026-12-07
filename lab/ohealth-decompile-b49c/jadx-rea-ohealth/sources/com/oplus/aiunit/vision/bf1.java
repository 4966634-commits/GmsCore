package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class bf1 implements jb1.b, ala, hl6 {
    public final EffectiveAnimationDrawable e;
    public final com.oplus.anim.model.layer.a f;
    public final float[] h;
    public final Paint i;
    public final jb1<?, Float> j;
    public final jb1<?, Integer> k;
    public final List<jb1<?, Float>> l;

    @Nullable
    public final jb1<?, Float> m;

    @Nullable
    public jb1<ColorFilter, ColorFilter> n;

    @Nullable
    public jb1<Float, Float> o;
    public float p;

    @Nullable
    public ul6 q;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final List<b> g = new ArrayList();

    public static final class b {
        public final List<lae> a;

        @Nullable
        public final zvn b;

        public b(@Nullable zvn zvnVar) {
            this.a = new ArrayList();
            this.b = zvnVar;
        }
    }

    public bf1(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f, ld0 ld0Var, hd0 hd0Var, List<hd0> list, hd0 hd0Var2) {
        tpa tpaVar = new tpa(1);
        this.i = tpaVar;
        this.p = 0.0f;
        this.e = effectiveAnimationDrawable;
        this.f = aVar;
        tpaVar.setStyle(Paint.Style.STROKE);
        tpaVar.setStrokeCap(cap);
        tpaVar.setStrokeJoin(join);
        tpaVar.setStrokeMiter(f);
        this.k = ld0Var.a();
        this.j = hd0Var.a();
        if (hd0Var2 == null) {
            this.m = null;
        } else {
            this.m = hd0Var2.a();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).a());
        }
        aVar.i(this.k);
        aVar.i(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            aVar.i(this.l.get(i2));
        }
        jb1<?, Float> jb1Var = this.m;
        if (jb1Var != null) {
            aVar.i(jb1Var);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.l.get(i3).a(this);
        }
        jb1<?, Float> jb1Var2 = this.m;
        if (jb1Var2 != null) {
            jb1Var2.a(this);
        }
        if (aVar.v() != null) {
            jb1<Float, Float> jb1VarA = aVar.v().a().a();
            this.o = jb1VarA;
            jb1VarA.a(this);
            aVar.i(this.o);
        }
        if (aVar.x() != null) {
            this.q = new ul6(this, aVar, aVar.x());
        }
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        ima.a("StrokeContent#getBounds");
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            b bVar = this.g.get(i);
            for (int i2 = 0; i2 < bVar.a.size(); i2++) {
                this.b.addPath(((lae) bVar.a.get(i2)).getPath(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float fP = ((ry7) this.j).p();
        RectF rectF2 = this.d;
        float f = fP / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        ima.b("StrokeContent#getBounds");
    }

    public final void b(Matrix matrix) {
        ima.a("StrokeContent#applyDashPattern");
        if (this.l.isEmpty()) {
            ima.b("StrokeContent#applyDashPattern");
            return;
        }
        float fH = fao.h(matrix);
        for (int i = 0; i < this.l.size(); i++) {
            this.h[i] = this.l.get(i).h().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.h;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.h;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.h;
            fArr3[i] = fArr3[i] * fH;
        }
        jb1<?, Float> jb1Var = this.m;
        this.i.setPathEffect(new DashPathEffect(this.h, jb1Var == null ? 0.0f : fH * jb1Var.h().floatValue()));
        ima.b("StrokeContent#applyDashPattern");
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        ima.a("StrokeContent#draw");
        if (fao.i(matrix)) {
            ima.b("StrokeContent#draw");
            return;
        }
        this.i.setAlpha(eac.c((int) ((((i / 255.0f) * ((lda) this.k).p()) / 100.0f) * 255.0f), 0, 255));
        this.i.setStrokeWidth(((ry7) this.j).p() * fao.h(matrix));
        if (this.i.getStrokeWidth() <= 0.0f) {
            ima.b("StrokeContent#draw");
            return;
        }
        b(matrix);
        jb1<ColorFilter, ColorFilter> jb1Var = this.n;
        if (jb1Var != null) {
            this.i.setColorFilter(jb1Var.h());
        }
        jb1<Float, Float> jb1Var2 = this.o;
        if (jb1Var2 != null) {
            float fFloatValue = jb1Var2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.i.setMaskFilter(null);
            } else if (fFloatValue != this.p) {
                this.i.setMaskFilter(this.f.w(fFloatValue));
            }
            this.p = fFloatValue;
        }
        ul6 ul6Var = this.q;
        if (ul6Var != null) {
            ul6Var.a(this.i);
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            b bVar = this.g.get(i2);
            if (bVar.b != null) {
                i(canvas, bVar, matrix);
            } else {
                ima.a("StrokeContent#buildPath");
                this.b.reset();
                for (int size = bVar.a.size() - 1; size >= 0; size--) {
                    this.b.addPath(((lae) bVar.a.get(size)).getPath(), matrix);
                }
                ima.b("StrokeContent#buildPath");
                ima.a("StrokeContent#drawPath");
                canvas.drawPath(this.b, this.i);
                ima.b("StrokeContent#drawPath");
            }
        }
        ima.b("StrokeContent#draw");
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.oplus.aiunit.vision.r54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<r54> list, List<r54> list2) {
        zvn zvnVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            r54 r54Var = list.get(size);
            if (r54Var instanceof zvn) {
                zvn zvnVar2 = (zvn) r54Var;
                if (zvnVar2.j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    zvnVar = zvnVar2;
                }
            }
        }
        if (zvnVar != null) {
            zvnVar.b(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            r54 r54Var2 = list2.get(size2);
            if (r54Var2 instanceof zvn) {
                zvn zvnVar3 = (zvn) r54Var2;
                if (zvnVar3.j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.g.add(bVar);
                    }
                    bVar = new b(zvnVar3);
                    zvnVar3.b(this);
                } else if (r54Var2 instanceof lae) {
                    if (bVar == null) {
                        bVar = new b(zvnVar);
                    }
                    bVar.a.add((lae) r54Var2);
                }
            }
        }
        if (bVar != null) {
            this.g.add(bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    @CallSuper
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        ul6 ul6Var;
        ul6 ul6Var2;
        ul6 ul6Var3;
        ul6 ul6Var4;
        ul6 ul6Var5;
        if (t == tt6.d) {
            this.k.n(uu6Var);
            return;
        }
        if (t == tt6.s) {
            this.j.n(uu6Var);
            return;
        }
        if (t == tt6.K) {
            jb1<ColorFilter, ColorFilter> jb1Var = this.n;
            if (jb1Var != null) {
                this.f.F(jb1Var);
            }
            if (uu6Var == null) {
                this.n = null;
                return;
            }
            rao raoVar = new rao(uu6Var);
            this.n = raoVar;
            raoVar.a(this);
            this.f.i(this.n);
            return;
        }
        if (t == tt6.j) {
            jb1<Float, Float> jb1Var2 = this.o;
            if (jb1Var2 != null) {
                jb1Var2.n(uu6Var);
                return;
            }
            rao raoVar2 = new rao(uu6Var);
            this.o = raoVar2;
            raoVar2.a(this);
            this.f.i(this.o);
            return;
        }
        if (t == tt6.e && (ul6Var5 = this.q) != null) {
            ul6Var5.b(uu6Var);
            return;
        }
        if (t == tt6.G && (ul6Var4 = this.q) != null) {
            ul6Var4.f(uu6Var);
            return;
        }
        if (t == tt6.H && (ul6Var3 = this.q) != null) {
            ul6Var3.c(uu6Var);
            return;
        }
        if (t == tt6.I && (ul6Var2 = this.q) != null) {
            ul6Var2.e(uu6Var);
        } else {
            if (t != tt6.J || (ul6Var = this.q) == null) {
                return;
            }
            ul6Var.g(uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        eac.k(wkaVar, i, list, wkaVar2, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Canvas canvas, b bVar, Matrix matrix) {
        ima.a("StrokeContent#applyTrimPath");
        if (bVar.b == null) {
            ima.b("StrokeContent#applyTrimPath");
            return;
        }
        this.b.reset();
        for (int size = bVar.a.size() - 1; size >= 0; size--) {
            this.b.addPath(((lae) bVar.a.get(size)).getPath(), matrix);
        }
        float fFloatValue = bVar.b.i().h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.b.g().h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.b.h().h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.b, this.i);
            ima.b("StrokeContent#applyTrimPath");
            return;
        }
        this.a.setPath(this.b, false);
        float length = this.a.getLength();
        while (this.a.nextContour()) {
            length += this.a.getLength();
        }
        float f = fFloatValue3 * length;
        float f2 = (fFloatValue * length) + f;
        float fMin = Math.min((fFloatValue2 * length) + f, (f2 + length) - 1.0f);
        float f3 = 0.0f;
        for (int size2 = bVar.a.size() - 1; size2 >= 0; size2--) {
            this.c.set(((lae) bVar.a.get(size2)).getPath());
            this.c.transform(matrix);
            this.a.setPath(this.c, false);
            float length2 = this.a.getLength();
            if (fMin > length) {
                float f4 = fMin - length;
                if (f4 >= f3 + length2 || f3 >= f4) {
                    float f5 = f3 + length2;
                    if (f5 >= f2 && f3 <= fMin) {
                        if (f5 > fMin || f2 >= f3) {
                            fao.a(this.c, f2 < f3 ? 0.0f : (f2 - f3) / length2, fMin > f5 ? 1.0f : (fMin - f3) / length2, 0.0f);
                            canvas.drawPath(this.c, this.i);
                        } else {
                            canvas.drawPath(this.c, this.i);
                        }
                    }
                } else {
                    fao.a(this.c, f2 > length ? (f2 - length) / length2 : 0.0f, Math.min(f4 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.c, this.i);
                }
            }
            f3 += length2;
        }
        ima.b("StrokeContent#applyTrimPath");
    }
}
