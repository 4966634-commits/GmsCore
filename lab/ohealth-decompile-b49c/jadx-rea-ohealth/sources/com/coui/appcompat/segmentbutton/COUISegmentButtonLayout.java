package com.coui.appcompat.segmentbutton;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.segmentbutton.COUISegmentButtonLayout;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.d6h;
import com.oplus.aiunit.vision.dh2;
import com.oplus.aiunit.vision.og2;
import com.oplus.aiunit.vision.sd2;
import com.oplus.aiunit.vision.ua2;
import com.oplus.aiunit.vision.ue2;
import com.oplus.aiunit.vision.uxn;
import com.oplus.aiunit.vision.vd2;
import com.oplus.aiunit.vision.yd2;
import com.oplus.aiunit.vision.yg2;
import com.oplus.aiunit.vision.zb2;
import com.oplus.graphics.OplusPathAdapter;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$string;
import com.support.appcompat.R$style;
import com.support.segmentbutton.R$color;
import com.support.segmentbutton.R$dimen;
import com.support.segmentbutton.R$styleable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes9.dex */
public class COUISegmentButtonLayout extends LinearLayout {
    public static final boolean L0;
    public final ResponsiveUIModel A;
    public String[] A0;
    public final ArrayList<ue2> B;
    public com.coui.appcompat.animation.dynamicanimation.b B0;
    public final ArrayList<i> C;
    public com.coui.appcompat.animation.dynamicanimation.b C0;
    public final ArrayList<TextView> D;
    public com.coui.appcompat.animation.dynamicanimation.b D0;
    public final ArrayList<Integer> E;
    public com.coui.appcompat.animation.dynamicanimation.b E0;
    public final TextView F;
    public ue2 F0;
    public TextPaint G;
    public AttributeSet G0;
    public float H;
    public int H0;
    public int I;
    public int I0;
    public int J0;
    public float K0;
    public int L;
    public int M;
    public int Q;
    public int R;
    public int W;
    public boolean d0;
    public g e0;
    public j f0;
    public float g0;
    public float h0;
    public final Paint i;
    public float i0;
    public final Paint j;
    public float j0;
    public final Paint k;
    public float k0;
    public final int l;
    public float l0;
    public final int m;
    public float m0;
    public final int[] n;
    public int n0;
    public final float[] o;
    public int o0;
    public final Rect p;
    public boolean p0;
    public final RectF q;
    public boolean q0;
    public final RectF r;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f97r0;
    public final RectF s;
    public boolean s0;
    public final Path t;
    public boolean t0;
    public final int u;
    public boolean u0;
    public final int v;
    public int v0;
    public final int w;
    public int w0;
    public final int x;
    public int x0;
    public final int y;
    public int y0;
    public final int z;
    public float z0;

    public class a extends AccessibilityDelegateCompat {
        public final /* synthetic */ int i;
        public final /* synthetic */ TextView j;

        public a(int i, TextView textView) {
            this.i = i;
            this.j = textView;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setClassName("android.widget.Button");
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, this.i, 1, false, this.j.isSelected()));
            if (!this.j.isSelected()) {
                accessibilityNodeInfoCompat.setStateDescription(COUISegmentButtonLayout.this.getContext().getResources().getString(R$string.coui_accessibility_unselected));
            } else {
                accessibilityNodeInfoCompat.setClickable(false);
                accessibilityNodeInfoCompat.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public boolean performAccessibilityAction(@NonNull View view, int i, @Nullable Bundle bundle) {
            if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            COUISegmentButtonLayout.this.Z(this.j);
            return true;
        }
    }

