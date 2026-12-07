package com.coui.appcompat.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.b;
import com.coui.appcompat.animation.dynamicanimation.c;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.dialog.COUIGuideLayoutContentView;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.ph2;
import com.support.appcompat.R$attr;
import com.support.dialog.R$dimen;

/* loaded from: classes9.dex */
public class a extends ViewGroup {
    public static final Interpolator A = new fc2();
    public final int i;
    public COUIGuideLayoutContentView.c j;
    public COUIGuideLayoutContentView.c k;
    public b l;
    public COUIButton m;
    public ph2 n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public int v;
    public int w;
    public float x;
    public float y;
    public float z;

    public a(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(a aVar, View view) {
        if (!aVar.u) {
            aVar.g();
        }
        int i = aVar.w;
        if (i == 1) {
            return;
        }
        if (i == 2) {
            if (aVar.n.y() > aVar.n.x()) {
                aVar.g();
                return;
            } else {
                aVar.e();
                aVar.v = aVar.q - 2;
                return;
            }
        }
        if (aVar.n.x() < aVar.n.y()) {
            aVar.g();
        } else {
            aVar.e();
            aVar.v = aVar.q - 2;
        }
    }

    public static /* synthetic */ void b(a aVar, View view) {
        if (aVar.m.getAlpha() == 1.0f) {
            aVar.f();
        }
    }

    public static /* synthetic */ void c(a aVar, COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        aVar.s(f);
        aVar.z = f;
    }

    public void addButtonClickListener(COUIGuideLayoutContentView.c cVar) {
        this.j = cVar;
    }

    public final void d(float f) {
        this.l.x(f);
    }

    public final void e() {
        COUIGuideLayoutContentView.c cVar = this.j;
        if (cVar != null) {
            cVar.a();
            this.k.a();
        }
    }

    public final void f() {
        COUIGuideLayoutContentView.c cVar = this.j;
        if (cVar != null) {
            cVar.b();
        }
    }

    public final void g() {
        COUIGuideLayoutContentView.c cVar = this.j;
        if (cVar != null) {
            cVar.c();
        }
    }

    public ph2 h() {
        return this.n;
    }

    public COUIButton i() {
        return this.m;
    }

    public final void j() {
        this.l = new b(new FloatValueHolder());
        c cVar = new c(0.0f);
        cVar.l(0.15f);
        cVar.i(0.0f);
        this.l.E(cVar);
        this.l.o(0.0f);
        this.l.n(1.0f);
        this.l.p(0.001f);
        this.l.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.ad2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                com.coui.appcompat.dialog.a.c(this.a, cOUIDynamicAnimation, f, f2);
            }
        });
    }

    public final void k() {
        COUIButton cOUIButton = new COUIButton(getContext(), null, R$attr.couiButtonColorfulWhiteStyle);
        this.m = cOUIButton;
        cOUIButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.coui.appcompat.dialog.a.b(this.i, view);
            }
        });
        ph2 ph2Var = new ph2(getContext(), null, R$attr.couiButtonColorfulLargeStyle);
        this.n = ph2Var;
        ph2Var.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.coui.appcompat.dialog.a.a(this.i, view);
            }
        });
        if (!this.u) {
            this.m.setVisibility(8);
            addView(this.n);
        } else {
            this.m.setVisibility(0);
            addView(this.m);
            addView(this.n);
        }
    }

    public final void l(ph2 ph2Var, boolean z) {
        int paddingLeft;
        int i;
        if (z) {
            paddingLeft = getPaddingLeft();
            i = this.r / 2;
        } else {
            int paddingLeft2 = getPaddingLeft();
            int i2 = this.r;
            paddingLeft = paddingLeft2 + i2 + this.i;
            i = i2 / 2;
        }
        float width = paddingLeft + i + (this.z * ((getWidth() / 2) - r5));
        float f = ph2Var.getLayoutParams().width / 2.0f;
        int paddingTop = getPaddingTop();
        ph2Var.layout((int) (width - f), paddingTop, (int) (width + f), this.t + paddingTop);
    }

    public void m(int i) {
        this.w = i;
        if (i == 1 || i == 0) {
            this.v = this.p;
        }
    }

    public void n(int i, float f, int i2) {
        if (this.q <= 1) {
            return;
        }
        this.y = this.x;
        float f2 = (i + f) - (r6 - 2);
        this.x = f2;
        float fMax = Math.max(0.0f, Math.min(f2, 1.0f));
        this.x = fMax;
        float interpolation = A.getInterpolation(fMax);
        this.x = interpolation;
        if (this.y == interpolation) {
            return;
        }
        d(interpolation);
        int i3 = this.v;
        int i4 = this.q;
        if (i3 == i4 - 1) {
            float f3 = this.x;
            if (f3 < 1.0f) {
                r(1.0f - f3);
                return;
            }
        }
        if (i3 == i4 - 2) {
            float f4 = this.x;
            if (f4 > 0.0f) {
                r(f4);
            }
        }
    }

    public void o(int i) {
        this.p = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        boolean z2 = ViewCompat.getLayoutDirection(this) == 1;
        int paddingTop = (i6 - getPaddingTop()) - getPaddingBottom();
        this.r = (((i5 - getPaddingLeft()) - getPaddingRight()) - this.i) / 2;
        this.t = paddingTop;
        if (!this.u) {
            if (this.n.getVisibility() == 0) {
                int width = getWidth() - getPaddingRight();
                int paddingLeft = getPaddingLeft();
                int paddingTop2 = getPaddingTop();
                this.n.layout(paddingLeft, paddingTop2, width, this.t + paddingTop2);
                return;
            }
            return;
        }
        if (!z2) {
            if (this.m.getVisibility() == 0) {
                int paddingLeft2 = getPaddingLeft();
                int paddingTop3 = getPaddingTop();
                this.m.layout(paddingLeft2, paddingTop3, this.r + paddingLeft2, this.t + paddingTop3);
            }
            if (this.n.getVisibility() == 0) {
                l(this.n, false);
                return;
            }
            return;
        }
        if (this.m.getVisibility() == 0) {
            int width2 = getWidth() - getPaddingRight();
            int i7 = width2 - this.r;
            int paddingTop4 = getPaddingTop();
            this.m.layout(i7, paddingTop4, width2, this.t + paddingTop4);
        }
        if (this.n.getVisibility() == 0) {
            l(this.n, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.r = (((size - getPaddingLeft()) - getPaddingRight()) - this.i) / 2;
        this.s = (size - getPaddingLeft()) - getPaddingRight();
        if (!this.o) {
            this.o = true;
            if (this.m.getVisibility() != 8) {
                this.m.getLayoutParams().width = this.r;
            }
            if (this.n.getVisibility() != 8) {
                this.n.getLayoutParams().width = this.r;
            }
        }
        measureChildren(i, i2);
        setMeasuredDimension(size, Math.max(this.m.getMeasuredHeight(), this.n.getMeasuredHeight()) + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            if (this.z == 0.0f && this.n.getLayoutParams().width != this.r) {
                this.n.getLayoutParams().width = this.r;
            }
            if (this.z == 1.0f && this.n.y() == 1.0f && this.n.getLayoutParams().width != this.s) {
                this.n.getLayoutParams().width = this.s;
            }
        }
    }

    public void p(int i) {
        this.u = i == 0;
    }

    public void q(int i) {
        this.q = i;
    }

    public final void r(float f) {
        float fMax = f > 0.5f ? Math.max(0.0f, Math.min(((0.85f - f) * 1.0f) / 0.35f, 1.0f)) : 1.0f;
        float fMax2 = Math.max(0.0f, Math.min((f - 0.5f) / 0.5f, 1.0f));
        int i = this.v;
        int i2 = this.q;
        if (i == i2 - 1 && f < 1.0f) {
            this.n.A(fMax2);
            this.n.C(fMax);
        } else if (i == i2 - 2 && f > 0.0f) {
            this.n.A(fMax);
            this.n.C(fMax2);
        }
        if (this.n.y() == 1.0f) {
            this.n.A(0.0f);
        } else if (this.n.x() == 1.0f) {
            this.n.C(0.0f);
        } else {
            this.n.setText("");
        }
        this.n.invalidate();
    }

    public void removeButtonClickListener(COUIGuideLayoutContentView.c cVar) {
        if (this.j == cVar) {
            this.j = null;
        }
    }

    public final void s(float f) {
        float fMax = Math.max(0.0f, Math.min(1.0f, (f - 0.2f) / 0.8f));
        this.n.getLayoutParams().width = (int) (this.r + ((r4 + this.i) * fMax));
        float fMax2 = Math.max(0.0f, Math.min((0.6f - f) / 0.6f, 1.0f));
        this.m.setAlpha(fMax2);
        if (fMax2 == 0.0f) {
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
        }
        requestLayout();
    }

    public void setNextButtonClickListener(COUIGuideLayoutContentView.c cVar) {
        this.k = cVar;
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.j = null;
        this.o = false;
        this.u = true;
        this.w = 0;
        this.i = getResources().getDimensionPixelSize(R$dimen.coui_dialog_guide_button_layout_space);
        j();
        k();
    }
}
