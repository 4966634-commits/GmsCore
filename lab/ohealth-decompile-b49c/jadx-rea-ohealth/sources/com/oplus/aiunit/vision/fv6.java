package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.oplus.aiunit.vision.ib1;
import java.util.List;

/* loaded from: classes9.dex */
public class fv6 implements mae, ib1.b, bla {
    public final String b;
    public final LottieDrawable c;
    public final ib1<?, PointF> d;
    public final ib1<?, PointF> e;
    public final z63 f;
    public boolean h;
    public final Path a = new Path();
    public final oq3 g = new oq3();

    public fv6(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, z63 z63Var) {
        this.b = z63Var.b();
        this.c = lottieDrawable;
        ib1<PointF, PointF> ib1VarA = z63Var.d().a();
        this.d = ib1VarA;
        ib1<PointF, PointF> ib1VarA2 = z63Var.c().a();
        this.e = ib1VarA2;
        this.f = z63Var;
        aVar.i(ib1VarA);
        aVar.i(ib1VarA2);
        ib1VarA.a(this);
        ib1VarA2.a(this);
    }

    public final void b() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ib1.b
    public void d() {
        b();
    }

    @Override // com.oplus.aiunit.vision.s54
    public void e(List<s54> list, List<s54> list2) {
        for (int i = 0; i < list.size(); i++) {
            s54 s54Var = list.get(i);
            if (s54Var instanceof awn) {
                awn awnVar = (awn) s54Var;
                if (awnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.g.a(awnVar);
                    awnVar.b(this);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zka
    public void f(xka xkaVar, int i, List<xka> list, xka xkaVar2) {
        fac.k(xkaVar, i, list, xkaVar2, this);
    }

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.mae
    public Path getPath() {
        if (this.h) {
            return this.a;
        }
        this.a.reset();
        if (this.f.e()) {
            this.h = true;
            return this.a;
        }
        PointF pointFH = this.d.h();
        float f = pointFH.x / 2.0f;
        float f2 = pointFH.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = 0.55228f * f2;
        this.a.reset();
        if (this.f.f()) {
            float f5 = -f2;
            this.a.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            this.a.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            this.a.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            this.a.cubicTo(f10, f2, f, f9, f, 0.0f);
            this.a.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            this.a.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            this.a.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            this.a.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            this.a.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            this.a.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointFH2 = this.e.h();
        this.a.offset(pointFH2.x, pointFH2.y);
        this.a.close();
        this.g.b(this.a);
        this.h = true;
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        if (t == p5b.k) {
            this.d.o(y5bVar);
        } else if (t == p5b.n) {
            this.e.o(y5bVar);
        }
    }
}
