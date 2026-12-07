package com.oplus.aiunit.vision;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;

/* loaded from: classes9.dex */
public class yuj extends ib1<PointF, PointF> {
    public final PointF i;
    public final PointF j;
    public final ib1<Float, Float> k;
    public final ib1<Float, Float> l;

    @Nullable
    public y5b<Float> m;

    @Nullable
    public y5b<Float> n;

    public yuj(ib1<Float, Float> ib1Var, ib1<Float, Float> ib1Var2) {
        super(Collections.EMPTY_LIST);
        this.i = new PointF();
        this.j = new PointF();
        this.k = ib1Var;
        this.l = ib1Var2;
        n(f());
    }

    @Override // com.oplus.aiunit.vision.ib1
    public void n(float f) {
        this.k.n(f);
        this.l.n(f);
        this.i.set(this.k.h().floatValue(), this.l.h().floatValue());
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).d();
        }
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF h() {
        return i(null, 0.0f);
    }

    @Override // com.oplus.aiunit.vision.ib1
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF i(hla<PointF> hlaVar, float f) {
        float f2;
        Float fB;
        hla<Float> hlaVarB;
        hla<Float> hlaVarB2;
        Float fB2 = null;
        if (this.m == null || (hlaVarB2 = this.k.b()) == null) {
            f2 = f;
            fB = null;
        } else {
            float fD = this.k.d();
            Float f3 = hlaVarB2.h;
            y5b<Float> y5bVar = this.m;
            float f4 = hlaVarB2.g;
            f2 = f;
            fB = y5bVar.b(f4, f3 == null ? f4 : f3.floatValue(), hlaVarB2.b, hlaVarB2.c, f, f, fD);
        }
        if (this.n != null && (hlaVarB = this.l.b()) != null) {
            float fD2 = this.l.d();
            Float f5 = hlaVarB.h;
            y5b<Float> y5bVar2 = this.n;
            float f6 = hlaVarB.g;
            fB2 = y5bVar2.b(f6, f5 == null ? f6 : f5.floatValue(), hlaVarB.b, hlaVarB.c, f2, f2, fD2);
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

    public void s(@Nullable y5b<Float> y5bVar) {
        y5b<Float> y5bVar2 = this.m;
        if (y5bVar2 != null) {
            y5bVar2.c(null);
        }
        this.m = y5bVar;
        if (y5bVar != null) {
            y5bVar.c(this);
        }
    }

    public void t(@Nullable y5b<Float> y5bVar) {
        y5b<Float> y5bVar2 = this.n;
        if (y5bVar2 != null) {
            y5bVar2.c(null);
        }
        this.n = y5bVar;
        if (y5bVar != null) {
            y5bVar.c(this);
        }
    }
}
