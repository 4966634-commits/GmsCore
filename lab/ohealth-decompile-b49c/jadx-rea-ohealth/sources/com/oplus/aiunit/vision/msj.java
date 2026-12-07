package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;

/* loaded from: classes9.dex */
public class msj extends com.airbnb.lottie.model.layer.a {
    public final RectF E;
    public final Paint F;
    public final float[] G;
    public final Path H;
    public final Layer I;

    @Nullable
    public ib1<ColorFilter, ColorFilter> J;

    @Nullable
    public ib1<Integer, Integer> K;

    public msj(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.E = new RectF();
        upa upaVar = new upa();
        this.F = upaVar;
        this.G = new float[8];
        this.H = new Path();
        this.I = layer;
        upaVar.setAlpha(0);
        upaVar.setStyle(Paint.Style.FILL);
        upaVar.setColor(layer.p());
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        this.E.set(0.0f, 0.0f, this.I.r(), this.I.q());
        this.o.mapRect(this.E);
        rectF.set(this.E);
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        super.h(t, y5bVar);
        if (t == p5b.K) {
            if (y5bVar == null) {
                this.J = null;
                return;
            } else {
                this.J = new sao(y5bVar);
                return;
            }
        }
        if (t == p5b.a) {
            if (y5bVar != null) {
                this.K = new sao(y5bVar);
            } else {
                this.K = null;
                this.F.setColor(this.I.p());
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        int iAlpha = Color.alpha(this.I.p());
        if (iAlpha == 0) {
            return;
        }
        ib1<Integer, Integer> ib1Var = this.K;
        Integer numH = ib1Var == null ? null : ib1Var.h();
        if (numH != null) {
            this.F.setColor(numH.intValue());
        } else {
            this.F.setColor(this.I.p());
        }
        int iIntValue = (int) ((i / 255.0f) * (((iAlpha / 255.0f) * (this.x.h() == null ? 100 : this.x.h().h().intValue())) / 100.0f) * 255.0f);
        this.F.setAlpha(iIntValue);
        ib1<ColorFilter, ColorFilter> ib1Var2 = this.J;
        if (ib1Var2 != null) {
            this.F.setColorFilter(ib1Var2.h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.G;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.I.r();
            float[] fArr2 = this.G;
            fArr2[3] = 0.0f;
            fArr2[4] = this.I.r();
            this.G[5] = this.I.q();
            float[] fArr3 = this.G;
            fArr3[6] = 0.0f;
            fArr3[7] = this.I.q();
            matrix.mapPoints(this.G);
            this.H.reset();
            Path path = this.H;
            float[] fArr4 = this.G;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.H;
            float[] fArr5 = this.G;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.H;
            float[] fArr6 = this.G;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.H;
            float[] fArr7 = this.G;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.H;
            float[] fArr8 = this.G;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.H.close();
            canvas.drawPath(this.H, this.F);
        }
    }
}
