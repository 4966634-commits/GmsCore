package com.coui.appcompat.progressbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.graphics.ColorUtils;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.mh2;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.progressbar.R$color;
import com.support.progressbar.R$dimen;
import com.support.progressbar.R$drawable;
import com.support.progressbar.R$string;
import com.support.progressbar.R$style;
import com.support.progressbar.R$styleable;
import java.util.Locale;

/* loaded from: classes9.dex */
public class COUIInstallLoadProgress extends COUILoadProgress {
    public static final int[] d1 = {R$attr.couiColorPrimary, R$attr.couiColorSecondary};
    public int A0;
    public ColorStateList B0;
    public int C0;
    public final String D;
    public boolean D0;
    public final boolean E;
    public int E0;
    public TextPaint F;
    public ColorStateList F0;
    public String G;
    public int G0;
    public int H;
    public int H0;
    public int I;
    public float I0;
    public float J0;
    public float K0;
    public ColorStateList L;
    public Locale L0;
    public int M;
    public int M0;
    public int N0;
    public int O0;
    public int P0;
    public String Q;
    public float Q0;
    public Paint.FontMetricsInt R;
    public boolean R0;
    public int S0;
    public float[] T0;
    public ValueAnimator U0;
    public ValueAnimator V0;
    public int W;
    public Interpolator W0;
    public Interpolator X0;
    public int Y0;
    public Context Z0;
    public boolean a1;
    public String b1;
    public OplusPathAdapter c1;
    public Paint d0;
    public int e0;
    public boolean f0;
    public Path g0;
    public int h0;
    public int i0;
    public float j0;
    public int k0;
    public int l0;
    public Bitmap m0;
    public Bitmap n0;
    public Bitmap o0;
    public Paint p0;
    public Paint q0;

