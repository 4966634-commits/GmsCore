package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.content.GradientType;

/* loaded from: classes7.dex */
public class nj8 extends bf1 {
    public final jb1<PointF, PointF> A;

    @Nullable
    public rao B;
    public final String r;
    public final boolean s;
    public final LongSparseArray<LinearGradient> t;
    public final LongSparseArray<RadialGradient> u;
    public final RectF v;
    public final GradientType w;
    public final int x;
    public final jb1<ti8, ti8> y;
    public final jb1<PointF, PointF> z;

    public nj8(EffectiveAnimationDrawable effectiveAnimationDrawable, com.oplus.anim.model.layer.a aVar, com.oplus.anim.model.content.a aVar2) {
        super(effectiveAnimationDrawable, aVar, aVar2.b().toPaintCap(), aVar2.g().toPaintJoin(), aVar2.i(), aVar2.k(), aVar2.m(), aVar2.h(), aVar2.c());
        this.t = new LongSparseArray<>();
        this.u = new LongSparseArray<>();
        this.v = new RectF();
        this.r = aVar2.j();
        this.w = aVar2.f();
        this.s = aVar2.n();
        this.x = (int) (effectiveAnimationDrawable.F().d() / 32.0f);
        jb1<ti8, ti8> jb1VarA = aVar2.e().a();
        this.y = jb1VarA;
        jb1VarA.a(this);
        aVar.i(jb1VarA);
        jb1<PointF, PointF> jb1VarA2 = aVar2.l().a();
        this.z = jb1VarA2;
        jb1VarA2.a(this);
        aVar.i(jb1VarA2);
        jb1<PointF, PointF> jb1VarA3 = aVar2.d().a();
        this.A = jb1VarA3;
        jb1VarA3.a(this);
        aVar.i(jb1VarA3);
    }

    @Override // com.oplus.aiunit.vision.bf1, com.oplus.aiunit.vision.hl6
    public void c(Canvas canvas, Matrix matrix, int i) {
        if (this.s) {
            return;
        }
        a(this.v, matrix, false);
        Shader shaderL = this.w == GradientType.LINEAR ? l() : m();
        shaderL.setLocalMatrix(matrix);
        this.i.setShader(shaderL);
        super.c(canvas, matrix, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.bf1, com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        super.g(t, uu6Var);
        if (t == tt6.L) {
            rao raoVar = this.B;
            if (raoVar != null) {
                this.f.F(raoVar);
            }
            if (uu6Var == null) {
                this.B = null;
                return;
            }
            rao raoVar2 = new rao(uu6Var);
            this.B = raoVar2;
            raoVar2.a(this);
            this.f.i(this.B);
        }
    }

    @Override // com.oplus.aiunit.vision.r54
    public String getName() {
        return this.r;
    }

    public final int[] j(int[] iArr) {
        rao raoVar = this.B;
        if (raoVar != null) {
            Integer[] numArr = (Integer[]) raoVar.h();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    public final int k() {
        int iRound = Math.round(this.z.f() * this.x);
        int iRound2 = Math.round(this.A.f() * this.x);
        int iRound3 = Math.round(this.y.f() * this.x);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    public final LinearGradient l() {
        long jK = k();
        LinearGradient linearGradient = this.t.get(jK);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFH = this.z.h();
        PointF pointFH2 = this.A.h();
        ti8 ti8VarH = this.y.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, j(ti8VarH.c()), ti8VarH.d(), Shader.TileMode.CLAMP);
        this.t.put(jK, linearGradient2);
        return linearGradient2;
    }

    public final RadialGradient m() {
        long jK = k();
        RadialGradient radialGradient = this.u.get(jK);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFH = this.z.h();
        PointF pointFH2 = this.A.h();
        ti8 ti8VarH = this.y.h();
        int[] iArrJ = j(ti8VarH.c());
        float[] fArrD = ti8VarH.d();
        RadialGradient radialGradient2 = new RadialGradient(pointFH.x, pointFH.y, (float) Math.hypot(pointFH2.x - r7, pointFH2.y - r8), iArrJ, fArrD, Shader.TileMode.CLAMP);
        this.u.put(jK, radialGradient2);
        return radialGradient2;
    }
}
