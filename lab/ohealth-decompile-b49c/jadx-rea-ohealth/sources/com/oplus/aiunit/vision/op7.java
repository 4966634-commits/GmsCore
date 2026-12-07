package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class op7 implements hl6, jb1.b, ala {
    public final Path a;
    public final Paint b;
    public final com.oplus.anim.model.layer.a c;
    public final String d;
    public final boolean e;
    public final List<lae> f;
    public final jb1<Integer, Integer> g;
    public final jb1<Integer, Integer> h;

    @Nullable
    public jb1<ColorFilter, ColorFilter> i;
    public final EffectiveAnimationDrawable j;

    @Nullable
    public jb1<Float, Float> k;
    public float l;

    @Nullable
    public ul6 m;

    public op7(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, v8i v8iVar) {
        Path path = new Path();
        this.a = path;
        this.b = new tpa(1);
        this.f = new ArrayList();
        this.c = aVar;
        this.d = v8iVar.d();
        this.e = v8iVar.f();
        this.j = effectiveAnimationDrawable;
        if (aVar.v() != null) {
            jb1<Float, Float> jb1VarA = aVar.v().a().a();
            this.k = jb1VarA;
            jb1VarA.a(this);
            aVar.i(this.k);
        }
        if (aVar.x() != null) {
            this.m = new ul6(this, aVar, aVar.x());
        }
        if (v8iVar.b() == null || v8iVar.e() == null) {
            this.g = null;
            this.h = null;
            return;
        }
        path.setFillType(v8iVar.c());
        jb1<Integer, Integer> jb1VarA2 = v8iVar.b().a();
        this.g = jb1VarA2;
        jb1VarA2.a(this);
        aVar.i(jb1VarA2);
        jb1<Integer, Integer> jb1VarA3 = v8iVar.e().a();
        this.h = jb1VarA3;
        jb1VarA3.a(this);
        aVar.i(jb1VarA3);
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.a.reset();
        for (int i = 0; i < this.f.size(); i++) {
            this.a.addPath(this.f.get(i).getPath(), matrix);
        }
        this.a.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    @Override // com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.e) {
            return;
        }
        ima.a("FillContent#draw");
        this.b.setColor((eac.c((int) ((((i / 255.0f) * this.h.h().intValue()) / 100.0f) * 255.0f), 0, 255) << 24) | (((sf3) this.g).p() & ViewCompat.MEASURED_SIZE_MASK));
        jb1<ColorFilter, ColorFilter> jb1Var = this.i;
        if (jb1Var != null) {
            this.b.setColorFilter(jb1Var.h());
        }
        jb1<Float, Float> jb1Var2 = this.k;
        if (jb1Var2 != null) {
            float fFloatValue = jb1Var2.h().floatValue();
            if (fFloatValue == 0.0f) {
                this.b.setMaskFilter(null);
            } else if (fFloatValue != this.l) {
                this.b.setMaskFilter(this.c.w(fFloatValue));
            }
            this.l = fFloatValue;
        }
        ul6 ul6Var = this.m;
        if (ul6Var != null) {
            ul6Var.a(this.b);
        }
        this.a.reset();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            this.a.addPath(this.f.get(i2).getPath(), matrix);
        }
        canvas.drawPath(this.a, this.b);
        ima.b("FillContent#draw");
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        this.j.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
        for (int i = 0; i < list2.size(); i++) {
            r54 r54Var = list2.get(i);
            if (r54Var instanceof lae) {
                this.f.add((lae) r54Var);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        ul6 ul6Var;
        ul6 ul6Var2;
        ul6 ul6Var3;
        ul6 ul6Var4;
        ul6 ul6Var5;
        if (t == tt6.a) {
            this.g.n(uu6Var);
            return;
        }
        if (t == tt6.d) {
            this.h.n(uu6Var);
            return;
        }
        if (t == tt6.K) {
            jb1<ColorFilter, ColorFilter> jb1Var = this.i;
            if (jb1Var != null) {
                this.c.F(jb1Var);
            }
            if (uu6Var == null) {
                this.i = null;
                return;
            }
            rao raoVar = new rao(uu6Var);
            this.i = raoVar;
            raoVar.a(this);
            this.c.i(this.i);
            return;
        }
        if (t == tt6.j) {
            jb1<Float, Float> jb1Var2 = this.k;
            if (jb1Var2 != null) {
                jb1Var2.n(uu6Var);
                return;
            }
            rao raoVar2 = new rao(uu6Var);
            this.k = raoVar2;
            raoVar2.a(this);
            this.c.i(this.k);
            return;
        }
        if (t == tt6.e && (ul6Var5 = this.m) != null) {
            ul6Var5.b(uu6Var);
            return;
        }
        if (t == tt6.G && (ul6Var4 = this.m) != null) {
            ul6Var4.f(uu6Var);
            return;
        }
        if (t == tt6.H && (ul6Var3 = this.m) != null) {
            ul6Var3.c(uu6Var);
            return;
        }
        if (t == tt6.I && (ul6Var2 = this.m) != null) {
            ul6Var2.e(uu6Var);
        } else {
            if (t != tt6.J || (ul6Var = this.m) == null) {
                return;
            }
            ul6Var.g(uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        eac.k(wkaVar, i, list, wkaVar2, this);
    }
}
