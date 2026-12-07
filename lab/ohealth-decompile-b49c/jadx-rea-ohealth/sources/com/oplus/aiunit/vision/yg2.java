package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.annotation.NonNull;

/* loaded from: classes9.dex */
public class yg2 extends LayerDrawable implements yw9 {
    public boolean i;
    public boolean j;
    public ue2 k;

    public yg2(@NonNull Drawable[] drawableArr) {
        super(drawableArr);
        this.i = true;
        this.j = false;
    }

    public void a() {
        this.j = false;
        ue2 ue2Var = this.k;
        if (ue2Var != null) {
            ue2Var.k(null);
        }
    }

    public void b(View view) {
        c(view, 0);
    }

    public void c(View view, int i) {
        this.j = true;
        ue2 ue2Var = this.k;
        if (ue2Var == null) {
            this.k = new ue2(view, i);
        } else {
            ue2Var.k(view);
            this.k.l(i);
        }
    }

    public void d(boolean z) {
        for (int i = 0; i < getNumberOfLayers(); i++) {
            Object drawable = getDrawable(i);
            if (drawable instanceof bl6) {
                if (z) {
                    ((bl6) drawable).i();
                } else {
                    ((bl6) drawable).b();
                }
            }
        }
    }

    public void e(boolean z) {
        for (int i = 0; i < getNumberOfLayers(); i++) {
            Object drawable = getDrawable(i);
            if (drawable instanceof bl6) {
                if (z) {
                    ((bl6) drawable).c();
                } else {
                    ((bl6) drawable).h();
                }
            }
        }
    }

    public void f(int i, boolean z, boolean z2, boolean z3) {
        for (int i2 = 0; i2 < getNumberOfLayers(); i2++) {
            Object drawable = getDrawable(i2);
            if (drawable instanceof bl6) {
                ((bl6) drawable).d(i, z, z2, z3);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void g(boolean z) {
        for (int i = 0; i < getNumberOfLayers(); i++) {
            Object drawable = getDrawable(i);
            if (drawable instanceof yw9) {
                ((yw9) drawable).g(z);
            }
        }
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    public void h(boolean z) {
        ue2 ue2Var;
        for (int i = 0; i < getNumberOfLayers(); i++) {
            Object drawable = getDrawable(i);
            if (drawable instanceof bl6) {
                if (z) {
                    ((bl6) drawable).a();
                } else {
                    ((bl6) drawable).f();
                }
            }
        }
        if (this.i && this.j && (ue2Var = this.k) != null) {
            ue2Var.e(z);
        }
    }

    public void i(Drawable drawable) {
        if (drawable == this) {
            sd2.c("StateEffectDrawable", "Set view background failed! Should not set LayerDrawable itself as its child recusively!");
        } else {
            setDrawableByLayerId(getId(0), drawable);
        }
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        int length = iArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            if (iArr[i] == 16842910) {
                z = true;
                break;
            }
            i++;
        }
        if (z != this.i) {
            this.i = z;
            if (!z) {
                ue2 ue2Var = this.k;
                if (ue2Var != null) {
                    ue2Var.e(false);
                }
                reset();
            }
        }
        return super.onStateChange(iArr);
    }

    @Override // com.oplus.aiunit.vision.yw9
    public void reset() {
        for (int i = 0; i < getNumberOfLayers(); i++) {
            Object drawable = getDrawable(i);
            if (drawable instanceof yw9) {
                ((yw9) drawable).reset();
            }
        }
    }
}
