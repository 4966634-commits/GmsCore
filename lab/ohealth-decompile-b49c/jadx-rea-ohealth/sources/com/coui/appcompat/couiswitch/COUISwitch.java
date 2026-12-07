package com.coui.appcompat.couiswitch;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.Switch;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.dh2;
import com.oplus.aiunit.vision.md2;
import com.oplus.aiunit.vision.o8i;
import com.oplus.aiunit.vision.s92;
import com.oplus.aiunit.vision.v5l;
import com.oplus.aiunit.vision.yg2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusOutlineAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$bool;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$raw;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes9.dex */
public class COUISwitch extends SwitchCompat {
    public Drawable A;
    public dh2 A0;
    public Drawable B;
    public v5l B0;
    public Drawable C;
    public v5l C0;
    public Drawable D;
    public yg2 D0;
    public Drawable E;
    public int F;
    public RectF G;
    public RectF H;
    public int I;
    public int L;
    public float M;
    public float Q;
    public int R;
    public int W;
    public boolean d0;
    public float e0;
    public Paint f0;
    public Paint g0;
    public int h0;
    public final RectF i;
    public int i0;
    public boolean j;
    public int j0;
    public boolean k;
    public int k0;
    public boolean l;
    public int l0;
    public boolean m;
    public int m0;
    public String n;
    public int n0;
    public String o;
    public int o0;
    public String p;
    public int p0;
    public d q;
    public int q0;
    public AccessibilityManager r;

    /* renamed from: r0, reason: collision with root package name */
    public int f81r0;
    public AnimatorSet s;
    public int s0;
    public AnimatorSet t;
    public int t0;
    public AnimatorSet u;
    public int u0;
    public AnimatorSet v;
    public int v0;
    public float w;
    public int w0;
    public float x;
    public boolean x0;
    public float y;
    public boolean y0;
    public Drawable z;
    public ExecutorService z0;

