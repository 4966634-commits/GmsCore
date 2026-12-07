package com.oplus.aiunit.vision;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;

/* loaded from: classes9.dex */
public class vb2 {
    public static final PathInterpolator p = new yd2();
    public ValueAnimator a;
    public ValueAnimator b;
    public float e;
    public float f;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public String n;
    public View o;
    public float c = 0.6f;
    public float d = 1.0f;
    public float g = 1.0f;
    public float h = 1.0f;
    public float i = 1.0f;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            vb2.this.g = ((Float) valueAnimator.getAnimatedValue("alphaHolder")).floatValue();
            vb2.this.h = ((Float) valueAnimator.getAnimatedValue("scaleHolder")).floatValue();
            vb2.this.o.invalidate();
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            vb2.this.j = false;
            vb2.this.o.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            vb2.this.j = false;
            vb2.this.o.invalidate();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            vb2.this.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            vb2.this.o.invalidate();
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            vb2.this.k = false;
            vb2.this.o.invalidate();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            vb2.this.k = false;
            vb2.this.o.invalidate();
        }
    }

    public vb2(View view) {
        this.o = view;
    }

    public final void g() {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator == null || !this.k) {
            return;
        }
        valueAnimator.cancel();
    }

    public final void h() {
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator == null || !this.j) {
            return;
        }
        valueAnimator.cancel();
    }

    public final void i(boolean z) {
        if (z) {
            float f = this.i;
            if (f <= 0.0f || f >= 1.0f) {
                this.e = 0.0f;
            } else {
                this.e = f;
            }
            this.f = 1.0f;
        } else {
            float f2 = this.i;
            if (f2 <= 0.0f || f2 >= 1.0f) {
                this.e = 1.0f;
            } else {
                this.e = f2;
            }
            this.f = 0.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.e, this.f);
        this.b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(100L);
        this.b.setStartDelay(z ? 33L : 0L);
        this.b.setInterpolator(p);
        this.b.addUpdateListener(new c());
        this.b.addListener(new d());
        this.b.start();
        this.k = true;
        this.i = this.e;
    }

    public final void j(boolean z) {
        if (z) {
            float f = this.g;
            if (f <= 0.0f || f >= 1.0f) {
                this.e = 0.0f;
            } else {
                this.e = f;
            }
            this.f = 1.0f;
            this.c = 0.6f;
        } else {
            float f2 = this.g;
            if (f2 <= 0.0f || f2 >= 1.0f) {
                this.e = 1.0f;
            } else {
                this.e = f2;
            }
            this.f = 0.0f;
            this.c = 1.0f;
        }
        this.d = 1.0f;
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("scaleHolder", this.c, 1.0f), PropertyValuesHolder.ofFloat("alphaHolder", this.e, this.f));
        this.a = valueAnimatorOfPropertyValuesHolder;
        valueAnimatorOfPropertyValuesHolder.setDuration(100L);
        this.a.setStartDelay(z ? 0L : 33L);
        this.a.setInterpolator(p);
        this.a.addUpdateListener(new a());
        this.a.addListener(new b());
        this.a.start();
        this.j = true;
        this.g = this.e;
        this.h = this.c;
    }

    public String k() {
        return this.n;
    }

    public float l() {
        return this.i;
    }

    public float m() {
        return this.g;
    }

    public float n() {
        return this.h;
    }

    public boolean o() {
        return this.l;
    }

    public boolean p() {
        return this.k;
    }

    public boolean q() {
        return this.j;
    }

    public final void r(boolean z) {
        this.m = z;
    }

    public final void s(boolean z) {
        this.l = z;
    }

    public void t(boolean z) {
        r(z);
        if (this.k) {
            g();
        }
        i(z);
    }

    public void u(boolean z, String str) {
        this.n = str;
        s(z);
        if (this.j) {
            h();
        }
        j(z);
    }
}
