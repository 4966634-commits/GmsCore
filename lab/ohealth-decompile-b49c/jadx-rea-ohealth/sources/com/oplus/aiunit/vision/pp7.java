package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieDrawable;
import com.oplus.aiunit.vision.ib1;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class pp7 implements il6, ib1.b, bla {
    public final Path a;
    public final Paint b;
    public final com.airbnb.lottie.model.layer.a c;
    public final String d;
    public final boolean e;
    public final List<mae> f;
    public final ib1<Integer, Integer> g;
    public final ib1<Integer, Integer> h;

    @Nullable
    public ib1<ColorFilter, ColorFilter> i;
    public final LottieDrawable j;

    @Nullable
    public ib1<Float, Float> k;
    public float l;

    @Nullable
    public vl6 m;

    public pp7(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, w8i w8iVar) {
        Path path = new Path();
        this.a = path;
        this.b = new upa(1);
        this.f = new ArrayList();
        this.c = aVar;
        this.d = w8iVar.d();
        this.e = w8iVar.f();
        this.j = lottieDrawable;
        if (aVar.w() != null) {
            sy7 sy7VarA = aVar.w().a().a();
            this.k = sy7VarA;
            sy7VarA.a(this);
            aVar.i(this.k);
        }
        if (aVar.y() != null) {
            this.m = new vl6(this, aVar, aVar.y());
        }
        if (w8iVar.b() == null || w8iVar.e() == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(w8iVar.c());
        ib1<Integer, Integer> ib1VarA = w8iVar.b().a();
        this.g = ib1VarA;
        ib1VarA.a(this);
        aVar.i(ib1VarA);
        ib1<Integer, Integer> ib1VarA2 = w8iVar.e().a();
        this.h = ib1VarA2;
        ib1VarA2.a(this);
        aVar.i(ib1VarA2);
    }

    @Override // com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(this.f.get(i).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.oplus.aiunit.vision.il6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.e) {
            return;
        }
        if (vma.g()) {
            vma.b("FillContent#draw");
        }
        int iIntValue = (int) ((((i / 255.0f) * this.h.h().intValue()) / 100.0f) * 255.0f);
        this.b.setColor((((tf3) this.g).q() & ViewCompat.MEASURED_SIZE_MASK) | (fac.c(iIntValue, 0, 255) << 24));
        ib1<ColorFilter, ColorFilter> ib1Var = this.i;
        if (ib1Var != null) {
            this.b.setColorFilter(ib1Var.h());
        }
        ib1<Float, Float> ib1Var2 = this.k;
        if (ib1Var2 != null) {
            float fFloatValue = ib1Var2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.b.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                this.b.setMaskFilter(this.c.x(fFloatValue));
            }
            this.l = fFloatValue;
        }
        vl6 vl6Var = this.m;
        if (vl6Var != null) {
            vl6Var.a(this.b, matrix, t9o.l(i, iIntValue));
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.a.addPath(this.f.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        if (vma.g()) {
            vma.c("FillContent#draw");
        }
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        this.j.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
        for (int i = 0; i < list2.size(); i++) {
            s54 s54Var = list2.get(i);
            if (s54Var instanceof mae) {
                this.f.add((mae) s54Var);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        fac.k(xkaVar, i, list, xkaVar2, this);
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        vl6 vl6Var;
        vl6 vl6Var2;
        vl6 vl6Var3;
        vl6 vl6Var4;
        vl6 vl6Var5;
        if (t == p5b.a) {
            this.g.o(y5bVar);
            return;
        }
        if (t == p5b.d) {
            this.h.o(y5bVar);
            return;
        }
        if (t == p5b.K) {
            ib1<ColorFilter, ColorFilter> ib1Var = this.i;
            if (ib1Var != null) {
                this.c.G(ib1Var);
            }
            if (y5bVar == null) {
                this.i = null;
                return;
            }
            sao saoVar = new sao(y5bVar);
            this.i = saoVar;
            saoVar.a(this);
            this.c.i(this.i);
            return;
        }
        if (t == p5b.j) {
            ib1<Float, Float> ib1Var2 = this.k;
            if (ib1Var2 != null) {
                ib1Var2.o(y5bVar);
                return;
            }
            sao saoVar2 = new sao(y5bVar);
            this.k = saoVar2;
            saoVar2.a(this);
            this.c.i(this.k);
            return;
        }
        if (t == p5b.e && (vl6Var5 = this.m) != null) {
            vl6Var5.b(y5bVar);
            return;
        }
        if (t == p5b.G && (vl6Var4 = this.m) != null) {
            vl6Var4.f(y5bVar);
            return;
        }
        if (t == p5b.H && (vl6Var3 = this.m) != null) {
            vl6Var3.c(y5bVar);
            return;
        }
        if (t == p5b.I && (vl6Var2 = this.m) != null) {
            vl6Var2.e(y5bVar);
        } else {
            if (t != p5b.J || (vl6Var = this.m) == null) {
                return;
            }
            vl6Var.g(y5bVar);
        }
    }
}
