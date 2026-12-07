package com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$styleable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j8b;

/* loaded from: classes2.dex */
public class MainShutterButton extends ShutterButton {
    public static final Interpolator N0 = new LinearInterpolator();
    public static final Interpolator O0 = new AccelerateDecelerateInterpolator();
    public static final int P0 = Color.parseColor("#FF0C0C");
    public int A;
    public Paint A0;
    public int B;
    public Property<MainShutterButton, Float> B0;
    public int C;
    public Property<MainShutterButton, Float> C0;
    public int D;
    public Property<MainShutterButton, Integer> D0;
    public int E;
    public ObjectAnimator E0;
    public int F;
    public ObjectAnimator F0;
    public int G;
    public ObjectAnimator G0;
    public int H;
    public ValueAnimator H0;
    public int I;
    public ValueAnimator I0;
    public ValueAnimator J0;
    public ValueAnimator K0;
    public int L;
    public ValueAnimator L0;
    public int M;
    public ValueAnimator.AnimatorUpdateListener M0;
    public int Q;
    public int R;
    public int W;
    public float d0;
    public float e0;
    public float f0;
    public float g0;
    public float h0;
    public String i0;
    public String j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public ObjectAnimator n0;
    public ObjectAnimator o0;
    public RectF p0;
    public RectF q0;

    /* renamed from: r0, reason: collision with root package name */
    public RectF f115r0;
    public int s;
    public RectF s0;
    public int t;
    public RectF t0;
    public int u;
    public Paint u0;
    public int v;
    public Paint v0;
    public int w;
    public Paint w0;
    public int x;
    public Paint x0;
    public int y;
    public Paint y0;
    public int z;
    public Paint z0;

    public class a extends Property<MainShutterButton, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(MainShutterButton mainShutterButton) {
            return Float.valueOf(mainShutterButton.getCurrentGlobalAngle());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(MainShutterButton mainShutterButton, Float f) {
            mainShutterButton.setCurrentGlobalAngle(f.floatValue());
        }
    }

    public class b extends Property<MainShutterButton, Float> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(MainShutterButton mainShutterButton) {
            return Float.valueOf(mainShutterButton.getCurrentSweepAngle());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(MainShutterButton mainShutterButton, Float f) {
            mainShutterButton.setCurrentSweepAngle(f.floatValue());
        }
    }

    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            MainShutterButton.this.O();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class d extends Property<MainShutterButton, Integer> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(MainShutterButton mainShutterButton) {
            return Integer.valueOf(mainShutterButton.getDialValue());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(MainShutterButton mainShutterButton, Integer num) {
            mainShutterButton.setDialValue(num.intValue());
        }
    }

