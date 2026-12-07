package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.jb1;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.ShapeTrimPath;
import java.util.List;

/* loaded from: classes7.dex */
public class sng implements jb1.b, ala, lae {
    public final String c;
    public final boolean d;
    public final EffectiveAnimationDrawable e;
    public final jb1<?, PointF> f;
    public final jb1<?, PointF> g;
    public final jb1<?, Float> h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();
    public final nq3 i = new nq3();

    @Nullable
    public jb1<Float, Float> j = null;

    public sng(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, ung ungVar) {
        this.c = ungVar.c();
        this.d = ungVar.f();
        this.e = effectiveAnimationDrawable;
        jb1<PointF, PointF> jb1VarA = ungVar.d().a();
        this.f = jb1VarA;
        jb1<PointF, PointF> jb1VarA2 = ungVar.e().a();
        this.g = jb1VarA2;
        jb1<Float, Float> jb1VarA3 = ungVar.b().a();
        this.h = jb1VarA3;
        aVar.i(jb1VarA);
        aVar.i(jb1VarA2);
        aVar.i(jb1VarA3);
        jb1VarA.a(this);
        jb1VarA2.a(this);
        jb1VarA3.a(this);
    }

    private void b() {
        this.k = false;
        this.e.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.jb1.b
    public void d() {
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    @Override // com.oplus.aiunit.vision.r54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(List<r54> list, List<r54> list2) {
        for (int i = 0; i < list.size(); i++) {
            r54 r54Var = list.get(i);
            if (r54Var instanceof zvn) {
                zvn zvnVar = (zvn) r54Var;
                if (zvnVar.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.i.a(zvnVar);
                    zvnVar.b(this);
                } else if (r54Var instanceof o6h) {
                    this.j = ((o6h) r54Var).h();
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        if (t == tt6.l) {
            this.g.n(uu6Var);
        } else if (t == tt6.n) {
            this.f.n(uu6Var);
        } else if (t == tt6.m) {
            this.h.n(uu6Var);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.lae
    public Path getPath() {
        jb1<Float, Float> jb1Var;
        if (this.k) {
            return this.a;
        }
        this.a.reset();
        if (this.d) {
            this.k = true;
            return this.a;
        }
        PointF pointFH = this.g.h();
        float f = pointFH.x / 2.0f;
        float f2 = pointFH.y / 2.0f;
        jb1<?, Float> jb1Var2 = this.h;
        float fP = jb1Var2 == null ? 0.0f : ((ry7) jb1Var2).p();
        if (fP == 0.0f && (jb1Var = this.j) != null) {
            fP = Math.min(jb1Var.h().floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fP > fMin) {
            fP = fMin;
        }
        PointF pointFH2 = this.f.h();
        this.a.moveTo(pointFH2.x + f, (pointFH2.y - f2) + fP);
        this.a.lineTo(pointFH2.x + f, (pointFH2.y + f2) - fP);
        if (fP > 0.0f) {
            RectF rectF = this.b;
            float f3 = pointFH2.x;
            float f4 = fP * 2.0f;
            float f5 = pointFH2.y;
            rectF.set((f3 + f) - f4, (f5 + f2) - f4, f3 + f, f5 + f2);
            this.a.arcTo(this.b, 0.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x - f) + fP, pointFH2.y + f2);
        if (fP > 0.0f) {
            RectF rectF2 = this.b;
            float f6 = pointFH2.x;
            float f7 = pointFH2.y;
            float f8 = fP * 2.0f;
            rectF2.set(f6 - f, (f7 + f2) - f8, (f6 - f) + f8, f7 + f2);
            this.a.arcTo(this.b, 90.0f, 90.0f, false);
        }
        this.a.lineTo(pointFH2.x - f, (pointFH2.y - f2) + fP);
        if (fP > 0.0f) {
            RectF rectF3 = this.b;
            float f9 = pointFH2.x;
            float f10 = pointFH2.y;
            float f11 = fP * 2.0f;
            rectF3.set(f9 - f, f10 - f2, (f9 - f) + f11, (f10 - f2) + f11);
            this.a.arcTo(this.b, 180.0f, 90.0f, false);
        }
        this.a.lineTo((pointFH2.x + f) - fP, pointFH2.y - f2);
        if (fP > 0.0f) {
            RectF rectF4 = this.b;
            float f12 = pointFH2.x;
            float f13 = fP * 2.0f;
            float f14 = pointFH2.y;
            rectF4.set((f12 + f) - f13, f14 - f2, f12 + f, (f14 - f2) + f13);
            this.a.arcTo(this.b, 270.0f, 90.0f, false);
        }
        this.a.close();
        this.i.b(this.a);
        this.k = true;
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.yka
    public void h(wka wkaVar, int i, List<wka> list, wka wkaVar2) {
        eac.k(wkaVar, i, list, wkaVar2, this);
    }
}
