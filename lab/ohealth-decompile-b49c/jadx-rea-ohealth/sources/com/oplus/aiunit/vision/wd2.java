package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public class wd2 extends x4h {
    public static final int[] v = {R.attr.state_enabled, R.attr.state_pressed};
    public static final int[] w = {R.attr.state_enabled};
    public final Path j;
    public final v5l k;
    public final v5l l;
    public final Paint m;
    public final Rect n;
    public boolean o;
    public int p;
    public int q;
    public Path r;
    public RectF s;
    public float t;
    public float u;

    public wd2(Context context) {
        super("COUIMaskRippleDrawable");
        this.j = new Path();
        this.m = new Paint(1);
        this.o = true;
        this.t = 0.0f;
        this.u = 0.0f;
        this.n = getBounds();
        int iA = zb2.a(context, com.support.appcompat.R$attr.couiColorPress);
        int i = Build.VERSION.SDK_INT;
        if (i == 34) {
            iA = zb2.a(context, com.support.appcompat.R$attr.couiColorPressBackground);
        } else if (i < 34) {
            iA = zb2.a(context, com.support.appcompat.R$attr.couiColorRipplePressBackground);
        }
        setColor(ColorStateList.valueOf(iA));
        u(0);
        v5l v5lVar = new v5l(this, "hover", 0, zb2.a(context, com.support.appcompat.R$attr.couiColorHover));
        this.k = v5lVar;
        v5l v5lVar2 = new v5l(this, "focus", 0, zb2.a(context, com.support.appcompat.R$attr.couiColorFocus));
        this.l = v5lVar2;
        v5lVar.k(0.0f);
        v5lVar.l(0.3f);
        v5lVar2.k(0.0f);
        v5lVar2.l(0.3f);
    }

    public static int s(Context context, int i) {
        if (i == 0) {
            return context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.icon_ripple_bg_radius);
        }
        if (i == 1) {
            return context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.checkbox_ripple_bg_radius);
        }
        sd2.c("COUIMaskRippleDrawable", "wrong mask type!");
        return 0;
    }

    @Override // com.oplus.aiunit.vision.x4h, com.oplus.aiunit.vision.bl6
    public void d(int i, boolean z, boolean z2, boolean z3) {
        super.d(i, z, z2, z3);
        if (i == 16842919) {
            sd2.g("COUIMaskRippleDrawable", "Lock state press in COUIMaskRippleDrawable is not allowed!");
        }
        if (i == 16843623) {
            this.k.d(z2 ? 10000.0f : 0.0f, z3);
        }
        if (i == 16842908) {
            this.l.d(z2 ? 10000.0f : 0.0f, z3);
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (j()) {
            if (this.p == 1) {
                canvas.save();
                q(canvas);
            }
            if (this.k.g() != 0) {
                this.m.setColor(this.k.g());
                r(canvas);
            }
            if (this.l.g() != 0) {
                this.m.setColor(this.l.g());
                r(canvas);
            }
            super.draw(canvas);
            if (this.p == 1) {
                canvas.restore();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void e(int i) {
        if (k()) {
            if (i == 16842908 && !o(R.attr.state_focused)) {
                this.l.d(l() ? 10000.0f : 0.0f, this.o);
                return;
            }
            if (i == 16843623 && !o(R.attr.state_hovered)) {
                this.k.d(m() ? 10000.0f : 0.0f, this.o);
                return;
            }
            if (i == 16842919) {
                if (n()) {
                    int[] iArr = v;
                    iArr[0] = k() ? 16842910 : -16842910;
                    super.onStateChange(iArr);
                } else {
                    int[] iArr2 = w;
                    iArr2[0] = k() ? 16842910 : -16842910;
                    super.onStateChange(iArr2);
                }
                invalidateSelf();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void g(boolean z) {
        this.o = z;
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        this.i.x(iArr);
        return false;
    }

    public final void q(Canvas canvas) {
        Path path = this.r;
        if (path != null) {
            canvas.clipPath(path);
            return;
        }
        if (this.s != null) {
            this.j.reset();
            this.j.addRoundRect(this.s, this.t, this.u, Path.Direction.CCW);
            canvas.clipPath(this.j);
        } else {
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            this.j.reset();
            this.j.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, Path.Direction.CCW);
            canvas.clipPath(this.j);
        }
    }

    public final void r(Canvas canvas) {
        int i = this.p;
        if (i == 0) {
            canvas.drawCircle(this.n.centerX(), this.n.centerY(), this.q, this.m);
            return;
        }
        if (i == 1) {
            Path path = this.r;
            if (path != null) {
                canvas.drawPath(path, this.m);
                return;
            }
            RectF rectF = this.s;
            if (rectF != null) {
                canvas.drawRoundRect(rectF, this.t, this.u, this.m);
                return;
            }
            Rect bounds = getBounds();
            float fMax = Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f;
            canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, this.m);
        }
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void reset() {
        this.k.d(0.0f, false);
        this.l.d(0.0f, false);
    }

    public void t(Context context) {
        this.k.i(zb2.a(context, com.support.appcompat.R$attr.couiColorHover));
        this.l.i(zb2.a(context, com.support.appcompat.R$attr.couiColorFocus));
        int iA = zb2.a(context, com.support.appcompat.R$attr.couiColorPress);
        int i = Build.VERSION.SDK_INT;
        if (i == 34) {
            iA = zb2.a(context, com.support.appcompat.R$attr.couiColorPressBackground);
        } else if (i < 34) {
            iA = zb2.a(context, com.support.appcompat.R$attr.couiColorRipplePressBackground);
        }
        setColor(ColorStateList.valueOf(iA));
    }

    public void u(int i) {
        if (i < 0) {
            sd2.c("COUIMaskRippleDrawable", "radius should larger than 0!");
            return;
        }
        this.p = 0;
        x(i);
        this.q = i;
    }

    public void v() {
        this.p = 1;
        x(-1);
    }

    public void w(Path path) {
        this.r = path;
    }

    public final void x(int i) {
        setRadius(i);
    }
}
