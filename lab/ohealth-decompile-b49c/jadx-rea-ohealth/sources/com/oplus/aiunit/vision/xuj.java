package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;

/* loaded from: classes7.dex */
public class xuj extends jb1<PointF, PointF> {
    public final PointF i;
    public final PointF j;
    public final jb1<Float, Float> k;
    public final jb1<Float, Float> l;

    @Nullable
    public uu6<Float> m;

    @Nullable
    public uu6<Float> n;

    public xuj(jb1<Float, Float> jb1Var, jb1<Float, Float> jb1Var2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = jb1Var;
        this.l = jb1Var2;
        m(f());
    }

    @Override // com.oplus.aiunit.vision.jb1
    public void m(float f) {
        this.k.m(f);
        this.l.m(f);
        this.i.set(this.k.h().floatValue(), this.l.h().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).d();
        }
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    @Override // com.oplus.aiunit.vision.jb1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF i(gla<PointF> glaVar, float f) {
        float f2;
        Float fB;
        gla<Float> glaVarB;
        gla<Float> glaVarB2;
        Float fB2 = null;
        if (this.m == null || (glaVarB2 = this.k.b()) == null) {
            f2 = f;
            fB = null;
        } else {
            float fD = this.k.d();
            Float f3 = glaVarB2.h;
            uu6<Float> uu6Var = this.m;
            float f4 = glaVarB2.g;
            f2 = f;
            fB = uu6Var.b(f4, f3 == null ? f4 : f3.floatValue(), glaVarB2.b, glaVarB2.c, f, f, fD);
        }
        if (this.n != null && (glaVarB = this.l.b()) != null) {
            float fD2 = this.l.d();
            Float f5 = glaVarB.h;
            uu6<Float> uu6Var2 = this.n;
            float f6 = glaVarB.g;
            fB2 = uu6Var2.b(f6, f5 == null ? f6 : f5.floatValue(), glaVarB.b, glaVarB.c, f2, f2, fD2);
        }
        if (fB == null) {
            this.j.set(this.i.x, 0.0f);
        } else {
            this.j.set(fB.floatValue(), 0.0f);
        }
        if (fB2 == null) {
            PointF pointF = this.j;
            pointF.set(pointF.x, this.i.y);
        } else {
            PointF pointF2 = this.j;
            pointF2.set(pointF2.x, fB2.floatValue());
        }
        return this.j;
    }

    public void r(@Nullable uu6<Float> uu6Var) {
        uu6<Float> uu6Var2 = this.m;
        if (uu6Var2 != null) {
            uu6Var2.c(null);
        }
        this.m = uu6Var;
        if (uu6Var != null) {
            uu6Var.c(this);
        }
    }

    public void s(@Nullable uu6<Float> uu6Var) {
        uu6<Float> uu6Var2 = this.n;
        if (uu6Var2 != null) {
            uu6Var2.c(null);
        }
        this.n = uu6Var;
        if (uu6Var != null) {
            uu6Var.c(this);
        }
    }
}
