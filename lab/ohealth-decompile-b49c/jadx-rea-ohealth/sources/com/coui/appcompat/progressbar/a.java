package com.coui.appcompat.progressbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ScatterMapKt;
import androidx.core.content.res.ResourcesCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.oplus.aiunit.vision.ee2;
import com.oplus.aiunit.vision.kd2;
import com.oplus.aiunit.vision.md2;
import com.oplus.aiunit.vision.yd2;
import com.support.progressbar.R$color;
import com.support.progressbar.R$dimen;

/* loaded from: classes9.dex */
public class a extends Drawable {
    public static final Interpolator W = new md2();
    public static final Interpolator X = new kd2();
    public static final Interpolator Y = new ee2();
    public static final Interpolator Z = new yd2();
    public static final ArgbEvaluator a0 = new ArgbEvaluator();
    public static final FloatPropertyCompat<a> b0 = new C0181a("visualProgress");
    public float A;
    public float B;
    public float C;
    public float D;
    public View E;
    public Paint G;
    public Paint H;
    public Paint I;
    public SpringAnimation J;
    public AnimatorSet K;
    public AnimatorSet L;
    public AnimatorSet M;
    public AnimatorSet N;
    public ValueAnimator O;
    public ValueAnimator P;
    public ValueAnimator Q;
    public ValueAnimator R;
    public ValueAnimator S;
    public ValueAnimator T;
    public ValueAnimator U;
    public ValueAnimator V;
    public int d;
    public int e;
    public h i;
    public h j;
    public float k;
    public int l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    @IntRange(from = 0, to = ScatterMapKt.Sentinel)
    public int a = 255;
    public int b = 255;
    public int c = 100;
    public int f = 0;
    public int g = 0;
    public int h = 0;
    public boolean F = false;

