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
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class af1 implements ib1.b, bla, il6 {
    public final LottieDrawable e;
    public final com.airbnb.lottie.model.layer.a f;
    public final float[] h;
    public final Paint i;
    public final ib1<?, Float> j;
    public final ib1<?, Integer> k;
    public final List<ib1<?, Float>> l;

    @Nullable
    public final ib1<?, Float> m;

    @Nullable
    public ib1<ColorFilter, ColorFilter> n;

    @Nullable
    public ib1<Float, Float> o;
    public float p;

    @Nullable
    public vl6 q;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final List<b> g = new ArrayList();

    public static final class b {
        public final List<mae> a;

        @Nullable
        public final awn b;

        public b(@Nullable awn awnVar) {
            this.a = new ArrayList();
            this.b = awnVar;
        }
    }

    public af1(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, Paint.Cap cap, Paint.Join join, float f, md0 md0Var, id0 id0Var, List<id0> list, id0 id0Var2) {
        upa upaVar = new upa(1);
        this.i = upaVar;
        this.p = 0.0f;
        this.e = lottieDrawable;
        this.f = aVar;
        upaVar.setStyle(Paint.Style.STROKE);
        upaVar.setStrokeCap(cap);
        upaVar.setStrokeJoin(join);
        upaVar.setStrokeMiter(f);
        this.k = md0Var.a();
        this.j = id0Var.a();
        if (id0Var2 == null) {
            this.m = null;
        } else {
            this.m = id0Var2.a();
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
        ib1<?, Float> ib1Var = this.m;
        if (ib1Var != null) {
            aVar.i(ib1Var);
        }
        this.k.a(this);
        this.j.a(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.l.get(i3).a(this);
        }
        ib1<?, Float> ib1Var2 = this.m;
        if (ib1Var2 != null) {
            ib1Var2.a(this);
        }
        if (aVar.w() != null) {
            sy7 sy7VarA = aVar.w().a().a();
            this.o = sy7VarA;
            sy7VarA.a(this);
            aVar.i(this.o);
        }
        if (aVar.y() != null) {
            this.q = new vl6(this, aVar, aVar.y());
        }
    }

    @Override // com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        if (vma.g()) {
            vma.b("StrokeContent#getBounds");
        }
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            b bVar = this.g.get(i);
            for (int i2 = 0; i2 < bVar.a.size(); i2++) {
                this.b.addPath(((mae) bVar.a.get(i2)).getPath(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float fQ = ((sy7) this.j).q();
        RectF rectF2 = this.d;
        float f = fQ / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (vma.g()) {
            vma.c("StrokeContent#getBounds");
        }
    }

    public final void b(Matrix matrix) {
        if (vma.g()) {
            vma.b("StrokeContent#applyDashPattern");
        }
        if (this.l.isEmpty()) {
            if (vma.g()) {
                vma.c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        float fG = t9o.g(matrix);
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
            fArr3[i] = fArr3[i] * fG;
        }
        ib1<?, Float> ib1Var = this.m;
        this.i.setPathEffect(new DashPathEffect(this.h, ib1Var == null ? 0.0f : fG * ib1Var.h().floatValue()));
        if (vma.g()) {
            vma.c("StrokeContent#applyDashPattern");
        }
    }

    @Override // com.oplus.aiunit.vision.il6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (vma.g()) {
            vma.b("StrokeContent#draw");
        }
        if (t9o.h(matrix)) {
            if (vma.g()) {
                vma.c("StrokeContent#draw");
                return;
            }
            return;
        }
        int iQ = (int) ((((i / 255.0f) * ((mda) this.k).q()) / 100.0f) * 255.0f);
        this.i.setAlpha(fac.c(iQ, 0, 255));
        this.i.setStrokeWidth(((sy7) this.j).q() * t9o.g(matrix));
        if (this.i.getStrokeWidth() <= 0.0f) {
            if (vma.g()) {
                vma.c("StrokeContent#draw");
                return;
            }
            return;
        }
        b(matrix);
        ib1<ColorFilter, ColorFilter> ib1Var = this.n;
        if (ib1Var != null) {
            this.i.setColorFilter(ib1Var.h());
        }
        ib1<Float, Float> ib1Var2 = this.o;
        if (ib1Var2 != null) {
            float fFloatValue = ib1Var2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.i.setMaskFilter(null);
            } else if (fFloatValue != this.p) {
                this.i.setMaskFilter(this.f.x(fFloatValue));
            }
            this.p = fFloatValue;
        }
        vl6 vl6Var = this.q;
        if (vl6Var != null) {
            vl6Var.a(this.i, matrix, t9o.l(i, iQ));
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            b bVar = this.g.get(i2);
            if (bVar.b != null) {
                i(canvas, bVar, matrix);
            } else {
                if (vma.g()) {
                    vma.b("StrokeContent#buildPath");
                }
                this.b.reset();
                for (int size = bVar.a.size() - 1; size >= 0; size--) {
                    this.b.addPath(((mae) bVar.a.get(size)).getPath(), matrix);
                }
                if (vma.g()) {
                    vma.c("StrokeContent#buildPath");
                    vma.b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.b, this.i);
                if (vma.g()) {
                    vma.c("StrokeContent#drawPath");
                }
            }
        }
        if (vma.g()) {
            vma.c("StrokeContent#draw");
        }
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        this.e.invalidateSelf();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    @Override // com.oplus.aiunit.vision.s54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<s54> list, List<s54> list2) {
        awn awnVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            s54 s54Var = list.get(size);
            if (s54Var instanceof awn) {
                awn awnVar2 = (awn) s54Var;
                if (awnVar2.j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    awnVar = awnVar2;
                }
            }
        }
        if (awnVar != null) {
            awnVar.b(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            s54 s54Var2 = list2.get(size2);
            if (s54Var2 instanceof awn) {
                awn awnVar3 = (awn) s54Var2;
                if (awnVar3.j() == ShapeTrimPath.Type.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.g.add(bVar);
                    }
                    bVar = new b(awnVar3);
                    awnVar3.b(this);
                } else if (s54Var2 instanceof mae) {
                    if (bVar == null) {
                        bVar = new b(awnVar);
                    }
                    bVar.a.add((mae) s54Var2);
                }
            }
        }
        if (bVar != null) {
            this.g.add(bVar);
        }
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        fac.k(xkaVar, i, list, xkaVar2, this);
    }

    @Override // com.oplus.aiunit.vision.zka
    @CallSuper
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        vl6 vl6Var;
        vl6 vl6Var2;
        vl6 vl6Var3;
        vl6 vl6Var4;
        vl6 vl6Var5;
        if (t == p5b.d) {
            this.k.o(y5bVar);
            return;
        }
        if (t == p5b.s) {
            this.j.o(y5bVar);
            return;
        }
        if (t == p5b.K) {
            ib1<ColorFilter, ColorFilter> ib1Var = this.n;
            if (ib1Var != null) {
                this.f.G(ib1Var);
            }
            if (y5bVar == null) {
                this.n = null;
                return;
            }
            sao saoVar = new sao(y5bVar);
            this.n = saoVar;
            saoVar.a(this);
            this.f.i(this.n);
            return;
        }
        if (t == p5b.j) {
            ib1<Float, Float> ib1Var2 = this.o;
            if (ib1Var2 != null) {
                ib1Var2.o(y5bVar);
                return;
            }
            sao saoVar2 = new sao(y5bVar);
            this.o = saoVar2;
            saoVar2.a(this);
            this.f.i(this.o);
            return;
        }
        if (t == p5b.e && (vl6Var5 = this.q) != null) {
            vl6Var5.b(y5bVar);
            return;
        }
        if (t == p5b.G && (vl6Var4 = this.q) != null) {
            vl6Var4.f(y5bVar);
            return;
        }
        if (t == p5b.H && (vl6Var3 = this.q) != null) {
            vl6Var3.c(y5bVar);
            return;
        }
        if (t == p5b.I && (vl6Var2 = this.q) != null) {
            vl6Var2.e(y5bVar);
        } else {
            if (t != p5b.J || (vl6Var = this.q) == null) {
                return;
            }
            vl6Var.g(y5bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(Canvas canvas, b bVar, Matrix matrix) {
        if (vma.g()) {
            vma.b("StrokeContent#applyTrimPath");
        }
        if (bVar.b == null) {
            if (vma.g()) {
                vma.c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.b.reset();
        for (int size = bVar.a.size() - 1; size >= 0; size--) {
            this.b.addPath(((mae) bVar.a.get(size)).getPath(), matrix);
        }
        float fFloatValue = bVar.b.i().h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.b.f().h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.b.h().h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.b, this.i);
            if (vma.g()) {
                vma.c("StrokeContent#applyTrimPath");
                return;
            }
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
            this.c.set(((mae) bVar.a.get(size2)).getPath());
            this.c.transform(matrix);
            this.a.setPath(this.c, false);
            float length2 = this.a.getLength();
            if (fMin > length) {
                float f4 = fMin - length;
                if (f4 >= f3 + length2 || f3 >= f4) {
                    float f5 = f3 + length2;
                    if (f5 >= f2 && f3 <= fMin) {
                        if (f5 > fMin || f2 >= f3) {
                            t9o.a(this.c, f2 < f3 ? 0.0f : (f2 - f3) / length2, fMin > f5 ? 1.0f : (fMin - f3) / length2, 0.0f);
                            canvas.drawPath(this.c, this.i);
                        } else {
                            canvas.drawPath(this.c, this.i);
                        }
                    }
                } else {
                    t9o.a(this.c, f2 > length ? (f2 - length) / length2 : 0.0f, Math.min(f4 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.c, this.i);
                }
            }
            f3 += length2;
        }
        if (vma.g()) {
            vma.c("StrokeContent#applyTrimPath");
        }
    }
}
