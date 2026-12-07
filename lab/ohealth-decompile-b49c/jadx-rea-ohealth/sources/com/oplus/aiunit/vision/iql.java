package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeStroke;

/* loaded from: classes9.dex */
public class iql extends af1 {
    public final com.airbnb.lottie.model.layer.a r;
    public final String s;
    public final boolean t;
    public final ib1<Integer, Integer> u;

    @Nullable
    public ib1<ColorFilter, ColorFilter> v;

    public iql(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, ShapeStroke shapeStroke) {
        super(lottieDrawable, aVar, shapeStroke.b().toPaintCap(), shapeStroke.e().toPaintJoin(), shapeStroke.g(), shapeStroke.i(), shapeStroke.j(), shapeStroke.f(), shapeStroke.d());
        this.r = aVar;
        this.s = shapeStroke.h();
        this.t = shapeStroke.k();
        ib1<Integer, Integer> ib1VarA = shapeStroke.c().a();
        this.u = ib1VarA;
        ib1VarA.a(this);
        aVar.i(ib1VarA);
    }

    @Override // com.oplus.aiunit.vision.af1, com.oplus.aiunit.vision.il6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.t) {
            return;
        }
        this.i.setColor(((tf3) this.u).q());
        ib1<ColorFilter, ColorFilter> ib1Var = this.v;
        if (ib1Var != null) {
            this.i.setColorFilter(ib1Var.h());
        }
        super.c(canvas, matrix, i);
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.af1, com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        super.h(t, y5bVar);
        if (t == p5b.b) {
            this.u.o(y5bVar);
            return;
        }
        if (t == p5b.K) {
            ib1<ColorFilter, ColorFilter> ib1Var = this.v;
            if (ib1Var != null) {
                this.r.G(ib1Var);
            }
            if (y5bVar == null) {
                this.v = null;
                return;
            }
            sao saoVar = new sao(y5bVar);
            this.v = saoVar;
            saoVar.a(this);
            this.r.i(this.u);
        }
    }
}