    /* renamed from: com.coui.appcompat.progressbar.a$a, reason: collision with other inner class name */
    public class C0181a extends FloatPropertyCompat<a> {
        public C0181a(String str) {
            super(str);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public float getValue(a aVar) {
            return aVar.r();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void setValue(a aVar, float f) {
            aVar.N(f);
            aVar.B();
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.F = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.F = false;
            a.m(a.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.F = true;
            a.m(a.this);
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.F = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.F = false;
            a.m(a.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.F = true;
            a.m(a.this);
        }
    }

    public class d implements Animator.AnimatorListener {
        public d() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.F = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.F = false;
            a.m(a.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.F = true;
            a.m(a.this);
        }
    }

    public class e implements Animator.AnimatorListener {
        public e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            a.this.F = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            a.this.F = false;
            a.m(a.this);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            a.this.F = true;
            a.m(a.this);
        }
    }

    public interface f {
    }

    public interface g {
    }

    public static class h {
        public float e;
        public float f;
        public int j;
        public int k;
        public float g = Float.MIN_VALUE;
        public float h = Float.MIN_VALUE;
        public float a = 0.0f;
        public float b = 0.0f;
        public float c = 0.0f;
        public float d = 0.0f;
        public int i = 0;

        public int a() {
            return this.j;
        }

        public float b() {
            return this.a;
        }

        public float c() {
            return this.b;
        }

        public int d() {
            return this.i;
        }

        public float e() {
            return this.f;
        }

        public float f() {
            return this.e;
        }

        public int g() {
            return this.k;
        }

        public float h() {
            return this.h == Float.MIN_VALUE ? this.d : this.g;
        }

        public float i() {
            float f = this.h;
            return f == Float.MIN_VALUE ? this.c : f;
        }

        public float j() {
            return this.d;
        }

        public float k() {
            return this.c;
        }

        public void l(int i) {
            this.j = i;
        }

        public void m(float f) {
            this.a = f;
        }

        public void n(float f) {
            this.b = f;
        }

        public void o(int i) {
            this.i = i;
            this.j = i;
        }

        public void p(float f) {
            if (f < 0.0f) {
                Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
            }
            this.f = Math.max(0.0f, f);
        }

        public void q(float f) {
            if (f < 0.0f) {
                Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
            }
            this.e = Math.max(0.0f, f);
        }

        public void r(int i) {
            this.k = i;
        }

        public void s(float f) {
            if (f < 0.0f) {
                Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
            }
            this.g = Math.max(0.0f, f);
        }

        public void t(float f) {
            if (f < 0.0f) {
                Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
            }
            this.h = Math.max(0.0f, f);
        }

        public void u(float f) {
            if (f < 0.0f) {
                Log.w("COUICircularDrawable", "Progress bar outer diameter should be greater than 0 !");
            }
            this.d = Math.max(0.0f, f);
        }

        public void v(float f) {
            if (f < 0.0f) {
                Log.w("COUICircularDrawable", "Progress bar stroke width should be greater than 0 !");
            }
            this.c = Math.max(0.0f, f);
        }
    }

    public a(Context context) {
        t(context);
        v();
        s();
    }

    public static /* synthetic */ void a(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        aVar.f = (int) (255.0f * animatedFraction);
        aVar.q = (animatedFraction * 0.3f) + 0.7f;
        aVar.invalidateSelf();
    }

    public static /* synthetic */ void b(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f2 = 1.0f - animatedFraction;
        float fH = aVar.j.h() + ((aVar.j.j() - aVar.j.h()) * f2);
        float fH2 = aVar.i.h() + ((aVar.i.j() - aVar.i.h()) * f2);
        float fI = aVar.j.i() + ((aVar.j.k() - aVar.j.i()) * f2);
        float fI2 = aVar.i.i() + (f2 * (aVar.i.k() - aVar.i.i()));
        ArgbEvaluator argbEvaluator = a0;
        int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(aVar.i.d()), Integer.valueOf(aVar.i.g()))).intValue();
        int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(aVar.j.d()), Integer.valueOf(aVar.j.g()))).intValue();
        aVar.j.p(fH);
        aVar.j.q(fI);
        aVar.j.l(iIntValue2);
        aVar.i.p(fH2);
        aVar.i.q(fI2);
        aVar.i.l(iIntValue);
        aVar.invalidateSelf();
    }

    public static /* synthetic */ void c(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        float animatedFraction = 1.0f - valueAnimator.getAnimatedFraction();
        aVar.r = (0.3f * animatedFraction) + 0.7f;
        aVar.g = (int) (animatedFraction * 255.0f);
        aVar.invalidateSelf();
    }

    public static /* synthetic */ void d(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        aVar.r = (0.3f * animatedFraction) + 0.7f;
        aVar.g = (int) (animatedFraction * 255.0f);
        aVar.invalidateSelf();
    }

    public static /* synthetic */ void f(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float fH = aVar.j.h() + ((aVar.j.j() - aVar.j.h()) * animatedFraction);
        float fH2 = aVar.i.h() + ((aVar.i.j() - aVar.i.h()) * animatedFraction);
        float fI = aVar.j.i() + ((aVar.j.k() - aVar.j.i()) * animatedFraction);
        float fI2 = aVar.i.i() + ((aVar.i.k() - aVar.i.i()) * animatedFraction);
        ArgbEvaluator argbEvaluator = a0;
        int iIntValue = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(aVar.i.g()), Integer.valueOf(aVar.i.d()))).intValue();
        int iIntValue2 = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(aVar.j.g()), Integer.valueOf(aVar.j.d()))).intValue();
        aVar.j.p(fH);
        aVar.j.q(fI);
        aVar.j.l(iIntValue2);
        aVar.i.p(fH2);
        aVar.i.q(fI2);
        aVar.i.l(iIntValue);
        aVar.invalidateSelf();
    }

    public static /* synthetic */ void g(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        aVar.f = (int) ((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f);
        aVar.q = 1.0f;
        aVar.invalidateSelf();
    }

    public static /* synthetic */ void h(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        aVar.b = (int) ((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f);
        aVar.invalidateSelf();
    }

    public static /* synthetic */ void i(a aVar, ValueAnimator valueAnimator) {
        aVar.getClass();
        aVar.b = (int) (valueAnimator.getAnimatedFraction() * 255.0f);
        aVar.invalidateSelf();
    }

    public static /* synthetic */ g m(a aVar) {
        aVar.getClass();
        return null;
    }

    public final void A() {
    }

    public final void B() {
    }

    public void C() {
        this.E = null;
    }

    public void D(int i) {
        this.e = i;
        this.i.r(i);
        this.j.r(i);
    }

    public void E(View view) {
        this.E = view;
    }

    public void F(boolean z) {
        if (z) {
            this.G.setShadowLayer(this.B, this.C, this.D, this.h);
            this.I.setShadowLayer(this.B, this.C, this.D, this.h);
        } else {
            this.G.clearShadowLayer();
            this.I.clearShadowLayer();
        }
    }

    public void G(int i) {
        if (i < 0) {
            Log.w("COUICircularDrawable", "Max value should not lesser than 0!");
            i = 0;
        }
        if (i != this.c) {
            if (i < this.l) {
                this.l = i;
                this.k = i;
            }
            this.c = i;
        }
        invalidateSelf();
    }

    public void H(int i) {
        this.d = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void I(int i, boolean z) {
        Log.d("COUICircularDrawable", "setProgress: " + i + "\nmActualProgress = " + this.l + "\nmVisualProgress = " + this.k + "\nanimate = " + z);
        this.l = i;
        float fN = n((float) i);
        if (z) {
            float f2 = this.k;
            if (f2 != fN) {
                this.J.setStartValue(f2);
                this.J.animateToFinalPosition(fN);
            } else {
                this.k = fN;
                B();
                invalidateSelf();
            }
        }
        A();
    }

    public void J(float f2, float f3) {
        this.j.s(f2);
        this.j.t(f3);
        this.i.s(f2);
        this.i.t(f3);
    }

    public void K(int i) {
        this.j.o(i);
        invalidateSelf();
    }

    public void L(float f2, float f3, float f4, float f5) {
        this.m = f2;
        this.n = f3;
        this.o = f4;
        this.p = f5;
        this.i.m(f2);
        this.i.n(this.n);
        this.i.u(this.o);
        this.i.v(this.p);
        this.i.p(this.o);
        this.i.q(this.p);
        this.j.m(this.m);
        this.j.n(this.n);
        this.j.u(this.o);
        this.j.v(this.p);
        this.j.p(this.o);
        this.j.q(this.p);
        this.G.setStrokeWidth(this.i.k());
        this.H.setStrokeWidth(this.j.k());
    }

    public void M(int i) {
        this.i.o(i);
        invalidateSelf();
    }

    public final void N(float f2) {
        this.k = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.G.setColor(this.i.a());
        this.G.setStrokeWidth(this.i.f());
        this.H.setColor(this.j.a());
        this.H.setStrokeWidth(this.j.f());
        canvas.saveLayerAlpha(0.0f, 0.0f, this.m * 2.0f, this.n * 2.0f, this.a);
        q(canvas);
        p(canvas);
        o(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        super.invalidateSelf();
        View view = this.E;
        if (view != null) {
            view.invalidate();
        }
    }

    public final float n(float f2) {
        return (((int) ((f2 * 100.0f) / r2)) / 100.0f) * this.c;
    }

    public final void o(Canvas canvas) {
        int i = this.g;
        if (i != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.m * 2.0f, this.n * 2.0f, i);
            float f2 = this.r;
            canvas.scale(f2, f2, this.m, this.n);
            this.I.setColor(this.e);
            float f3 = this.m;
            float f4 = this.w;
            float f5 = this.n;
            float f6 = this.y;
            canvas.drawRect(f3 - (f4 / 2.0f), f5 - f6, f3 + (f4 / 2.0f), (f5 - f6) + this.x, this.I);
            canvas.drawCircle(this.m, this.n + this.A, this.z, this.I);
            canvas.restore();
        }
    }

    public final void p(Canvas canvas) {
        int i = this.f;
        if (i != 0) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.m * 2.0f, this.n * 2.0f, i);
            float f2 = this.q;
            canvas.scale(f2, f2, this.m, this.n);
            this.I.setColor(this.d);
            float f3 = this.m;
            float f4 = f3 - this.s;
            float f5 = this.v;
            float f6 = f4 - (f5 / 2.0f);
            float f7 = this.n;
            float f8 = this.t;
            float f9 = this.u;
            canvas.drawRoundRect(f6, f7 - (f8 / 2.0f), f3 - (f5 / 2.0f), f7 + (f8 / 2.0f), f9, f9, this.I);
            float f10 = this.m;
            float f11 = this.v;
            float f12 = this.n;
            float f13 = this.t;
            float f14 = this.u;
            canvas.drawRoundRect(f10 + (f11 / 2.0f), f12 - (f13 / 2.0f), f10 + this.s + (f11 / 2.0f), f12 + (f13 / 2.0f), f14, f14, this.I);
            canvas.restore();
        }
    }

    public final void q(Canvas canvas) {
        float fE = (this.i.e() - this.i.f()) / 2.0f;
        float fE2 = (this.j.e() - this.j.f()) / 2.0f;
        int i = this.b;
        if (i != 255) {
            canvas.saveLayerAlpha(0.0f, 0.0f, this.m * 2.0f, this.n * 2.0f, i);
        } else {
            canvas.save();
        }
        canvas.drawCircle(this.m, this.n, fE, this.G);
        canvas.rotate(-90.0f, this.m, this.n);
        canvas.drawArc(this.j.b() - fE2, this.j.c() - fE2, this.j.b() + fE2, this.j.c() + fE2, 0.0f, Math.max(1.0E-4f, (this.k * 360.0f) / this.c), false, this.H);
        canvas.restore();
    }

    public float r() {
        return this.k;
    }

    public final void s() {
        z();
        w();
        y();
        u();
        x();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = ScatterMapKt.Sentinel) int i) {
        this.a = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        invalidateSelf();
    }

    public void setOnProgressChangedListener(f fVar) {
    }

    public void setOnProgressStateAnimatorListener(g gVar) {
    }

    public final void t(Context context) {
        this.s = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_width);
        this.t = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_height);
        this.u = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_radius);
        this.v = context.getResources().getDimension(R$dimen.coui_circular_progress_pause_icon_rect_gap);
        this.w = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_width);
        this.x = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_height);
        this.y = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_rect_bias);
        this.z = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_radius);
        this.A = context.getResources().getDimension(R$dimen.coui_circular_progress_error_icon_circle_bias);
        this.B = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_radius);
        this.C = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_x_bias);
        this.D = context.getResources().getDimension(R$dimen.coui_circular_progress_shadow_y_bias);
        this.h = ResourcesCompat.getColor(context.getResources(), R$color.coui_circular_progress_shadow_color, context.getTheme());
    }

    public final void u() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.S = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(350L);
        ValueAnimator valueAnimator = this.S;
        Interpolator interpolator = Z;
        valueAnimator.setInterpolator(interpolator);
        this.S.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.ob2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                com.coui.appcompat.progressbar.a.b(this.i, valueAnimator2);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.U = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(350L);
        this.U.setInterpolator(interpolator);
        this.U.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.pb2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                com.coui.appcompat.progressbar.a.d(this.i, valueAnimator2);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.M = animatorSet;
        animatorSet.playTogether(this.U, this.S);
        this.M.addListener(new d());
    }

    public final void v() {
        Paint paint = new Paint(1);
        this.G = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.i = new h();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        paint2.setStrokeCap(Paint.Cap.ROUND);
        this.H.setStyle(style);
        this.H.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.j = new h();
        Paint paint3 = new Paint(1);
        this.I = paint3;
        paint3.setStyle(Paint.Style.FILL);
    }

    public final void w() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.O = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.O.setInterpolator(W);
        this.O.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.jb2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.coui.appcompat.progressbar.a.h(this.i, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.P = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setStartDelay(200L);
        this.P.setDuration(300L);
        this.P.setInterpolator(X);
        this.P.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.kb2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.coui.appcompat.progressbar.a.a(this.i, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.K = animatorSet;
        animatorSet.playTogether(this.P, this.O);
        this.K.addListener(new b());
    }

    public final void x() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.T = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(350L);
        ValueAnimator valueAnimator = this.T;
        Interpolator interpolator = Z;
        valueAnimator.setInterpolator(interpolator);
        this.T.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.mb2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                com.coui.appcompat.progressbar.a.f(this.i, valueAnimator2);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.V = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(350L);
        this.V.setInterpolator(interpolator);
        this.V.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.nb2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                com.coui.appcompat.progressbar.a.c(this.i, valueAnimator2);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.N = animatorSet;
        animatorSet.playTogether(this.V, this.T);
        this.N.addListener(new e());
    }

    public final void y() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setStartDelay(200L);
        this.Q.setDuration(200L);
        this.Q.setInterpolator(Y);
        this.Q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.qb2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.coui.appcompat.progressbar.a.i(this.i, valueAnimator);
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.R = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setDuration(200L);
        this.R.setInterpolator(W);
        this.R.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.rb2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                com.coui.appcompat.progressbar.a.g(this.i, valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.L = animatorSet;
        animatorSet.playTogether(this.Q, this.R);
        this.L.addListener(new c());
    }

    public final void z() {
        SpringForce springForce = new SpringForce();
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(50.0f);
        SpringAnimation springAnimation = new SpringAnimation(this, b0);
        this.J = springAnimation;
        springAnimation.setSpring(springForce);
        this.J.addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: com.oplus.aiunit.vision.lb2
            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
            public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f2, float f3) {
                this.i.invalidateSelf();
            }
        });
    }
}
