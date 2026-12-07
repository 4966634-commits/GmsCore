package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.md2;
import com.oplus.aiunit.vision.ns9;
import com.oplus.aiunit.vision.ps3;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.yg2;

/* loaded from: classes9.dex */
public class ListSelectedItemLayout extends COUICheckedLinearLayout implements ns9 {
    public final RectF i;
    public boolean j;
    public boolean k;
    public yg2 l;
    public vd2 m;

    @Deprecated
    public boolean n;

    @Deprecated
    public int o;

    @Deprecated
    public Interpolator p;

    @Deprecated
    public Interpolator q;

    public ListSelectedItemLayout(Context context) {
        this(context, null);
    }

    public void a(boolean z) {
        this.k = z;
    }

    public final void b(MotionEvent motionEvent) {
        if (isEnabled() && isClickable() && this.j) {
            int action = motionEvent.getAction();
            if (action == 0) {
                d();
            } else if (action == 1 || action == 3) {
                f();
            }
        }
    }

    public final void c() {
        this.m = new vd2(getContext(), 1);
        Path layoutPath = getLayoutPath();
        if (layoutPath != null) {
            this.m.C(layoutPath);
        } else {
            this.m.D(this.i, 0.0f, 0.0f);
        }
        yg2 yg2Var = new yg2(new Drawable[]{getBackground() == null ? new ColorDrawable(0) : getBackground(), this.m});
        this.l = yg2Var;
        yg2Var.g(this.j);
        super.setBackground(this.l);
    }

    public void d() {
        e(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.k) {
            if (isEnabled() && motionEvent.getActionMasked() == 9) {
                this.m.A(true, true, true);
            }
            if (motionEvent.getActionMasked() == 10) {
                this.m.A(false, false, true);
            }
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.k) {
            b(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e(boolean z) {
        yg2 yg2Var = this.l;
        if (yg2Var == null) {
            return;
        }
        if (!z) {
            yg2Var.g(false);
        }
        this.l.h(true);
        if (z) {
            return;
        }
        this.l.g(true);
    }

    public void f() {
        g(true);
    }

    public void g(boolean z) {
        yg2 yg2Var = this.l;
        if (yg2Var == null) {
            return;
        }
        if (!z) {
            yg2Var.g(false);
        }
        this.l.h(false);
        if (z) {
            return;
        }
        this.l.g(true);
    }

    public Path getLayoutPath() {
        return null;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i.set(0.0f, 0.0f, i, i2);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.k) {
            b(motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        yg2 yg2Var = this.l;
        if (yg2Var == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            yg2Var.i(new ColorDrawable(0));
        } else {
            yg2Var.i(drawable);
        }
    }

    @Deprecated
    public void setBackgroundAnimationDrawable(Drawable drawable) {
    }

    public void setBackgroundAnimationEnabled(boolean z) {
        this.j = z;
        yg2 yg2Var = this.l;
        if (yg2Var == null) {
            return;
        }
        yg2Var.g(z);
    }

    public void setConfigurationChangeListener(ps3 ps3Var) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (!z && isEnabled()) {
            f();
        }
        super.setEnabled(z);
    }

    public void setPositionInGroup(int i) {
    }

    public void setPressScaleEffectEnable(boolean z) {
        yg2 yg2Var = this.l;
        if (yg2Var == null) {
            return;
        }
        if (z) {
            yg2Var.b(this);
        } else {
            yg2Var.a();
        }
    }

    public ListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ListSelectedItemLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListSelectedItemLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.i = new RectF();
        this.j = true;
        this.k = false;
        this.n = false;
        this.o = 2;
        this.p = new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f);
        this.q = new md2();
        c();
        setDefaultFocusHighlightEnabled(false);
    }
}
