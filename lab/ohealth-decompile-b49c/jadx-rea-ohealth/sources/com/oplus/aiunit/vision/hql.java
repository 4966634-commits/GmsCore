package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.ShapeStroke;

/* loaded from: classes7.dex */
public class hql extends bf1 {
    public final com.oplus.anim.model.layer.a r;
    public final String s;
    public final boolean t;
    public final jb1<Integer, Integer> u;

    @Nullable
    public jb1<ColorFilter, ColorFilter> v;

    public hql(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, ShapeStroke shapeStroke) {
        super(effectiveAnimationDrawable, aVar, shapeStroke.b().toPaintCap(), shapeStroke.e().toPaintJoin(), shapeStroke.g(), shapeStroke.i(), shapeStroke.j(), shapeStroke.f(), shapeStroke.d());
        this.r = aVar;
        this.s = shapeStroke.h();
        this.t = shapeStroke.k();
        jb1<Integer, Integer> jb1VarA = shapeStroke.c().a();
        this.u = jb1VarA;
        jb1VarA.a(this);
        aVar.i(jb1VarA);
    }

    @Override // com.oplus.aiunit.vision.bf1, com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.t) {
            return;
        }
        this.i.setColor(((sf3) this.u).p());
        jb1<ColorFilter, ColorFilter> jb1Var = this.v;
        if (jb1Var != null) {
            this.i.setColorFilter(jb1Var.h());
        }
        super.c(canvas, matrix, i);
    }

    @Override // com.oplus.aiunit.vision.bf1, com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        super.g(t, uu6Var);
        if (t == tt6.b) {
            this.u.n(uu6Var);
            return;
        }
        if (t == tt6.K) {
            jb1<ColorFilter, ColorFilter> jb1Var = this.v;
            if (jb1Var != null) {
                this.r.F(jb1Var);
            }
            if (uu6Var == null) {
                this.v = null;
                return;
            }
            rao raoVar = new rao(uu6Var);
            this.v = raoVar;
            raoVar.a(this);
            this.r.i(this.u);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.s;
    }
}