    /* renamed from: r0, reason: collision with root package name */
    public Paint f88r0;
    public Drawable s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public ColorStateList z0;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setPath(COUIInstallLoadProgress.this.g0);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIInstallLoadProgress.this.J0 = ((Float) valueAnimator.getAnimatedValue("brightnessHolder")).floatValue();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue("narrowHolderX")).floatValue();
            float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("narrowHolderY")).floatValue();
            float fFloatValue3 = ((Float) valueAnimator.getAnimatedValue("narrowHolderFont")).floatValue();
            if (fFloatValue < COUIInstallLoadProgress.this.getMeasuredWidth() * 0.005f && fFloatValue2 < COUIInstallLoadProgress.this.getMeasuredHeight() * 0.005f) {
                fFloatValue = COUIInstallLoadProgress.this.getMeasuredWidth() * 0.005f;
                fFloatValue2 = COUIInstallLoadProgress.this.getMeasuredHeight() * 0.005f;
            }
            COUIInstallLoadProgress.this.P0 = (int) (fFloatValue + 0.5d);
            COUIInstallLoadProgress.this.O0 = (int) (fFloatValue2 + 0.5d);
            COUIInstallLoadProgress.this.Q0 = fFloatValue3;
            COUIInstallLoadProgress.this.K();
            COUIInstallLoadProgress.this.invalidate();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIInstallLoadProgress.this.j0 = ((Float) valueAnimator.getAnimatedValue("circleRadiusHolder")).floatValue();
            COUIInstallLoadProgress.this.J0 = ((Float) valueAnimator.getAnimatedValue("circleBrightnessHolder")).floatValue();
            COUIInstallLoadProgress.this.invalidate();
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIInstallLoadProgress.this.J0 = ((Float) valueAnimator.getAnimatedValue("brightnessHolder")).floatValue();
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue("narrowHolderX")).floatValue();
            float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue("narrowHolderY")).floatValue();
            COUIInstallLoadProgress.this.Q0 = ((Float) valueAnimator.getAnimatedValue("narrowHolderFont")).floatValue();
            COUIInstallLoadProgress.this.P0 = (int) (fFloatValue + 0.5d);
            COUIInstallLoadProgress.this.O0 = (int) (fFloatValue2 + 0.5d);
            COUIInstallLoadProgress.this.K();
            COUIInstallLoadProgress.this.invalidate();
        }
    }

    public class e extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean i;

        public e(boolean z) {
            this.i = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.i) {
                COUIInstallLoadProgress.super.performClick();
            }
        }
    }

    public class f implements ValueAnimator.AnimatorUpdateListener {
        public f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            COUIInstallLoadProgress.this.j0 = ((Float) valueAnimator.getAnimatedValue("circleRadiusHolder")).floatValue();
            COUIInstallLoadProgress.this.J0 = ((Float) valueAnimator.getAnimatedValue("circleBrightnessHolder")).floatValue();
            COUIInstallLoadProgress.this.k0 = ((Integer) valueAnimator.getAnimatedValue("circleInAlphaHolder")).intValue();
            COUIInstallLoadProgress.this.l0 = ((Integer) valueAnimator.getAnimatedValue("circleOutAlphaHolder")).intValue();
            COUIInstallLoadProgress.this.invalidate();
        }
    }

    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            COUIInstallLoadProgress.super.performClick();
        }
    }

    public COUIInstallLoadProgress(Context context) {
        this(context, null);
    }

    private boolean B() {
        return d6h.a() == 1;
    }

    private void H() {
        if (this.a1) {
            performHapticFeedback(302);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        if (this.w0 == 2) {
            float f2 = (float) ((this.t0 * 1.0d) / 2.0d);
            float f3 = (float) ((this.v0 * 1.0d) / 2.0d);
            float f4 = this.j0;
            og2.a(this.g0, new RectF(f2 - f4, f3 - f4, f2 + f4, f3 + f4), this.W);
            return;
        }
        float f5 = this.P0;
        float f6 = this.O0;
        float width = getWidth() - this.P0;
        float height = getHeight() - this.O0;
        RectF rectF = new RectF(f5, f6, width, height);
        if (!B()) {
            og2.a(this.g0, rectF, ((height - f6) / 2.0f) - this.I0);
        } else {
            this.g0.reset();
            this.c1.addSmoothRoundRect(rectF, (rectF.height() * getScaleY()) / 2.0f, (rectF.height() * getScaleY()) / 2.0f, Path.Direction.CCW);
            invalidateOutline();
        }
    }

    private void b() {
        if (this.w0 == 2) {
            return;
        }
        TextPaint textPaint = new TextPaint(1);
        this.F = textPaint;
        textPaint.setAntiAlias(true);
        int i = this.I;
        if (i == 0) {
            i = this.H;
        }
        int i2 = this.M0;
        this.N0 = i2;
        if (i2 == -1) {
            this.N0 = this.L.getColorForState(getDrawableState(), zb2.b(getContext(), R$attr.couiDefaultTextColor, 0));
        }
        this.F.setTextSize(i);
        ua2.a(this.F, true);
        this.R = this.F.getFontMetricsInt();
        s();
    }

    private void t(ValueAnimator valueAnimator) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        valueAnimator.cancel();
    }

    private int u(Context context, float f2) {
        return (int) ((f2 * context.getResources().getDisplayMetrics().density) + 0.5d);
    }

    public static boolean z(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.toString(str.charAt(i2)).matches("^[一-龥]{1}$")) {
                i++;
            }
        }
        return i > 0;
    }

    public final String A(String str) {
        int iLastIndexOf;
        return (z(str) || (iLastIndexOf = str.lastIndexOf(32)) <= 0) ? str : str.substring(0, iLastIndexOf);
    }

    public final boolean C(Locale locale) {
        return "zh".equalsIgnoreCase(locale.getLanguage());
    }

    public final void D(Canvas canvas, float f2, float f3, float f4, float f5) {
        Drawable drawable = this.s;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.s.getIntrinsicHeight();
            int i = ((int) (f4 - intrinsicWidth)) / 2;
            int i2 = ((int) (f5 - intrinsicHeight)) / 2;
            int i3 = intrinsicWidth + i;
            int i4 = intrinsicHeight + i2;
            this.s.setBounds(i, i2, i3, i4);
            Drawable drawable2 = this.s;
            int i5 = this.N0;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            drawable2.setColorFilter(i5, mode);
            this.s.draw(canvas);
            if (this.f0) {
                canvas.save();
                this.t.setBounds(i, i2, i3, i4);
                this.t.setColorFilter(this.G0, mode);
                if (ViewUtils.isLayoutRtl(this)) {
                    canvas.clipRect(f4 - this.e0, f3, f4, f5);
                } else {
                    canvas.clipRect(f2, f3, this.e0, f5);
                }
                this.t.draw(canvas);
                canvas.restore();
                this.f0 = false;
            }
        }
    }

    public final void E(Canvas canvas, float f2, float f3, boolean z, Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.p0.setColor(this.z0 == null ? w(this.x0) : this.A0);
        if (!z) {
            this.p0.setColor(this.B0 == null ? w(this.y0) : this.C0);
        }
        int width = (this.t0 - bitmap.getWidth()) / 2;
        int height = (this.v0 - bitmap.getHeight()) / 2;
        this.q0.setAlpha(this.k0);
        this.f88r0.setAlpha(this.l0);
        canvas.save();
        canvas.clipPath(this.g0);
        canvas.drawColor(this.p0.getColor());
        float f4 = width;
        float f5 = height;
        canvas.drawBitmap(bitmap, f4, f5, this.q0);
        canvas.drawBitmap(bitmap2, f4, f5, this.f88r0);
        canvas.restore();
        canvas.save();
    }

    public final void F(Canvas canvas, float f2, float f3, float f4, float f5, boolean z, float f6, float f7) {
        canvas.translate(f6, f7);
        this.d0.setColor(this.z0 == null ? w(this.x0) : this.A0);
        if (!z) {
            this.d0.setColor(this.B0 == null ? w(this.y0) : this.C0);
        }
        canvas.drawPath(this.g0, this.d0);
        canvas.translate(-f6, -f7);
    }

    public final void G(Canvas canvas, float f2, float f3, float f4, float f5) {
        if (this.G != null) {
            this.F.setTextSize(this.H * this.Q0);
            float fMeasureText = this.F.measureText(this.G);
            float f6 = this.M + (((f4 - fMeasureText) - (r1 * 2)) / 2.0f);
            Paint.FontMetricsInt fontMetricsInt = this.R;
            float f7 = ((f5 - fontMetricsInt.descent) - fontMetricsInt.ascent) / 2.0f;
            canvas.drawText(this.G, f6, f7, this.F);
            if (this.f0) {
                this.F.setColor(this.G0);
                canvas.save();
                if (ViewUtils.isLayoutRtl(this)) {
                    canvas.clipRect(f4 - this.e0, f3, f4, f5);
                } else {
                    canvas.clipRect(f2, f3, this.e0, f5);
                }
                canvas.drawText(this.G, f6, f7, this.F);
                canvas.restore();
                this.f0 = false;
            }
        }
    }

    public final void I(boolean z) {
        H();
        if (this.R0) {
            t(this.U0);
            int i = this.w0;
            if (i == 0 || i == 1) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", this.J0, 1.0f), PropertyValuesHolder.ofFloat("narrowHolderX", this.P0, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderY", this.O0, 0.0f), PropertyValuesHolder.ofFloat("narrowHolderFont", this.Q0, 1.0f));
                this.V0 = valueAnimatorOfPropertyValuesHolder;
                valueAnimatorOfPropertyValuesHolder.setInterpolator(this.X0);
                this.V0.setDuration(340L);
                this.V0.addUpdateListener(new d());
                this.V0.addListener(new e(z));
                this.V0.start();
            } else if (i == 2) {
                ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.j0, this.i0), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.J0, 1.0f), PropertyValuesHolder.ofInt("circleInAlphaHolder", 0, 255), PropertyValuesHolder.ofInt("circleOutAlphaHolder", 255, 0));
                this.V0 = valueAnimatorOfPropertyValuesHolder2;
                valueAnimatorOfPropertyValuesHolder2.setInterpolator(this.X0);
                this.V0.setDuration(340L);
                this.V0.addUpdateListener(new f());
                this.V0.addListener(new g());
                this.V0.start();
            }
            this.R0 = false;
        }
    }

    public final void J() {
        if (this.R0) {
            return;
        }
        t(this.V0);
        int i = this.w0;
        if (i == 0 || i == 1) {
            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("brightnessHolder", 1.0f, this.K0), PropertyValuesHolder.ofFloat("narrowHolderX", 0.0f, getMeasuredWidth() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderY", 0.0f, getMeasuredHeight() * 0.05f), PropertyValuesHolder.ofFloat("narrowHolderFont", 1.0f, 0.92f));
            this.U0 = valueAnimatorOfPropertyValuesHolder;
            valueAnimatorOfPropertyValuesHolder.setInterpolator(this.W0);
            this.U0.setDuration(200L);
            this.U0.addUpdateListener(new b());
            this.U0.start();
        } else if (i == 2) {
            ValueAnimator valueAnimatorOfPropertyValuesHolder2 = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("circleRadiusHolder", this.j0, this.i0 * 0.9f), PropertyValuesHolder.ofFloat("circleBrightnessHolder", this.J0, this.K0));
            this.U0 = valueAnimatorOfPropertyValuesHolder2;
            valueAnimatorOfPropertyValuesHolder2.setInterpolator(this.W0);
            this.U0.setDuration(200L);
            this.U0.addUpdateListener(new c());
            this.U0.start();
        }
        this.R0 = true;
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.w0 == 2) {
            Bitmap bitmap = this.m0;
            if (bitmap == null || bitmap.isRecycled()) {
                Bitmap bitmapV = v(R$drawable.coui_install_load_progress_circle_load);
                this.m0 = bitmapV;
                this.m0 = mh2.a(bitmapV, this.z0 == null ? this.x0 : this.A0);
            }
            Bitmap bitmap2 = this.n0;
            if (bitmap2 == null || bitmap2.isRecycled()) {
                this.n0 = v(R$drawable.coui_install_load_progress_circle_reload);
            }
            Bitmap bitmap3 = this.o0;
            if (bitmap3 == null || bitmap3.isRecycled()) {
                this.o0 = v(R$drawable.coui_install_load_progress_circle_pause);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        Locale locale = Locale.getDefault();
        if (this.w0 != 0 || this.L0.getLanguage().equalsIgnoreCase(locale.getLanguage())) {
            return;
        }
        this.L0 = locale;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
        if (C(this.L0)) {
            this.t0 -= dimensionPixelSize;
            this.u0 -= dimensionPixelSize;
        } else {
            this.t0 += dimensionPixelSize;
            this.u0 += dimensionPixelSize;
        }
        invalidate();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.view.View
    public void onDetachedFromWindow() {
        if (this.w0 == 2) {
            Bitmap bitmap = this.m0;
            if (bitmap != null && !bitmap.isRecycled()) {
                this.m0.recycle();
            }
            Bitmap bitmap2 = this.o0;
            if (bitmap2 != null && !bitmap2.isRecycled()) {
                this.o0.recycle();
            }
            Bitmap bitmap3 = this.n0;
            if (bitmap3 != null && !bitmap3.isRecycled()) {
                this.n0.recycle();
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.progressbar.COUILoadProgress, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        double d2;
        float f2;
        float f3;
        boolean z;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        float f8;
        COUIInstallLoadProgress cOUIInstallLoadProgress = this;
        super.onDraw(canvas);
        float f9 = cOUIInstallLoadProgress.P0;
        float f10 = cOUIInstallLoadProgress.O0;
        float width = cOUIInstallLoadProgress.getWidth() - cOUIInstallLoadProgress.P0;
        float height = cOUIInstallLoadProgress.getHeight() - cOUIInstallLoadProgress.O0;
        int i2 = cOUIInstallLoadProgress.m;
        if (i2 == 3) {
            if (cOUIInstallLoadProgress.w0 == 2) {
                cOUIInstallLoadProgress.E(canvas, (float) ((cOUIInstallLoadProgress.t0 * 1.0d) / 2.0d), (float) ((cOUIInstallLoadProgress.v0 * 1.0d) / 2.0d), true, cOUIInstallLoadProgress.n0, cOUIInstallLoadProgress.o0);
                return;
            }
            F(canvas, f9, f10, width, height, true, 0.0f, 0.0f);
            this.F.setColor(this.D0 ? this.E0 : this.H0);
            this.f0 = false;
            if (this.s == null) {
                G(canvas, f9, f10, this.t0, this.v0);
                return;
            } else {
                D(canvas, f9, f10, this.t0, this.v0);
                return;
            }
        }
        float f11 = f9;
        float f12 = f10;
        if (i2 == 0) {
            int i3 = cOUIInstallLoadProgress.w0;
            if (i3 == 2) {
                d2 = 2.0d;
                z = true;
                cOUIInstallLoadProgress.E(canvas, (float) ((cOUIInstallLoadProgress.t0 * 1.0d) / 2.0d), (float) ((cOUIInstallLoadProgress.v0 * 1.0d) / 2.0d), false, cOUIInstallLoadProgress.m0, cOUIInstallLoadProgress.o0);
                cOUIInstallLoadProgress = this;
                f2 = width;
                f3 = height;
            } else {
                d2 = 2.0d;
                z = true;
                if (i3 == 1) {
                    cOUIInstallLoadProgress = this;
                    f7 = f11;
                    f8 = f12;
                    f2 = width;
                    f3 = height;
                    cOUIInstallLoadProgress.F(canvas, f7, f8, f2, f3, true, 0.0f, 0.0f);
                } else {
                    f7 = f11;
                    f8 = f12;
                    f2 = width;
                    f3 = height;
                    cOUIInstallLoadProgress = this;
                    cOUIInstallLoadProgress.F(canvas, f7, f8, f2, f3, false, 0.0f, 0.0f);
                }
                f11 = f7;
                f12 = f8;
            }
            int i4 = cOUIInstallLoadProgress.w0;
            if (i4 == z) {
                cOUIInstallLoadProgress.F.setColor(cOUIInstallLoadProgress.D0 ? cOUIInstallLoadProgress.E0 : cOUIInstallLoadProgress.H0);
            } else if (i4 == 0) {
                cOUIInstallLoadProgress.F.setColor(cOUIInstallLoadProgress.F0 == null ? cOUIInstallLoadProgress.x0 : cOUIInstallLoadProgress.E0);
            }
        } else {
            d2 = 2.0d;
            f2 = width;
            f3 = height;
            z = true;
        }
        int i5 = cOUIInstallLoadProgress.m;
        if (i5 != z && i5 != 2) {
            f5 = f11;
            f6 = f12;
        } else if (cOUIInstallLoadProgress.w0 == 2) {
            if (i5 == z) {
                cOUIInstallLoadProgress.E(canvas, (float) ((cOUIInstallLoadProgress.t0 * 1.0d) / d2), (float) ((cOUIInstallLoadProgress.v0 * 1.0d) / d2), true, cOUIInstallLoadProgress.o0, cOUIInstallLoadProgress.n0);
            } else if (i5 == 2) {
                cOUIInstallLoadProgress.E(canvas, (float) ((cOUIInstallLoadProgress.t0 * 1.0d) / d2), (float) ((cOUIInstallLoadProgress.v0 * 1.0d) / d2), true, cOUIInstallLoadProgress.n0, cOUIInstallLoadProgress.o0);
            }
            f5 = f11;
            f6 = f12;
        } else {
            if (cOUIInstallLoadProgress.p) {
                f4 = cOUIInstallLoadProgress.q;
                i = cOUIInstallLoadProgress.o;
            } else {
                f4 = cOUIInstallLoadProgress.n;
                i = cOUIInstallLoadProgress.o;
            }
            float f13 = f4 / i;
            int i6 = cOUIInstallLoadProgress.t0;
            cOUIInstallLoadProgress.e0 = ((int) (f13 * (i6 - (r3 * 2)))) + cOUIInstallLoadProgress.P0;
            f5 = f11;
            f6 = f12;
            cOUIInstallLoadProgress.F(canvas, f5, f6, f2, f3, false, 0.0f, 0.0f);
            canvas.save();
            if (ViewUtils.isLayoutRtl(cOUIInstallLoadProgress)) {
                canvas.translate(0.0f, 0.0f);
                canvas.clipRect((f2 - cOUIInstallLoadProgress.e0) + 0.0f, f6, f2, cOUIInstallLoadProgress.v0);
                canvas.translate(-0.0f, 0.0f);
            } else {
                canvas.clipRect(f5, f6, cOUIInstallLoadProgress.e0, cOUIInstallLoadProgress.v0);
            }
            if (cOUIInstallLoadProgress.w0 != 2) {
                cOUIInstallLoadProgress.F(canvas, f5, f6, f2, f3, true, 0.0f, 0.0f);
                canvas.restore();
            }
            cOUIInstallLoadProgress.f0 = z;
            cOUIInstallLoadProgress.F.setColor(cOUIInstallLoadProgress.F0 == null ? cOUIInstallLoadProgress.x0 : cOUIInstallLoadProgress.E0);
        }
        if (cOUIInstallLoadProgress.w0 != 2) {
            if (cOUIInstallLoadProgress.s == null) {
                cOUIInstallLoadProgress.G(canvas, f5, f6, cOUIInstallLoadProgress.t0, cOUIInstallLoadProgress.v0);
            } else {
                cOUIInstallLoadProgress.D(canvas, f5, f6, cOUIInstallLoadProgress.t0, cOUIInstallLoadProgress.v0);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setItemCount(this.o);
        accessibilityEvent.setCurrentItemIndex(this.n);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        String str2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        int i = this.m;
        if ((i == 0 || i == 3 || i == 2) && (str = this.G) != null) {
            accessibilityNodeInfo.setContentDescription(str);
        } else {
            if (i != 1 || (str2 = this.b1) == null) {
                return;
            }
            accessibilityNodeInfo.setContentDescription(str2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(this.t0, this.v0);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        K();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z = false;
            if (action == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (x >= 0.0f && x <= this.t0 && y >= 0.0f && y <= this.v0) {
                    z = true;
                }
                I(z);
            } else if (action == 3) {
                I(false);
            }
        } else {
            H();
            J();
        }
        return true;
    }

    public final void s() {
        String strY = y(this.G, this.u0);
        if (strY.length() <= 0 || strY.length() >= this.G.length()) {
            return;
        }
        this.G = A(y(strY, (this.u0 - (this.M * 2)) - ((int) this.F.measureText(this.Q)))) + this.Q;
    }

    @Deprecated
    public void setBtnTextColor(@ColorInt int i) {
        this.E0 = i;
        this.D0 = true;
        invalidate();
    }

    public void setBtnTextColorBySurpassProgress(@ColorInt int i) {
        this.G0 = i;
        invalidate();
    }

    public void setBtnTextColorStateList(ColorStateList colorStateList) {
        this.F0 = colorStateList;
        if (colorStateList == null) {
            setBtnTextColor(-1);
        } else {
            setBtnTextColor(colorStateList.getDefaultColor());
        }
    }

    public void setDefaultTextSize(int i) {
        this.H = i;
    }

    public void setDisabledColor(int i) {
        this.S0 = i;
    }

    public void setDownloadingContentDecrpition(String str) {
        this.b1 = str;
    }

    public void setIsNeedVibrate(boolean z) {
        this.a1 = z;
    }

    public void setLoadStyle(int i) throws Resources.NotFoundException {
        if (i != 2) {
            this.w0 = i;
            this.d0 = new Paint(1);
            if (this.F != null || this.L == null) {
                return;
            }
            b();
            return;
        }
        this.w0 = 2;
        Paint paint = new Paint(1);
        this.p0 = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.q0 = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint(1);
        this.f88r0 = paint3;
        paint3.setAntiAlias(true);
        this.m0 = v(R$drawable.coui_install_load_progress_circle_load);
        this.n0 = v(R$drawable.coui_install_load_progress_circle_reload);
        this.o0 = v(R$drawable.coui_install_load_progress_circle_pause);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_default_circle_radius);
        this.h0 = dimensionPixelSize;
        int iX = x(dimensionPixelSize, 1.5f, true);
        this.i0 = iX;
        this.j0 = iX;
    }

    public void setMaxBrightness(int i) {
        this.K0 = i;
    }

    public void setText(String str) {
        if (str.equals(this.G)) {
            return;
        }
        this.G = str;
        if (this.F != null) {
            s();
        }
        invalidate();
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        if (i != 0) {
            this.M0 = i;
        }
    }

    public void setTextId(int i) {
        setText(getResources().getString(i));
    }

    public void setTextPadding(int i) {
        this.M = i;
    }

    public void setTextSize(int i) {
        if (i != 0) {
            this.I = i;
        }
    }

    @Deprecated
    public void setThemeColor(int i) {
        this.A0 = i;
        Bitmap bitmap = this.m0;
        if (bitmap == null || bitmap.isRecycled()) {
            this.m0 = v(R$drawable.coui_install_load_progress_circle_load);
        }
        this.m0 = mh2.a(this.m0, this.A0);
        invalidate();
    }

    public void setThemeColorStateList(ColorStateList colorStateList) {
        this.z0 = colorStateList;
        if (colorStateList == null) {
            setThemeColor(-1);
        } else {
            setThemeColor(colorStateList.getDefaultColor());
        }
    }

    @Deprecated
    public void setThemeSecondaryColor(int i) {
        this.C0 = i;
        invalidate();
    }

    public void setThemeSecondaryColorStateList(ColorStateList colorStateList) {
        this.B0 = colorStateList;
        if (colorStateList == null) {
            setThemeSecondaryColor(-1);
        } else {
            setThemeSecondaryColor(colorStateList.getDefaultColor());
        }
    }

    public void setTouchModeHeight(int i) {
        this.v0 = i;
    }

    public void setTouchModeWidth(int i) {
        this.t0 = i;
        this.u0 = x(i, 1.5f, false);
        if (this.F != null) {
            s();
        }
        requestLayout();
    }

    public final Bitmap v(int i) {
        Drawable drawable = getContext().getDrawable(i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final int w(int i) {
        if (!isEnabled()) {
            return this.S0;
        }
        ColorUtils.colorToHSL(i, this.T0);
        float[] fArr = this.T0;
        fArr[2] = fArr[2] * this.J0;
        int iHSLToColor = ColorUtils.HSLToColor(fArr);
        int iRed = Color.red(iHSLToColor);
        int iGreen = Color.green(iHSLToColor);
        int iBlue = Color.blue(iHSLToColor);
        int iAlpha = Color.alpha(i);
        if (iRed > 255) {
            iRed = 255;
        }
        if (iGreen > 255) {
            iGreen = 255;
        }
        if (iBlue > 255) {
            iBlue = 255;
        }
        return Color.argb(iAlpha, iRed, iGreen, iBlue);
    }

    public final int x(int i, float f2, boolean z) {
        return i - (z ? u(getContext(), f2) : u(getContext(), f2) * 2);
    }

    public final String y(String str, int i) {
        int iBreakText = this.F.breakText(str, true, i, null);
        return (iBreakText == 0 || iBreakText == str.length()) ? str : str.substring(0, iBreakText - 1);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.progressbar.R$attr.couiInstallLoadProgressStyle);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R$style.Widget_COUI_COUILoadProgress_InstallDownload);
    }

    public COUIInstallLoadProgress(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.D = "COUIInstallLoadProgress";
        this.E = true;
        this.F = null;
        this.I = 0;
        this.M = 0;
        this.Q = null;
        this.R = null;
        this.W = 0;
        this.d0 = null;
        this.e0 = 0;
        this.f0 = false;
        this.g0 = new Path();
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0.0f;
        this.k0 = 255;
        this.l0 = 0;
        this.p0 = null;
        this.q0 = null;
        this.f88r0 = null;
        this.s0 = null;
        this.w0 = 0;
        this.D0 = false;
        this.J0 = 1.0f;
        this.M0 = -1;
        this.O0 = 0;
        this.P0 = 0;
        this.Q0 = 1.0f;
        this.T0 = new float[3];
        cc2.c(this, false);
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.Y0 = attributeSet.getStyleAttribute();
        } else {
            this.Y0 = i;
        }
        this.Z0 = context;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(d1);
        this.x0 = typedArrayObtainStyledAttributes.getColor(0, 0);
        this.y0 = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.L0 = Locale.getDefault();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.COUILoadProgress, i, i2);
        Resources resources = getResources();
        int i3 = R$color.coui_install_load_progress_text_color_in_progress;
        this.H0 = resources.getColor(i3);
        this.G0 = getResources().getColor(i3);
        this.a1 = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUILoadProgress_loadingButtonNeedVibrate, false);
        Drawable drawable = typedArrayObtainStyledAttributes2.getDrawable(R$styleable.COUILoadProgress_couiDefaultDrawable);
        if (drawable != null) {
            setButtonDrawable(drawable);
        }
        setState(typedArrayObtainStyledAttributes2.getInteger(R$styleable.COUILoadProgress_couiState, 0));
        typedArrayObtainStyledAttributes2.recycle();
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_textsize);
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, R$styleable.COUIInstallLoadProgress, i, i2);
        setLoadStyle(typedArrayObtainStyledAttributes3.getInteger(R$styleable.COUIInstallLoadProgress_couiStyle, 0));
        this.s0 = typedArrayObtainStyledAttributes3.getDrawable(R$styleable.COUIInstallLoadProgress_couiInstallGiftBg);
        this.v0 = typedArrayObtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallViewHeight, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallViewWidth, 0);
        this.t0 = dimensionPixelOffset;
        this.u0 = x(dimensionPixelOffset, 1.5f, false);
        this.K0 = typedArrayObtainStyledAttributes3.getFloat(R$styleable.COUIInstallLoadProgress_brightness, 0.8f);
        this.S0 = typedArrayObtainStyledAttributes3.getColor(R$styleable.COUIInstallLoadProgress_disabledColor, 0);
        this.W0 = new yd2();
        this.X0 = new yd2();
        int i4 = this.w0;
        if (i4 != 2) {
            if (i4 == 1) {
                this.W = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius);
            } else {
                this.W = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_round_border_radius_small);
                if (!C(this.L0)) {
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_width_in_foreign_language);
                    this.t0 += dimensionPixelSize2;
                    this.u0 += dimensionPixelSize2;
                }
            }
            this.L = typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiInstallDefaultColor);
            this.M = typedArrayObtainStyledAttributes3.getDimensionPixelOffset(R$styleable.COUIInstallLoadProgress_couiInstallPadding, 0);
            this.G = typedArrayObtainStyledAttributes3.getString(R$styleable.COUIInstallLoadProgress_couiInstallTextview);
            this.H = typedArrayObtainStyledAttributes3.getDimensionPixelSize(R$styleable.COUIInstallLoadProgress_couiInstallTextsize, dimensionPixelSize);
            this.H = (int) ua2.g(this.H, getResources().getConfiguration().fontScale, 2);
            if (this.Q == null) {
                this.Q = getResources().getString(R$string.coui_install_load_progress_apostrophe);
            }
        } else {
            this.W = getResources().getDimensionPixelSize(R$dimen.coui_install_download_progress_circle_round_border_radius);
        }
        setThemeColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColor));
        setThemeSecondaryColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeColorSecondary));
        setBtnTextColorStateList(typedArrayObtainStyledAttributes3.getColorStateList(R$styleable.COUIInstallLoadProgress_couiThemeTextColor));
        typedArrayObtainStyledAttributes3.recycle();
        this.I0 = getResources().getDimension(R$dimen.coui_install_download_progress_round_border_radius_offset);
        if (B() && Build.VERSION.SDK_INT >= 30) {
            this.c1 = new OplusPathAdapter(this.g0, 1);
            setOutlineProvider(new a());
            setClipToOutline(true);
        }
        b();
    }
}
