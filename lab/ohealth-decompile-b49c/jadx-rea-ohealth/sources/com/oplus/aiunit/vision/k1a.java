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
import com.oplus.anim.EffectiveAnimationDrawable;
import com.oplus.anim.model.layer.Layer;

/* loaded from: classes7.dex */
public class k1a extends com.oplus.anim.model.layer.a {
    public final Paint D;
    public final Rect E;
    public final Rect F;

    @Nullable
    public final ou6 G;

    @Nullable
    public jb1<ColorFilter, ColorFilter> H;

    @Nullable
    public jb1<Bitmap, Bitmap> I;

    public k1a(EffectiveAnimationDrawable effectiveAnimationDrawable, Layer layer) {
        super(effectiveAnimationDrawable, layer);
        this.D = new tpa(3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = effectiveAnimationDrawable.L(layer.m());
    }

    @Nullable
    public final Bitmap N() {
        Bitmap bitmapH;
        jb1<Bitmap, Bitmap> jb1Var = this.I;
        if (jb1Var != null && (bitmapH = jb1Var.h()) != null) {
            return bitmapH;
        }
        Bitmap bitmapD = this.p.D(this.q.m());
        if (bitmapD != null) {
            return bitmapD;
        }
        ou6 ou6Var = this.G;
        if (ou6Var != null) {
            return ou6Var.a();
        }
        return null;
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.hl6
    public void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        if (this.G != null) {
            float fE = fao.e();
            rectF.set(0.0f, 0.0f, this.G.e() * fE, this.G.c() * fE);
            this.o.mapRect(rectF);
        }
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.yka
    public <T> void g(T t, @Nullable uu6<T> uu6Var) {
        super.g(t, uu6Var);
        if (t == tt6.K) {
            if (uu6Var == null) {
                this.H = null;
                return;
            } else {
                this.H = new rao(uu6Var);
                return;
            }
        }
        if (t == tt6.N) {
            if (uu6Var == null) {
                this.I = null;
            } else {
                this.I = new rao(uu6Var);
            }
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public void t(@NonNull Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmapN = N();
        if (bitmapN == null || bitmapN.isRecycled() || this.G == null) {
            return;
        }
        float fE = fao.e();
        this.D.setAlpha(i);
        jb1<ColorFilter, ColorFilter> jb1Var = this.H;
        if (jb1Var != null) {
            this.D.setColorFilter(jb1Var.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.E.set(0, 0, bitmapN.getWidth(), bitmapN.getHeight());
        if (this.p.M()) {
            this.F.set(0, 0, (int) (this.G.e() * fE), (int) (this.G.c() * fE));
        } else {
            this.F.set(0, 0, (int) (bitmapN.getWidth() * fE), (int) (bitmapN.getHeight() * fE));
        }
        canvas.drawBitmap(bitmapN, this.E, this.F, this.D);
        canvas.restore();
    }
}
