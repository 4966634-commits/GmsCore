package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.Layer;

/* loaded from: classes9.dex */
public class l1a extends com.airbnb.lottie.model.layer.a {
    public final Paint E;
    public final Rect F;
    public final Rect G;

    @Nullable
    public final j5b H;

    @Nullable
    public ib1<ColorFilter, ColorFilter> I;

    @Nullable
    public ib1<Bitmap, Bitmap> J;

    @Nullable
    public vl6 K;

    public l1a(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.E = new upa(3);
        this.F = new Rect();
        this.G = new Rect();
        this.H = lottieDrawable.S(layer.n());
        if (y() != null) {
            this.K = new vl6(this, this, y());
        }
    }

    @Nullable
    public final Bitmap O() {
        Bitmap bitmapH;
        ib1<Bitmap, Bitmap> ib1Var = this.J;
        if (ib1Var != null && (bitmapH = ib1Var.h()) != null) {
            return bitmapH;
        }
        Bitmap bitmapJ = this.p.J(this.q.n());
        if (bitmapJ != null) {
            return bitmapJ;
        }
        j5b j5bVar = this.H;
        if (j5bVar != null) {
            return j5bVar.b();
        }
        return null;
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.il6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        if (this.H != null) {
            float fE = t9o.e();
            rectF.set(0.0f, 0.0f, this.H.f() * fE, this.H.d() * fE);
            this.o.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zka
    public <T> void h(T t, @Nullable y5b<T> y5bVar) {
        super.h(t, y5bVar);
        if (t == p5b.K) {
            if (y5bVar == null) {
                this.I = null;
                return;
            } else {
                this.I = new sao(y5bVar);
                return;
            }
        }
        if (t == p5b.N) {
            if (y5bVar == null) {
                this.J = null;
            } else {
                this.J = new sao(y5bVar);
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(@NonNull Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapO = O();
        if (bitmapO == null || bitmapO.isRecycled() || this.H == null) {
            return;
        }
        float fE = t9o.e();
        this.E.setAlpha(i);
        ib1<ColorFilter, ColorFilter> ib1Var = this.I;
        if (ib1Var != null) {
            this.E.setColorFilter(ib1Var.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.F.set(0, 0, bitmapO.getWidth(), bitmapO.getHeight());
        if (this.p.T()) {
            this.G.set(0, 0, (int) (this.H.f() * fE), (int) (this.H.d() * fE));
        } else {
            this.G.set(0, 0, (int) (bitmapO.getWidth() * fE), (int) (bitmapO.getHeight() * fE));
        }
        vl6 vl6Var = this.K;
        if (vl6Var != null) {
            vl6Var.a(this.E, matrix, i);
        }
        canvas.drawBitmap(bitmapO, this.F, this.G, this.E);
        canvas.restore();
    }
}
