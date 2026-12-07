package com.oplus.aiunit.vision;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;

/* loaded from: classes9.dex */
public class vd2 extends y5l {
    public final Paint j;
    public final v5l k;
    public final v5l l;
    public final v5l m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public float s;
    public float t;
    public float u;
    public Path v;
    public RectF w;
    public z5l x;

    public vd2(Context context, int i) {
        super("COUIMaskEffectDrawable");
        this.j = new Paint(1);
        this.n = true;
        this.o = true;
        this.p = true;
        this.q = true;
        this.s = 0.0f;
        this.t = 0.0f;
        this.u = 0.7f;
        this.x = null;
        this.r = i;
        v5l v5lVar = new v5l(this, "hover", 0, zb2.a(context, com.support.appcompat.R$attr.couiColorHover));
        this.k = v5lVar;
        v5l v5lVar2 = new v5l(this, "focus", 0, zb2.a(context, com.support.appcompat.R$attr.couiColorFocus));
        this.l = v5lVar2;
        v5l v5lVar3 = new v5l(this, "press", 0, zb2.a(context, com.support.appcompat.R$attr.couiColorPress));
        this.m = v5lVar3;
        v5lVar.l(0.3f);
        v5lVar.k(0.0f);
        v5lVar2.l(0.3f);
        v5lVar2.k(0.0f);
        v5lVar3.l(0.3f);
        v5lVar3.k(0.0f);
    }

    private void v(Canvas canvas) {
        Path path = this.v;
        if (path != null) {
            canvas.drawPath(path, this.j);
            return;
        }
        RectF rectF = this.w;
        if (rectF != null) {
            canvas.drawRoundRect(rectF, this.s, this.t, this.j);
            return;
        }
        Rect bounds = getBounds();
        float fMax = this.q ? Math.max(0, Math.min(bounds.width(), bounds.height())) / 2.0f : 0.0f;
        canvas.drawRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, fMax, fMax, this.j);
    }

    public void A(boolean z, boolean z2, boolean z3) {
        d(R.attr.state_hovered, z, z2, z3);
    }

    public void B(boolean z) {
        this.q = z;
    }

    public void C(Path path) {
        this.v = path;
    }

    public void D(RectF rectF, float f, float f2) {
        this.w = rectF;
        this.s = f;
        this.t = f2;
    }

    public void E(int i) {
        this.r = i;
    }

    public void F(float f) {
        if (f < 0.0f || f > 1.0f) {
            sd2.c("COUIMaskEffectDrawable", "Touch enter min progress should be within range [0, 1]");
        } else {
            this.u = f;
        }
    }

    public void G(z5l z5lVar) {
        this.x = z5lVar;
    }

    public void H(boolean z, boolean z2, boolean z3) {
        d(1, z, z2, z3);
    }

    @Override // com.oplus.aiunit.vision.y5l, com.oplus.aiunit.vision.bl6
    public void d(int i, boolean z, boolean z2, boolean z3) {
        super.d(i, z, z2, z3);
        if (i == 1) {
            this.m.d(z2 ? 10000.0f : 0.0f, z3);
        }
        if (i == 16843623) {
            this.k.d(z2 ? 10000.0f : 0.0f, z3);
        }
        if (i == 16842908) {
            this.l.d(z2 ? 10000.0f : 0.0f, z3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (k()) {
            int i = this.r;
            if (i == 0) {
                w(canvas);
            } else {
                if (i != 1) {
                    return;
                }
                u(canvas);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bl6
    public void e(int i) {
        if (i == 16842910 && !l()) {
            this.m.d(0.0f, false);
            this.k.d(0.0f, false);
            this.l.d(0.0f, false);
            return;
        }
        if (l()) {
            if (i == 1 && !p(1)) {
                int iJ = j();
                if (iJ != 0) {
                    if (iJ != 1) {
                        return;
                    }
                    this.m.d(q() ? 10000.0f : 0.0f, false);
                    return;
                } else if (q()) {
                    this.m.d(10000.0f, true);
                    return;
                } else {
                    this.m.e(0.0f, this.u * 10000.0f);
                    return;
                }
            }
            if (i == 16843623 && !p(R.attr.state_hovered)) {
                this.k.d(n() ? 10000.0f : 0.0f, this.n);
                return;
            }
            if (this.p && i == 16842908 && !p(R.attr.state_focused)) {
                if (this.r == 1) {
                    this.l.d(m() ? 10000.0f : 0.0f, this.n);
                }
            } else if (this.o && i == 16842913 && !p(R.attr.state_selected) && this.r == 1) {
                this.l.d(o() ? 10000.0f : 0.0f, this.n);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void g(boolean z) {
        this.n = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        z5l z5lVar = this.x;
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
        this.m.d(0.0f, false);
        this.k.d(0.0f, false);
        this.l.d(0.0f, false);
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void reset() {
        this.k.d(0.0f, false);
        this.l.d(0.0f, false);
        this.m.d(0.0f, false);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public final void u(Canvas canvas) {
        if (this.k.g() != 0) {
            this.j.setColor(this.k.g());
            v(canvas);
        }
        if (this.l.g() != 0) {
            this.j.setColor(this.l.g());
            v(canvas);
        }
        if (this.m.g() != 0) {
            this.j.setColor(this.m.g());
            v(canvas);
        }
    }

    public final void w(Canvas canvas) {
        if (this.k.g() != 0) {
            this.j.setColor(this.k.g());
            v(canvas);
        }
        if (this.m.g() != 0) {
            this.j.setColor(this.m.g());
            v(canvas);
        }
    }

    public void x(boolean z) {
        this.p = z;
    }

    public void y(boolean z) {
        this.o = z;
    }

    public int z() {
        return ColorUtils.compositeColors(this.m.g(), ColorUtils.compositeColors(this.l.g(), this.k.g()));
    }
}
