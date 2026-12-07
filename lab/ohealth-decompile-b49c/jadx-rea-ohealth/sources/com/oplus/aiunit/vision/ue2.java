package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.annotation.NonNull;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* loaded from: classes9.dex */
public class ue2 {
    public static final PathInterpolator k = new kd2();
    public static final FloatPropertyCompat<ue2> l = new a("viewScaleTransition");
    public boolean a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public View g;
    public b h;
    public int i;
    public com.coui.appcompat.animation.dynamicanimation.b j;

    public class a extends FloatPropertyCompat<ue2> {
        public a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(ue2 ue2Var) {
            return ue2Var.g();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(ue2 ue2Var, float f) {
            ue2Var.j(f);
        }
    }

    public interface b {
        default int getTargetHeight() {
            return 0;
        }

        default int getTargetWidth() {
            return 0;
        }

        default void onScaleUpdate(float f) {
        }
    }

    public ue2(@NonNull View view) {
        this(view, 0);
    }

    public final void d() {
        if (this.j != null) {
            return;
        }
        com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
        cVar.i(0.0f);
        cVar.l(0.3f);
        com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(this, l);
        this.j = bVar;
        bVar.E(cVar);
        this.j.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.te2
            @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
            public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
                this.a.j(f);
            }
        });
    }

    public void e(boolean z) {
        if (this.a) {
            d();
            this.j.x(z ? 10000.0f : 0.0f);
        }
    }

    public final float f() {
        int targetWidth;
        int targetHeight;
        View view = this.g;
        if (view != null) {
            targetWidth = view.getWidth();
            targetHeight = this.g.getHeight();
        } else {
            b bVar = this.h;
            if (bVar == null) {
                return 1.0f;
            }
            targetWidth = bVar.getTargetWidth();
            targetHeight = this.h.getTargetHeight();
        }
        float f = this.b * this.c;
        if (f <= 0.0f) {
            f = targetWidth * targetHeight;
        }
        float f2 = this.d;
        if (f <= f2) {
            return 0.92f;
        }
        float f3 = this.e;
        if (f >= f3) {
            return 0.98f;
        }
        return (k.getInterpolation((f - f2) / (f3 - f2)) * 0.060000002f) + 0.92f;
    }

    public final float g() {
        return this.f;
    }

    public final float h() {
        return 1.0f - ((1.0f - f()) * (this.f / 10000.0f));
    }

    public void i(b bVar) {
        this.h = bVar;
    }

    public final void j(float f) {
        if (this.g == null && this.h == null) {
            sd2.g("COUIPressFeedbackHelper", "press effect target is null!");
            return;
        }
        float fH = h();
        this.f = f;
        View view = this.g;
        if (view == null) {
            b bVar = this.h;
            if (bVar != null) {
                bVar.onScaleUpdate(fH);
                return;
            }
            return;
        }
        view.setPivotX(view.getWidth() / 2.0f);
        this.g.setPivotY(r4.getHeight() / 2.0f);
        this.g.setScaleX(fH);
        this.g.setScaleY(fH);
    }

    public void k(View view) {
        this.g = view;
    }

    public void l(int i) {
        this.i = i;
    }

    public final void m(Context context) throws Resources.NotFoundException {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.coui_min_end_value_size);
        this.d = dimensionPixelOffset * dimensionPixelOffset;
        this.e = context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.coui_max_end_value_width) * context.getResources().getDimensionPixelOffset(com.support.appcompat.R$dimen.coui_max_end_value_height);
    }

    public ue2(View view, int i) throws Resources.NotFoundException {
        this.a = true;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.i = i;
        k(view);
        m(view.getContext());
    }

    public ue2(Context context) {
        this(context, 0);
    }

    public ue2(Context context, int i) throws Resources.NotFoundException {
        this.a = true;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.i = i;
        m(context);
    }
}