    public class a extends ViewOutlineProvider {
        public final Rect a = new Rect();
        public OplusOutlineAdapter b;

        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            this.b = new OplusOutlineAdapter(outline, 1);
            this.a.left = (int) COUISwitch.this.i.left;
            this.a.top = (int) COUISwitch.this.i.top;
            this.a.right = (int) COUISwitch.this.i.right;
            this.a.bottom = (int) COUISwitch.this.i.bottom;
            this.b.setSmoothRoundRect(this.a, (this.a.height() * COUISwitch.this.getScaleY()) / 2.0f);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISwitch.this.performHapticFeedback(302);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            COUISwitch.this.performHapticFeedback(302);
        }
    }

    public interface d {
        void a();

        void b();
    }

    public COUISwitch(Context context) {
        this(context, null);
    }

    private int getBarColor() {
        return this.u0;
    }

    private void setBarColor(int i) {
        this.u0 = i;
        invalidate();
    }

    private boolean w() {
        return d6h.a() == 1;
    }

    private boolean x() {
        return getLayoutDirection() == 1;
    }

    public final void A(boolean z) {
        s92.e(getContext(), z ? R$raw.coui_switch_sound_on : R$raw.coui_switch_sound_off, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    public void B() {
        Drawable drawable = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_on);
        Drawable drawable2 = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_off);
        Drawable drawable3 = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_on_disable);
        Drawable drawable4 = ContextCompat.getDrawable(getContext(), R$drawable.switch_custom_track_off_disable);
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (this.s0 != 0) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable.mutate();
            gradientDrawable.setColor(this.s0);
            stateListDrawable.addState(new int[]{R.attr.state_checked, R.attr.state_enabled}, gradientDrawable);
        } else {
            stateListDrawable.addState(new int[]{R.attr.state_checked, R.attr.state_enabled}, drawable);
        }
        if (this.t0 != 0) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable2.mutate();
            gradientDrawable2.setColor(this.t0);
            stateListDrawable.addState(new int[]{-16842912, R.attr.state_enabled}, gradientDrawable2);
        } else {
            stateListDrawable.addState(new int[]{-16842912, R.attr.state_enabled}, drawable2);
        }
        if (this.v0 != 0) {
            GradientDrawable gradientDrawable3 = (GradientDrawable) drawable3.mutate();
            gradientDrawable3.setColor(this.v0);
            stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, gradientDrawable3);
        } else {
            stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, drawable3);
        }
        if (this.w0 != 0) {
            GradientDrawable gradientDrawable4 = (GradientDrawable) drawable4.mutate();
            gradientDrawable4.setColor(this.w0);
            stateListDrawable.addState(new int[]{-16842910, -16842912}, gradientDrawable4);
        } else {
            stateListDrawable.addState(new int[]{-16842910, -16842912}, drawable4);
        }
        setTrackDrawable(stateListDrawable);
    }

    public void C(boolean z, boolean z2) throws Resources.NotFoundException {
        if (z == isChecked()) {
            return;
        }
        super.setChecked(z);
        if (!this.d0) {
            z = isChecked();
            AnimatorSet animatorSet = this.v;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.v.cancel();
                this.v.end();
            }
            if (!this.y0 || !z2 || getHeight() <= 0 || getWidth() <= 0) {
                if (x()) {
                    setCircleTranslation(z ? 0 : this.L);
                } else {
                    setCircleTranslation(z ? this.L : 0);
                }
                setInnerCircleAlpha(z ? 0.0f : 1.0f);
                setBarColor(z ? this.s0 : this.t0);
            } else {
                b(z);
            }
        }
        if (this.j && this.y0) {
            A(z);
            this.j = false;
        }
        z();
        invalidate();
    }

    public final void D() {
        RectF rectF = this.G;
        float f = rectF.left;
        int i = this.R;
        this.H.set(f + i, rectF.top + i, rectF.right - i, rectF.bottom - i);
    }

    public final void E() {
        float f;
        float f2;
        float f3;
        float switchMinWidth;
        if (isChecked()) {
            if (x()) {
                f = this.j0 + this.I + this.k0;
                f2 = this.h0;
                f3 = this.M;
                switchMinWidth = (f2 * f3) + f;
            } else {
                switchMinWidth = ((getSwitchMinWidth() - this.j0) - (this.L - this.I)) + this.k0;
                f = switchMinWidth - (this.h0 * this.M);
            }
        } else if (x()) {
            int switchMinWidth2 = (getSwitchMinWidth() - this.j0) - (this.L - this.I);
            int i = this.k0;
            float f4 = switchMinWidth2 + i;
            float f5 = i + (f4 - (this.h0 * this.M));
            switchMinWidth = f4;
            f = f5;
        } else {
            f = this.j0 + this.I + this.k0;
            f2 = this.h0;
            f3 = this.M;
            switchMinWidth = (f2 * f3) + f;
        }
        int i2 = this.W;
        float f6 = ((i2 - r3) / 2.0f) + this.k0;
        this.G.set(f, f6, switchMinWidth, this.h0 + f6);
    }

    public final void F() {
        this.f0.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
    }

    public void G() {
        if (this.l) {
            return;
        }
        AccessibilityManager accessibilityManager = this.r;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            announceForAccessibility(this.p);
        }
        this.l = true;
        if (this.d0) {
            this.u.start();
        } else {
            this.s.start();
        }
        d dVar = this.q;
        if (dVar != null) {
            dVar.a();
        }
        invalidate();
    }

    public void H() {
        AccessibilityManager accessibilityManager;
        if (this.m && (accessibilityManager = this.r) != null && accessibilityManager.isEnabled()) {
            announceForAccessibility(isChecked() ? this.o : this.n);
        }
        AnimatorSet animatorSet = this.s;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.s.cancel();
        }
        AnimatorSet animatorSet2 = this.u;
        if (animatorSet2 != null && animatorSet2.isRunning()) {
            this.u.cancel();
        }
        if (this.l) {
            if (!this.d0) {
                this.t.start();
            }
            setCircleScale(1.0f);
            this.l = false;
            toggle();
            d dVar = this.q;
            if (dVar != null) {
                dVar.b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z) {
        int i;
        if (this.v == null) {
            this.v = new AnimatorSet();
        }
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        int i2 = this.I;
        if (x()) {
            i = z ? 0 : this.L;
        } else if (z) {
            i = this.L;
        }
        this.v.setInterpolator(interpolatorCreate);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "circleScaleX", 1.0f, 1.3f);
        objectAnimatorOfFloat.setDuration(133L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "circleScaleX", 1.3f, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(133L);
        objectAnimatorOfFloat2.setDuration(250L);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "circleTranslation", i2, i);
        objectAnimatorOfInt.setDuration(383L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "innerCircleAlpha", this.e0, z ? 0.0f : 1.0f);
        objectAnimatorOfFloat3.setDuration(100L);
        ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(this, "barColor", getBarColor(), z ? this.s0 : this.t0);
        objectAnimatorOfArgb.setDuration(450L);
        this.v.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfInt).with(objectAnimatorOfFloat3).with(objectAnimatorOfArgb);
        this.v.start();
    }

    public final Drawable c() {
        return v() ? isChecked() ? this.B : this.C : isChecked() ? this.D : this.E;
    }

    public final boolean d() {
        return true;
    }

    public final void e() {
        this.B0 = new v5l(this, "hover", 0, zb2.a(getContext(), R$attr.couiColorHover));
        this.C0 = new v5l(this, "press", 0, zb2.a(getContext(), R$attr.couiColorPress));
        this.B0.l(0.3f);
        this.B0.k(0.0f);
        this.C0.l(0.3f);
        this.C0.k(0.0f);
    }

    public final void f() {
        Drawable trackDrawable;
        if (d() && (trackDrawable = getTrackDrawable()) != null) {
            if (isEnabled()) {
                trackDrawable.setTint(ColorUtils.compositeColors(this.C0.g(), ColorUtils.compositeColors(this.B0.g(), this.u0)));
            } else {
                trackDrawable.setTint(isChecked() ? this.v0 : this.w0);
            }
        }
    }

    public final void g(Canvas canvas) {
        if (this.l) {
            canvas.save();
            float f = this.w;
            canvas.scale(f, f, this.G.centerX(), this.G.centerY());
            canvas.rotate(this.y, this.G.centerX(), this.G.centerY());
            Drawable drawable = this.z;
            if (drawable != null) {
                RectF rectF = this.G;
                drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.z.setAlpha((int) (this.x * 255.0f));
                this.z.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Switch.class.getName();
    }

    public final int getOuterCircleUncheckedColor() {
        return this.n0;
    }

    public final void h(Canvas canvas) {
        canvas.save();
        float f = this.Q;
        canvas.scale(f, f, this.G.centerX(), this.G.centerY());
        this.f0.setColor(isChecked() ? this.m0 : this.n0);
        if (!isEnabled()) {
            this.f0.setColor(isChecked() ? this.f81r0 : this.q0);
        }
        float f2 = this.h0 / 2.0f;
        canvas.drawRoundRect(this.G, f2, f2, this.f0);
        canvas.restore();
    }

    public final void i(Canvas canvas) {
        canvas.save();
        Drawable drawableC = c();
        drawableC.setAlpha(k());
        int i = this.k0;
        int switchMinWidth = getSwitchMinWidth();
        int i2 = this.k0;
        drawableC.setBounds(i, i, switchMinWidth + i2, this.W + i2);
        c().draw(canvas);
        canvas.restore();
    }

    public final void j(Canvas canvas) {
        if (this.l) {
            int width = (getWidth() - this.h0) / 2;
            int width2 = (getWidth() + this.h0) / 2;
            int height = (getHeight() - this.h0) / 2;
            int height2 = (getHeight() + this.h0) / 2;
            int width3 = getWidth() / 2;
            int height3 = getHeight() / 2;
            canvas.save();
            canvas.rotate(this.y, width3, height3);
            this.A.setBounds(width, height, width2, height2);
            this.A.draw(canvas);
            canvas.restore();
        }
    }

    public final int k() {
        return (int) ((isEnabled() ? 1.0f : 0.5f) * 255.0f);
    }

    public final void l() {
        q();
        s();
        t();
    }

    public final void m(TypedArray typedArray, Context context) throws Resources.NotFoundException {
        this.z = typedArray.getDrawable(R$styleable.COUISwitch_loadingDrawable);
        this.W = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_barHeight, 0);
        this.R = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_outerCircleStrokeWidth, 0);
        this.h0 = typedArray.getDimensionPixelOffset(R$styleable.COUISwitch_outerCircleWidth, 0);
        this.i0 = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_innerCircleWidth, 0);
        this.j0 = typedArray.getDimensionPixelSize(R$styleable.COUISwitch_circlePadding, 0);
        this.l0 = typedArray.getColor(R$styleable.COUISwitch_innerCircleColor, 0);
        this.m0 = typedArray.getColor(R$styleable.COUISwitch_outerCircleColor, 0);
        this.o0 = typedArray.getColor(R$styleable.COUISwitch_innerCircleUncheckedDisabledColor, 0);
        this.n0 = typedArray.getColor(R$styleable.COUISwitch_outerUnCheckedCircleColor, 0);
        this.p0 = typedArray.getColor(R$styleable.COUISwitch_innerCircleCheckedDisabledColor, 0);
        this.q0 = typedArray.getColor(R$styleable.COUISwitch_outerCircleUncheckedDisabledColor, 0);
        this.f81r0 = typedArray.getColor(R$styleable.COUISwitch_outerCircleCheckedDisabledColor, 0);
        this.v0 = typedArray.getColor(R$styleable.COUISwitch_barUncheckedDisabledColor, zb2.a(context, R$attr.couiColorPrimary) & 1308622847);
        boolean z = getContext().getResources().getBoolean(R$bool.coui_switch_theme_enable);
        this.d0 = z;
        if (z) {
            this.A = typedArray.getDrawable(R$styleable.COUISwitch_themedLoadingDrawable);
            this.B = typedArray.getDrawable(R$styleable.COUISwitch_themedLoadingCheckedBackground);
            this.C = typedArray.getDrawable(R$styleable.COUISwitch_themedLoadingUncheckedBackground);
            this.D = typedArray.getDrawable(R$styleable.COUISwitch_themedCheckedDrawable);
            this.E = typedArray.getDrawable(R$styleable.COUISwitch_themedUncheckedDrawable);
        }
    }

    public final void n() {
        if (!w() || this.d0) {
            return;
        }
        setOutlineProvider(new a());
        setClipToOutline(true);
        o8i.b(this);
    }

    public final void o() {
        this.f0 = new Paint(1);
        F();
        this.g0 = new Paint(1);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.y0 = true;
        s92.h(getContext(), R$raw.coui_switch_sound_on, R$raw.coui_switch_sound_off);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.y0 = false;
        ExecutorService executorService = this.z0;
        if (executorService == null || u(executorService)) {
            return;
        }
        this.z0.shutdown();
        this.z0 = null;
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.d0) {
            i(canvas);
            j(canvas);
            return;
        }
        f();
        E();
        D();
        super.onDraw(canvas);
        h(canvas);
        g(canvas);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.m) {
            accessibilityNodeInfo.setText(isChecked() ? this.n : this.o);
        } else {
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setText(isChecked() ? this.n : this.o);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int switchMinWidth = getSwitchMinWidth();
        int i3 = this.k0;
        setMeasuredDimension(switchMinWidth + (i3 * 2), this.W + (i3 * 2));
        if (this.x0) {
            return;
        }
        this.x0 = true;
        if (x()) {
            this.I = isChecked() ? 0 : this.L;
        } else {
            this.I = isChecked() ? this.L : 0;
        }
        this.e0 = isChecked() ? 0.0f : 1.0f;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i.set(0.0f, 0.0f, i, i2);
        if (w()) {
            invalidateOutline();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isClickable() || isFocusable()) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.C0.d(10000.0f, true);
            } else if (actionMasked == 1) {
                this.j = true;
                this.k = true;
                this.C0.d(0.0f, true);
                if (this.m && isEnabled()) {
                    G();
                    return false;
                }
            } else if (actionMasked == 3) {
                this.C0.d(0.0f, true);
            }
        }
        if (this.l) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        AnimatorSet animatorSet4;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            if (this.d0 && (animatorSet4 = this.u) != null && animatorSet4.isPaused()) {
                this.u.resume();
                return;
            } else {
                if (this.d0 || (animatorSet3 = this.s) == null || !animatorSet3.isPaused()) {
                    return;
                }
                this.s.resume();
                return;
            }
        }
        if (this.d0 && (animatorSet2 = this.u) != null && animatorSet2.isRunning()) {
            this.u.pause();
        } else {
            if (this.d0 || (animatorSet = this.s) == null || !animatorSet.isRunning()) {
                return;
            }
            this.s.pause();
        }
    }

    public final void p(Context context) {
        this.k0 = context.getResources().getDimensionPixelSize(R$dimen.coui_switch_padding);
        this.n = getResources().getString(R$string.switch_on);
        this.o = getResources().getString(R$string.switch_off);
        this.p = getResources().getString(R$string.switch_loading);
        this.L = (getSwitchMinWidth() - (this.j0 * 2)) - this.h0;
        this.s0 = zb2.a(context, R$attr.couiColorPrimary);
        this.t0 = zb2.a(context, R$attr.couiColorControls);
        this.u0 = isChecked() ? this.s0 : this.t0;
        this.w0 = zb2.a(context, R$attr.couiColorPressBackground);
        setTrackTintMode(PorterDuff.Mode.SRC);
    }

    public final void q() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.s = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "circleScale", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat.setDuration(433L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "loadingScale", 0.5f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat2.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "loadingAlpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat3.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setDuration(800L);
        objectAnimatorOfFloat4.setInterpolator(new md2());
        this.s.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4);
    }

    public final void r() {
        Drawable background = getBackground();
        dh2 dh2Var = new dh2(getContext());
        this.A0 = dh2Var;
        RectF rectF = this.i;
        Resources resources = getContext().getResources();
        int i = R$dimen.bar_radius;
        dh2Var.w(rectF, resources.getDimensionPixelOffset(i), getContext().getResources().getDimensionPixelOffset(i));
        if (background == null) {
            background = new ColorDrawable(0);
        }
        Drawable[] drawableArr = {background, this.A0};
        setDefaultFocusHighlightEnabled(false);
        yg2 yg2Var = new yg2(drawableArr);
        this.D0 = yg2Var;
        super.setBackground(yg2Var);
    }

    public final void s() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.3f, 0.0f, 0.1f, 1.0f);
        this.t = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "loadingAlpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat.setDuration(100L);
        this.t.play(objectAnimatorOfFloat);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        yg2 yg2Var = this.D0;
        if (yg2Var == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            yg2Var.i(new ColorDrawable(0));
        } else {
            yg2Var.i(drawable);
        }
    }

    public final void setBarCheckedColor(int i) {
        this.s0 = i;
        if (isChecked()) {
            this.u0 = this.s0;
        }
        B();
        invalidate();
    }

    public final void setBarCheckedDisabledColor(int i) {
        this.v0 = i;
        B();
        invalidate();
    }

    public final void setBarUnCheckedColor(int i) {
        this.t0 = i;
        if (!isChecked()) {
            this.u0 = this.t0;
        }
        B();
        invalidate();
    }

    public final void setBarUncheckedDisabledColor(int i) {
        this.w0 = i;
        B();
        invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        C(z, true);
    }

    public void setCheckedDrawable(Drawable drawable) {
        this.D = drawable;
    }

    public void setCircleScale(float f) {
        this.Q = f;
        invalidate();
    }

    public void setCircleScaleX(float f) {
        this.M = f;
        invalidate();
    }

    public void setCircleTranslation(int i) {
        this.I = i;
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.f0 == null) {
            this.f0 = new Paint(1);
        }
        if (z) {
            F();
        } else {
            this.f0.clearShadowLayer();
        }
    }

    @Override // android.view.View
    public void setHovered(boolean z) {
        super.setHovered(z);
        if (isEnabled()) {
            this.B0.d(z ? 10000.0f : 0.0f, true);
        }
    }

    public void setInnerCircleAlpha(float f) {
        this.e0 = f;
        invalidate();
    }

    public void setInnerCircleColor(int i) {
        this.l0 = i;
    }

    public void setLoadingAlpha(float f) {
        this.x = f;
        invalidate();
    }

    public void setLoadingDrawable(Drawable drawable) {
        this.z = drawable;
    }

    public void setLoadingRotation(float f) {
        this.y = f;
        invalidate();
    }

    public void setLoadingScale(float f) {
        this.w = f;
        invalidate();
    }

    public void setLoadingStyle(boolean z) {
        this.m = z;
    }

    public void setOnLoadingStateChangedListener(d dVar) {
        this.q = dVar;
    }

    public void setOuterCircleColor(int i) {
        this.m0 = i;
    }

    public void setOuterCircleStrokeWidth(int i) {
        this.R = i;
    }

    public final void setOuterCircleUncheckedColor(int i) {
        this.n0 = i;
        invalidate();
    }

    public void setShouldPlaySound(boolean z) {
        this.j = z;
    }

    public void setTactileFeedbackEnabled(boolean z) {
        this.k = z;
    }

    public void setThemedLoadingCheckedBackground(Drawable drawable) {
        this.B = drawable;
    }

    public void setThemedLoadingUncheckedBackground(Drawable drawable) {
        this.C = drawable;
    }

    public void setUncheckedDrawable(Drawable drawable) {
        this.E = drawable;
    }

    public final void t() {
        this.u = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setInterpolator(new md2());
        this.u.play(objectAnimatorOfFloat);
    }

    public final boolean u(ExecutorService executorService) {
        if (!(executorService instanceof ThreadPoolExecutor)) {
            return executorService.isShutdown();
        }
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
        return threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminated();
    }

    public boolean v() {
        return this.l;
    }

    public boolean y() {
        return this.k;
    }

    public final void z() {
        if (y()) {
            ExecutorService executorService = this.z0;
            if (executorService == null || u(executorService)) {
                this.z0 = Executors.newSingleThreadExecutor();
            }
            try {
                this.z0.execute(new b());
            } catch (RejectedExecutionException unused) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                this.z0 = executorServiceNewSingleThreadExecutor;
                try {
                    executorServiceNewSingleThreadExecutor.execute(new c());
                } catch (RejectedExecutionException e) {
                    Log.e("COUISwitch", "Failed to execute haptic feedback due to executor shutdown.", e);
                }
            }
            setTactileFeedbackEnabled(false);
        }
    }

    public COUISwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSwitchStyle);
    }

    public COUISwitch(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.i = new RectF();
        this.l = false;
        this.m = false;
        this.v = new AnimatorSet();
        this.G = new RectF();
        this.H = new RectF();
        this.M = 1.0f;
        this.Q = 1.0f;
        this.x0 = false;
        setSoundEffectsEnabled(false);
        cc2.c(this, false);
        this.r = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.F = attributeSet.getStyleAttribute();
        } else {
            this.F = i;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISwitch, i, 0);
        m(typedArrayObtainStyledAttributes, context);
        typedArrayObtainStyledAttributes.recycle();
        l();
        o();
        p(context);
        r();
        e();
        n();
    }
}
