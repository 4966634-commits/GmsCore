package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes9.dex */
public class dh2 extends y5l {
    public final Paint j;
    public final Path k;
    public final v5l l;
    public RectF m;
    public Path n;
    public float o;
    public float p;
    public boolean q;
    public z5l r;
    public int s;

    public dh2(Context context) {
        super("COUIStrokeDrawable");
        Paint paint = new Paint(1);
        this.j = paint;
        this.k = new Path();
        this.q = true;
        this.r = null;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.default_focus_stroke_radius) * 2);
        v5l v5lVar = new v5l(this, "focus", 0, zb2.a(context, com.support.appcompat.R$attr.couiColorFocusOutline));
        this.l = v5lVar;
        v5lVar.k(0.0f);
        v5lVar.l(0.3f);
        this.s = 0;
    }

    @Override // com.oplus.aiunit.vision.y5l, com.oplus.aiunit.vision.bl6
    public void d(int i, boolean z, boolean z2, boolean z3) {
        super.d(i, z, z2, z3);
        if (i == 16842908) {
            this.l.d(z2 ? 10000.0f : 0.0f, z3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (!k() || this.l.g() == 0) {
            return;
        }
        this.j.setColor(this.l.g());
        canvas.save();
        Path path = this.n;
        if (path != null) {
            if (this.s == 1) {
                canvas.clipPath(path);
            } else {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
            }
            canvas.drawPath(this.n, this.j);
        } else if (this.m != null) {
            this.k.reset();
            this.k.addRoundRect(this.m, this.o, this.p, Path.Direction.CCW);
            if (this.s == 1) {
                canvas.clipPath(this.k);
            } else {
                canvas.clipPath(this.k, Region.Op.DIFFERENCE);
            }
            canvas.drawPath(this.k, this.j);
        } else {
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            this.k.reset();
            this.k.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
            if (this.s == 1) {
                canvas.clipPath(this.k);
            } else {
                canvas.clipPath(this.k, Region.Op.DIFFERENCE);
            }
            canvas.drawPath(this.k, this.j);
        }
        canvas.restore();
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void e(int i) {
        if (i == 16842910 && !l()) {
            this.l.d(0.0f, false);
        } else if (l() && i == 16842908) {
            this.l.d(m() ? 10000.0f : 0.0f, this.q);
        }
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void g(boolean z) {
        this.q = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        z5l z5lVar = this.r;
        if (z5lVar != null) {
            z5lVar.a();
        }
    }

    @Override // com.oplus.aiunit.vision.y5l
    public void r(boolean z) {
        super.r(z);
        if (z) {
            return;
        }
        this.l.d(0.0f, false);
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void reset() {
        this.l.d(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public void u(z5l z5lVar) {
        this.r = z5lVar;
    }

    public void v(Path path) {
        this.n = path;
    }

    public void w(RectF rectF, float f, float f2) {
        this.m = rectF;
        this.o = f;
        this.p = f2;
    }

    public void x(int i) {
        this.s = i;
    }
}
