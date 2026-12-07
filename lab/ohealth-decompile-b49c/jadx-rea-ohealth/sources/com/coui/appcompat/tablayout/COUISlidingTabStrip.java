package com.coui.appcompat.tablayout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.oplus.aiunit.vision.fc2;
import com.oplus.aiunit.vision.m92;
import com.oplus.aiunit.vision.uxn;
import com.support.tablayout.R$dimen;

/* loaded from: classes9.dex */
public class COUISlidingTabStrip extends LinearLayout {
    public ValueAnimator A;
    public int B;
    public int C;
    public int D;
    public float E;
    public int F;
    public COUITabLayout G;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public final Paint o;
    public final Paint p;
    public final Paint q;
    public int r;
    public float s;
    public float t;
    public float u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ TextView i;
        public final /* synthetic */ ArgbEvaluator j;
        public final /* synthetic */ int k;
        public final /* synthetic */ COUITabView l;
        public final /* synthetic */ int m;
        public final /* synthetic */ int n;
        public final /* synthetic */ int o;
        public final /* synthetic */ int p;
        public final /* synthetic */ int q;
        public final /* synthetic */ int r;
        public final /* synthetic */ int s;

        public a(TextView textView, ArgbEvaluator argbEvaluator, int i, COUITabView cOUITabView, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.i = textView;
            this.j = argbEvaluator;
            this.k = i;
            this.l = cOUITabView;
            this.m = i2;
            this.n = i3;
            this.o = i4;
            this.p = i5;
            this.q = i6;
            this.r = i7;
            this.s = i8;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int i;
            int i2;
            float animatedFraction = valueAnimator.getAnimatedFraction();
            this.i.setTextColor(((Integer) this.j.evaluate(animatedFraction, Integer.valueOf(this.k), Integer.valueOf(COUISlidingTabStrip.this.G.q0))).intValue());
            COUITabView cOUITabView = this.l;
            if (cOUITabView != null && cOUITabView.getTextView() != null) {
                this.l.getTextView().setTextColor(((Integer) this.j.evaluate(animatedFraction, Integer.valueOf(this.m), Integer.valueOf(COUISlidingTabStrip.this.G.p0))).intValue());
            }
            COUISlidingTabStrip cOUISlidingTabStrip = COUISlidingTabStrip.this;
            if (cOUISlidingTabStrip.u == 0.0f) {
                cOUISlidingTabStrip.u = animatedFraction;
            }
            if (animatedFraction - cOUISlidingTabStrip.u > 0.0f) {
                int i3 = this.n;
                i = (int) ((i3 - r2) + (this.p * animatedFraction));
                i2 = (int) (this.o + (this.q * animatedFraction));
            } else {
                int i4 = this.r;
                float f = 1.0f - animatedFraction;
                i = (int) ((i4 - r2) - (this.p * f));
                i2 = (int) (this.s - (this.q * f));
            }
            cOUISlidingTabStrip.m(i2, i + i2);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ int i;

        public b(int i) {
            this.i = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUISlidingTabStrip cOUISlidingTabStrip = COUISlidingTabStrip.this;
            cOUISlidingTabStrip.r = this.i;
            cOUISlidingTabStrip.s = 0.0f;
            cOUISlidingTabStrip.r();
            COUISlidingTabStrip.this.G.a0();
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;
        public final /* synthetic */ int k;
        public final /* synthetic */ int l;

        public c(int i, int i2, int i3, int i4) {
            this.i = i;
            this.j = i2;
            this.k = i3;
            this.l = i4;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            COUISlidingTabStrip.this.m(m92.a(this.i, this.j, animatedFraction), m92.a(this.k, this.l, animatedFraction));
        }
    }

    public class d extends AnimatorListenerAdapter {
        public final /* synthetic */ int i;
        public final /* synthetic */ COUITabView j;
        public final /* synthetic */ COUITabView k;

        public d(int i, COUITabView cOUITabView, COUITabView cOUITabView2) {
            this.i = i;
            this.j = cOUITabView;
            this.k = cOUITabView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            COUISlidingTabStrip cOUISlidingTabStrip = COUISlidingTabStrip.this;
            cOUISlidingTabStrip.r = this.i;
            cOUISlidingTabStrip.s = 0.0f;
            if (this.j.getTextView() != null) {
                this.j.getTextView().setTextColor(COUISlidingTabStrip.this.G.q0);
            }
            if (this.k.getTextView() != null) {
                this.k.getTextView().setTextColor(COUISlidingTabStrip.this.G.p0);
            }
        }
    }

    public COUISlidingTabStrip(Context context, @NonNull COUITabLayout cOUITabLayout) {
        super(context);
        this.r = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.z = 0;
        this.F = -1;
        this.G = cOUITabLayout;
        setWillNotDraw(false);
        this.o = new Paint();
        this.p = new Paint();
        this.q = new Paint();
        setGravity(17);
        this.i = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_large_horizontal_margin);
        this.j = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_medium_horizontal_margin);
        this.k = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_small_horizontal_margin);
        this.l = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_small_tab_spacing);
        this.m = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_medium_tab_spacing);
        this.n = getResources().getDimensionPixelSize(R$dimen.coui_tab_layout_content_min_width);
    }

    public void b(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            z = false;
        } else if (i != this.z) {
            this.A.end();
            z = false;
        } else {
            this.A.cancel();
            z = true;
        }
        boolean z2 = ViewCompat.getLayoutDirection(this) == 1;
        View childAt = getChildAt(i);
        if (childAt == null) {
            r();
            return;
        }
        COUITabView cOUITabView = (COUITabView) childAt;
        COUITabView cOUITabView2 = (COUITabView) getChildAt(this.G.getSelectedTabPosition());
        if (cOUITabView.getTextView() == null || cOUITabView.n != null) {
            int iE = e(cOUITabView.getLeft() + cOUITabView.n.getLeft());
            int iF = f(cOUITabView.getLeft() + cOUITabView.n.getRight());
            if (Math.abs(i - this.r) <= 1) {
                int i5 = this.x;
                i4 = this.y;
                i3 = i5;
            } else {
                int iD = d(24);
                i3 = (i >= this.r ? !z2 : z2) ? iE - iD : iD + iF;
                i4 = i3;
            }
            if (i3 != iE || i4 != iF) {
                ValueAnimator valueAnimator2 = new ValueAnimator();
                this.A = valueAnimator2;
                valueAnimator2.setInterpolator(m92.b);
                valueAnimator2.setDuration(i2);
                valueAnimator2.setFloatValues(0.0f, 1.0f);
                valueAnimator2.addUpdateListener(new c(i3, iE, i4, iF));
                valueAnimator2.addListener(new d(i, cOUITabView, cOUITabView2));
                valueAnimator2.start();
            }
        } else {
            TextView textView = cOUITabView.getTextView();
            int i6 = this.x;
            int i7 = this.y;
            int indicatorPadding = this.G.getIndicatorPadding();
            int iE2 = e((cOUITabView.getLeft() + textView.getLeft()) - indicatorPadding);
            int iF2 = f(cOUITabView.getLeft() + textView.getRight() + indicatorPadding);
            int i8 = (iF2 - iE2) - (i7 - i6);
            int i9 = iE2 - i6;
            int iT = this.G.T(i, this.r);
            int i10 = this.F;
            if (i10 != -1) {
                iT = i10;
            }
            ValueAnimator valueAnimator3 = new ValueAnimator();
            this.A = valueAnimator3;
            valueAnimator3.setDuration(iT);
            valueAnimator3.setInterpolator(new fc2());
            valueAnimator3.setIntValues(0, 1);
            valueAnimator3.addUpdateListener(new a(textView, new ArgbEvaluator(), z ? textView.getCurrentTextColor() : this.G.p0, cOUITabView2, z ? cOUITabView2.getTextView().getCurrentTextColor() : this.G.q0, i7, i6, i8, i9, iF2, iE2));
            valueAnimator3.addListener(new b(i));
            valueAnimator3.start();
        }
        this.z = this.G.getSelectedTabPosition();
    }

    public boolean c() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).getWidth() <= 0) {
                return true;
            }
        }
        return false;
    }

    public int d(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    public final int e(int i) {
        int width = ((this.G.getWidth() - this.G.getPaddingLeft()) - this.G.getPaddingRight()) - getWidth();
        return (!g() || width <= 0) ? i : i + width;
    }

    public final int f(int i) {
        int width = ((this.G.getWidth() - this.G.getPaddingLeft()) - this.G.getPaddingRight()) - getWidth();
        return (!g() || width <= 0) ? i : i + width;
    }

    public final boolean g() {
        return ViewCompat.getLayoutDirection(this) == 1;
    }

    public Paint getBottomDividerPaint() {
        return this.p;
    }

    public int getIndicatorAnimTime() {
        return this.F;
    }

    public int getIndicatorBackgroundHeight() {
        return this.B;
    }

    public int getIndicatorBackgroundPaddingLeft() {
        return this.C;
    }

    public int getIndicatorBackgroundPaddingRight() {
        return this.D;
    }

    public Paint getIndicatorBackgroundPaint() {
        return this.q;
    }

    public int getIndicatorLeft() {
        return this.x;
    }

    public float getIndicatorPosition() {
        return this.r + this.s;
    }

    public int getIndicatorRight() {
        return this.y;
    }

    public float getIndicatorWidthRatio() {
        return this.E;
    }

    public Paint getSelectedIndicatorPaint() {
        return this.o;
    }

    public final void h(COUITabView cOUITabView, int i, int i2) {
        if (cOUITabView.getTextView() != null) {
            cOUITabView.getTextView().getLayoutParams().width = -2;
        }
        if (cOUITabView.getTextView() == null || cOUITabView.getHintRedDot() == null || cOUITabView.getHintRedDot().getVisibility() == 8) {
            cOUITabView.measure(i, i2);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cOUITabView.getHintRedDot().getLayoutParams();
        layoutParams.gravity = 48;
        if (cOUITabView.getHintRedDot().getPointMode() == 0) {
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
            cOUITabView.measure(i, i2);
            return;
        }
        if (g()) {
            layoutParams.rightMargin = this.G.C0;
        } else {
            layoutParams.leftMargin = this.G.C0;
        }
        if (cOUITabView.getHintRedDot().getPointMode() == 2) {
            layoutParams.topMargin = this.G.E0;
        } else {
            layoutParams.topMargin = this.G.D0;
        }
        cOUITabView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), i2);
        if (cOUITabView.getMeasuredWidth() > this.G.z0) {
            cOUITabView.getTextView().getLayoutParams().width = ((this.G.z0 - cOUITabView.getHintRedDot().getMeasuredWidth()) - layoutParams.getMarginStart()) + layoutParams.getMarginEnd();
            cOUITabView.measure(i, i2);
        }
    }

    public final void i(int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = ((i - i2) - (i3 * childCount)) / 2;
        int i6 = i3 / 2;
        o(i5, i5);
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            q(childAt, i6, i6, childAt.getMeasuredWidth());
        }
    }

    public final void j(int i, int i2, int i3) {
        int iMax;
        int i4;
        int childCount = getChildCount();
        int i5 = this.n;
        if (i >= i5) {
            iMax = Math.max((i5 - i2) / (childCount + 1), i3);
            i4 = ((i - this.n) + iMax) / 2;
        } else {
            iMax = Math.max((i - i2) / (childCount + 1), i3);
            i4 = iMax / 2;
        }
        int i6 = iMax / 2;
        o(i4, i4);
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            q(childAt, i6, i6, childAt.getMeasuredWidth());
        }
    }

    public final int k(int i) {
        if (i != -1) {
            return i;
        }
        int measuredWidth = ((COUITabLayout) getParent()).getMeasuredWidth();
        int measuredHeight = ((COUITabLayout) getParent()).getMeasuredHeight();
        return (COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, measuredHeight) || COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, measuredHeight)) ? this.m : this.l;
    }

    public final int l(int i) {
        if (i != -1) {
            return i;
        }
        int measuredWidth = ((COUITabLayout) getParent()).getMeasuredWidth();
        return COUIResponsiveUtils.isLargeScreen(getContext(), measuredWidth, uxn.j(getContext())) ? this.i : COUIResponsiveUtils.isMediumScreen(getContext(), measuredWidth, uxn.j(getContext())) ? this.j : this.k;
    }

    public void m(int i, int i2) {
        int i3 = (i + i2) / 2;
        int iMax = Math.max(i2 - i, d(32)) / 2;
        int i4 = i3 - iMax;
        int i5 = i3 + iMax;
        if (i4 == this.x && i5 == this.y) {
            return;
        }
        this.x = i4;
        this.y = i5;
        ViewCompat.postInvalidateOnAnimation(this.G);
    }

    public void n(int i, float f) {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.A.cancel();
        }
        this.r = i;
        this.s = f;
        r();
    }

    public final void o(int i, int i2) {
        if (getParent() == null || !(getParent() instanceof COUITabLayout)) {
            return;
        }
        ((COUITabLayout) getParent()).d0(i, i2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.G.V()) {
            r();
        }
        if (this.G.A0) {
            return;
        }
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.A.cancel();
            b(this.r, Math.round((1.0f - this.A.getAnimatedFraction()) * this.A.getDuration()));
        }
        COUITabLayout cOUITabLayout = this.G;
        cOUITabLayout.A0 = true;
        cOUITabLayout.g0(this.r, 0.0f, true, true);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) == 0) {
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        if (childCount == 0) {
            super.onMeasure(i, i2);
            return;
        }
        int iL = l(this.G.getTabMinMargin());
        int iK = k(this.G.getTabMinDivider());
        if (this.G.getTabMode() == 1) {
            this.E = this.G.getDefaultIndicatoRatio();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.G.z0, Integer.MIN_VALUE);
            int measuredWidth = 0;
            for (int i3 = 0; i3 < childCount; i3++) {
                COUITabView cOUITabView = (COUITabView) getChildAt(i3);
                p(cOUITabView, 0, 0);
                h(cOUITabView, iMakeMeasureSpec, i2);
                measuredWidth += cOUITabView.getMeasuredWidth();
            }
            int i4 = (iL * 2) + measuredWidth + ((childCount - 1) * iK);
            if (i4 <= this.n) {
                j(size, measuredWidth, iK);
            } else if (i4 <= size) {
                i(size, measuredWidth, iK, iL);
            } else {
                int i5 = iK / 2;
                int i6 = iL - i5;
                o(i6, i6);
                for (int i7 = 0; i7 < childCount; i7++) {
                    View childAt = getChildAt(i7);
                    q(childAt, i5, i5, childAt.getMeasuredWidth());
                }
            }
        } else {
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.G.z0, Integer.MIN_VALUE);
            int i8 = iK / 2;
            int i9 = iL - i8;
            o(i9, i9);
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt2 = getChildAt(i10);
                p(childAt2, 0, 0);
                h((COUITabView) childAt2, iMakeMeasureSpec2, i2);
                q(childAt2, i8, i8, childAt2.getMeasuredWidth());
            }
        }
        int measuredWidth2 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            measuredWidth2 += getChildAt(i11).getMeasuredWidth();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824), i2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
    }

    public final void p(View view, int i, int i2) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        ViewCompat.setPaddingRelative(view, 0, view.getPaddingTop(), 0, view.getPaddingBottom());
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(i2);
    }

    public final void q(View view, int i, int i2, int i3) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = i3 + i2 + i;
        view.setPaddingRelative(i, view.getPaddingTop(), i2, view.getPaddingBottom());
        view.measure(View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824), View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 1073741824));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void r() {
        int right;
        int left;
        int right2;
        int i;
        float f;
        int left2;
        int right3;
        int i2;
        float f2;
        View childAt = getChildAt(this.r);
        COUITabView cOUITabView = (COUITabView) getChildAt(this.r);
        boolean z = false;
        boolean z2 = (cOUITabView == null || cOUITabView.getTextView() == null || cOUITabView.n != null) ? false : true;
        if (cOUITabView != null && cOUITabView.n != null) {
            z = true;
        }
        int left3 = -1;
        if (z2) {
            TextView textView = cOUITabView.getTextView();
            if (textView.getWidth() > 0) {
                int left4 = (cOUITabView.getLeft() + textView.getLeft()) - this.G.getIndicatorPadding();
                int left5 = cOUITabView.getLeft() + textView.getRight() + this.G.getIndicatorPadding();
                if (this.s > 0.0f && this.r < getChildCount() - 1) {
                    COUITabView cOUITabView2 = (COUITabView) getChildAt(this.r + 1);
                    View textView2 = cOUITabView2.n;
                    if (textView2 == null) {
                        textView2 = cOUITabView2.getTextView();
                    }
                    if (textView2 != null) {
                        left2 = (cOUITabView2.getLeft() + textView2.getLeft()) - this.G.getIndicatorPadding();
                        right3 = cOUITabView2.getLeft() + textView2.getRight() + this.G.getIndicatorPadding();
                    } else {
                        left2 = cOUITabView2.getLeft();
                        right3 = cOUITabView2.getRight();
                    }
                    int i3 = right3 - left2;
                    int i4 = left5 - left4;
                    int i5 = i3 - i4;
                    int i6 = left2 - left4;
                    if (this.t == 0.0f) {
                        this.t = this.s;
                    }
                    float f3 = this.s;
                    if (f3 - this.t > 0.0f) {
                        i2 = (int) (i4 + (i5 * f3));
                        f2 = left4 + (i6 * f3);
                    } else {
                        i2 = (int) (i3 - (i5 * (1.0f - f3)));
                        f2 = left2 - (i6 * (1.0f - f3));
                    }
                    left4 = (int) f2;
                    left5 = left4 + i2;
                    this.t = f3;
                }
                left3 = e(left4);
                right = f(left5);
            } else {
                right = -1;
            }
        } else if (z) {
            View view = cOUITabView.n;
            if (view.getWidth() > 0) {
                int left6 = (cOUITabView.getLeft() + view.getLeft()) - this.G.getIndicatorPadding();
                int left7 = cOUITabView.getLeft() + view.getRight() + this.G.getIndicatorPadding();
                if (this.s > 0.0f && this.r < getChildCount() - 1) {
                    COUITabView cOUITabView3 = (COUITabView) getChildAt(this.r + 1);
                    View textView3 = cOUITabView3.n;
                    if (textView3 == null) {
                        textView3 = cOUITabView3.getTextView();
                    }
                    if (textView3 != null) {
                        left = (cOUITabView3.getLeft() + textView3.getLeft()) - this.G.getIndicatorPadding();
                        right2 = cOUITabView3.getLeft() + textView3.getRight() + this.G.getIndicatorPadding();
                    } else {
                        left = cOUITabView3.getLeft();
                        right2 = cOUITabView3.getRight();
                    }
                    int i7 = right2 - left;
                    int i8 = left7 - left6;
                    int i9 = i7 - i8;
                    int i10 = left - left6;
                    if (this.t == 0.0f) {
                        this.t = this.s;
                    }
                    float f4 = this.s;
                    if (f4 - this.t > 0.0f) {
                        i = (int) (i8 + (i9 * f4));
                        f = left6 + (i10 * f4);
                    } else {
                        i = (int) (i7 - (i9 * (1.0f - f4)));
                        f = left - (i10 * (1.0f - f4));
                    }
                    left6 = (int) f;
                    left7 = left6 + i;
                    this.t = f4;
                }
                left3 = e(left6);
                right = f(left7);
            }
        } else if (childAt != null && childAt.getWidth() > 0) {
            left3 = childAt.getLeft();
            right = childAt.getRight();
            if (this.s > 0.0f && this.r < getChildCount() - 1) {
                View childAt2 = getChildAt(this.r + 1);
                float left8 = this.s * childAt2.getLeft();
                float f5 = this.s;
                left3 = (int) (left8 + ((1.0f - f5) * left3));
                right = (int) ((f5 * childAt2.getRight()) + ((1.0f - this.s) * right));
            }
        }
        m(left3, right);
    }

    public void setBottomDividerColor(int i) {
        this.p.setColor(i);
        ViewCompat.postInvalidateOnAnimation(this.G);
    }

    public void setIndicatorAnimTime(int i) {
        this.F = i;
    }

    public void setIndicatorBackgroundHeight(int i) {
        this.B = i;
    }

    public void setIndicatorBackgroundPaddingLeft(int i) {
        this.C = i;
    }

    public void setIndicatorBackgroundPaddingRight(int i) {
        this.D = i;
    }

    public void setIndicatorLeft(int i) {
        this.x = i;
    }

    public void setIndicatorRight(int i) {
        this.y = i;
    }

    public void setIndicatorWidthRatio(float f) {
        this.E = f;
    }

    public void setSelectedIndicatorColor(int i) {
        this.o.setColor(i);
        ViewCompat.postInvalidateOnAnimation(this.G);
    }

    public void setSelectedIndicatorHeight(int i) {
        if (this.v != i) {
            this.v = i;
            ViewCompat.postInvalidateOnAnimation(this.G);
        }
    }
}
