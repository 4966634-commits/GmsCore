package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.List;

/* loaded from: classes7.dex */
public class ev6 implements lae, jb1.b, ala {
    public final String b;
    public final EffectiveAnimationDrawable c;
    public final jb1<?, PointF> d;
    public final jb1<?, PointF> e;
    public final y63 f;
    public boolean h;
    public final Path a = new Path();
    public final nq3 g = new nq3();

    public ev6(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, y63 y63Var) {
        this.b = y63Var.b();
        this.c = effectiveAnimationDrawable;
        jb1<PointF, PointF> jb1VarA = y63Var.d().a();
        this.d = jb1VarA;
        jb1<PointF, PointF> jb1VarA2 = y63Var.c().a();
        this.e = jb1VarA2;
        this.f = y63Var;
        aVar.i(jb1VarA);
        aVar.i(jb1VarA2);
        jb1VarA.a(this);
        jb1VarA2.a(this);
    }

    public final void b() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        b();
    }

    @Override // com.oplus.aiunit.vision.r54
    public void e(List<r54> list, List<r54> list2) {
        for (int i = 0; i < list.size(); i++) {
            r54 r54Var = list.get(i);
            if (r54Var instanceof zvn) {
                zvn zvnVar = (zvn) r54Var;
                if (zvnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.g.a(zvnVar);
                    zvnVar.b(this);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        if (t == tt6.k) {
            this.d.n(uu6Var);
        } else if (t == tt6.n) {
            this.e.n(uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.lae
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

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        eac.k(wkaVar, i, list, wkaVar2, this);
    }
}
