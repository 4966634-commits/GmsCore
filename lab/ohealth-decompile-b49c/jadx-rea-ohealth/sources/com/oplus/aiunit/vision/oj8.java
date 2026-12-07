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
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.GradientType;

/* loaded from: classes9.dex */
public class oj8 extends af1 {
    public final ib1<PointF, PointF> A;

    @Nullable
    public sao B;
    public final String r;
    public final boolean s;
    public final LongSparseArray<LinearGradient> t;
    public final LongSparseArray<RadialGradient> u;
    public final RectF v;
    public final GradientType w;
    public final int x;
    public final ib1<ui8, ui8> y;
    public final ib1<PointF, PointF> z;

    public oj8(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, com.airbnb.lottie.model.content.a aVar2) {
        super(lottieDrawable, aVar, aVar2.b().toPaintCap(), aVar2.g().toPaintJoin(), aVar2.i(), aVar2.k(), aVar2.m(), aVar2.h(), aVar2.c());
        this.t = new LongSparseArray<>();
        this.u = new LongSparseArray<>();
        this.v = new RectF();
        this.r = aVar2.j();
        this.w = aVar2.f();
        this.s = aVar2.n();
        this.x = (int) (lottieDrawable.M().d() / 32.0f);
        ib1<ui8, ui8> ib1VarA = aVar2.e().a();
        this.y = ib1VarA;
        ib1VarA.a(this);
        aVar.i(ib1VarA);
        ib1<PointF, PointF> ib1VarA2 = aVar2.l().a();
        this.z = ib1VarA2;
        ib1VarA2.a(this);
        aVar.i(ib1VarA2);
        ib1<PointF, PointF> ib1VarA3 = aVar2.d().a();
        this.A = ib1VarA3;
        ib1VarA3.a(this);
        aVar.i(ib1VarA3);
    }

    @Override // com.oplus.aiunit.vision.af1, com.oplus.aiunit.vision.il6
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

    @Override // com.oplus.aiunit.vision.s54
    public String getName() {
        return this.r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.af1, com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        super.h(t, y5bVar);
        if (t == p5b.L) {
            sao saoVar = this.B;
            if (saoVar != null) {
                this.f.G(saoVar);
            }
            if (y5bVar == null) {
                this.B = null;
                return;
            }
            sao saoVar2 = new sao(y5bVar);
            this.B = saoVar2;
            saoVar2.a(this);
            this.f.i(this.B);
        }
    }

    public final int[] j(int[] iArr) {
        sao saoVar = this.B;
        if (saoVar != null) {
            Integer[] numArr = (Integer[]) saoVar.h();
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
        ui8 ui8VarH = this.y.h();
        LinearGradient linearGradient2 = new LinearGradient(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, j(ui8VarH.d()), ui8VarH.e(), Shader.TileMode.CLAMP);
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
        ui8 ui8VarH = this.y.h();
        int[] iArrJ = j(ui8VarH.d());
        float[] fArrE = ui8VarH.e();
        RadialGradient radialGradient2 = new RadialGradient(pointFH.x, pointFH.y, (float) Math.hypot(pointFH2.x - r7, pointFH2.y - r8), iArrJ, fArrE, Shader.TileMode.CLAMP);
        this.u.put(jK, radialGradient2);
        return radialGradient2;
    }
}