    public class b implements Comparator<e> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e eVar, e eVar2) {
            return Integer.compare(eVar.b, eVar2.b);
        }
    }

    public class c implements COUIDynamicAnimation.q {
        public c() {
        }

        @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.q
        public void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
            COUISegmentButtonLayout.this.q0 = true;
        }
    }

    public class d implements ue2.b {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.ue2.b
        public int getTargetHeight() {
            return (int) COUISegmentButtonLayout.this.h0;
        }

        @Override // com.oplus.aiunit.vision.ue2.b
        public int getTargetWidth() {
            return (int) COUISegmentButtonLayout.this.g0;
        }

        @Override // com.oplus.aiunit.vision.ue2.b
        public void onScaleUpdate(float f) {
            COUISegmentButtonLayout.this.l0 = f;
            COUISegmentButtonLayout.this.c0();
        }
    }

    public static class e {
        public int a;
        public int b;

        public e(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    @FunctionalInterface
    public interface f {
    }

    public interface g {
        void a(int i, int i2, float f);
    }

    public interface h {
    }

    public class i {
        public final ArgbEvaluator a = new ArgbEvaluator();
        public final ValueAnimator b;
        public final ValueAnimator c;
        public float d;
        public TextView e;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ COUISegmentButtonLayout i;

            public a(COUISegmentButtonLayout cOUISegmentButtonLayout) {
                this.i = cOUISegmentButtonLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                i.this.d = valueAnimator.getAnimatedFraction();
                i.this.e.setTextColor(((Integer) i.this.a.evaluate(i.this.d, Integer.valueOf(COUISegmentButtonLayout.this.I), Integer.valueOf(COUISegmentButtonLayout.this.L))).intValue());
            }
        }

        public class b implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ COUISegmentButtonLayout i;

            public b(COUISegmentButtonLayout cOUISegmentButtonLayout) {
                this.i = cOUISegmentButtonLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                i.this.d = 1.0f - valueAnimator.getAnimatedFraction();
                i.this.e.setTextColor(((Integer) i.this.a.evaluate(i.this.d, Integer.valueOf(COUISegmentButtonLayout.this.I), Integer.valueOf(COUISegmentButtonLayout.this.L))).intValue());
            }
        }

        public i(TextView textView) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.b = valueAnimatorOfFloat;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.c = valueAnimatorOfFloat2;
            this.d = 0.0f;
            this.e = textView;
            valueAnimatorOfFloat.addUpdateListener(new a(COUISegmentButtonLayout.this));
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new yd2());
            valueAnimatorOfFloat2.addUpdateListener(new b(COUISegmentButtonLayout.this));
            valueAnimatorOfFloat2.setDuration(300L);
            valueAnimatorOfFloat2.setInterpolator(new yd2());
        }

        public void e(boolean z) {
            if (z) {
                this.c.cancel();
                this.b.setCurrentFraction(this.d);
                this.b.start();
            } else {
                this.b.cancel();
                this.c.setCurrentFraction(1.0f - this.d);
                this.c.start();
            }
        }
    }

    public final class j {
        public final int a;
        public OplusPathAdapter b;

        public j() {
            this.b = null;
            int iA = d6h.a();
            this.a = iA;
            if (iA == 1) {
                this.b = new OplusPathAdapter(COUISegmentButtonLayout.this.t, iA);
            }
        }

        public OplusPathAdapter a() {
            return this.b;
        }

        public int b() {
            return this.a;
        }

        public void c(RectF rectF, float f) {
            og2.a(COUISegmentButtonLayout.this.t, rectF, f);
        }
    }

    static {
        L0 = sd2.b || sd2.e("COUISegmentButtonLayout", 3);
    }

    public COUISegmentButtonLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(COUISegmentButtonLayout cOUISegmentButtonLayout, COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
        cOUISegmentButtonLayout.j0 = f2;
        cOUISegmentButtonLayout.c0();
    }

    public static /* synthetic */ void b(COUISegmentButtonLayout cOUISegmentButtonLayout, COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
        cOUISegmentButtonLayout.j0 = f2;
        cOUISegmentButtonLayout.c0();
        if (cOUISegmentButtonLayout.e0 != null) {
            cOUISegmentButtonLayout.e0.a(cOUISegmentButtonLayout.y0, cOUISegmentButtonLayout.x0, cOUISegmentButtonLayout.getPositionChangeProgress());
        }
    }

    public static /* synthetic */ void c(COUISegmentButtonLayout cOUISegmentButtonLayout, COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
        cOUISegmentButtonLayout.getClass();
        cOUISegmentButtonLayout.h0 = Math.abs(f2);
        cOUISegmentButtonLayout.c0();
    }

    public static /* synthetic */ void d(COUISegmentButtonLayout cOUISegmentButtonLayout, COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
        cOUISegmentButtonLayout.g0 = f2;
        if (L0) {
            sd2.a("COUISegmentButtonLayout", "update width: " + cOUISegmentButtonLayout.g0);
        }
        cOUISegmentButtonLayout.c0();
    }

    private float getEffectiveMaxExtraWidthForShortToLong() {
        return M() ? this.z : this.y;
    }

    private float getPositionChangeProgress() {
        int size = this.D.size();
        if (size <= 1) {
            return 0.0f;
        }
        float f2 = this.j0;
        float left = (this.D.get(0).getLeft() + this.D.get(0).getRight()) / 2.0f;
        int i2 = 1;
        float f3 = left;
        while (i2 < size) {
            float left2 = (this.D.get(i2).getLeft() + this.D.get(i2).getRight()) / 2.0f;
            float fMin = Math.min(f3, left2);
            float fMax = Math.max(f3, left2);
            if (f2 >= fMin && f2 <= fMax) {
                return (i2 - 1) + Math.max(0.0f, Math.min(1.0f, left2 != f3 ? (f2 - f3) / (left2 - f3) : 0.0f));
            }
            i2++;
            f3 = left2;
        }
        if (Math.abs(f2 - left) <= Math.abs(f2 - f3)) {
            return 0.0f;
        }
        return size - 1;
    }

    private int getResponsiveWidth() {
        int iM = uxn.m(getContext());
        int iJ = uxn.j(getContext());
        this.A.rebuild(iM, iJ).chooseMargin(MarginType.MARGIN_SMALL);
        return COUIResponsiveUtils.isLargeScreen(getContext(), iM, iJ) ? this.A.calculateGridWidth(8) : COUIResponsiveUtils.isMediumScreen(getContext(), iM, iJ) ? this.A.calculateGridWidth(6) : this.A.calculateGridWidth(4);
    }

    public static double[] q(double d2, double d3, double[] dArr) {
        double[] dArr2 = new double[dArr.length];
        for (int i2 = 0; i2 < dArr.length; i2++) {
            if (d3 == AudioStats.AUDIO_AMPLITUDE_NONE || d2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                dArr2[i2] = 0.0d;
            } else {
                dArr2[i2] = (1.0d - (1.0d / (((Math.abs(dArr[i2]) * d2) / d3) + 1.0d))) * d3 * Math.signum(dArr[i2]);
            }
        }
        return dArr2;
    }

    public final float A(float f2, float f3) {
        if (!M() || f2 <= 0.0f || f3 <= 0.0f) {
            return 0.1f;
        }
        return p(f2, f3, 0.1f, 0.03f, 1.0f);
    }

    public TextView B(int i2) {
        if (i2 < 0 || i2 >= getSegmentCount()) {
            return null;
        }
        return this.D.get(i2);
    }

    public int C(View view) {
        return this.D.indexOf(view);
    }

    public final int D(TextView textView) {
        TextPaint paint = this.G;
        if (paint == null) {
            paint = textView.getPaint();
        }
        return Math.max(((int) paint.measureText(textView.getText().toString())) + (this.v * 2), this.u);
    }

    public final int E(MotionEvent motionEvent) {
        for (int i2 = 0; i2 < this.D.size(); i2++) {
            if (L(this.D.get(i2), motionEvent.getX())) {
                return i2;
            }
        }
        return -1;
    }

    public final void F() {
        X();
        this.p0 = false;
    }

    public final void G(float f2) {
        if (this.q0) {
            this.z0 = f2;
            this.q0 = false;
        }
        float f3 = f2 - this.z0;
        if (f3 != 0.0f) {
            double[] dArrQ = q(this.m0, this.n0, new double[]{f3});
            w();
            this.B0.r(this.j0);
            this.B0.x(this.k0 + ((float) dArrQ[0]));
        }
    }

    public final void H() {
        Paint paint = this.i;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.i.setAntiAlias(true);
        this.j.setStyle(style);
        this.j.setAntiAlias(true);
        I();
        TextViewCompat.setTextAppearance(this.F, R$style.couiTextButtonM);
        T();
    }

    public final void I() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(1);
        d0();
    }

    public final void J(View view) {
        Drawable background = view.getBackground();
        if (view instanceof TextView) {
            dh2 dh2Var = new dh2(getContext());
            dh2Var.x(1);
            view.setDefaultFocusHighlightEnabled(false);
            dh2Var.setCallback(view);
            vd2 vd2Var = new vd2(getContext(), 0);
            if (background == null) {
                background = new ColorDrawable(0);
            }
            view.setBackground(new yg2(new Drawable[]{background, vd2Var, dh2Var}));
        }
    }

    public final void K(TextView textView, int i2, String str) {
        textView.setGravity(17);
        textView.setTextAlignment(4);
        textView.setIncludeFontPadding(false);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        int i3 = this.v;
        ViewCompat.setPaddingRelative(textView, i3, 0, i3, 0);
        textView.setClickable(true);
        textView.setFocusable(true);
        textView.setMinWidth(this.u);
        if (i2 == this.x0) {
            textView.setSelected(true);
        }
        ViewCompat.setAccessibilityDelegate(textView, new a(i2, textView));
        J(textView);
        this.B.add(new ue2(textView));
        this.C.add(new i(textView));
        textView.setText(str);
        S(textView, i2);
    }

    public final boolean L(View view, float f2) {
        if (view == null || view.getVisibility() == 8) {
            return false;
        }
        float f3 = this.p0 ? this.o0 : 0.0f;
        return f2 >= ((float) view.getLeft()) + f3 && f2 <= ((float) view.getRight()) - f3;
    }

    public final boolean M() {
        int paddingStart = getPaddingStart();
        return Math.abs(paddingStart - this.x) < Math.abs(paddingStart - this.w);
    }

    public final void N(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISegmentButtonLayout, i2, i3);
        int i4 = R$styleable.COUISegmentButtonLayout_UnSelectedTextColor;
        int i5 = R$attr.couiColorLabelPrimary;
        this.I = typedArrayObtainStyledAttributes.getColor(i4, zb2.a(context, i5));
        this.L = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISegmentButtonLayout_selectedTextColor, zb2.a(context, i5));
        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISegmentButtonLayout_segmentButtonTextSize, 0);
        this.u0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISegmentButtonLayout_enableTextScale, true);
        this.t0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUISegmentButtonLayout_enableResponsiveWidth, true);
        typedArrayObtainStyledAttributes.recycle();
        this.M = zb2.h(context, R$color.coui_color_segment_button_indicator);
        this.Q = zb2.b(context, com.support.segmentbutton.R$attr.couiColorSegmentButtonBackground, zb2.h(context, R$color.coui_color_segment_button_background));
        this.R = zb2.h(context, R$color.coui_segment_button_shadow_color);
        this.W = zb2.h(context, R$color.coui_segment_button_shadow_end_color);
        this.d0 = cc2.a(context);
    }

    public void O(int i2) {
    }

    public void P(int i2, float f2, int i3) {
    }

    public void Q(int i2) {
        if (i2 < 0 || i2 >= this.D.size() || i2 == this.x0) {
            return;
        }
        Y(i2);
    }

    public final void R() {
        if (this.f97r0) {
            performHapticFeedback(302);
        }
    }

    public final void S(TextView textView, int i2) {
        if (textView == null || i2 < 0 || i2 > this.D.size()) {
            return;
        }
        TextViewCompat.setTextAppearance(textView, R$style.couiTextButtonM);
        if (this.H > 0.0f) {
            textView.getPaint().setTextSize(this.H);
        }
        if (this.u0) {
            ua2.c(textView, 4);
        }
        if (i2 == this.x0) {
            textView.setTextColor(this.L);
        } else {
            textView.setTextColor(this.I);
        }
    }

    public final void T() {
        if (this.H > 0.0f) {
            this.F.getPaint().setTextSize(this.H);
        }
        if (this.u0) {
            ua2.c(this.F, 4);
        }
        this.G = this.F.getPaint();
    }

    public final void U(com.coui.appcompat.animation.dynamicanimation.b bVar) {
        if (bVar == null || !bVar.i()) {
            return;
        }
        bVar.F();
    }

    public final void V() {
        if (this.D.isEmpty()) {
            return;
        }
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.C0;
        if (bVar != null && bVar.i()) {
            this.C0.c();
        }
        com.coui.appcompat.animation.dynamicanimation.b bVar2 = this.B0;
        if (bVar2 != null && bVar2.i()) {
            this.B0.c();
        }
        com.coui.appcompat.animation.dynamicanimation.b bVar3 = this.D0;
        if (bVar3 != null && bVar3.i()) {
            this.D0.c();
        }
        com.coui.appcompat.animation.dynamicanimation.b bVar4 = this.E0;
        if (bVar4 != null && bVar4.i()) {
            this.E0.c();
        }
        this.r.right = this.D.get(this.x0).getRight();
        this.r.left = this.D.get(this.x0).getLeft();
        this.r.top = getPaddingTop();
        this.r.bottom = getHeight() - getPaddingBottom();
        this.h0 = this.r.height();
        this.i0 = this.r.centerY();
        this.j0 = this.r.centerX();
        this.g0 = this.r.width();
        this.K0 = this.r.height() * 0.9f;
    }

    public final void W(int i2) {
        if (B(i2) != null) {
            this.B0.r(this.j0);
            this.B0.x((r0.getLeft() + r0.getRight()) / 2.0f);
        } else {
            sd2.g("COUISegmentButtonLayout", i2 + " out of range of segment button layout");
        }
    }

    public final void X() {
        w();
        int i2 = this.w0;
        if (i2 < 0) {
            i2 = this.x0;
        }
        x(false, i2);
        if (this.p0) {
            this.F0.e(false);
            if (this.C0.i()) {
                return;
            }
            W(this.x0);
        }
    }

    public void Y(int i2) {
        int i3;
        if (i2 < 0 || i2 >= this.D.size() || i2 == (i3 = this.x0)) {
            return;
        }
        this.y0 = i3;
        this.x0 = i2;
        b0(i2, true);
        b0(this.y0, false);
        if (this.L != this.I) {
            y(true, this.x0);
            y(false, this.y0);
        }
        m(this.x0);
    }

    public void Z(View view) {
        Y(C(view));
    }

    public void a0(int i2, float f2) {
        if (f2 == this.G.getTextSize()) {
            return;
        }
        this.H = TypedValue.applyDimension(i2, f2, getResources().getDisplayMetrics());
        for (int i3 = 0; i3 < this.D.size(); i3++) {
            this.D.get(i3).setTextSize(i2, f2);
            if (this.u0) {
                ua2.c(this.D.get(i3), 4);
            }
        }
        T();
        this.s0 = true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof TextView)) {
            sd2.c("COUISegmentButtonLayout", "Child views must be of type TextView.");
            return;
        }
        TextView textView = (TextView) view;
        K(textView, this.D.size(), textView.getText().toString());
        this.D.add(textView);
        super.addView(textView, -1, new ViewGroup.LayoutParams(-2, -1));
        this.s0 = true;
    }

    public final void b0(int i2, boolean z) {
        if (i2 < 0 || i2 >= this.D.size()) {
            return;
        }
        TextView textView = this.D.get(i2);
        textView.setSelected(z);
        textView.setTextColor(z ? this.L : this.I);
    }

    public final void c0() {
        RectF rectF = this.r;
        float f2 = this.j0;
        float f3 = this.l0;
        float f4 = this.g0;
        rectF.left = f2 - ((f3 * f4) / 2.0f);
        rectF.right = f2 + ((f3 * f4) / 2.0f);
        float f5 = this.i0;
        float f6 = this.h0;
        rectF.top = f5 - ((f3 * f6) / 2.0f);
        rectF.bottom = f5 + ((f6 * f3) / 2.0f);
        this.n0 = (int) (((1.0f - f3) * f4) / 2.0f);
        int i2 = this.x0;
        if (i2 == 0 || i2 == this.D.size() - 1) {
            this.n0 += getPaddingStart();
        } else {
            this.n0 += this.o0;
        }
        invalidate();
    }

    public final void d0() {
        int[] iArr = this.n;
        iArr[0] = this.R;
        iArr[1] = this.W;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int iC;
        if (!isEnabled()) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if ((keyCode == 23 || keyCode == 66) && keyEvent.getAction() == 1 && (getFocusedChild() instanceof TextView) && (iC = C((TextView) getFocusedChild())) != this.x0) {
            Y(iC);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        this.w0 = this.v0;
        this.v0 = E(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            w();
            x(true, this.v0);
            if (!this.p0) {
                boolean z = this.x0 == this.v0;
                this.p0 = z;
                if (z) {
                    this.z0 = motionEvent.getX();
                    this.k0 = this.j0;
                    this.F0.e(true);
                }
            }
        } else if (actionMasked == 1) {
            X();
            this.p0 = false;
            int i2 = this.v0;
            if (i2 != this.x0 && i2 >= 0) {
                Y(i2);
            }
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                F();
            }
        } else if (this.p0) {
            if (Math.abs(motionEvent.getX() - this.z0) > this.J0) {
                n();
            }
            int i3 = this.v0;
            if (i3 != this.x0 && i3 >= 0) {
                Y(i3);
                R();
                x(false, this.y0);
                x(true, this.x0);
            } else if (!this.C0.i()) {
                G(motionEvent.getX());
            }
        } else {
            int i4 = this.v0;
            int i5 = this.w0;
            if (i4 != i5) {
                if (i5 < 0) {
                    i5 = this.y0;
                }
                x(false, i5);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getSegmentCount() {
        return this.D.size();
    }

    public int getSelectedSegmentPosition() {
        return this.x0;
    }

    public final void m(int i2) {
        COUISegmentButtonLayout cOUISegmentButtonLayout;
        float fP;
        com.coui.appcompat.animation.dynamicanimation.b bVar = this.B0;
        if (bVar != null && bVar.i()) {
            this.B0.c();
        }
        TextView textViewB = B(i2);
        if (textViewB == null) {
            sd2.g("COUISegmentButtonLayout", i2 + "out of range of segment button layout");
            return;
        }
        float left = textViewB.getLeft();
        float right = textViewB.getRight();
        float top = textViewB.getTop();
        float bottom = textViewB.getBottom();
        float f2 = (left + right) / 2.0f;
        float f3 = right - left;
        this.k0 = f2;
        w();
        boolean z = f3 > this.g0;
        com.coui.appcompat.animation.dynamicanimation.c cVarA = this.C0.A();
        if (cVarA != null) {
            if (z) {
                cVarA.i(A(this.g0, f3));
            } else {
                cVarA.i(0.1f);
            }
        }
        this.C0.r(this.j0);
        this.C0.x(f2);
        if (z) {
            this.D0.n(getEffectiveMaxExtraWidthForShortToLong() + f3);
            fP = 0.5f;
            cOUISegmentButtonLayout = this;
        } else {
            cOUISegmentButtonLayout = this;
            fP = cOUISegmentButtonLayout.p(this.g0, f3, 0.5f, 0.1f, 2.0f);
            cOUISegmentButtonLayout.D0.n(2.1474836E9f);
        }
        float fP2 = cOUISegmentButtonLayout.p(cOUISegmentButtonLayout.g0, f3, 0.6f, 0.4f, 2.0f);
        com.coui.appcompat.animation.dynamicanimation.c cVarA2 = cOUISegmentButtonLayout.D0.A();
        if (cVarA2 != null) {
            cVarA2.l(fP2);
            cVarA2.i(fP);
            if (L0) {
                sd2.a("COUISegmentButtonLayout", "dynamicBounce: " + fP + ", dynamicResponse: " + fP2);
            }
        }
        cOUISegmentButtonLayout.D0.r(cOUISegmentButtonLayout.g0);
        cOUISegmentButtonLayout.D0.s(1000.0f);
        cOUISegmentButtonLayout.D0.x(f3);
        cOUISegmentButtonLayout.E0.r(cOUISegmentButtonLayout.h0);
        cOUISegmentButtonLayout.E0.s(-500.0f);
        cOUISegmentButtonLayout.E0.o(cOUISegmentButtonLayout.K0);
        cOUISegmentButtonLayout.E0.x(bottom - top);
    }

    public final void n() {
        if (getParent() instanceof ViewGroup) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public final void o(float f2) {
        int size = this.D.size();
        if (size == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new e(i3, D(this.D.get(i3))));
        }
        Collections.sort(arrayList, new b());
        float f3 = f2 / size;
        float[] fArr = new float[size];
        int i4 = 0;
        float f4 = f3;
        int i5 = -1;
        while (true) {
            if (i4 >= size) {
                break;
            }
            float f5 = ((e) arrayList.get(i4)).b;
            if (f5 < f4) {
                fArr[((e) arrayList.get(i4)).a] = f5;
                f2 -= f5;
                i4++;
            } else if (i5 == i4) {
                while (i4 < size) {
                    fArr[((e) arrayList.get(i4)).a] = f4;
                    i4++;
                }
                f2 = 0.0f;
            } else {
                f4 = f2 / (size - i4);
                i5 = i4;
            }
        }
        if (i5 == -1) {
            this.E.clear();
            while (i2 < size) {
                this.E.add(Integer.valueOf(Math.round(f3)));
                i2++;
            }
            return;
        }
        if (f2 > 0.0f) {
            int i6 = 0;
            while (true) {
                int i7 = size - 1;
                if (i6 >= i7) {
                    break;
                }
                int i8 = ((e) arrayList.get(i6)).a;
                fArr[i8] = fArr[i8] + (f2 / i7);
                i6++;
            }
        }
        this.E.clear();
        while (i2 < size) {
            this.E.add(Integer.valueOf(Math.round(fArr[i2])));
            i2++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        this.i.setColor(this.Q);
        r(canvas, this.i);
        s(canvas, Boolean.TRUE, this.j);
        this.j.setColor(this.M);
        s(canvas, Boolean.FALSE, this.j);
        canvas.restoreToCount(iSave);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, getSegmentCount(), false, 0));
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        this.p.right = getWidth();
        this.p.bottom = getHeight();
        this.q.set(this.p);
        if (this.s0) {
            V();
            this.s0 = false;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        this.E.clear();
        int i4 = 0;
        if (size > 0) {
            int i5 = 0;
            for (int i6 = 0; i6 < getChildCount(); i6++) {
                View childAt = getChildAt(i6);
                if (childAt instanceof TextView) {
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    int iD = D((TextView) childAt);
                    layoutParams.width = iD;
                    this.E.add(Integer.valueOf(iD));
                    i5 += layoutParams.width;
                }
            }
            int paddingStart = i5 + getPaddingStart() + getPaddingEnd();
            if (mode == 1073741824) {
                if (this.t0) {
                    size = Math.min(getResponsiveWidth(), size);
                }
                o((size - getPaddingStart()) - getPaddingEnd());
                while (i4 < getChildCount()) {
                    getChildAt(i4).getLayoutParams().width = this.E.get(i4).intValue();
                    i4++;
                }
            } else if (paddingStart > size) {
                o((size - getPaddingStart()) - getPaddingEnd());
                while (i4 < getChildCount()) {
                    getChildAt(i4).getLayoutParams().width = this.E.get(i4).intValue();
                    i4++;
                }
            } else {
                size = paddingStart;
            }
        } else {
            for (int i7 = 0; i7 < getChildCount(); i7++) {
                getChildAt(i7).getLayoutParams().width = 0;
            }
        }
        super.onMeasure(i2, i3);
        setMeasuredDimension(size, View.MeasureSpec.getSize(i3));
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        this.s0 = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        if (!(view instanceof TextView)) {
            sd2.c("COUISegmentButtonLayout", "Child views must be of type TextView.");
            return;
        }
        this.x0 = 0;
        this.y0 = -1;
        int iC = C((TextView) view);
        if (iC == -1) {
            sd2.c("COUISegmentButtonLayout", "Child view is not a direct child of this ViewGroup: " + view + "\nParent: " + this + "\nMake sure the view was properly added with addView()");
            return;
        }
        this.D.remove(iC);
        this.B.remove(iC);
        this.C.remove(iC);
        U(this.C0);
        U(this.D0);
        U(this.E0);
        U(this.B0);
        this.C0 = null;
        this.D0 = null;
        this.E0 = null;
        this.B0 = null;
        this.F0 = null;
    }

    public final float p(float f2, float f3, float f4, float f5, float f6) {
        if (f2 <= 0.0f || f3 <= 0.0f) {
            return f4;
        }
        return Math.max(0.0f, Math.min(1.0f, f4 - ((f4 - f5) * ((float) Math.pow(Math.abs(f2 - f3) / Math.max(f2, f3), f6)))));
    }

    public final void r(Canvas canvas, Paint paint) {
        u(canvas, this.q, paint);
    }

    public final void s(Canvas canvas, Boolean bool, Paint paint) {
        if (bool.booleanValue()) {
            t(canvas);
            return;
        }
        canvas.save();
        u(canvas, this.r, paint);
        canvas.restore();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        if (isEnabled() != z && !z) {
            F();
        }
        super.setEnabled(z);
    }

    @Deprecated
    public void setIndicatorResponse(float f2) {
    }

    public void setOnSegmentSelectedListener(f fVar) {
    }

    public void setOnSelectedSegmentChangeListener(g gVar) {
        this.e0 = gVar;
    }

    public void setResponsiveWidthEnabled(boolean z) {
        this.t0 = z;
        requestLayout();
    }

    public void setSegmentButtonDrawDelegate(h hVar) {
    }

    public void setSegmentButtons(String[] strArr) {
        if (Arrays.equals(this.A0, strArr)) {
            return;
        }
        this.A0 = strArr;
        removeAllViews();
        for (int i2 = 0; i2 < this.A0.length; i2++) {
            TextView textView = new TextView(getContext());
            textView.setText(strArr[i2]);
            addView(textView, new ViewGroup.LayoutParams(-2, -1));
        }
    }

    public void setSegmentSelectedTextColor(int i2) {
        if (this.D.isEmpty()) {
            sd2.c("COUISegmentButtonLayout", "Cannot set text color: COUISegmentButtonLayout has no children.");
        } else {
            this.L = i2;
            this.D.get(this.x0).setTextColor(this.L);
        }
    }

    public void setSegmentTextSize(float f2) {
        a0(2, f2);
    }

    public void setSegmentUnselectedTextColor(int i2) {
        this.I = i2;
        for (int i3 = 0; i3 < this.D.size(); i3++) {
            if (i3 != this.x0) {
                this.D.get(i3).setTextColor(this.I);
            }
        }
    }

    public void setTextScaleEnabled(boolean z) {
        this.u0 = z;
        requestLayout();
    }

    public final void t(Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        float fZ = z(this.r);
        this.t.reset();
        this.t.addRoundRect(this.r, fZ, fZ, Path.Direction.CCW);
        canvas.clipPath(this.t, Region.Op.DIFFERENCE);
        RectF rectF = this.s;
        RectF rectF2 = this.r;
        rectF.left = rectF2.left;
        rectF.right = rectF2.right;
        rectF.top = rectF2.top + this.l;
        rectF.bottom = this.q.bottom;
        if (this.d0) {
            this.k.setStyle(Paint.Style.FILL);
            this.k.setShader(null);
            this.k.setColor(this.R);
        } else {
            RadialGradient radialGradient = new RadialGradient(rectF2.centerX(), this.r.centerY(), this.s.width() / 2.0f, this.n, this.o, Shader.TileMode.CLAMP);
            this.k.setStyle(Paint.Style.FILL);
            this.k.setShader(radialGradient);
        }
        canvas.drawRoundRect(this.s, fZ, fZ, this.k);
        canvas.restoreToCount(iSave);
    }

    public final void u(Canvas canvas, RectF rectF, Paint paint) {
        float fZ = z(rectF);
        int iB = this.f0.b();
        if (iB == 0) {
            this.t.reset();
            this.f0.c(rectF, fZ);
            canvas.clipPath(this.t);
            canvas.drawRect(rectF, paint);
            return;
        }
        if (iB != 1) {
            canvas.drawRoundRect(rectF, fZ, fZ, paint);
            return;
        }
        OplusPathAdapter oplusPathAdapterA = this.f0.a();
        this.t.reset();
        oplusPathAdapterA.addSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, fZ, fZ, Path.Direction.CCW);
        canvas.clipPath(this.t);
        canvas.drawRect(rectF, paint);
    }

    public final void v() {
        if (this.F0 == null) {
            ue2 ue2Var = new ue2(getContext());
            this.F0 = ue2Var;
            ue2Var.i(new d());
        }
    }

    public final void w() {
        if (this.C0 == null) {
            com.coui.appcompat.animation.dynamicanimation.c cVar = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar.i(0.1f);
            cVar.l(0.4f);
            com.coui.appcompat.animation.dynamicanimation.b bVar = new com.coui.appcompat.animation.dynamicanimation.b(new FloatValueHolder(this.j0));
            this.C0 = bVar;
            bVar.E(cVar);
            this.C0.s(0.0f);
            this.C0.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.jg2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
                    COUISegmentButtonLayout.b(this.a, cOUIDynamicAnimation, f2, f3);
                }
            });
            this.C0.a(new c());
        }
        if (this.D0 == null) {
            com.coui.appcompat.animation.dynamicanimation.c cVar2 = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar2.i(0.5f);
            cVar2.l(0.6f);
            com.coui.appcompat.animation.dynamicanimation.b bVar2 = new com.coui.appcompat.animation.dynamicanimation.b(new FloatValueHolder(this.g0));
            this.D0 = bVar2;
            bVar2.E(cVar2);
            this.D0.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.kg2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
                    COUISegmentButtonLayout.d(this.a, cOUIDynamicAnimation, f2, f3);
                }
            });
        }
        if (this.E0 == null) {
            com.coui.appcompat.animation.dynamicanimation.c cVar3 = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar3.i(0.5f);
            cVar3.l(0.6f);
            com.coui.appcompat.animation.dynamicanimation.b bVar3 = new com.coui.appcompat.animation.dynamicanimation.b(new FloatValueHolder(this.h0));
            this.E0 = bVar3;
            bVar3.s(-500.0f);
            this.E0.E(cVar3);
            this.E0.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.lg2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
                    COUISegmentButtonLayout.c(this.a, cOUIDynamicAnimation, f2, f3);
                }
            });
        }
        if (this.B0 == null) {
            com.coui.appcompat.animation.dynamicanimation.c cVar4 = new com.coui.appcompat.animation.dynamicanimation.c();
            cVar4.i(0.0f);
            cVar4.l(0.6f);
            com.coui.appcompat.animation.dynamicanimation.b bVar4 = new com.coui.appcompat.animation.dynamicanimation.b(new FloatValueHolder(this.j0));
            this.B0 = bVar4;
            bVar4.E(cVar4);
            this.B0.b(new COUIDynamicAnimation.r() { // from class: com.oplus.aiunit.vision.mg2
                @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.r
                public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f2, float f3) {
                    COUISegmentButtonLayout.a(this.a, cOUIDynamicAnimation, f2, f3);
                }
            });
        }
        v();
    }

    public final void x(boolean z, int i2) {
        if (i2 < 0 || i2 >= this.B.size()) {
            return;
        }
        this.B.get(i2).e(z);
    }

    public final void y(boolean z, int i2) {
        if (i2 < 0 || i2 >= this.C.size()) {
            return;
        }
        this.C.get(i2).e(z);
    }

    public final float z(@NonNull RectF rectF) {
        return (rectF.bottom - rectF.top) / 2.0f;
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.support.segmentbutton.R$attr.couiSegmentButtonStyle);
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, com.support.segmentbutton.R$style.SegmentButton);
    }

    public COUISegmentButtonLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.i = new Paint(1);
        this.j = new Paint(1);
        this.k = new Paint(1);
        this.n = new int[2];
        this.o = new float[]{0.0f, 1.0f};
        this.p = new Rect();
        this.q = new RectF();
        this.r = new RectF();
        this.s = new RectF();
        this.t = new Path();
        this.A = new ResponsiveUIModel(getContext(), 0, 0);
        this.B = new ArrayList<>();
        this.C = new ArrayList<>();
        this.D = new ArrayList<>();
        this.E = new ArrayList<>();
        this.F = new TextView(getContext());
        this.G = null;
        this.e0 = null;
        this.f0 = null;
        this.l0 = 1.0f;
        this.p0 = false;
        this.q0 = false;
        this.f97r0 = true;
        this.s0 = false;
        this.t0 = true;
        this.v0 = -1;
        this.w0 = -1;
        this.x0 = 0;
        this.y0 = -1;
        this.G0 = null;
        this.H0 = 0;
        this.I0 = 0;
        this.J0 = 0;
        this.K0 = 0.0f;
        cc2.c(this, false);
        this.G0 = attributeSet;
        if (attributeSet != null) {
            this.H0 = attributeSet.getStyleAttribute();
        }
        if (this.H0 == 0) {
            this.H0 = i2;
        }
        this.I0 = i3;
        N(context, attributeSet, i2, i3);
        this.u = getResources().getDimensionPixelOffset(R$dimen.coui_segment_min_width);
        this.m0 = 0.12f;
        this.n0 = getResources().getDimensionPixelOffset(R$dimen.coui_segment_over_distance);
        this.o0 = getResources().getDimensionPixelOffset(R$dimen.coui_segment_switch_distance);
        this.v = getResources().getDimensionPixelOffset(R$dimen.coui_segment_btn_padding_horizontal);
        this.w = getResources().getDimensionPixelOffset(R$dimen.coui_segment_padding);
        this.x = getResources().getDimensionPixelOffset(R$dimen.coui_segment_padding_tiny);
        this.y = getResources().getDimensionPixelOffset(R$dimen.coui_segment_regular_extra_width);
        this.z = getResources().getDimensionPixelOffset(R$dimen.coui_segment_small_extra_width);
        this.l = getResources().getDimensionPixelOffset(R$dimen.coui_segment_shadow_offset);
        this.m = getResources().getDimensionPixelOffset(R$dimen.coui_segment_shadow_radius);
        H();
        setWillNotDraw(false);
        setGravity(16);
        setOrientation(0);
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.f0 = new j();
        this.J0 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