    public class e implements Animator.AnimatorListener {
        public e() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MainShutterButton.this.y = 0;
            f2b.u("MainShutterButton", "onAnimationEnd, mRingDotPrepareAnimator end, mButtonType: " + MainShutterButton.this.s);
            if (MainShutterButton.this.F0 != null) {
                if ((2 == MainShutterButton.this.s || 5 == MainShutterButton.this.s) && "button_shape_dial_rotate".equals(MainShutterButton.this.j0)) {
                    MainShutterButton.this.F0.setCurrentFraction(0.5f);
                    MainShutterButton.this.F0.start();
                    if (2 != MainShutterButton.this.s) {
                        MainShutterButton.this.setButtonType(2);
                    }
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class f implements ValueAnimator.AnimatorUpdateListener {
        public f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MainShutterButton.this.D = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            MainShutterButton.this.invalidate();
        }
    }

    public class g implements Animator.AnimatorListener {
        public g() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MainShutterButton.this.B();
            MainShutterButton.this.G0.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class h implements Animator.AnimatorListener {
        public h() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MainShutterButton.this.F = 0;
            MainShutterButton.this.z = 0;
            if (6 == MainShutterButton.this.s && "button_shape_dial_rotate".equals(MainShutterButton.this.j0)) {
                MainShutterButton.this.setButtonType(1);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public class i implements ValueAnimator.AnimatorUpdateListener {
        public i() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MainShutterButton.this.d0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float f = MainShutterButton.this.d0 - MainShutterButton.this.u;
            if (MainShutterButton.this.f115r0 == null) {
                float f2 = f / 2.0f;
                MainShutterButton.this.f115r0 = new RectF(((MainShutterButton.this.getWidth() / 2) - MainShutterButton.this.d0) + f2, ((MainShutterButton.this.getHeight() / 2) - MainShutterButton.this.d0) + f2, ((MainShutterButton.this.getWidth() / 2) + MainShutterButton.this.d0) - f2, ((MainShutterButton.this.getWidth() / 2) + MainShutterButton.this.d0) - f2);
            } else {
                float f3 = f / 2.0f;
                MainShutterButton.this.f115r0.set(((MainShutterButton.this.getWidth() / 2) - MainShutterButton.this.d0) + f3, ((MainShutterButton.this.getHeight() / 2) - MainShutterButton.this.d0) + f3, ((MainShutterButton.this.getWidth() / 2) + MainShutterButton.this.d0) - f3, ((MainShutterButton.this.getWidth() / 2) + MainShutterButton.this.d0) - f3);
            }
            MainShutterButton.this.y0.setStrokeWidth(f);
            MainShutterButton.this.invalidate();
        }
    }

    public MainShutterButton(Context context) {
        super(context);
        this.s = 1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.L = 8;
        this.M = 6;
        this.Q = 11;
        this.R = 3;
        this.W = 0;
        this.d0 = 0.0f;
        this.e0 = 0.0f;
        this.f0 = 0.0f;
        this.g0 = 0.0f;
        this.h0 = 0.0f;
        this.i0 = null;
        this.j0 = null;
        this.k0 = false;
        this.l0 = true;
        this.m0 = true;
        this.n0 = null;
        this.o0 = null;
        this.p0 = null;
        this.q0 = null;
        this.f115r0 = null;
        this.s0 = null;
        this.t0 = null;
        this.u0 = null;
        this.v0 = null;
        this.w0 = null;
        this.x0 = null;
        this.y0 = null;
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
    }

    public final void A() throws Resources.NotFoundException {
        Resources resources = getResources();
        this.L = resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_line_height);
        this.Q = resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_long_line_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_long_line_padding);
        this.R = dimensionPixelSize;
        int i2 = this.u - (dimensionPixelSize * 2);
        int i3 = this.Q;
        this.v = i2 - i3;
        this.M = (((dimensionPixelSize * 2) + i3) - this.L) / 2;
        d dVar = new d(Integer.class, "dial");
        this.D0 = dVar;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, dVar, 0, 60);
        this.E0 = objectAnimatorOfInt;
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        this.E0.setDuration(600L);
        this.E0.addListener(new e());
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE);
        this.H0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
        this.H0.setDuration(this.E);
        this.H0.addUpdateListener(new f());
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this, this.D0, 0, 120);
        this.F0 = objectAnimatorOfInt2;
        objectAnimatorOfInt2.setRepeatMode(1);
        this.F0.setRepeatCount(-1);
        this.F0.setInterpolator(new LinearInterpolator());
        this.F0.setDuration(12000L);
        this.F0.addListener(new g());
        ObjectAnimator objectAnimatorOfInt3 = ObjectAnimator.ofInt(this, this.D0, 0, 60);
        this.G0 = objectAnimatorOfInt3;
        objectAnimatorOfInt3.setInterpolator(new PathInterpolator(0.576f, 0.16f, 0.421f, 0.853f));
        this.G0.addListener(new h());
    }

    public final void B() {
        this.G0.setIntValues(this.F, 120);
        this.G0.setDuration(((120 - this.F) * 800) / 120);
    }

    public final void C() {
        this.M0 = new i();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.t, this.G);
        this.I0 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.66f, 1.0f));
        this.I0.setDuration(100L);
        this.I0.addUpdateListener(this.M0);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.G, this.t);
        this.J0 = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.66f, 1.0f));
        this.J0.setDuration(100L);
        this.J0.addUpdateListener(this.M0);
    }

    public final void D() {
        if (F()) {
            return;
        }
        this.k0 = true;
        ObjectAnimator objectAnimator = this.o0;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
        ObjectAnimator objectAnimator2 = this.n0;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
        invalidate();
    }

    public final void E() {
        if (F()) {
            this.k0 = false;
            ObjectAnimator objectAnimator = this.o0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = this.n0;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            invalidate();
        }
    }

    public final boolean F() {
        return this.k0;
    }

    public final void G(Canvas canvas) {
        if ("button_shape_ring_none".equals(this.j0)) {
            return;
        }
        int i2 = this.s;
        if (i2 != 1 && i2 != 2 && i2 != 5) {
            if (i2 == 6) {
                if ("button_shape_dial_still".equals(this.j0)) {
                    this.m0 = false;
                    w(canvas, false);
                    return;
                } else {
                    if ("button_shape_dial_rotate".equals(this.j0)) {
                        ObjectAnimator objectAnimator = this.F0;
                        if (objectAnimator != null && objectAnimator.isRunning()) {
                            this.F0.cancel();
                        }
                        this.m0 = true;
                        w(canvas, true);
                        return;
                    }
                    return;
                }
            }
            if (i2 != 9) {
                return;
            }
        }
        if ("button_shape_dial_still".equals(this.j0)) {
            this.m0 = false;
        } else if ("button_shape_dial_rotate".equals(this.j0)) {
            this.m0 = true;
        }
        w(canvas, this.m0);
    }

    public void H(int i2, String str, int i3) {
        f2b.u("MainShutterButton", "setButtonType, insideRectColor: " + this.W + " => " + i3 + ", inSideColor: " + this.i0 + " => " + str);
        this.i0 = str;
        this.W = i3;
        setButtonType(i2);
    }

    public final void I(int i2, int i3) {
        this.W = i3;
        setButtonTypeAndInvalidate(i2);
    }

    public final void J(int i2, String str) {
        this.i0 = str;
        setButtonTypeAndInvalidate(i2);
    }

    public final void K() {
        this.B0 = new a(Float.class, "angle");
        this.C0 = new b(Float.class, "arc");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.B0, 360.0f);
        this.o0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(N0);
        this.o0.setDuration(this.A);
        this.o0.setRepeatMode(1);
        this.o0.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, this.C0, this.h0);
        this.n0 = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setInterpolator(O0);
        this.n0.setDuration(this.B);
        this.n0.setRepeatMode(1);
        this.n0.setRepeatCount(-1);
        this.n0.addListener(new c());
    }

    public final void L() throws Resources.NotFoundException {
        K();
        A();
        C();
    }

    public void M() {
        ObjectAnimator objectAnimator = this.E0;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
    }

    public final void N() {
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(this.E);
            this.H0.start();
        }
    }

    public final void O() {
        boolean z = this.l0;
        this.l0 = !z;
        if (z) {
            return;
        }
        this.e0 = (this.e0 + (this.C * 2)) % 360.0f;
    }

    public int getButtonType() {
        return this.s;
    }

    public float getCurrentGlobalAngle() {
        return this.f0;
    }

    public float getCurrentSweepAngle() {
        return this.g0;
    }

    public int getDialValue() {
        return this.F;
    }

    public String getInsideColor() {
        return this.i0;
    }

    public String getRingShape() {
        return this.j0;
    }

    public j8b getShutterButtonInfo() {
        return new j8b(this.s, this.i0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        f2b.u("MainShutterButton", "onAttachedToWindow, mButtonType: " + this.s);
        if (this.s == 4) {
            D();
        }
        super.onAttachedToWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        f2b.u("MainShutterButton", " onDetachedFromWindow, mButtonType: " + this.s);
        if (this.s == 4) {
            E();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0285  */
    @Override // com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.ShutterButton, com.heytap.health.watch.watchface.business.outfits.view.mainshutterbutton.RotateImageView, android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        int i2;
        int i3;
        int i4;
        int i5;
        float f2;
        if (this.p0 == null) {
            this.p0 = new RectF((getWidth() / 2) - this.u, (getHeight() / 2) - this.u, (getWidth() / 2) + this.u, (getHeight() / 2) + this.u);
        }
        if (this.q0 == null) {
            this.q0 = new RectF((getWidth() / 2) - this.v, (getHeight() / 2) - this.v, (getWidth() / 2) + this.v, (getHeight() / 2) + this.v);
        }
        if (this.s0 == null) {
            this.s0 = new RectF((getWidth() / 2) - (this.w / 2), (getHeight() / 2) - (this.w / 2), (getWidth() / 2) + (this.w / 2), (getHeight() / 2) + (this.w / 2));
        }
        if (this.f115r0 == null) {
            this.f115r0 = new RectF(((getWidth() / 2) - this.t) + (this.H / 2), ((getHeight() / 2) - this.t) + (this.H / 2), ((getWidth() / 2) + this.t) - (this.H / 2), ((getWidth() / 2) + this.t) - (this.H / 2));
        }
        if (this.t0 == null) {
            this.t0 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        int i6 = this.s;
        if (i6 == 1) {
            x(canvas, true);
        } else if (i6 == 2) {
            x(canvas, true);
            int i7 = this.W;
            if (i7 != 0 && 1 == i7) {
                this.w0.setAlpha(255);
                this.A0 = this.w0;
            } else {
                this.v0.setAlpha(255);
                this.A0 = this.v0;
            }
            RectF rectF = this.s0;
            int i8 = this.x;
            canvas.drawRoundRect(rectF, i8, i8, this.A0);
        } else if (i6 == 3) {
            this.y0.setAlpha(128);
            x(canvas, false);
            this.u0.setStrokeWidth(this.H);
            canvas.drawArc(this.f115r0, -90.0f, this.D, false, this.u0);
            int i9 = this.W;
            if (i9 == 0) {
                this.v0.setAlpha(255);
                this.A0 = this.v0;
            } else if (1 == i9) {
                this.w0.setAlpha(255);
                this.A0 = this.w0;
            } else if (2 == i9) {
                this.v0.setAlpha(0);
                this.A0 = this.v0;
            } else {
                this.v0.setAlpha(255);
                this.A0 = this.v0;
            }
            RectF rectF2 = this.s0;
            int i10 = this.x;
            canvas.drawRoundRect(rectF2, i10, i10, this.A0);
        } else if (i6 == 4) {
            this.y0.setAlpha(128);
            x(canvas, false);
            float f3 = this.f0 - this.e0;
            float f4 = this.g0;
            if (this.l0) {
                f2 = this.C + f4;
                float f5 = this.h0;
                if (f4 == f5) {
                    f2 -= f5;
                }
            } else {
                f3 += f4;
                f2 = (360.0f - f4) - this.C;
                float f6 = this.h0;
                if (f4 == f6) {
                    f3 -= f6;
                    f2 += f6;
                }
            }
            float f7 = f3;
            this.u0.setStrokeWidth(this.H);
            canvas.drawArc(this.f115r0, f7, f2, false, this.u0);
        } else {
            String str = "button_color_inside_red";
            if (i6 == 5) {
                this.y0.setAlpha(255);
                RectF rectF3 = this.f115r0;
                int i11 = this.t;
                canvas.drawRoundRect(rectF3, i11, i11, this.y0);
                if ("button_color_inside_none".equals(this.i0)) {
                    return;
                }
                int i12 = "button_shape_ring_none".equals(this.j0) ? this.u : this.v;
                float f8 = (i12 - (this.w / 2)) / 8.0f;
                float width = ((getWidth() / 2) - i12) + (this.y * f8);
                float height = ((getHeight() / 2) - i12) + (this.y * f8);
                float width2 = ((getWidth() / 2) + i12) - (this.y * f8);
                float height2 = (getHeight() / 2) + i12;
                int i13 = this.y;
                float f9 = i12 - (i13 * ((i12 - this.x) / 8.0f));
                this.t0.set(width, height, width2, height2 - (i13 * f8));
                if ("button_color_inside_grey".equals(this.i0)) {
                    this.x0.setAlpha(51);
                    this.A0 = this.x0;
                } else {
                    if ("button_color_inside_red".equals(this.i0)) {
                        this.w0.setAlpha(255);
                        this.A0 = this.w0;
                        i4 = 1;
                    }
                    canvas.drawRoundRect(this.t0, f9, f9, this.A0);
                    i5 = this.y;
                    if (i5 >= 8) {
                        this.y = i5 + 1;
                        invalidate();
                    } else {
                        this.y = 0;
                        H(2, "button_color_inside_none", i4);
                    }
                }
                i4 = 0;
                canvas.drawRoundRect(this.t0, f9, f9, this.A0);
                i5 = this.y;
                if (i5 >= 8) {
                }
            } else if (i6 == 6) {
                RectF rectF4 = this.f115r0;
                int i14 = this.t;
                canvas.drawRoundRect(rectF4, i14, i14, this.y0);
                int i15 = "button_shape_ring_none".equals(this.j0) ? this.u : this.v;
                float f10 = (i15 - (this.w / 2)) / 8.0f;
                float width3 = ((getWidth() / 2) - r6) - (this.z * f10);
                float height3 = ((getHeight() / 2) - r6) - (this.z * f10);
                float width4 = (getWidth() / 2) + r6 + (this.z * f10);
                float height4 = (getHeight() / 2) + (i15 / 2);
                int i16 = this.z;
                float f11 = i15 + (i16 * ((i15 - this.x) / 8.0f));
                this.t0.set(width3, height3, width4, height4 + (i16 * f10));
                int i17 = this.W;
                if (i17 == 0) {
                    this.v0.setAlpha(255);
                    this.A0 = this.v0;
                    str = "button_color_inside_grey";
                } else if (1 == i17) {
                    this.w0.setAlpha(255);
                    this.A0 = this.w0;
                } else {
                    this.v0.setAlpha(255);
                    this.A0 = this.v0;
                    str = "button_color_inside_none";
                }
                canvas.drawRoundRect(this.t0, f11, f11, this.A0);
                int i18 = this.z;
                if (i18 < 8) {
                    this.z = i18 + 1;
                    invalidate();
                } else {
                    this.z = 0;
                    J(1, str);
                }
            } else if (7 == i6) {
                x(canvas, true);
                int i19 = this.y;
                float f12 = i19 * (this.w / 8.0f);
                float f13 = i19 * (this.x / 8.0f);
                float f14 = f12 / 2.0f;
                this.t0.set((getWidth() / 2) - f14, (getHeight() / 2) - f14, (getWidth() / 2) + f14, (getHeight() / 2) + f14);
                int i20 = this.W;
                if (i20 != 0 && 1 == i20) {
                    this.w0.setAlpha(255);
                    this.A0 = this.w0;
                } else {
                    this.v0.setAlpha(255);
                    this.A0 = this.v0;
                }
                canvas.drawRoundRect(this.t0, f13, f13, this.A0);
                int i21 = this.y;
                if (i21 < 8) {
                    this.y = i21 + 1;
                    invalidate();
                } else {
                    this.y = 0;
                    setButtonTypeAndInvalidate(3);
                }
            } else if (8 == i6) {
                RectF rectF5 = this.f115r0;
                int i22 = this.t;
                canvas.drawRoundRect(rectF5, i22, i22, this.y0);
                int i23 = this.w;
                int i24 = this.z;
                int i25 = this.x;
                float f15 = i25 - (i24 * (i25 / 8.0f));
                float f16 = (i23 - (i24 * (i23 / 8.0f))) / 2.0f;
                this.t0.set((getWidth() / 2) - f16, (getHeight() / 2) - f16, (getWidth() / 2) + f16, (getHeight() / 2) + f16);
                if ("button_color_inside_grey".equals(this.i0)) {
                    this.x0.setAlpha(51);
                    this.A0 = this.x0;
                } else {
                    if ("button_color_inside_red".equals(this.i0)) {
                        this.w0.setAlpha(255);
                        this.A0 = this.w0;
                        i2 = 1;
                    }
                    canvas.drawRoundRect(this.t0, f15, f15, this.A0);
                    i3 = this.z;
                    if (i3 >= 8) {
                        this.z = i3 + 1;
                        invalidate();
                    } else {
                        this.z = 0;
                        I(4, i2);
                    }
                }
                i2 = 0;
                canvas.drawRoundRect(this.t0, f15, f15, this.A0);
                i3 = this.z;
                if (i3 >= 8) {
                }
            } else if (9 == i6) {
                x(canvas, true);
                int i26 = this.W;
                if (i26 != 0 && 1 == i26) {
                    this.w0.setAlpha(255);
                    this.A0 = this.w0;
                } else {
                    this.v0.setAlpha(255);
                    this.A0 = this.v0;
                }
                RectF rectF6 = this.s0;
                int i27 = this.x;
                canvas.drawRoundRect(rectF6, i27, i27, this.A0);
            } else if (10 == i6) {
                this.y0.setAlpha(255);
                RectF rectF7 = this.f115r0;
                int i28 = this.t;
                canvas.drawRoundRect(rectF7, i28, i28, this.y0);
                int i29 = this.y;
                float f17 = i29 * (this.w / 8.0f);
                float f18 = i29 * (this.x / 8.0f);
                float f19 = f17 / 2.0f;
                this.t0.set((getWidth() / 2) - f19, (getHeight() / 2) - f19, (getWidth() / 2) + f19, (getHeight() / 2) + f19);
                int i30 = this.W;
                if (i30 != 0 && 1 == i30) {
                    this.w0.setAlpha(255);
                    this.A0 = this.w0;
                } else {
                    this.v0.setAlpha(255);
                    this.A0 = this.v0;
                }
                canvas.drawRoundRect(this.t0, f18, f18, this.A0);
                int i31 = this.y;
                if (i31 < 8) {
                    this.y = i31 + 1;
                    invalidate();
                } else {
                    this.y = 0;
                    setButtonTypeAndInvalidate(9);
                }
            } else if (11 == i6) {
                x(canvas, true);
                int i32 = this.w;
                int i33 = this.z;
                int i34 = this.x;
                float f20 = i34 - (i33 * (i34 / 8.0f));
                float f21 = (i32 - (i33 * (i32 / 8.0f))) / 2.0f;
                this.t0.set((getWidth() / 2) - f21, (getHeight() / 2) - f21, (getWidth() / 2) + f21, (getHeight() / 2) + f21);
                int i35 = this.W;
                if (i35 != 0 && 1 == i35) {
                    this.w0.setAlpha(255);
                    this.A0 = this.w0;
                } else {
                    this.v0.setAlpha(255);
                    this.A0 = this.v0;
                }
                canvas.drawRoundRect(this.t0, f20, f20, this.A0);
                int i36 = this.z;
                if (i36 < 8) {
                    this.z = i36 + 1;
                    invalidate();
                } else {
                    this.z = 0;
                    setButtonTypeAndInvalidate(1);
                }
            } else if (i6 == 12) {
                this.y0.setAlpha(128);
                RectF rectF8 = this.f115r0;
                int i37 = this.t;
                canvas.drawRoundRect(rectF8, i37, i37, this.y0);
                this.u0.setStrokeWidth(this.H);
                canvas.drawArc(this.f115r0, -90.0f, this.I, false, this.u0);
                int i38 = this.W;
                if (i38 != 0 && 1 == i38) {
                    this.w0.setAlpha(255);
                    this.A0 = this.w0;
                } else {
                    this.v0.setAlpha(255);
                    this.A0 = this.v0;
                }
                RectF rectF9 = this.s0;
                int i39 = this.x;
                canvas.drawRoundRect(rectF9, i39, i39, this.A0);
                if (this.I >= 360) {
                    this.I = 0;
                    setButtonTypeAndInvalidate(11);
                }
            } else if (13 == i6) {
                this.y0.setAlpha(128);
                x(canvas, false);
                this.W = 2;
                int i40 = this.y;
                if (i40 < 8) {
                    this.y = i40 + 1;
                    invalidate();
                } else {
                    this.y = 0;
                    setButtonTypeAndInvalidate(3);
                }
            }
        }
        G(canvas);
    }

    public void setButtonType(int i2) {
        f2b.u("MainShutterButton", "setButtonType, type: " + this.s + " => " + i2);
        this.s = i2;
        if (i2 == 12) {
            this.I = 0;
        }
        if (this.z != 0) {
            this.z = 0;
        }
    }

    public void setButtonTypeAndInvalidate(j8b j8bVar) {
        f2b.u("MainShutterButton", "setButtonTypeAndInvalidate, mShutterButtonType: " + j8bVar.d() + ", mInfoInsideColor: " + j8bVar.a() + ", mRingShape: " + j8bVar.c() + ", mInfoInsideRectColor: " + j8bVar.b());
        if (this.s != 4 && F()) {
            this.k0 = false;
            u();
        }
        v();
        this.i0 = j8bVar.a();
        this.j0 = j8bVar.c();
        this.W = j8bVar.b();
        setButtonType(j8bVar.d());
        int i2 = this.s;
        if (i2 == 3) {
            N();
            return;
        }
        if (i2 == 4) {
            D();
        } else if (i2 == 5 && "button_shape_dial_rotate".equals(this.j0)) {
            M();
        } else {
            invalidate();
        }
    }

    public void setCurrentGlobalAngle(float f2) {
        this.f0 = f2;
        invalidate();
    }

    public void setCurrentSweepAngle(float f2) {
        this.g0 = f2;
        invalidate();
    }

    public void setDialValue(int i2) {
        this.F = i2;
        invalidate();
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.J0 == null || this.I0 == null) {
            f2b.u("MainShutterButton", "setPressed, return because Animator is null");
            return;
        }
        boolean z2 = z != isPressed();
        super.setPressed(z);
        if (z2) {
            t();
            if (isPressed()) {
                float f2 = this.d0;
                int i2 = this.t;
                if (f2 <= i2) {
                    f2 = i2;
                }
                this.I0.setFloatValues(f2, this.G);
                this.J0.setDuration((long) (((this.G - f2) * 100.0f) / (r1 - this.t)));
                this.I0.start();
            } else {
                float f3 = this.d0;
                int i3 = this.t;
                if (f3 <= i3) {
                    f3 = i3;
                }
                this.J0.setFloatValues(f3, i3);
                this.J0.setDuration((long) (((f3 - this.t) * 100.0f) / (this.G - r1)));
                this.J0.start();
            }
            invalidate();
        }
    }

    public void setShutterButtonProgress(float f2) {
        if (this.s != 12) {
            f2b.g("MainShutterButton", "setShutterButtonProgress, button type is error, mButtonType: " + this.s);
            return;
        }
        f2b.u("MainShutterButton", "setShutterButtonProgress, progress: " + f2);
        int i2 = (int) (f2 * 360.0f);
        this.I = i2;
        if (i2 > 360) {
            this.I = LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        }
        invalidate();
    }

    public void setShutterButtonTime(int i2) {
        this.E = i2;
    }

    public final void t() {
        ValueAnimator valueAnimator = this.I0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.I0.cancel();
        }
        ValueAnimator valueAnimator2 = this.J0;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            return;
        }
        this.J0.cancel();
    }

    public final void u() {
        ObjectAnimator objectAnimator = this.o0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.n0;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
    }

    public final void v() {
        ValueAnimator valueAnimator = this.H0;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.H0.cancel();
    }

    public final void w(Canvas canvas, boolean z) {
        canvas.save();
        canvas.translate(getWidth() / 2.0f, getHeight() / 2.0f);
        canvas.rotate(180.0f);
        int i2 = 0;
        while (i2 < 60) {
            if (!z || i2 % 5 == 0) {
                int i3 = this.v;
                int i4 = this.R;
                canvas.drawLine(0.0f, i3 + i4, 0.0f, i3 + i4 + this.Q, this.z0);
            } else {
                int i5 = this.F;
                if (i5 <= 60 || i5 == 0) {
                    int i6 = i2 == i5 ? this.R : this.M;
                    int i7 = i2 == i5 ? this.Q : this.L;
                    if (i2 >= i5) {
                        int i8 = this.v;
                        canvas.drawLine(0.0f, i8 + i6, 0.0f, i8 + i6 + i7, this.z0);
                    }
                } else {
                    int i9 = i2 == i5 + (-60) ? this.R : this.M;
                    int i10 = i2 == i5 + (-60) ? this.Q : this.L;
                    if (i2 <= i5 - 60 || i5 == 0) {
                        int i11 = this.v;
                        canvas.drawLine(0.0f, i11 + i9, 0.0f, i11 + i9 + i10, this.z0);
                    }
                }
            }
            canvas.rotate(6.0f, 0.0f, 0.0f);
            i2++;
        }
        canvas.restore();
    }

    public final void x(Canvas canvas, boolean z) {
        if ("button_color_inside_red".equals(this.i0)) {
            this.w0.setAlpha(255);
            this.A0 = this.w0;
        } else if ("button_color_inside_grey".equals(this.i0)) {
            this.x0.setAlpha(51);
            this.A0 = this.x0;
        }
        if (z) {
            if (isPressed()) {
                Paint paint = this.A0;
                if (paint != null) {
                    paint.setAlpha(51);
                }
                this.y0.setAlpha(128);
            } else {
                this.y0.setAlpha(255);
            }
        }
        if (!"button_color_inside_none".equals(this.i0) && this.A0 != null) {
            float f2 = "button_shape_ring_none".equals(this.j0) ? this.u : this.v;
            canvas.drawRoundRect("button_shape_ring_none".equals(this.j0) ? this.p0 : this.q0, f2, f2, this.A0);
        }
        RectF rectF = this.f115r0;
        int i2 = this.t;
        canvas.drawRoundRect(rectF, i2, i2, this.y0);
    }

    public void y(Context context, AttributeSet attributeSet, int i2) throws Resources.NotFoundException {
        setButtonTypeAndInvalidate(new j8b(1, "button_color_inside_none", "button_shape_ring_none"));
        z(context, attributeSet, i2);
    }

    public final void z(Context context, AttributeSet attributeSet, int i2) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MainShutterButton, i2, 0);
        Resources resources = context.getResources();
        try {
            try {
                this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MainShutterButton_outside_circle_radius, resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_big_circle_radius));
                this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MainShutterButton_inside_circle_radius, resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_small_circle_radius));
                this.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MainShutterButton_inside_rec_length, resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_inside_rect_length));
                this.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MainShutterButton_inside_rec_corner_radius, resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_inside_rect_corner_radius));
                this.A = typedArrayObtainStyledAttributes.getInt(R$styleable.MainShutterButton_angleAnimationDurationMillis, 2000);
                this.B = typedArrayObtainStyledAttributes.getInt(R$styleable.MainShutterButton_sweepAnimationDurationMillis, 900);
                this.C = typedArrayObtainStyledAttributes.getInt(R$styleable.MainShutterButton_minSweepAngle, 30);
                this.h0 = 360 - (r6 * 2);
                this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.MainShutterButton_bottom_circle_radius_scaled, resources.getDimensionPixelSize(R$dimen.watch_face_shutter_button_big_circle_radius_scaled));
            } catch (Exception e2) {
                f2b.g("MainShutterButton", e2.getMessage());
            }
            this.H = this.t - this.u;
            Paint paint = new Paint();
            this.u0 = paint;
            paint.setAntiAlias(true);
            Paint paint2 = this.u0;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            this.u0.setStrokeWidth(this.H);
            this.u0.setColor(-1);
            Paint paint3 = new Paint();
            this.v0 = paint3;
            paint3.setAntiAlias(true);
            Paint paint4 = this.v0;
            Paint.Style style2 = Paint.Style.FILL;
            paint4.setStyle(style2);
            this.v0.setColor(-1);
            this.v0.setAlpha(128);
            Paint paint5 = new Paint();
            this.w0 = paint5;
            paint5.setAntiAlias(true);
            this.w0.setStyle(style2);
            this.w0.setColor(P0);
            Paint paint6 = new Paint();
            this.x0 = paint6;
            paint6.setAntiAlias(true);
            this.x0.setStyle(style2);
            this.x0.setColor(-1);
            this.x0.setAlpha(51);
            Paint paint7 = new Paint();
            this.y0 = paint7;
            paint7.setAntiAlias(true);
            this.y0.setStyle(style);
            this.y0.setStrokeWidth(this.H);
            this.y0.setColor(-1);
            Paint paint8 = new Paint();
            this.z0 = paint8;
            paint8.setAntiAlias(true);
            this.z0.setStyle(style2);
            this.z0.setColor(-1);
            L();
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void setButtonTypeAndInvalidate(int i2) {
        f2b.u("MainShutterButton", "setButtonTypeAndInvalidate, buttonType: " + i2);
        if (this.s != 4 && F()) {
            this.k0 = false;
            u();
        }
        v();
        setButtonType(i2);
        int i3 = this.s;
        if (i3 == 3) {
            N();
            return;
        }
        if (i3 == 4) {
            D();
        } else if (i3 == 5 && "button_shape_dial_rotate".equals(this.j0)) {
            M();
        } else {
            invalidate();
        }
    }

    public MainShutterButton(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.s = 1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.L = 8;
        this.M = 6;
        this.Q = 11;
        this.R = 3;
        this.W = 0;
        this.d0 = 0.0f;
        this.e0 = 0.0f;
        this.f0 = 0.0f;
        this.g0 = 0.0f;
        this.h0 = 0.0f;
        this.i0 = null;
        this.j0 = null;
        this.k0 = false;
        this.l0 = true;
        this.m0 = true;
        this.n0 = null;
        this.o0 = null;
        this.p0 = null;
        this.q0 = null;
        this.f115r0 = null;
        this.s0 = null;
        this.t0 = null;
        this.u0 = null;
        this.v0 = null;
        this.w0 = null;
        this.x0 = null;
        this.y0 = null;
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
        y(context, attributeSet, 0);
    }

    public MainShutterButton(Context context, AttributeSet attributeSet, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i2);
        this.s = 1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.I = 0;
        this.L = 8;
        this.M = 6;
        this.Q = 11;
        this.R = 3;
        this.W = 0;
        this.d0 = 0.0f;
        this.e0 = 0.0f;
        this.f0 = 0.0f;
        this.g0 = 0.0f;
        this.h0 = 0.0f;
        this.i0 = null;
        this.j0 = null;
        this.k0 = false;
        this.l0 = true;
        this.m0 = true;
        this.n0 = null;
        this.o0 = null;
        this.p0 = null;
        this.q0 = null;
        this.f115r0 = null;
        this.s0 = null;
        this.t0 = null;
        this.u0 = null;
        this.v0 = null;
        this.w0 = null;
        this.x0 = null;
        this.y0 = null;
        this.z0 = null;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.F0 = null;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = null;
        this.L0 = null;
        this.M0 = null;
        y(context, attributeSet, i2);
    }
}
